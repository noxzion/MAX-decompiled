package defpackage;

/* loaded from: classes.dex */
public final class zb4 extends wb4 {
    public final int A0;
    public final int B0;
    public final boolean C0;
    public final boolean D0;
    public final int E0;
    public final boolean F0;
    public final boolean G0;
    public final int H0;
    public final boolean X;
    public final nb4 Y;
    public final boolean Z;
    public final boolean w0;
    public final boolean x0;
    public final int y0;
    public final int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public zb4(int r8, defpackage.uoe r9, int r10, defpackage.nb4 r11, int r12, int r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zb4.<init>(int, uoe, int, nb4, int, int, boolean):void");
    }

    public static int c(zb4 zb4Var, zb4 zb4Var2) {
        g63 g63VarD = g63.a.d(zb4Var.w0, zb4Var2.w0).a(zb4Var.B0, zb4Var2.B0).d(zb4Var.C0, zb4Var2.C0).d(zb4Var.x0, zb4Var2.x0).d(zb4Var.X, zb4Var2.X).d(zb4Var.Z, zb4Var2.Z);
        Integer numValueOf = Integer.valueOf(zb4Var.A0);
        Integer numValueOf2 = Integer.valueOf(zb4Var2.A0);
        og9.a.getClass();
        g63 g63VarC = g63VarD.c(numValueOf, numValueOf2, xcc.a);
        boolean z = zb4Var2.F0;
        boolean z2 = zb4Var.F0;
        g63 g63VarD2 = g63VarC.d(z2, z);
        boolean z3 = zb4Var2.G0;
        boolean z4 = zb4Var.G0;
        g63 g63VarD3 = g63VarD2.d(z4, z3);
        if (z2 && z4) {
            g63VarD3 = g63VarD3.a(zb4Var.H0, zb4Var2.H0);
        }
        return g63VarD3.f();
    }

    @Override // defpackage.wb4
    public final int a() {
        return this.E0;
    }

    @Override // defpackage.wb4
    public final boolean b(wb4 wb4Var) {
        zb4 zb4Var = (zb4) wb4Var;
        if (this.D0 || oze.a(this.o.n, zb4Var.o.n)) {
            if (!this.Y.l0) {
                if (this.F0 != zb4Var.F0 || this.G0 != zb4Var.G0) {
                }
            }
            return true;
        }
        return false;
    }
}
