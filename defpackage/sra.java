package defpackage;

/* loaded from: classes.dex */
public final class sra {
    public final mge a;
    public final mge b;
    public final String c;
    public final Integer d;
    public final Integer e;

    public sra(mge mgeVar, mge mgeVar2, String str, Integer num, Integer num2) {
        this.a = mgeVar;
        this.b = mgeVar2;
        this.c = str;
        this.d = num;
        this.e = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sra)) {
            return false;
        }
        sra sraVar = (sra) obj;
        return hhd.f(this.a, sraVar.a) && hhd.f(this.b, sraVar.b) && hhd.f(this.c, sraVar.c) && hhd.f(this.d, sraVar.d) && hhd.f(this.e, sraVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        mge mgeVar = this.b;
        int iHashCode2 = (iHashCode + (mgeVar == null ? 0 : mgeVar.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.e;
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "QuoteData(title=" + this.a + ", body=" + this.b + ", image=" + this.c + ", count=" + this.d + ", placeholder=" + this.e + ")";
    }
}
