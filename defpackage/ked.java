package defpackage;

/* loaded from: classes2.dex */
public final class ked implements zw8 {
    public final mge a;
    public final int b;
    public final mge c;

    public ked(mge mgeVar, int i, hge hgeVar, int i2) {
        i = (i2 & 2) != 0 ? phc.J : i;
        hgeVar = (i2 & 4) != 0 ? null : hgeVar;
        this.a = mgeVar;
        this.b = i;
        this.c = hgeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ked)) {
            return false;
        }
        ked kedVar = (ked) obj;
        return hhd.f(this.a, kedVar.a) && this.b == kedVar.b && hhd.f(this.c, kedVar.c);
    }

    public final int hashCode() {
        int iD = c3d.d(this.b, this.a.hashCode() * 31, 31);
        mge mgeVar = this.c;
        return iD + (mgeVar == null ? 0 : mgeVar.hashCode());
    }

    public final String toString() {
        return "ShowSnackbar(text=" + this.a + ", icon=" + this.b + ", description=" + this.c + ")";
    }
}
