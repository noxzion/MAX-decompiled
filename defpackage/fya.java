package defpackage;

/* loaded from: classes.dex */
public final class fya {
    public final wi5 a;

    public fya(wi5 wi5Var) {
        this.a = wi5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof fya) {
            return this.a.equals(((fya) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
