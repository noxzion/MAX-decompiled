package defpackage;

/* loaded from: classes2.dex */
public final class ldd extends n06 {
    public final mge f;
    public final mge g;
    public final Integer h;

    public ldd(hge hgeVar, hge hgeVar2, Integer num) {
        this.f = hgeVar;
        this.g = hgeVar2;
        this.h = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ldd)) {
            return false;
        }
        ldd lddVar = (ldd) obj;
        return hhd.f(this.f, lddVar.f) && hhd.f(this.g, lddVar.g) && hhd.f(this.h, lddVar.h);
    }

    public final int hashCode() {
        int iHashCode = this.f.hashCode() * 31;
        mge mgeVar = this.g;
        int iHashCode2 = (iHashCode + (mgeVar == null ? 0 : mgeVar.hashCode())) * 31;
        Integer num = this.h;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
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
        return "Button(text=" + this.f + ", hint=" + this.g + ", hintColor=" + this.h + ")";
    }
}
