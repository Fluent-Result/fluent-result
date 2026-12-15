---
title: Home
nav_order: 1
---

# Fluent Result

A Java result library helping you get rid of exceptions, enabling a more fluent coding style.

## Installation

```xml
<dependency>
    <groupId>com.fluentresult</groupId>
    <artifactId>fluent-result</artifactId>
    <version>{{ site.fluent_result_version }}</version>
</dependency>
```

```kotlin
implementation("com.fluentresult:fluent-result:{{ site.fluent_result_version }}")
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

## Motivation

Programming with exceptions can be both tedious and error-prone. Checked exceptions give much boilerplate code, while unchecked exceptions can be the source of errors if they are let loose in the system without sufficient handling.

Also, exceptions should not be used for control-flow, but in the heat of the moment it is often faster to just throw an IllegalArgumentException than encapsulating the error in the returned class. This result library has done the encapsulation of the error for you, making your control flow more fluent and exception-free.

The introduction of Optional was a great step forward for Java, but as a class it does not make it any easier to return and handle error situations. The Result classes from this library are inspired by the Optional class, providing much of the same functionality and enabling chaining and lambdas for a more fluent style of programming.

## Next steps

- [Creating and chaining results](creating-results.html)
- [OptionalResult, BooleanResult and VoidResult](result-types.html)
- [Verifying and extracting values](verifying-and-extracting.html)
- [Pattern matching](pattern-matching.html)
- [Testing with AssertJ](assertj.html)
- [API documentation (Javadoc)](apidocs/)
