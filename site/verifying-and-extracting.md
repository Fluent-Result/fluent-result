---
title: Verifying and Extracting
nav_order: 4
---

# Verifying and Extracting Values

## Verifying the Value

The method `verify` can be used for verifying the value of the _Result_, and if the verification fails the returned _Result_ will contain an error value.

There are two methods for verifying the result. The first method takes a single function mapping the success value to a _VoidResult_. The other method takes two arguments, a predicate taking in the success value, and an error supplier providing the value if the predicate evaluates to false.

Example of verifying the age of a customer by using a method which returns _VoidResult_. If the customer is under 18 then the returned _Result_ will contain the error message from the _VoidResult_.

```java
public Result<Customer, String> getGrownUpCustomer(String customerId) {
    return getCustomer(customerId) // Returns Result<Customer, String>
        .verify(this::isCustomerGrownUp);
}

private VoidResult<String> isCustomerGrownUp(Customer customer) {
    if (customer.getAge() >= 18) {
        return VoidResult.success();
    }    
    return VoidResult.error("Customer is not a grown up");
}
```

Sometimes you want to verify something without the overhead of creating a method returning a _VoidResult_, then you may use a predicate and error supplier instead.

Example of verifying the age of a customer. If the customer is under 18 then the returned _Result_ will contain the error message provided by the error supplier.

```java
public Result<Customer, String> getGrownUpCustomer(String customerId) {
    return getCustomer(customerId) // Returns Result<Customer, String>
        .verify(
                customer -> customer.getAge() >= 18,
                () -> "Customer is not a grown up");
}
```

For _OptionalResult_ you may also verify the actual value if it is present. If the _OptionalResult_ was already empty it will remain empty. Verifying the value also supports both providing a function mapping to _VoidResult_, or using a predicate and error supplier.

```java
public OptionalResult<Customer, String> getGrownUpCustomer(String customerId) {
    return getCustomer(customerId) // Returns OptionalResult<Customer, String>
        .verifyValue(
                customer -> customer.getAge() >= 18,
                () -> "Customer is not a grown up");
}
```

## Extracting the Value

The Result classes does not have methods like `get`, `isPresent` or `isSuccess`. We have seen these kind of methods misused on _Optional_, being the source of errors, or they may be used as an easy way out when the programmer don't want to program in a functional style.

Example of code we do not want:
```java
Result<Customer, String> customerResult = getCustomer(id);
if (customerResult.isSuccess()) {
    doSomethingWithCustomer(customerResult.get());
} else {
    logAnError(customerResult.getError());
}
```

Instead it should be implemented like this:
```java
getCustomer(id).consumeEither(
    this::doSomethingWithCustomer,
    this::logAnError);
```

If you want to extract the value from the Result-object without consuming, the methods `orElse`, `orElseGet` and `orElseThrow` known from _Optional_ may be used. Also provided are a method `fold` which can be used for mapping both the success value and the error value to a single return value.

Example of `fold`:
```java
public Status getCustomerStatus() {
    return getCustomer(id) // Returns Result<Customer, String>
        .fold(
                customer -> Status.CUSTOMER_EXISTS,
                error -> Status.CUSTOMER_FETCH_ERROR);
}
```

There are also three argument versions of the `fold` method on _OptionalResult_ and _BooleanResult_. Example with _OptionalResult_:
```java
public Status getCustomerStatus() {
    return getCustomer(id) // Returns OptionalResult<Customer, String>
        .fold(
                customer -> Status.CUSTOMER_EXISTS,
                () -> Status.CUSTOMER_NOT_FOUND,
                error -> Status.CUSTOMER_FETCH_ERROR);
}
```

Example with _BooleanResult_:
```java
public Status getCustomerStatus() {
    return getCustomer(id) // Returns Result<Customer, String>
            .mapToBoolean(customer -> customer.getAge() >= 18) // Returns BooleanResult<String>
            .fold(
                      () -> Status.CUSTOMER_APPROVED,
                      () -> Status.CUSTOMER_UNDERAGE,
                      error -> Status.CUSTOMER_FETCH_ERROR);
}
```
