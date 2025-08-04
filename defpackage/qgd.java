package defpackage;

/* loaded from: classes2.dex */
public final class qgd {
    public final int a;
    public final mge b;
    public final Integer c;
    public final Integer d;
    public final Integer e;

    public qgd(int i, mge mgeVar, Integer num, Integer num2, Integer num3) {
        this.a = i;
        this.b = mgeVar;
        this.c = num;
        this.d = num2;
        this.e = num3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qgd)) {
            return false;
        }
        qgd qgdVar = (qgd) obj;
        return this.a == qgdVar.a && hhd.f(this.b, qgdVar.b) && hhd.f(this.c, qgdVar.c) && hhd.f(this.d, qgdVar.d) && hhd.f(this.e, qgdVar.e);
    }

    public final int hashCode() {
        int iE = c3d.e(Integer.hashCode(this.a) * 31, 31, this.b);
        Integer num = this.c;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.d;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.e;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        return "SimpleContextMenuAction(id=" + this.a + ", text=" + this.b + ", textColor=" + this.c + ", icon=" + this.d + ", iconColor=" + this.e + ")";
    }
}
