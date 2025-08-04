package defpackage;

/* loaded from: classes2.dex */
public final class i9b implements j9b {
    public final n06 a;

    public i9b(n06 n06Var) {
        this.a = n06Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i9b) && hhd.f(this.a, ((i9b) obj).a);
    }

    public final int hashCode() {
        n06 n06Var = this.a;
        if (n06Var == null) {
            return 0;
        }
        return n06Var.hashCode();
    }

    public final String toString() {
        return "ShortLinkPayload(state=" + this.a + ")";
    }
}
