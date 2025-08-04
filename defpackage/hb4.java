package defpackage;

import android.text.TextUtils;

/* loaded from: classes.dex */
public final class hb4 extends wb4 implements Comparable {
    public final int A0;
    public final boolean B0;
    public final boolean C0;
    public final int D0;
    public final int E0;
    public final boolean F0;
    public final int G0;
    public final int H0;
    public final int I0;
    public final int J0;
    public final boolean K0;
    public final boolean L0;
    public final int X;
    public final boolean Y;
    public final String Z;
    public final nb4 w0;
    public final boolean x0;
    public final int y0;
    public final int z0;

    public hb4(int i, uoe uoeVar, int i2, nb4 nb4Var, int i3, boolean z, fb4 fb4Var, int i4) {
        int i5;
        int iE;
        int iE2;
        boolean z2;
        super(i, uoeVar, i2);
        this.w0 = nb4Var;
        int i6 = nb4Var.r0 ? 24 : 16;
        int i7 = 1;
        int i8 = 0;
        this.B0 = nb4Var.n0 && (i4 & i6) != 0;
        this.Z = bc4.h(this.o.d);
        this.x0 = qi0.o(i3, false);
        int i9 = 0;
        while (true) {
            ws6 ws6Var = nb4Var.n;
            i5 = Integer.MAX_VALUE;
            if (i9 >= ws6Var.size()) {
                iE = 0;
                i9 = Integer.MAX_VALUE;
                break;
            } else {
                iE = bc4.e(this.o, (String) ws6Var.get(i9), false);
                if (iE > 0) {
                    break;
                } else {
                    i9++;
                }
            }
        }
        this.z0 = i9;
        this.y0 = iE;
        this.A0 = bc4.c(this.o.f, nb4Var.o);
        xu5 xu5Var = this.o;
        int i10 = xu5Var.f;
        this.C0 = i10 == 0 || (i10 & 1) != 0;
        this.F0 = (xu5Var.e & 1) != 0;
        int i11 = xu5Var.B;
        this.G0 = i11;
        this.H0 = xu5Var.C;
        int i12 = xu5Var.i;
        this.I0 = i12;
        this.Y = (i12 == -1 || i12 <= nb4Var.q) && (i11 == -1 || i11 <= nb4Var.p) && fb4Var.apply(xu5Var);
        String[] strArrF = oze.F();
        int i13 = 0;
        while (true) {
            if (i13 >= strArrF.length) {
                iE2 = 0;
                i13 = Integer.MAX_VALUE;
                break;
            } else {
                iE2 = bc4.e(this.o, strArrF[i13], false);
                if (iE2 > 0) {
                    break;
                } else {
                    i13++;
                }
            }
        }
        this.D0 = i13;
        this.E0 = iE2;
        int i14 = 0;
        while (true) {
            ws6 ws6Var2 = nb4Var.r;
            if (i14 < ws6Var2.size()) {
                String str = this.o.n;
                if (str != null && str.equals(ws6Var2.get(i14))) {
                    i5 = i14;
                    break;
                }
                i14++;
            } else {
                break;
            }
        }
        this.J0 = i5;
        this.K0 = qi0.i(i3) == 128;
        this.L0 = qi0.j(i3) == 64;
        nb4 nb4Var2 = this.w0;
        if (qi0.o(i3, nb4Var2.t0) && ((z2 = this.Y) || nb4Var2.m0)) {
            ipe ipeVar = nb4Var2.s;
            int i15 = ipeVar.a;
            xu5 xu5Var2 = this.o;
            if (i15 != 2 || bc4.i(nb4Var2, i3, xu5Var2)) {
                if (qi0.o(i3, false) && z2 && xu5Var2.i != -1 && !nb4Var2.z && !nb4Var2.y && ((nb4Var2.v0 || !z) && ipeVar.a != 2 && (i6 & i3) != 0)) {
                    i7 = 2;
                }
                i8 = i7;
            }
        }
        this.X = i8;
    }

    @Override // defpackage.wb4
    public final int a() {
        return this.X;
    }

    @Override // defpackage.wb4
    public final boolean b(wb4 wb4Var) {
        int i;
        String str;
        int i2;
        hb4 hb4Var = (hb4) wb4Var;
        nb4 nb4Var = this.w0;
        boolean z = nb4Var.p0;
        xu5 xu5Var = hb4Var.o;
        xu5 xu5Var2 = this.o;
        if ((z || ((i2 = xu5Var2.B) != -1 && i2 == xu5Var.B)) && ((this.B0 || ((str = xu5Var2.n) != null && TextUtils.equals(str, xu5Var.n))) && (nb4Var.o0 || ((i = xu5Var2.C) != -1 && i == xu5Var.C)))) {
            if (!nb4Var.q0) {
                if (this.K0 != hb4Var.K0 || this.L0 != hb4Var.L0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(hb4 hb4Var) {
        boolean z = this.x0;
        boolean z2 = this.Y;
        kga kgaVarB = (z2 && z) ? bc4.j : bc4.j.b();
        g63 g63VarD = g63.a.d(z, hb4Var.x0);
        Integer numValueOf = Integer.valueOf(this.z0);
        Integer numValueOf2 = Integer.valueOf(hb4Var.z0);
        og9.a.getClass();
        xcc xccVar = xcc.a;
        g63 g63VarC = g63VarD.c(numValueOf, numValueOf2, xccVar).a(this.y0, hb4Var.y0).a(this.A0, hb4Var.A0).d(this.F0, hb4Var.F0).d(this.C0, hb4Var.C0).c(Integer.valueOf(this.D0), Integer.valueOf(hb4Var.D0), xccVar).a(this.E0, hb4Var.E0).d(z2, hb4Var.Y).c(Integer.valueOf(this.J0), Integer.valueOf(hb4Var.J0), xccVar);
        boolean z3 = this.w0.y;
        int i = this.I0;
        int i2 = hb4Var.I0;
        if (z3) {
            g63VarC = g63VarC.c(Integer.valueOf(i), Integer.valueOf(i2), bc4.j.b());
        }
        g63 g63VarC2 = g63VarC.d(this.K0, hb4Var.K0).d(this.L0, hb4Var.L0).c(Integer.valueOf(this.G0), Integer.valueOf(hb4Var.G0), kgaVarB).c(Integer.valueOf(this.H0), Integer.valueOf(hb4Var.H0), kgaVarB);
        if (oze.a(this.Z, hb4Var.Z)) {
            g63VarC2 = g63VarC2.c(Integer.valueOf(i), Integer.valueOf(i2), kgaVarB);
        }
        return g63VarC2.f();
    }
}
