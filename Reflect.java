package com.example.cheatmenu;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/** Безопасные вызовы по имени: если в игре такого метода нет, ничего не ломается. */
public final class Reflect {
    private Reflect() {}

    public static Object getField(Object target, String name) {
        for (Class<?> c = target.getClass(); c != null; c = c.getSuperclass()) {
            try {
                Field f = c.getDeclaredField(name);
                f.setAccessible(true);
                return f.get(target);
            } catch (Throwable ignored) {
            }
        }
        return null;
    }

    public static boolean setBooleanField(Object target, String name, boolean value) {
        for (Class<?> c = target.getClass(); c != null; c = c.getSuperclass()) {
            try {
                Field f = c.getDeclaredField(name);
                f.setAccessible(true);
                f.setBoolean(target, value);
                return true;
            } catch (Throwable ignored) {
            }
        }
        return false;
    }

    public static Object call(Object target, String name) {
        for (Class<?> c = target.getClass(); c != null; c = c.getSuperclass()) {
            try {
                Method m = c.getDeclaredMethod(name);
                m.setAccessible(true);
                return m.invoke(target);
            } catch (Throwable ignored) {
            }
        }
        return null;
    }

    public static boolean callBoolean(Object target, String name, boolean value) {
        for (Class<?> c = target.getClass(); c != null; c = c.getSuperclass()) {
            try {
                Method m = c.getDeclaredMethod(name, boolean.class);
                m.setAccessible(true);
                m.invoke(target, value);
                return true;
            } catch (Throwable ignored) {
            }
        }
        return false;
    }
}
