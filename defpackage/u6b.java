package defpackage;

/* loaded from: classes2.dex */
public final class u6b implements v6b {
    public final mge a;
    public final Integer b;

    public u6b(mge mgeVar, Integer num) {
        this.a = mgeVar;
        this.b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u6b)) {
            return false;
        }
        u6b u6bVar = (u6b) obj;
        return hhd.f(this.a, u6bVar.a) && hhd.f(this.b, u6bVar.b);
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
