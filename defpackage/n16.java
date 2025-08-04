package defpackage;

/* loaded from: classes2.dex */
public final class n16 {
    public final m16 a;
    public final m16 b;

    public n16(m16 m16Var, m16 m16Var2) {
        this.a = m16Var;
        this.b = m16Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n16)) {
            return false;
        }
        n16 n16Var = (n16) obj;
        return hhd.f(this.a, n16Var.a) && hhd.f(this.b, n16Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Results(fts=" + this.a + ", like=" + this.b + ")";
    }
}
