package org.example.Utilities;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;

public class MapUtils {
    public static <K,V> boolean isEntityPresentInKeys(Map<K,V> map, K key, String attribute)
    {
        try{
            String functionName = "get" + Character.toUpperCase(attribute.charAt(0)) + attribute.substring(1);
            Method method = key.getClass().getMethod(functionName);

            Object item = method.invoke(key);
            return map.keySet().stream()
                    .anyMatch(it->{
                        try {
                            return Objects.equals(item, it.getClass().getMethod(functionName).invoke(it));
                        } catch (Exception e) {
                            System.out.println("Error in reflection: " + e.getMessage());
                            return false;
                        }
                    });
        } catch(Exception e)
        {
            System.out.println("Error in reflection: " + e.getMessage());
        }
        return false;
    }
}
