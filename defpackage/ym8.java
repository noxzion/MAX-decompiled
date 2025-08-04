package defpackage;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public final class ym8 implements Serializable, co7 {
    public final int A0;
    public final long B0;
    public final int C0;
    public final int D0;
    public final long E0;
    public final i62 F0;
    public final List G0;
    public final nd4 H0;
    public final vr8 I0;
    public final ms8 X;
    public final long Y;
    public final String Z;
    public final long a;
    public final long b;
    public final long c;
    public final long o;
    public final zy w0;
    public final rq8 x0;
    public final vs8 y0;
    public final ks8 z0;

    public ym8(long j, long j2, long j3, long j4, ms8 ms8Var, long j5, String str, zy zyVar, rq8 rq8Var, vs8 vs8Var, ks8 ks8Var, int i, long j6, int i2, int i3, long j7, i62 i62Var, List list, nd4 nd4Var, vr8 vr8Var) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.o = j4;
        this.X = ms8Var;
        this.Y = j5;
        this.Z = str;
        this.w0 = zyVar;
        this.x0 = rq8Var;
        this.y0 = vs8Var;
        this.z0 = ks8Var;
        this.A0 = i;
        this.B0 = j6;
        this.C0 = i2;
        this.D0 = i3;
        this.E0 = j7;
        this.F0 = i62Var;
        this.G0 = list;
        this.H0 = nd4Var;
        this.I0 = vr8Var;
    }

    @Override // defpackage.co7
    public final String a(boolean z, boolean z2) {
        String str = this.Z;
        if (str == null) {
            str = null;
        } else if (!z2) {
            str = "***";
        }
        return "Message{id=" + this.a + ", text=" + str + ", delayedAttrs=" + this.H0 + ", time=" + ez3.T(Long.valueOf(this.b)) + ", status=" + this.X + ", sender=" + this.o + ", cid=" + this.Y + ", attaches=" + this.w0 + ", type=" + this.y0 + ", elements=" + gwf.A(this.G0, z, z2) + "}";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ym8)) {
            return false;
        }
        ym8 ym8Var = (ym8) obj;
        return this.a == ym8Var.a && this.b == ym8Var.b && this.c == ym8Var.c && this.o == ym8Var.o && this.X == ym8Var.X && this.Y == ym8Var.Y && hhd.f(this.Z, ym8Var.Z) && hhd.f(this.w0, ym8Var.w0) && hhd.f(this.x0, ym8Var.x0) && this.y0 == ym8Var.y0 && hhd.f(this.z0, ym8Var.z0) && this.A0 == ym8Var.A0 && this.B0 == ym8Var.B0 && this.C0 == ym8Var.C0 && this.D0 == ym8Var.D0 && this.E0 == ym8Var.E0 && hhd.f(this.F0, ym8Var.F0) && hhd.f(this.G0, ym8Var.G0) && hhd.f(this.H0, ym8Var.H0) && hhd.f(this.I0, ym8Var.I0);
    }

    public final int hashCode() {
        int iM = sxe.m(sxe.m(sxe.m(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.o);
        ms8 ms8Var = this.X;
        int iM2 = sxe.m((iM + (ms8Var == null ? 0 : ms8Var.hashCode())) * 31, 31, this.Y);
        String str = this.Z;
        int iHashCode = (this.w0.hashCode() + ((iM2 + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        rq8 rq8Var = this.x0;
        int iHashCode2 = (this.y0.hashCode() + ((iHashCode + (rq8Var == null ? 0 : rq8Var.hashCode())) * 31)) * 31;
        ks8 ks8Var = this.z0;
        int iM3 = sxe.m(c3d.d(this.D0, c3d.d(this.C0, sxe.m(c3d.d(this.A0, (iHashCode2 + (ks8Var == null ? 0 : ks8Var.hashCode())) * 31, 31), 31, this.B0), 31), 31), 31, this.E0);
        i62 i62Var = this.F0;
        int iF = c3d.f(this.G0, (iM3 + (i62Var == null ? 0 : i62Var.hashCode())) * 31, 31);
        nd4 nd4Var = this.H0;
        int iHashCode3 = (iF + (nd4Var == null ? 0 : nd4Var.hashCode())) * 31;
        vr8 vr8Var = this.I0;
        return iHashCode3 + (vr8Var != null ? vr8Var.hashCode() : 0);
    }

    public final String toString() {
        return a(false, false);
    }
}
