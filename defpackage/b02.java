package defpackage;

/* loaded from: classes2.dex */
public final class b02 {
    public final mge a;
    public final Integer b;

    public b02(hge hgeVar, Integer num) {
        this.a = hgeVar;
        this.b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b02)) {
            return false;
        }
        b02 b02Var = (b02) obj;
        return hhd.f(this.a, b02Var.a) && hhd.f(this.b, b02Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "ShowSnackbar(title=" + this.a + ", iconRes=" + this.b + ")";
    }
}
