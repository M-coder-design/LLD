package org.example.Utilities;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Objects;

public class GenericChecker {
    public static<T> boolean isEntityPresent(List<T> lists, T model, String attribute)
    {
        try {
            String functionName = String.format("get%s",Character.toUpperCase(attribute.charAt(0)) + attribute.substring(1));
            Method getMethod = model.getClass().getMethod(functionName);

            Object targetValue = getMethod.invoke(model);
            return lists.stream().anyMatch(entity->{
                try {
                    Object currentValue = entity.getClass().getMethod(functionName).invoke(entity);
                    return Objects.equals(targetValue,currentValue);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            });
        } catch (Exception e) {
            System.out.println("Reflection Exception: " + e.getMessage());
        }
        return false;
    }
}
