package defpackage;

/* loaded from: classes.dex */
public final class m12 {
    public static final l12 b = new l12();
    public final Object a;

    public /* synthetic */ m12(Object obj) {
        this.a = obj;
    }

    public static final Throwable a(Object obj) {
        k12 k12Var = obj instanceof k12 ? (k12) obj : null;
        if (k12Var != null) {
            return k12Var.a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m12) {
            return hhd.f(this.a, ((m12) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof k12) {
            return ((k12) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
