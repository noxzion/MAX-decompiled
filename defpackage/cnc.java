package defpackage;

import java.util.Objects;

/* loaded from: classes.dex */
public abstract class cnc {
    public static final oid a;
    public static final r93 b;
    public static final g27 c;
    public static final xpe d;

    static {
        RuntimeException runtimeExceptionF;
        try {
            oid oidVar = bnc.a;
            Objects.requireNonNull(oidVar, "Scheduler Supplier result can't be null");
            a = oidVar;
            try {
                r93 r93Var = ymc.a;
                Objects.requireNonNull(r93Var, "Scheduler Supplier result can't be null");
                b = r93Var;
                try {
                    g27 g27Var = zmc.a;
                    Objects.requireNonNull(g27Var, "Scheduler Supplier result can't be null");
                    c = g27Var;
                    d = xpe.c;
                    try {
                        Objects.requireNonNull(anc.a, "Scheduler Supplier result can't be null");
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    public static qmc a() {
        r93 r93Var = b;
        j26 j26Var = xs7.B;
        if (j26Var == null) {
            return r93Var;
        }
        try {
            return (qmc) j26Var.mo45apply(r93Var);
        } catch (Throwable th) {
            throw i15.f(th);
        }
    }

    public static qmc b() {
        g27 g27Var = c;
        j26 j26Var = xs7.D;
        if (j26Var == null) {
            return g27Var;
        }
        try {
            return (qmc) j26Var.mo45apply(g27Var);
        } catch (Throwable th) {
            throw i15.f(th);
        }
    }
}
