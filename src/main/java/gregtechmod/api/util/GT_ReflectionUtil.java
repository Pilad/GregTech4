package gregtechmod.api.util;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/** Reflection helpers, extracted from {@link GT_Utility}. */
public class GT_ReflectionUtil {

  public static Field getPublicField(Object aObject, String aField) {
    Field rField = null;
    try {
      rField = aObject.getClass().getDeclaredField(aField);
    } catch (Throwable e) {
      /*Do nothing*/
    }
    return rField;
  }

  public static Field getField(Object aObject, String aField) {
    Field rField = null;
    try {
      rField = aObject.getClass().getDeclaredField(aField);
      rField.setAccessible(true);
    } catch (Throwable e) {
      /*Do nothing*/
    }
    return rField;
  }

  public static Field getField(Class<?> aObject, String aField) {
    Field rField = null;
    try {
      rField = aObject.getDeclaredField(aField);
      rField.setAccessible(true);
    } catch (Throwable e) {
      /*Do nothing*/
    }
    return rField;
  }

  public static Method getMethod(Class<?> aObject, String aMethod, Class<?>... aParameterTypes) {
    Method rMethod = null;
    try {
      rMethod = aObject.getMethod(aMethod, aParameterTypes);
      rMethod.setAccessible(true);
    } catch (Throwable e) {
      /*Do nothing*/
    }
    return rMethod;
  }

  public static Method getMethod(Object aObject, String aMethod, Class<?>... aParameterTypes) {
    Method rMethod = null;
    try {
      rMethod = aObject.getClass().getMethod(aMethod, aParameterTypes);
      rMethod.setAccessible(true);
    } catch (Throwable e) {
      /*Do nothing*/
    }
    return rMethod;
  }

  public static Field getField(
      Object aObject, String aField, boolean aPrivate, boolean aLogErrors) {
    try {
      Field tField =
          (aObject instanceof Class)
              ? ((Class<?>) aObject).getDeclaredField(aField)
              : (aObject instanceof String)
                  ? Class.forName((String) aObject).getDeclaredField(aField)
                  : aObject.getClass().getDeclaredField(aField);
      if (aPrivate) tField.setAccessible(true);
      return tField;
    } catch (Throwable e) {
      if (aLogErrors) GT_Log.log.catching(e);
    }
    return null;
  }

  public static Object getFieldContent(
      Object aObject, String aField, boolean aPrivate, boolean aLogErrors) {
    try {
      Field tField =
          (aObject instanceof Class)
              ? ((Class<?>) aObject).getDeclaredField(aField)
              : (aObject instanceof String)
                  ? Class.forName((String) aObject).getDeclaredField(aField)
                  : aObject.getClass().getDeclaredField(aField);
      if (aPrivate) tField.setAccessible(true);
      return tField.get(aObject instanceof Class || aObject instanceof String ? null : aObject);
    } catch (Throwable e) {
      if (aLogErrors) GT_Log.log.catching(e);
    }
    return null;
  }

  public static void setFieldContent(
      Object aObject, Object value, String aField, boolean aPrivate, boolean aLogErrors) {
    Field f = getField(aObject, aField, aPrivate, aLogErrors);
    try {
      f.set(aObject, value);
    } catch (Throwable e) {
      if (aLogErrors) GT_Log.log.catching(e);
    }
  }

  public static Object callPublicMethod(Object aObject, String aMethod, Object... aParameters) {
    return callMethod(aObject, aMethod, false, false, true, aParameters);
  }

  public static Object callPrivateMethod(Object aObject, String aMethod, Object... aParameters) {
    return callMethod(aObject, aMethod, true, false, true, aParameters);
  }

  public static Object callMethod(
      Object aObject,
      String aMethod,
      boolean aPrivate,
      boolean aUseUpperCasedDataTypes,
      boolean aLogErrors,
      Object... aParameters) {
    try {
      Class<?>[] tParameterTypes = new Class<?>[aParameters.length];
      for (byte i = 0; i < aParameters.length; i++) {
        if (aParameters[i] instanceof Class) {
          tParameterTypes[i] = (Class<?>) aParameters[i];
          aParameters[i] = null;
        } else {
          tParameterTypes[i] = aParameters[i].getClass();
        }
        if (!aUseUpperCasedDataTypes) {
          if (tParameterTypes[i] == Boolean.class) tParameterTypes[i] = boolean.class;
          else if (tParameterTypes[i] == Byte.class) tParameterTypes[i] = byte.class;
          else if (tParameterTypes[i] == Short.class) tParameterTypes[i] = short.class;
          else if (tParameterTypes[i] == Integer.class) tParameterTypes[i] = int.class;
          else if (tParameterTypes[i] == Long.class) tParameterTypes[i] = long.class;
          else if (tParameterTypes[i] == Float.class) tParameterTypes[i] = float.class;
          else if (tParameterTypes[i] == Double.class) tParameterTypes[i] = double.class;
        }
      }

      Method tMethod =
          (aObject instanceof Class)
              ? ((Class<?>) aObject).getMethod(aMethod, tParameterTypes)
              : aObject.getClass().getMethod(aMethod, tParameterTypes);
      if (aPrivate) tMethod.setAccessible(true);
      return tMethod.invoke(aObject, aParameters);
    } catch (Throwable e) {
      if (aLogErrors) GT_Log.log.catching(e);
    }
    return null;
  }

  public static Object callConstructor(
      String aClass,
      int aConstructorIndex,
      Object aReplacementObject,
      boolean aLogErrors,
      Object... aParameters) {
    if (aConstructorIndex < 0) {
      try {
        for (Constructor<?> tConstructor : Class.forName(aClass).getConstructors()) {
          try {
            return tConstructor.newInstance(aParameters);
          } catch (Throwable e) {
            /*Do nothing*/
          }
        }
      } catch (Throwable e) {
        if (aLogErrors) GT_Log.log.catching(e);
      }
    } else {
      try {
        return Class.forName(aClass).getConstructors()[aConstructorIndex].newInstance(aParameters);
      } catch (Throwable e) {
        if (aLogErrors) GT_Log.log.catching(e);
      }
    }
    return aReplacementObject;
  }

  public static String getClassName(Object aObject) {
    if (aObject == null) return "null";
    return aObject
        .getClass()
        .getName()
        .substring(aObject.getClass().getName().lastIndexOf(".") + 1);
  }
}
