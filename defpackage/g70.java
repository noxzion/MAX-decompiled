package defpackage;

/* loaded from: classes2.dex */
public final class g70 extends lbe {
    public final long X;
    public final long Y;
    public final int Z;
    public final String c;
    public final int o;

    public g70(String str, int i, long j, long j2, int i2) {
        this.c = str;
        this.o = i;
        this.X = j;
        this.Y = j2;
        this.Z = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g70)) {
            return false;
        }
        g70 g70Var = (g70) obj;
        return hhd.f(this.c, g70Var.c) && this.o == g70Var.o && this.X == g70Var.X && this.Y == g70Var.Y && this.Z == g70Var.Z;
    }

    public final int hashCode() {
        return Integer.hashCode(this.Z) + sxe.m(sxe.m(c3d.d(this.o, this.c.hashCode() * 31, 31), 31, this.X), 31, this.Y);
    }

    @Override // defpackage.eae
    public final String toString() {
        StringBuilder sbM = hr1.m("Response(verifyToken='", r1g.v(this.c), "', altActionDuration=");
        sbM.append(this.X);
        sbM.append(", codeLength=");
        sbM.append(this.o);
        sbM.append(", requestMaxDuration=");
        sbM.append(this.Y);
        sbM.append(", requestCountLeft=");
        return wn6.j(sbM, this.Z, ")");
    }
}
