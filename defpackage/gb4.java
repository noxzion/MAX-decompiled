package defpackage;

import android.text.TextUtils;

/* loaded from: classes.dex */
public final class gb4 extends vb4 implements Comparable {
    public final int A0;
    public final boolean B0;
    public final int C0;
    public final int D0;
    public final boolean E0;
    public final int F0;
    public final int G0;
    public final int H0;
    public final int I0;
    public final boolean J0;
    public final boolean K0;
    public final int X;
    public final boolean Y;
    public final String Z;
    public final mb4 w0;
    public final boolean x0;
    public final int y0;
    public final int z0;

    public gb4(int i, toe toeVar, int i2, mb4 mb4Var, int i3, boolean z) {
        int i4;
        int iC;
        int iC2;
        boolean z2;
        super(i, toeVar, i2);
        this.w0 = mb4Var;
        this.Z = ac4.f(this.o.c);
        int i5 = 0;
        this.x0 = ac4.d(i3, false);
        int i6 = 0;
        while (true) {
            i4 = Integer.MAX_VALUE;
            if (i6 >= mb4Var.C0.size()) {
                iC = 0;
                i6 = Integer.MAX_VALUE;
                break;
            } else {
                iC = ac4.c(this.o, (String) mb4Var.C0.get(i6), false);
                if (iC > 0) {
                    break;
                } else {
                    i6++;
                }
            }
        }
        this.z0 = i6;
        this.y0 = iC;
        this.A0 = ac4.a(this.o.X, mb4Var.D0);
        vu5 vu5Var = this.o;
        int i7 = vu5Var.X;
        this.B0 = i7 == 0 || (i7 & 1) != 0;
        this.E0 = (vu5Var.o & 1) != 0;
        int i8 = vu5Var.N0;
        this.F0 = i8;
        this.G0 = vu5Var.O0;
        int i9 = vu5Var.w0;
        this.H0 = i9;
        this.Y = (i9 == -1 || i9 <= mb4Var.F0) && (i8 == -1 || i8 <= mb4Var.E0);
        String[] strArrY = mze.y();
        int i10 = 0;
        while (true) {
            if (i10 >= strArrY.length) {
                iC2 = 0;
                i10 = Integer.MAX_VALUE;
                break;
            } else {
                iC2 = ac4.c(this.o, strArrY[i10], false);
                if (iC2 > 0) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        this.C0 = i10;
        this.D0 = iC2;
        int i11 = 0;
        while (true) {
            ws6 ws6Var = mb4Var.G0;
            if (i11 < ws6Var.size()) {
                String str = this.o.A0;
                if (str != null && str.equals(ws6Var.get(i11))) {
                    i4 = i11;
                    break;
                }
                i11++;
            } else {
                break;
            }
        }
        this.I0 = i4;
        this.J0 = pi0.h(i3) == 128;
        this.K0 = pi0.i(i3) == 64;
        mb4 mb4Var2 = this.w0;
        if (ac4.d(i3, mb4Var2.Y0) && ((z2 = this.Y) || mb4Var2.T0)) {
            i5 = (!ac4.d(i3, false) || !z2 || this.o.w0 == -1 || mb4Var2.L0 || mb4Var2.K0 || (!mb4Var2.a1 && z)) ? 1 : 2;
        }
        this.X = i5;
    }

    @Override // defpackage.vb4
    public final int a() {
        return this.X;
    }

    @Override // defpackage.vb4
    public final boolean b(vb4 vb4Var) {
        int i;
        String str;
        int i2;
        gb4 gb4Var = (gb4) vb4Var;
        mb4 mb4Var = this.w0;
        boolean z = mb4Var.W0;
        vu5 vu5Var = gb4Var.o;
        vu5 vu5Var2 = this.o;
        if ((z || ((i2 = vu5Var2.N0) != -1 && i2 == vu5Var.N0)) && ((mb4Var.U0 || ((str = vu5Var2.A0) != null && TextUtils.equals(str, vu5Var.A0))) && (mb4Var.V0 || ((i = vu5Var2.O0) != -1 && i == vu5Var.O0)))) {
            if (!mb4Var.X0) {
                if (this.J0 != gb4Var.J0 || this.K0 != gb4Var.K0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(gb4 gb4Var) {
        boolean z = this.x0;
        boolean z2 = this.Y;
        kga kgaVarB = (z2 && z) ? ac4.f : ac4.f.b();
        g63 g63VarD = g63.a.d(z, gb4Var.x0);
        Integer numValueOf = Integer.valueOf(this.z0);
        Integer numValueOf2 = Integer.valueOf(gb4Var.z0);
        og9.a.getClass();
        xcc xccVar = xcc.a;
        g63 g63VarC = g63VarD.c(numValueOf, numValueOf2, xccVar).a(this.y0, gb4Var.y0).a(this.A0, gb4Var.A0).d(this.E0, gb4Var.E0).d(this.B0, gb4Var.B0).c(Integer.valueOf(this.C0), Integer.valueOf(gb4Var.C0), xccVar).a(this.D0, gb4Var.D0).d(z2, gb4Var.Y).c(Integer.valueOf(this.I0), Integer.valueOf(gb4Var.I0), xccVar);
        int i = this.H0;
        Integer numValueOf3 = Integer.valueOf(i);
        int i2 = gb4Var.H0;
        g63 g63VarC2 = g63VarC.c(numValueOf3, Integer.valueOf(i2), this.w0.K0 ? ac4.f.b() : ac4.g).d(this.J0, gb4Var.J0).d(this.K0, gb4Var.K0).c(Integer.valueOf(this.F0), Integer.valueOf(gb4Var.F0), kgaVarB).c(Integer.valueOf(this.G0), Integer.valueOf(gb4Var.G0), kgaVarB);
        Integer numValueOf4 = Integer.valueOf(i);
        Integer numValueOf5 = Integer.valueOf(i2);
        if (!mze.a(this.Z, gb4Var.Z)) {
            kgaVarB = ac4.g;
        }
        return g63VarC2.c(numValueOf4, numValueOf5, kgaVarB).f();
    }
}
