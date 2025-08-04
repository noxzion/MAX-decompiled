package defpackage;

/* loaded from: classes2.dex */
public final class mdd extends n06 {
    public final String f;
    public final String g;
    public final mge h;
    public final boolean i;
    public final boolean j;
    public final mge k;
    public final Integer l;

    public mdd(String str, String str2, hge hgeVar, boolean z, boolean z2, mge mgeVar, Integer num) {
        this.f = str;
        this.g = str2;
        this.h = hgeVar;
        this.i = z;
        this.j = z2;
        this.k = mgeVar;
        this.l = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mdd)) {
            return false;
        }
        mdd mddVar = (mdd) obj;
        return hhd.f(this.f, mddVar.f) && hhd.f(this.g, mddVar.g) && hhd.f(this.h, mddVar.h) && this.i == mddVar.i && this.j == mddVar.j && hhd.f(this.k, mddVar.k) && hhd.f(this.l, mddVar.l);
    }

    public final int hashCode() {
        int iHashCode = this.f.hashCode() * 31;
        String str = this.g;
        int iF = th2.f(th2.f(c3d.e((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.h), 31, this.i), 31, this.j);
        mge mgeVar = this.k;
        int iHashCode2 = (iF + (mgeVar == null ? 0 : mgeVar.hashCode())) * 31;
        Integer num = this.l;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @Override // defpackage.n06
    public final mge q() {
        return this.k;
    }

    @Override // defpackage.n06
    public final Integer r() {
        return this.l;
    }

    public final String toString() {
        return "Input(prefix=" + this.f + ", link=" + this.g + ", placeholder=" + this.h + ", shouldShowMore=" + this.i + ", shouldShowDescription=" + this.j + ", hint=" + this.k + ", hintColor=" + this.l + ")";
    }
}
