---
title: Result Types
nav_order: 3
---

# OptionalResult, BooleanResult and VoidResult

Some cases of Result value types frequently happen, like `Result<Optional<T>, E>`, `Result<Boolean, E>` and `Result<Void, E>`. For these frequent result types the additional Result classes _OptionalResult_, _BooleanResult_ and _VoidResult_ are provided.

These classes provide some additional methods relevant for their type, and remove methods not relevant for their type. They create a better facade for some of the recurring patterns happening when using the regular _Result_.

Comparing using `Result<Optional<T>, E>` and `OptionalResult<T, E>`, first with `Result<Optional<Customer>, E>`:
```java
public Result<Optional<Integer>, String> getAge(String customerId) {
    return getCustomer(customerId) // Returns Result<Optional<Customer>, String>
        .consume(maybeCustomer -> maybeCustomer.ifPresentOrElse(
                customer -> LOGGER.info("Customer " + customer.getName() + " found"),
                () -> LOGGER.warn("Customer not found")
        ))
        .map(maybeCustomer -> maybeCustomer.map(Customer::getAge));
}
```
By using `OptionalResult<Customer, E>` the chain is more readable when methods like `consumeValue`, `runIfEmpty` and `mapValue` may be used:
```java
public OptionalResult<Integer, String> getAge(String customerId) {
    return getCustomer(customerId) // Returns OptionalResult<Customer, String>
        .consumeValue(customer -> LOGGER.info("Customer " + customer.getName() + " found"))
        .runIfEmpty(() -> LOGGER.warn("Customer not found"))
        .mapValue(Customer::getAge);
}
```

Comparing using `Result<Boolean, E>` and `BooleanResult<E>`, first with `Result<Boolean, E>`:
```java
public boolean isOldEnough(String customerId) {
    return getCustomer(customerId) // Returns Result<Customer, String>
        .map(customer -> customer.getAge() >= 18) // Returns Result<Boolean, String>
        .consume(oldEnough -> {
            if (oldEnough) {
                LOGGER.info("Customer is old enough");
            } else {
                LOGGER.warn("Customer is underage");  
            }
        })
        .consumeError(errMsg -> LOGGER.warn("Error getting customer: " + errMsg))
        .orElse(false);
}
```
By using `BooleanResult<E>` the chain is more readable when methods like `runIfTrue`, `runIfFalse` and `orElseFalse` may be used:
```java
public boolean isOldEnough(String customerId) {
    return getCustomer(customerId) // Returns Result<Customer, String>
        .mapToBoolean(customer -> customer.getAge() >= 18) // Returns BooleanResult<String>
        .runIfTrue(() -> LOGGER.info("Customer is old enough"))
        .runIfFalse(() -> LOGGER.warn("Customer is underage"))
        .runIfError(() -> LOGGER.warn("Error getting customer"))
        .orElseFalse();
}
```

_OptionalResult_ and _BooleanResult_ also have three argument versions of the `consumeEither`, `runEither` and `fold` methods.

The above example, modified to `runEither`:
```java
public boolean isOldEnough(String customerId) {
    return getCustomer(customerId) // Returns Result<Customer, String>
        .mapToBoolean(customer -> customer.getAge() >= 18) // Returns BooleanResult<String>
        .runEither(
                () -> LOGGER.info("Customer is old enough"),
                () -> LOGGER.warn("Customer is underage"),
                () -> LOGGER.warn("Error getting customer"))
        .orElseFalse();
}
```

The additional _Result_ classes also have static factory methods relevant for their value type, examples include `OptionalResult.successNullable(T value)`, `OptionalResult.empty()`, `BooleanResult.successTrue()` and `VoidResult.success()`.

Creating an _OptionalResult_: 
```java
public OptionalResult<Customer, String> getCustomer(String id) {
    try {
        Customer customer = service.getCustomer(id); // May be null
        return OptionalResult.successNullable(customer);
    } catch (RuntimeException ex) {
        return OptionalResult.error(ex.getMessage());
    }
}
```

All _Result_ classes have methods for mapping and flat mapping to the other _Result_ classes. Example of mapping from a _Result_ to a _BooleanResult_ by using the method `mapToBoolean`:

```java
public BooleanResult<String> isOldEnough(String customerId) {
    return getCustomer(customerId)
        .mapToBoolean(customer -> customer.getAge() >= 18) // Returns BooleanResult<String>
        .runIfFalse(() -> LOGGER.warn("Customer is underage"));
}
```
