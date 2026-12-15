---
title: Creating and Chaining
nav_order: 2
---

# Creating and Chaining Results

## Creating a Result

Make methods that can give an error return a `Result<T, E>` where T is the type of the return value when the result is in success state, and E is the type of error value when the result is in error state.

```java
public Result<Customer, String> getCustomer(String id) {
    try {
        Customer customer = service.getCustomer(id);
        return Result.success(customer);
    } catch (RuntimeException ex) {
        return Result.error(ex.getMessage());
    }
}
```

Now the code can be used like this:
```java
Result<Customer, String> customerResult = getCustomer(id);
```

You may also use the static factory method `handle` which runs a given _Callable_. If it runs successfully the return value of the _Callable_ will be the success value of the _Result_. If an exception is thrown it will be the error value of the _Result_. _Callable_ is used as parameter as it supports checked exceptions.

```java
Result<Customer, Exception> customerResult = Result.handle(
        () -> service.getCustomer(id));
```

An exception mapper may also be provided to the `handle` method for mapping the exception if thrown.
```java
Result<Customer, String> customerResult = Result.handle(
        () -> service.getCustomer(id), 
        Exception::getMessage);
```


## Chaining

However the full benefit of using the Fluent Result library is more visible when using chaining and utilizing other methods that return _Result_ values.

Some other methods to use while chaining:
```java
public Result<Account, String> findAccount(List<Account> accounts, String accountId) {...}

public void logAccountInfo(Account account) {...}

public void logError(String customerId, String accountId, String errorMsg) {...}
```

Now the above methods can be called by chaining the calls.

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

In the above chain the methods `map`, `flatMap` and `consume` are invoked only if the _Result_ is in success state and contains a success value, and not if an error were returned somewhere in the chain, giving a _Result_ in error state. The methods `mapError` and `consumeError` is only invoked if error state.
