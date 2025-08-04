package defpackage;

/* loaded from: classes2.dex */
public final class mg3 implements ng3 {
    public final uj3 a;

    public mg3(uj3 uj3Var) {
        this.a = uj3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mg3) && hhd.f(this.a, ((mg3) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Info(info=" + this.a + ")";
    }
}
