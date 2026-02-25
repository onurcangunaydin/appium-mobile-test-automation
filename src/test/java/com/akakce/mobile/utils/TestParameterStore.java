package com.akakce.mobile.utils;

import java.util.Map;

public class TestParameterStore {

    private static final InheritableThreadLocal<Map<String, String>> params = new InheritableThreadLocal<>();

    public static void setParams(Map<String, String> paramMap) {
        params.set(paramMap);
    }

    public static String get(String key) {
        Map<String, String> map = params.get();
        return map != null ? map.get(key) : null;
    }

    public static String get(String key, String defaultValue) {
        String value = get(key);
        return value != null ? value : defaultValue;
    }

    public static void clear() {
        params.remove();
    }
}
