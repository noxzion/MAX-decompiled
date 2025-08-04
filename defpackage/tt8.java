package defpackage;

/* loaded from: classes2.dex */
public final class tt8 {
    public final int a;
    public final mge b;
    public final boolean c;
    public final mge d;
    public final String e;
    public final Integer f;
    public final Integer g;
    public final boolean h;
    public final Integer i;

    public tt8(int i, mge mgeVar, boolean z, mge mgeVar2, String str, Integer num, Integer num2, boolean z2, Integer num3) {
        this.a = i;
        this.b = mgeVar;
        this.c = z;
        this.d = mgeVar2;
        this.e = str;
        this.f = num;
        this.g = num2;
        this.h = z2;
        this.i = num3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tt8)) {
            return false;
        }
        tt8 tt8Var = (tt8) obj;
        return this.a == tt8Var.a && hhd.f(this.b, tt8Var.b) && this.c == tt8Var.c && hhd.f(this.d, tt8Var.d) && hhd.f(this.e, tt8Var.e) && hhd.f(this.f, tt8Var.f) && hhd.f(this.g, tt8Var.g) && this.h == tt8Var.h && hhd.f(this.i, tt8Var.i);
    }

    public final int hashCode() {
        int iF = th2.f(c3d.e(hr1.t(this.a) * 31, 31, this.b), 31, this.c);
        mge mgeVar = this.d;
        int iHashCode = (iF + (mgeVar == null ? 0 : mgeVar.hashCode())) * 31;
        String str = this.e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.g;
        int iF2 = th2.f((iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31, 31, this.h);
        Integer num3 = this.i;
        return iF2 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QuoteData(type=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "FORWARD" : "REPLY" : "EDIT");
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", showVerificationMark=");
        sb.append(this.c);
        sb.append(", body=");
        sb.append(this.d);
        sb.append(", image=");
        sb.append(this.e);
        sb.append(", placeholder=");
        sb.append(this.f);
        sb.append(", count=");
        sb.append(this.g);
        sb.append(", isForwardAuthorHidden=");
        sb.append(this.h);
        sb.append(", startIconResId=");
        sb.append(this.i);
        sb.append(")");
        return sb.toString();
    }
}
