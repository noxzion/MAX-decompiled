package defpackage;

/* loaded from: classes2.dex */
public final class ndd extends n06 {
    public final mge f;
    public final mge g;
    public final Integer h;

    public ndd(lge lgeVar, hge hgeVar, Integer num) {
        this.f = lgeVar;
        this.g = hgeVar;
        this.h = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ndd)) {
            return false;
        }
        ndd nddVar = (ndd) obj;
        return hhd.f(this.f, nddVar.f) && hhd.f(this.g, nddVar.g) && hhd.f(this.h, nddVar.h);
    }

    public final int hashCode() {
        int iF = th2.f(this.f.hashCode() * 31, 31, true);
        mge mgeVar = this.g;
        int iHashCode = (iF + (mgeVar == null ? 0 : mgeVar.hashCode())) * 31;
        Integer num = this.h;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    @Override // defpackage.n06
    public final mge q() {
        return this.g;
    }

    @Override // defpackage.n06
    public final Integer r() {
        return this.h;
    }

    public final String toString() {
        return "Text(text=" + this.f + ", shouldShowMore=true, hint=" + this.g + ", hintColor=" + this.h + ")";
    }
}
