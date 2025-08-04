package defpackage;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class p73 {
    public final Object a;
    public final pv1 b;
    public final k26 c;
    public final Object d;
    public final Throwable e;

    public p73(Object obj, pv1 pv1Var, k26 k26Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = pv1Var;
        this.c = k26Var;
        this.d = obj2;
        this.e = th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    public static p73 a(p73 p73Var, pv1 pv1Var, CancellationException cancellationException, int i) {
        Object obj = p73Var.a;
        if ((i & 2) != 0) {
            pv1Var = p73Var.b;
        }
        pv1 pv1Var2 = pv1Var;
        k26 k26Var = p73Var.c;
        Object obj2 = p73Var.d;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = p73Var.e;
        }
        p73Var.getClass();
        return new p73(obj, pv1Var2, k26Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p73)) {
            return false;
        }
        p73 p73Var = (p73) obj;
        return hhd.f(this.a, p73Var.a) && hhd.f(this.b, p73Var.b) && hhd.f(this.c, p73Var.c) && hhd.f(this.d, p73Var.d) && hhd.f(this.e, p73Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        pv1 pv1Var = this.b;
        int iHashCode2 = (iHashCode + (pv1Var == null ? 0 : pv1Var.hashCode())) * 31;
        k26 k26Var = this.c;
        int iHashCode3 = (iHashCode2 + (k26Var == null ? 0 : k26Var.hashCode())) * 31;
        Object obj2 = this.d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public /* synthetic */ p73(Object obj, pv1 pv1Var, k26 k26Var, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : pv1Var, (i & 4) != 0 ? null : k26Var, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }
}
