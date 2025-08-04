package defpackage;

/* loaded from: classes2.dex */
public final class lkd implements nkd {
    public final so7 a;

    public lkd(so7 so7Var) {
        this.a = so7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lkd) && hhd.f(this.a, ((lkd) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Error(error=" + this.a + ")";
    }
}
