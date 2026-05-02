package org.example.Factory;

import org.example.Enums.RetryStrategy;
import org.example.RetryStrategy.ExponentialBackOffStrategy;
import org.example.RetryStrategy.IRetryStrategy;
import org.example.RetryStrategy.LinearRetryStrategy;

public class RetryFactory {
    private RetryFactory()
    {

    }
    private static class Holder{
        private static final RetryFactory instance = new RetryFactory();
    }
    public static RetryFactory getInstance()
    {
        return RetryFactory.Holder.instance;
    }
    public IRetryStrategy createRetryStrategy(RetryStrategy retryStrategy, int attempt)
    {
        switch (retryStrategy)
        {
            case LINEAR -> {return new LinearRetryStrategy(attempt);}
            case EXPONENTIAL -> { return new ExponentialBackOffStrategy(attempt);}
            default -> {
            return null;
        }
        }
    }
}
