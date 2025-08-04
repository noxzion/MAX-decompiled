package defpackage;

/* loaded from: classes.dex */
public final class mc0 {
    public final ub0 a;
    public final String b;

    public mc0(ub0 ub0Var, String str) {
        this.a = ub0Var;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mc0)) {
            return false;
        }
        mc0 mc0Var = (mc0) obj;
        return hhd.f(this.a, mc0Var.a) && hhd.f(this.b, mc0Var.b);
    }

    public final int hashCode() {
        ub0 ub0Var = this.a;
        int iHashCode = (ub0Var == null ? 0 : ub0Var.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "AvatarInfo(abbreviationModel=" + this.a + ", url=" + this.b + ")";
    }
}
