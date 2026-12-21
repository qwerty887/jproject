package org.jproject.utils;

import java.util.function.Supplier;

public class WrapUtils {

    public static <T> T wrap(Supplier<T> s) {
        try {
            return s.get();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
