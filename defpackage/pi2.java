package defpackage;

import android.net.Uri;
import java.util.BitSet;

/* loaded from: classes.dex */
public final class pi2 implements pg7, rg6 {
    public final oi2 A0;
    public final int B0;
    public final boolean C0;
    public final boolean D0;
    public final boolean E0;
    public final long F0;
    public final Long G0;
    public final long H0;
    public final CharSequence I0;
    public final boolean J0;
    public final boolean K0;
    public final int L0;
    public final long M0;
    public final CharSequence X;
    public final CharSequence Y;
    public final CharSequence Z;
    public final long a;
    public final Uri b;
    public final CharSequence c;
    public final CharSequence o;
    public final String w0;
    public final boolean x0;
    public final boolean y0;
    public final long z0;

    public pi2(long j, Uri uri, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, CharSequence charSequence5, String str, boolean z, boolean z2, long j2, oi2 oi2Var, int i, boolean z3, boolean z4, boolean z5, long j3, Long l, long j4, CharSequence charSequence6, boolean z6, boolean z7) {
        this.a = j;
        this.b = uri;
        this.c = charSequence;
        this.o = charSequence2;
        this.X = charSequence3;
        this.Y = charSequence4;
        this.Z = charSequence5;
        this.w0 = str;
        this.x0 = z;
        this.y0 = z2;
        this.z0 = j2;
        this.A0 = oi2Var;
        this.B0 = i;
        this.C0 = z3;
        this.D0 = z4;
        this.E0 = z5;
        this.F0 = j3;
        this.G0 = l;
        this.H0 = j4;
        this.I0 = charSequence6;
        this.J0 = z6;
        this.K0 = z7;
        this.L0 = j3 != 0 ? qp2.b : qp2.a;
        this.M0 = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pi2)) {
            return false;
        }
        pi2 pi2Var = (pi2) obj;
        return this.a == pi2Var.a && hhd.f(this.b, pi2Var.b) && hhd.f(this.c, pi2Var.c) && hhd.f(this.o, pi2Var.o) && hhd.f(this.X, pi2Var.X) && hhd.f(this.Y, pi2Var.Y) && hhd.f(this.Z, pi2Var.Z) && hhd.f(this.w0, pi2Var.w0) && this.x0 == pi2Var.x0 && this.y0 == pi2Var.y0 && this.z0 == pi2Var.z0 && this.A0 == pi2Var.A0 && this.B0 == pi2Var.B0 && this.C0 == pi2Var.C0 && this.D0 == pi2Var.D0 && this.E0 == pi2Var.E0 && this.F0 == pi2Var.F0 && hhd.f(this.G0, pi2Var.G0) && this.H0 == pi2Var.H0 && hhd.f(this.I0, pi2Var.I0) && this.J0 == pi2Var.J0 && this.K0 == pi2Var.K0;
    }

    @Override // defpackage.pg7
    public final boolean g(pg7 pg7Var) {
        return this.M0 == pg7Var.getItemId();
    }

    @Override // defpackage.rg6
    /* renamed from: getId */
    public final long getA() {
        return this.a;
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.M0;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        Uri uri = this.b;
        int iF = me4.f(this.c, (iHashCode + (uri == null ? 0 : uri.hashCode())) * 31, 31);
        CharSequence charSequence = this.o;
        int iF2 = me4.f(this.X, (iF + (charSequence == null ? 0 : charSequence.hashCode())) * 31, 31);
        CharSequence charSequence2 = this.Y;
        int iHashCode2 = (iF2 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        CharSequence charSequence3 = this.Z;
        int iHashCode3 = (iHashCode2 + (charSequence3 == null ? 0 : charSequence3.hashCode())) * 31;
        String str = this.w0;
        int iM = sxe.m(th2.f(th2.f(th2.f(c3d.d(this.B0, (this.A0.hashCode() + sxe.m(th2.f(th2.f((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31, 31, this.x0), 31, this.y0), 31, this.z0)) * 31, 31), 31, this.C0), 31, this.D0), 31, this.E0), 31, this.F0);
        Long l = this.G0;
        return Boolean.hashCode(this.K0) + th2.f(me4.f(this.I0, sxe.m((iM + (l != null ? l.hashCode() : 0)) * 31, 31, this.H0), 31), 31, this.J0);
    }

    @Override // defpackage.rg6
    /* renamed from: k */
    public final long getC() {
        return this.z0;
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.L0;
    }

    @Override // defpackage.pg7
    public final Object n(Object obj) {
        pg7 pg7Var = (pg7) obj;
        ni2 ni2Var = null;
        pi2 pi2Var = pg7Var instanceof pi2 ? (pi2) pg7Var : null;
        if (pi2Var != null) {
            ni2Var = new ni2(7);
            boolean z = this.x0 != pi2Var.x0;
            BitSet bitSet = (BitSet) ni2Var.b;
            bitSet.set(0, z);
            bitSet.set(1, (hhd.f(this.b, pi2Var.b) && this.H0 == pi2Var.H0 && hhd.f(this.I0, pi2Var.I0)) ? false : true);
            bitSet.set(2, !hhd.f(this.c, pi2Var.c));
            bitSet.set(3, !hhd.f(this.o, pi2Var.o));
            bitSet.set(4, (hhd.f(this.X, pi2Var.X) && hhd.f(this.Y, pi2Var.Y)) ? false : true);
            bitSet.set(5, !hhd.f(this.Z, pi2Var.Z));
            bitSet.set(6, !hhd.f(this.w0, pi2Var.w0));
            bitSet.set(7, this.z0 != pi2Var.z0);
            bitSet.set(8, this.A0 != pi2Var.A0);
            bitSet.set(9, this.B0 != pi2Var.B0);
            bitSet.set(10, this.C0 != pi2Var.C0);
            bitSet.set(11, this.D0 != pi2Var.D0);
            bitSet.set(12, this.E0 != pi2Var.E0);
            bitSet.set(13, this.F0 != pi2Var.F0);
            bitSet.set(14, this.K0 != pi2Var.K0);
        }
        return ni2Var;
    }

    public final String toString() {
        return "ChatModel(chatId=" + this.a + ", title=" + ((Object) h2g.s(this.c)) + ", time=" + this.z0 + ")";
    }
}
