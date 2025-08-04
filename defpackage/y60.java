package defpackage;

/* loaded from: classes2.dex */
public final class y60 extends lbe {
    public final String X;
    public final uj3 Y;
    public final String c;
    public final ep7 o;

    public y60(String str, ep7 ep7Var, String str2, uj3 uj3Var) {
        this.c = str;
        this.o = ep7Var;
        this.X = str2;
        this.Y = uj3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y60)) {
            return false;
        }
        y60 y60Var = (y60) obj;
        return hhd.f(this.c, y60Var.c) && this.o == y60Var.o && hhd.f(this.X, y60Var.X) && hhd.f(this.Y, y60Var.Y);
    }

    public final int hashCode() {
        int iHashCode = (this.o.hashCode() + (this.c.hashCode() * 31)) * 31;
        String str = this.X;
        return this.Y.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    @Override // defpackage.eae
    public final String toString() {
        String strV = r1g.v(this.c);
        String strV2 = r1g.v(this.X);
        StringBuilder sbM = hr1.m("{token='", strV, ", tokenType=");
        sbM.append(this.o);
        sbM.append(", userToken='");
        sbM.append(strV2);
        sbM.append(", profile=");
        sbM.append(this.Y);
        sbM.append("}");
        return sbM.toString();
    }
}
