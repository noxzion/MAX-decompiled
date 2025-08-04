package defpackage;

/* loaded from: classes2.dex */
public final class fz0 {
    public final ge1 a;
    public final Long b;

    public fz0(ge1 ge1Var, Long l) {
        this.a = ge1Var;
        this.b = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fz0)) {
            return false;
        }
        fz0 fz0Var = (fz0) obj;
        return hhd.f(this.a, fz0Var.a) && hhd.f(this.b, fz0Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Long l = this.b;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "CallAsrInfo(initiatorId=" + this.a + ", movieId=" + this.b + ")";
    }
}
