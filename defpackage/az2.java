package defpackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class az2 {
    public static final az2 c = new az2();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap map, zy2 zy2Var, nb7 nb7Var, Class cls) {
        nb7 nb7Var2 = (nb7) map.get(zy2Var);
        if (nb7Var2 == null || nb7Var == nb7Var2) {
            if (nb7Var2 == null) {
                map.put(zy2Var, nb7Var);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + zy2Var.b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + nb7Var2 + ", new value " + nb7Var);
    }

    public final yy2 a(Class cls, Method[] methodArr) throws SecurityException {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.a;
        if (superclass != null) {
            yy2 yy2VarA = (yy2) map2.get(superclass);
            if (yy2VarA == null) {
                yy2VarA = a(superclass, null);
            }
            map.putAll(yy2VarA.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            yy2 yy2VarA2 = (yy2) map2.get(cls2);
            if (yy2VarA2 == null) {
                yy2VarA2 = a(cls2, null);
            }
            for (Map.Entry entry : yy2VarA2.b.entrySet()) {
                b(map, (zy2) entry.getKey(), (nb7) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            lx9 lx9Var = (lx9) method.getAnnotation(lx9.class);
            if (lx9Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!nc7.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i = 1;
                }
                nb7 nb7VarValue = lx9Var.value();
                if (parameterTypes.length > 1) {
                    if (!nb7.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (nb7VarValue != nb7.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                b(map, new zy2(i, method), nb7VarValue, cls);
                z = true;
            }
        }
        yy2 yy2Var = new yy2(map);
        map2.put(cls, yy2Var);
        this.b.put(cls, Boolean.valueOf(z));
        return yy2Var;
    }
}
