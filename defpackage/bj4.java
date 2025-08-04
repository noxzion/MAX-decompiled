package defpackage;

import io.reactivex.rxjava3.exceptions.ProtocolViolationException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class bj4 implements xi4 {
    public static final bj4 a;
    public static final /* synthetic */ bj4[] b;

    static {
        bj4 bj4Var = new bj4("DISPOSED", 0);
        a = bj4Var;
        b = new bj4[]{bj4Var};
    }

    public static boolean a(AtomicReference atomicReference) {
        xi4 xi4Var;
        xi4 xi4Var2 = (xi4) atomicReference.get();
        bj4 bj4Var = a;
        if (xi4Var2 == bj4Var || (xi4Var = (xi4) atomicReference.getAndSet(bj4Var)) == bj4Var) {
            return false;
        }
        if (xi4Var == null) {
            return true;
        }
        xi4Var.f();
        return true;
    }

    public static boolean b(xi4 xi4Var) {
        return xi4Var == a;
    }

    public static boolean c(AtomicReference atomicReference, xi4 xi4Var) {
        while (true) {
            xi4 xi4Var2 = (xi4) atomicReference.get();
            if (xi4Var2 == a) {
                if (xi4Var == null) {
                    return false;
                }
                xi4Var.f();
                return false;
            }
            while (!atomicReference.compareAndSet(xi4Var2, xi4Var)) {
                if (atomicReference.get() != xi4Var2) {
                    break;
                }
            }
            return true;
        }
    }

    public static void d(AtomicReference atomicReference, xi4 xi4Var) {
        while (true) {
            xi4 xi4Var2 = (xi4) atomicReference.get();
            if (xi4Var2 == a) {
                xi4Var.f();
                return;
            }
            while (!atomicReference.compareAndSet(xi4Var2, xi4Var)) {
                if (atomicReference.get() != xi4Var2) {
                    break;
                }
            }
            if (xi4Var2 != null) {
                xi4Var2.f();
                return;
            }
            return;
        }
    }

    public static boolean e(AtomicReference atomicReference, xi4 xi4Var) {
        Objects.requireNonNull(xi4Var, "d is null");
        while (!atomicReference.compareAndSet(null, xi4Var)) {
            if (atomicReference.get() != null) {
                xi4Var.f();
                if (atomicReference.get() == a) {
                    return false;
                }
                xs7.F(new ProtocolViolationException("Disposable already set!"));
                return false;
            }
        }
        return true;
    }

    public static boolean g(xi4 xi4Var, xi4 xi4Var2) {
        if (xi4Var2 == null) {
            xs7.F(new NullPointerException("next is null"));
            return false;
        }
        if (xi4Var == null) {
            return true;
        }
        xi4Var2.f();
        xs7.F(new ProtocolViolationException("Disposable already set!"));
        return false;
    }

    public static bj4 valueOf(String str) {
        return (bj4) Enum.valueOf(bj4.class, str);
    }

    public static bj4[] values() {
        return (bj4[]) b.clone();
    }

    @Override // defpackage.xi4
    public final void f() {
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return true;
    }
}
