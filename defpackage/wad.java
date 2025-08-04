package defpackage;

/* loaded from: classes2.dex */
public final class wad {
    public final mge a;
    public final mge b;
    public final String c;
    public final Integer d;

    public wad(hge hgeVar, mge mgeVar, String str, Integer num) {
        this.a = hgeVar;
        this.b = mgeVar;
        this.c = str;
        this.d = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wad)) {
            return false;
        }
        wad wadVar = (wad) obj;
        return hhd.f(this.a, wadVar.a) && hhd.f(this.b, wadVar.b) && hhd.f(this.c, wadVar.c) && hhd.f(this.d, wadVar.d) && hhd.f(null, null);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        mge mgeVar = this.b;
        int iHashCode2 = (iHashCode + (mgeVar == null ? 0 : mgeVar.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.d;
        return (iHashCode3 + (num != null ? num.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "QuoteData(title=" + this.a + ", body=" + this.b + ", image=" + this.c + ", count=" + this.d + ", placeholder=null)";
    }
}
