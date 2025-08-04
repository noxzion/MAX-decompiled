package defpackage;

/* loaded from: classes.dex */
public final class yb4 extends vb4 {
    public final int A0;
    public final boolean B0;
    public final boolean C0;
    public final int D0;
    public final boolean E0;
    public final boolean F0;
    public final int G0;
    public final boolean X;
    public final mb4 Y;
    public final boolean Z;
    public final boolean w0;
    public final int x0;
    public final int y0;
    public final int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public yb4(int r7, defpackage.toe r8, int r9, defpackage.mb4 r10, int r11, int r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yb4.<init>(int, toe, int, mb4, int, int, boolean):void");
    }

    public static int c(yb4 yb4Var, yb4 yb4Var2) {
        g63 g63VarD = g63.a.d(yb4Var.w0, yb4Var2.w0).a(yb4Var.A0, yb4Var2.A0).d(yb4Var.B0, yb4Var2.B0).d(yb4Var.X, yb4Var2.X).d(yb4Var.Z, yb4Var2.Z);
        Integer numValueOf = Integer.valueOf(yb4Var.z0);
        Integer numValueOf2 = Integer.valueOf(yb4Var2.z0);
        og9.a.getClass();
        g63 g63VarC = g63VarD.c(numValueOf, numValueOf2, xcc.a);
        boolean z = yb4Var2.E0;
        boolean z2 = yb4Var.E0;
        g63 g63VarD2 = g63VarC.d(z2, z);
        boolean z3 = yb4Var2.F0;
        boolean z4 = yb4Var.F0;
        g63 g63VarD3 = g63VarD2.d(z4, z3);
        if (z2 && z4) {
            g63VarD3 = g63VarD3.a(yb4Var.G0, yb4Var2.G0);
        }
        return g63VarD3.f();
    }

    @Override // defpackage.vb4
    public final int a() {
        return this.D0;
    }

    @Override // defpackage.vb4
    public final boolean b(vb4 vb4Var) {
        yb4 yb4Var = (yb4) vb4Var;
        if (this.C0 || mze.a(this.o.A0, yb4Var.o.A0)) {
            if (!this.Y.S0) {
                if (this.E0 != yb4Var.E0 || this.F0 != yb4Var.F0) {
                }
            }
            return true;
        }
        return false;
    }
}
