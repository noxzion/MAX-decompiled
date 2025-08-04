package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes.dex */
public abstract class tt0 {
    public final ConcurrentHashMap a;
    public final ConcurrentHashMap b;
    public final String c;
    public final y76 d;
    public final hk9 e;
    public final rt0 f;
    public final rt0 g;
    public final ConcurrentHashMap h;

    public tt0() {
        y76 y76Var = y76.Y;
        hk9 hk9Var = hk9.X;
        this.a = new ConcurrentHashMap();
        this.b = new ConcurrentHashMap();
        this.f = new rt0(0);
        this.g = new rt0(1);
        this.h = new ConcurrentHashMap();
        this.d = y76Var;
        this.c = "default";
        this.e = hk9Var;
    }

    public static void a(Object obj, m05 m05Var) throws IllegalAccessException, IllegalArgumentException {
        try {
            m05Var.a(obj);
        } catch (InvocationTargetException e) {
            e("Could not dispatch event: " + obj.getClass() + " to handler " + m05Var, e);
            throw null;
        }
    }

    public static void b(m05 m05Var, x05 x05Var) throws IllegalAccessException, IllegalArgumentException {
        try {
            Object objA = x05Var.a();
            if (objA == null) {
                return;
            }
            a(objA, m05Var);
        } catch (InvocationTargetException e) {
            e("Producer " + x05Var + " threw an exception.", e);
            throw null;
        }
    }

    public static void e(String str, InvocationTargetException invocationTargetException) {
        Throwable cause = invocationTargetException.getCause();
        if (cause != null) {
            StringBuilder sbN = me4.n(str, ": ");
            sbN.append(cause.getMessage());
            throw new RuntimeException(sbN.toString(), cause);
        }
        StringBuilder sbN2 = me4.n(str, ": ");
        sbN2.append(invocationTargetException.getMessage());
        throw new RuntimeException(sbN2.toString(), invocationTargetException);
    }

    public void c(Object obj) {
        rt0 rt0Var;
        if (obj == null) {
            throw new NullPointerException("Event to post must not be null.");
        }
        zs7 zs7Var = (zs7) this;
        this.d.m(zs7Var);
        Class<?> cls = obj.getClass();
        ConcurrentHashMap concurrentHashMap = this.h;
        Set set = (Set) concurrentHashMap.get(cls);
        boolean z = false;
        if (set == null) {
            LinkedList linkedList = new LinkedList();
            HashSet hashSet = new HashSet();
            linkedList.add(cls);
            while (!linkedList.isEmpty()) {
                Class cls2 = (Class) linkedList.remove(0);
                hashSet.add(cls2);
                Class superclass = cls2.getSuperclass();
                if (superclass != null) {
                    linkedList.add(superclass);
                }
            }
            set = (Set) concurrentHashMap.putIfAbsent(cls, hashSet);
            if (set == null) {
                set = hashSet;
            }
        }
        Iterator it = set.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            rt0Var = this.f;
            if (!zHasNext) {
                break;
            }
            Set set2 = (Set) this.a.get((Class) it.next());
            if (set2 != null && !set2.isEmpty()) {
                Iterator it2 = set2.iterator();
                while (it2.hasNext()) {
                    ((ConcurrentLinkedQueue) rt0Var.get()).offer(new st0(obj, (m05) it2.next()));
                }
                z = true;
            }
        }
        if (!z && !(obj instanceof b14)) {
            c(new b14(zs7Var, obj));
        }
        rt0 rt0Var2 = this.g;
        if (((Boolean) rt0Var2.get()).booleanValue()) {
            return;
        }
        rt0Var2.set(Boolean.TRUE);
        while (true) {
            try {
                st0 st0Var = (st0) ((ConcurrentLinkedQueue) rt0Var.get()).poll();
                if (st0Var == null) {
                    return;
                }
                m05 m05Var = st0Var.b;
                if (m05Var.d) {
                    a(st0Var.a, m05Var);
                }
            } finally {
                rt0Var2.set(Boolean.FALSE);
            }
        }
    }

    public void d(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Object to register must not be null.");
        }
        this.d.m((zs7) this);
        hk9 hk9Var = this.e;
        HashMap mapG = hk9Var.g(obj);
        Iterator it = mapG.keySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            ConcurrentHashMap concurrentHashMap = this.b;
            ConcurrentHashMap concurrentHashMap2 = this.a;
            if (!zHasNext) {
                HashMap mapH = hk9Var.h(obj);
                for (Class cls : mapH.keySet()) {
                    Set copyOnWriteArraySet = (Set) concurrentHashMap2.get(cls);
                    if (copyOnWriteArraySet == null) {
                        copyOnWriteArraySet = new CopyOnWriteArraySet();
                        Set set = (Set) concurrentHashMap2.putIfAbsent(cls, copyOnWriteArraySet);
                        if (set != null) {
                            copyOnWriteArraySet = set;
                        }
                    }
                    if (!copyOnWriteArraySet.addAll((Set) mapH.get(cls))) {
                        throw new IllegalArgumentException("Object already registered.");
                    }
                }
                for (Map.Entry entry : mapH.entrySet()) {
                    x05 x05Var = (x05) concurrentHashMap.get((Class) entry.getKey());
                    if (x05Var != null && x05Var.d) {
                        for (m05 m05Var : (Set) entry.getValue()) {
                            if (!x05Var.d) {
                                break;
                            } else if (m05Var.d) {
                                b(m05Var, x05Var);
                            }
                        }
                    }
                }
                return;
            }
            Class cls2 = (Class) it.next();
            x05 x05Var2 = (x05) mapG.get(cls2);
            x05 x05Var3 = (x05) concurrentHashMap.putIfAbsent(cls2, x05Var2);
            if (x05Var3 != null) {
                throw new IllegalArgumentException("Producer method for type " + cls2 + " found on type " + x05Var2.a.getClass() + ", but already registered by type " + x05Var3.a.getClass() + ".");
            }
            Set set2 = (Set) concurrentHashMap2.get(cls2);
            if (set2 != null && !set2.isEmpty()) {
                Iterator it2 = set2.iterator();
                while (it2.hasNext()) {
                    b((m05) it2.next(), x05Var2);
                }
            }
        }
    }

    public void f(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Object to unregister must not be null.");
        }
        this.d.m((zs7) this);
        hk9 hk9Var = this.e;
        for (Map.Entry entry : hk9Var.g(obj).entrySet()) {
            Class cls = (Class) entry.getKey();
            ConcurrentHashMap concurrentHashMap = this.b;
            x05 x05Var = (x05) concurrentHashMap.get(cls);
            x05 x05Var2 = (x05) entry.getValue();
            if (x05Var2 == null || !x05Var2.equals(x05Var)) {
                throw new IllegalArgumentException("Missing event producer for an annotated method. Is " + obj.getClass() + " registered?");
            }
            ((x05) concurrentHashMap.remove(cls)).d = false;
        }
        for (Map.Entry entry2 : hk9Var.h(obj).entrySet()) {
            Set<m05> set = (Set) this.a.get((Class) entry2.getKey());
            Collection<?> collection = (Collection) entry2.getValue();
            if (set == null || !set.containsAll(collection)) {
                throw new IllegalArgumentException("Missing event handler for an annotated method. Is " + obj.getClass() + " registered?");
            }
            for (m05 m05Var : set) {
                if (collection.contains(m05Var)) {
                    m05Var.d = false;
                }
            }
            set.removeAll(collection);
        }
    }

    public final String toString() {
        return wn6.l(new StringBuilder("[Bus \""), this.c, "\"]");
    }
}
