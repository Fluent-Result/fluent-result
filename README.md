[![Build Status](https://github.com/fluent-result/fluent-result/actions/workflows/build.yml/badge.svg)](https://github.com/fluent-result/fluent-result/actions/workflows/build.yml)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)
[![Maven Central](https://img.shields.io/maven-central/v/com.fluentresult/fluent-result.svg)](https://central.sonatype.com/artifact/com.fluentresult/fluent-result)
[![Changelog](https://img.shields.io/badge/changelog-latest-orange)](CHANGELOG.md)

# Fluent Result

A Java result library helping you get rid of exceptions, enabling a more fluent coding style.

**Documentation: https://fluent-result.github.io/fluent-result/**

## Installation

```xml
<dependency>
    <groupId>com.fluentresult</groupId>
    <artifactId>fluent-result</artifactId>
    <version>${fluent-result.version}</version>
</dependency>
```

AssertJ assertions for the Result classes are available as a separate test dependency:

```xml
<dependency>
    <groupId>com.fluentresult</groupId>
    <artifactId>fluent-result-assertj</artifactId>
    <version>${fluent-result.version}</version>
    <scope>test</scope>
</dependency>
```

## Example

```java
public Result<BigDecimal, String> getBalance(String customerId, String accountId) {
    return Result.handle(() -> service.getCustomer(customerId))
        .mapError(Exception::getMessage)
        .map(Customer::getAccounts)
        .flatMap(accounts -> findAccount(accounts, accountId))
        .consume(this::logAccountInfo)
        .map(Account::getBalance)
        .consumeError(errMsg -> logError(customerId, accountId, errMsg));
}
```

Besides `Result<T, E>` the library provides `OptionalResult<T, E>`, `BooleanResult<E>` and `VoidResult<E>` for the common cases of optional, boolean and empty success values. All of them are sealed interfaces implemented by records, so they also work with pattern matching in `switch`.

## Documentation

- [Guide](https://fluent-result.github.io/fluent-result/): creating and chaining results, the result types, verifying and extracting values, pattern matching and testing with AssertJ
- [API (Javadoc)](https://fluent-result.github.io/fluent-result/apidocs/)
- [Changelog](CHANGELOG.md)
