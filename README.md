# Fintech API

API REST para gestionar usuarios, cuentas y movimientos de dinero. Permite crear usuarios, crear cuentas, consultar informacion, realizar depositos, realizar extracciones, listar transacciones y convertir saldos en USD a ARS usando la cotizacion del dolar MEP.

## Arquitectura

El proyecto utiliza arquitectura hexagonal, tambien conocida como Ports and Adapters.

La idea principal es separar la logica de negocio de los detalles externos, como HTTP, JPA, MySQL o APIs externas.

Estructura principal:

```text
src/main/java/com/fede/fintech
├── adapter
│   └── in
├── application
│   ├── port
│   │   ├── in
│   │   └── out
│   └── usecase
├── common
├── config
├── domain
└── infrastructure
    ├── external
    └── persistence
```

Resumen de responsabilidades:

```text
adapter/in/web
Entrada HTTP: controllers, DTOs y mappers web.

application/port/in
Contratos de entrada que usan los adapters para llamar a la aplicacion.

application/usecase
Casos de uso. Coordinan la logica de aplicacion.

application/port/out
Contratos que la aplicacion necesita para usar recursos externos.

domain
Modelo y reglas centrales del negocio.

infrastructure
Implementaciones tecnicas: persistencia y API externa.

config
Configuracion tecnica de la aplicacion.

common
Componentes compartidos, como manejo global de errores.
```

## Flujo general

Este es el flujo principal de la aplicacion:

```text
HTTP request
-> Controller
-> Port in
-> UseCase
-> Port out
-> Adapter out
-> Recurso externo
```

Los controllers no dependen de clases concretas de casos de uso. Dependen de puertos de entrada. Los casos de uso no dependen de JPA ni de APIs externas. Dependen de puertos de salida.

## Configuracion

La configuracion principal esta en:

```text
src/main/resources/application.yaml
```

Variables soportadas:

```text
DB_URL
DB_USERNAME
DB_PASSWORD
```

La configuracion de DolarAPI se define en el mismo archivo:

```yaml
external:
  dolar-api:
    base-url: https://dolarapi.com
```

## Migraciones

El proyecto usa Flyway para versionar el esquema de base de datos.

Las migraciones estan en:

```text
src/main/resources/db/migration
```

La migracion inicial es:

```text
V1__create_initial_schema.sql
```

Al iniciar la aplicacion, Flyway valida y aplica las migraciones pendientes.

## Ejecucion

Para levantar la aplicacion desde la raiz de `fintech-api`:

```powershell
.\mvnw.cmd spring-boot:run
```

Tambien se puede ejecutar desde IntelliJ usando:

```text
FintechApiApplication
```

La API queda disponible en:

```text
http://localhost:8080
```

Swagger queda disponible en:

```text
http://localhost:8080/swagger-ui.html
```

## Testing

Los tests estan enfocados en los casos de uso.

Ubicacion:

```text
src/test/java/com/fede/fintech/application/usecase
```

El objetivo es probar la logica de aplicacion sin levantar la API completa y sin depender de una base de datos real.

Para eso se mockean los puertos de salida, por ejemplo:

```text
UserRepositoryPort
AccountRepositoryPort
TransactionRepositoryPort
ExchangeRateProviderPort
```

Esto permite validar reglas como:

```text
- crear usuarios evitando email o documento duplicado
- crear cuentas solo para usuarios existentes
- depositar dinero e impactar el saldo
- extraer dinero validando saldo suficiente
- listar transacciones de una cuenta
- convertir saldo USD a ARS usando una cotizacion simulada
```

Para correr los tests:

```powershell
.\mvnw.cmd test
```

## Transacciones de dominio

Las transacciones del dominio modelan operaciones que impactan sobre una cuenta.

Existe una clase base:

```text
Transaction
```

De ella heredan:

```text
DepositTransaction
WithdrawalTransaction
```

Ademas, el dominio define la interfaz:

```text
AccountOperation
```

Esta interfaz funciona como contrato para aplicar una operacion sobre una cuenta:

```java
void apply(Account account);
```

Cada transaccion implementa ese contrato segun su regla:

```text
DepositTransaction
-> valida el monto
-> suma el importe al saldo

WithdrawalTransaction
-> valida el monto
-> valida saldo suficiente
-> descuenta el importe del saldo
```

De esta forma, el use case crea la transaccion correspondiente y delega en ella como impactar la cuenta.

## Use cases transaccionales

Las operaciones que generan una transaccion y modifican una cuenta son:

```text
DepositMoneyUseCase
WithdrawMoneyUseCase
```

Flujo interno:

```text
1. Buscar la cuenta
2. Crear la transaccion de dominio
3. Aplicar la transaccion sobre la cuenta
4. Guardar la cuenta actualizada
5. Guardar la transaccion
```

Estas operaciones se exponen mediante:

```text
DepositMoneyPort
WithdrawMoneyPort
```

Ambos use cases usan `@Transactional` porque modifican dos elementos que deben persistirse como una unica operacion:

```text
accountRepository.save(account)
transactionRepository.save(transaction)
```

Esto permite que la actualizacion del saldo de la cuenta y el registro de la transaccion se confirmen juntos. Si ocurre un error durante la operacion, se revierte todo y no queda un saldo actualizado sin su movimiento correspondiente.

## Herencia en persistencia

En infraestructura se utiliza herencia JPA para persistir las transacciones.

Existe una entidad base:

```text
TransactionEntity
```

De ella heredan:

```text
DepositTransactionEntity
WithdrawalTransactionEntity
```

La entidad base esta configurada con:

```java
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "transaction_type", discriminatorType = DiscriminatorType.STRING)
```

Esto indica que todas las transacciones se guardan en una unica tabla:

```text
transactions
```

La columna:

```text
transaction_type
```

discrimina el tipo concreto de transaccion:

```text
DEPOSIT
WITHDRAWAL
```

Asi, el dominio puede trabajar con clases distintas para deposito y extraccion, mientras que la base de datos mantiene una unica tabla de transacciones.

## DolarAPI

El proyecto consume DolarAPI para obtener la cotizacion del dolar MEP.

El adapter:

```text
DolarApiExchangeRateAdapter
```

implementa el puerto:

```text
ExchangeRateProviderPort
```

Consulta:

```text
/v1/dolares/bolsa
```

Y utiliza el valor:

```text
compra
```

Ese valor se usa en:

```text
GetDollarMepRateUseCase
GetAccountBalanceInArsUseCase
```

`GetDollarMepRateUseCase` devuelve la cotizacion del dolar MEP. `GetAccountBalanceInArsUseCase` toma el saldo de una cuenta en USD y lo multiplica por esa cotizacion para obtener el equivalente en pesos argentinos.
