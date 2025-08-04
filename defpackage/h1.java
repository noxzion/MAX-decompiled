package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class h1 extends hhd {
    public static final Unsafe e;
    public static final long f;
    public static final long g;
    public static final long h;
    public static final long i;
    public static final long j;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new g1());
            }
            try {
                g = unsafe.objectFieldOffset(k1.class.getDeclaredField("c"));
                f = unsafe.objectFieldOffset(k1.class.getDeclaredField("b"));
                h = unsafe.objectFieldOffset(k1.class.getDeclaredField("a"));
                i = unsafe.objectFieldOffset(i1.class.getDeclaredField("a"));
                j = unsafe.objectFieldOffset(i1.class.getDeclaredField("b"));
                e = unsafe;
            } catch (NoSuchFieldException e2) {
                throw new RuntimeException(e2);
            }
        } catch (PrivilegedActionException e3) {
            throw new RuntimeException("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override // defpackage.hhd
    public final void K(i1 i1Var, i1 i1Var2) {
        e.putObject(i1Var, j, i1Var2);
    }

    @Override // defpackage.hhd
    public final void L(i1 i1Var, Thread thread) {
        e.putObject(i1Var, i, thread);
    }

    @Override // defpackage.hhd
    public final boolean k(k1 k1Var, v0 v0Var, v0 v0Var2) {
        return f1.a(e, k1Var, f, v0Var, v0Var2);
    }

    @Override // defpackage.hhd
    public final boolean l(k1 k1Var, Object obj, Object obj2) {
        return f1.a(e, k1Var, h, obj, obj2);
    }

    @Override // defpackage.hhd
    public final boolean m(k1 k1Var, i1 i1Var, i1 i1Var2) {
        return f1.a(e, k1Var, g, i1Var, i1Var2);
    }

    @Override // defpackage.hhd
    public final v0 w(k1 k1Var) {
        v0 v0Var;
        v0 v0Var2 = v0.d;
        do {
            v0Var = k1Var.b;
            if (v0Var2 == v0Var) {
                return v0Var;
            }
        } while (!k(k1Var, v0Var, v0Var2));
        return v0Var;
    }

    @Override // defpackage.hhd
    public final i1 x(k1 k1Var) {
        i1 i1Var;
        i1 i1Var2 = i1.c;
        do {
            i1Var = k1Var.c;
            if (i1Var2 == i1Var) {
                return i1Var;
            }
        } while (!m(k1Var, i1Var, i1Var2));
        return i1Var;
    }
}
