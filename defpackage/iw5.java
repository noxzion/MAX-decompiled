package defpackage;

/* loaded from: classes.dex */
public final class iw5 {
    public final mge a;
    public final boolean b;
    public final mge c;
    public final String d;
    public final Integer e;
    public final Integer f;

    public iw5(mge mgeVar, boolean z, lge lgeVar, String str, Integer num, Integer num2) {
        this.a = mgeVar;
        this.b = z;
        this.c = lgeVar;
        this.d = str;
        this.e = num;
        this.f = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iw5)) {
            return false;
        }
        iw5 iw5Var = (iw5) obj;
        return hhd.f(this.a, iw5Var.a) && this.b == iw5Var.b && hhd.f(this.c, iw5Var.c) && hhd.f(this.d, iw5Var.d) && hhd.f(this.e, iw5Var.e) && hhd.f(this.f, iw5Var.f);
    }

    public final int hashCode() {
        int iF = th2.f(this.a.hashCode() * 31, 31, this.b);
        mge mgeVar = this.c;
        int iHashCode = (iF + (mgeVar == null ? 0 : mgeVar.hashCode())) * 31;
        String str = this.d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.e;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "ForwardQuoteData(title=" + this.a + ", showVerificationMark=" + this.b + ", body=" + this.c + ", image=" + this.d + ", count=" + this.e + ", placeholder=" + this.f + ")";
    }
}
