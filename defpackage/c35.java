package defpackage;

import androidx.media3.transformer.ExportException;

/* loaded from: classes.dex */
public abstract class c35 extends qi0 {
    public long G0;
    public long H0;
    public ojc I0;
    public w54 J0;
    public boolean K0;
    public xu5 L0;
    public xu5 M0;
    public final xw2 N0;
    public final zs O0;
    public final n24 P0;
    public boolean Q0;
    public boolean R0;
    public boolean S0;

    public c35(int i, xw2 xw2Var, zs zsVar) {
        super(i);
        this.N0 = xw2Var;
        this.O0 = zsVar;
        this.P0 = new n24(0);
    }

    @Override // defpackage.qi0
    public final int D(xu5 xu5Var) {
        return qi0.b(c49.g(xu5Var.n) == this.b ? 4 : 0, 0, 0, 0);
    }

    public final boolean F() throws ExportException {
        if (this.I0 != null) {
            return true;
        }
        if (this.M0 == null) {
            if (this.J0 == null || pfa.r(this.L0.n) != 1) {
                this.M0 = M(this.L0);
            } else {
                w54 w54Var = this.J0;
                w54Var.f(false);
                xu5 xu5Var = w54Var.j;
                if (xu5Var == null) {
                    return false;
                }
                this.M0 = M(xu5Var);
            }
        }
        ojc ojcVarC = this.O0.c(this.M0);
        if (ojcVarC == null) {
            return false;
        }
        this.I0 = ojcVarC;
        return true;
    }

    public abstract boolean G();

    public abstract void H(xu5 xu5Var);

    public void J(n24 n24Var) {
    }

    public void K(xu5 xu5Var) {
    }

    public xu5 L(xu5 xu5Var) {
        return xu5Var;
    }

    public xu5 M(xu5 xu5Var) {
        return xu5Var;
    }

    public final boolean N(n24 n24Var) {
        qe4 qe4Var = this.c;
        qe4Var.t();
        int iY = y(qe4Var, n24Var, 0);
        if (iY == -5) {
            throw new IllegalStateException("Format changes are not supported.");
        }
        if (iY != -4) {
            return false;
        }
        n24Var.y();
        if (n24Var.f(4)) {
            return true;
        }
        this.N0.c0(this.b, n24Var.Z);
        return true;
    }

    public final boolean O() {
        xu5 xu5Var = this.L0;
        if (xu5Var != null && !this.R0) {
            return true;
        }
        if (xu5Var == null) {
            qe4 qe4Var = this.c;
            qe4Var.t();
            if (y(qe4Var, this.P0, 2) != -5) {
                return false;
            }
            xu5 xu5Var2 = (xu5) qe4Var.c;
            xu5Var2.getClass();
            xu5 xu5VarL = L(xu5Var2);
            this.L0 = xu5VarL;
            K(xu5VarL);
            this.R0 = this.O0.g(3, this.L0);
        }
        if (this.R0) {
            if (pfa.r(this.L0.n) == 2 && !F()) {
                return false;
            }
            H(this.L0);
            this.R0 = false;
        }
        return true;
    }

    public abstract boolean P(n24 n24Var);

    @Override // defpackage.qi0
    public final d28 k() {
        return this.N0;
    }

    @Override // defpackage.qi0
    public final boolean n() {
        return this.K0;
    }

    @Override // defpackage.qi0
    public final boolean p() {
        return true;
    }

    @Override // defpackage.qi0
    public final void r(boolean z, boolean z2) {
        this.N0.c0(this.b, 0L);
    }

    @Override // defpackage.qi0
    public final void u() {
        w54 w54Var = this.J0;
        if (w54Var != null) {
            w54Var.h();
        }
    }

    @Override // defpackage.qi0
    public final void v() {
        this.Q0 = true;
    }

    @Override // defpackage.qi0
    public final void w() {
        this.Q0 = false;
    }

    @Override // defpackage.qi0
    public final void x(xu5[] xu5VarArr, long j, long j2) {
        this.G0 = j;
        this.H0 = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080 A[Catch: ExportException -> 0x0021, TRY_LEAVE, TryCatch #0 {ExportException -> 0x0021, blocks: (B:3:0x0001, B:5:0x0005, B:7:0x0009, B:10:0x0011, B:12:0x0016, B:14:0x001c, B:18:0x0025, B:28:0x0049, B:21:0x0031, B:24:0x0038, B:27:0x0040, B:31:0x004d, B:33:0x0053, B:36:0x005d, B:38:0x0061, B:41:0x0068, B:44:0x0070, B:45:0x0072, B:48:0x0080), top: B:55:0x0001 }] */
    @Override // defpackage.qi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void z(long r2, long r4) throws android.media.MediaCodec.CryptoException {
        /*
            r1 = this;
            r2 = 0
            boolean r3 = r1.Q0     // Catch: androidx.media3.transformer.ExportException -> L21
            if (r3 == 0) goto L89
            boolean r3 = r1.K0     // Catch: androidx.media3.transformer.ExportException -> L21
            if (r3 != 0) goto L89
            boolean r3 = r1.O()     // Catch: androidx.media3.transformer.ExportException -> L21
            if (r3 != 0) goto L11
            goto L89
        L11:
            w54 r3 = r1.J0     // Catch: androidx.media3.transformer.ExportException -> L21
            r4 = 1
            if (r3 == 0) goto L4d
        L16:
            boolean r3 = r1.F()     // Catch: androidx.media3.transformer.ExportException -> L21
            if (r3 == 0) goto L24
            boolean r3 = r1.G()     // Catch: androidx.media3.transformer.ExportException -> L21
            goto L25
        L21:
            r3 = move-exception
            goto L8a
        L24:
            r3 = r2
        L25:
            w54 r5 = r1.J0     // Catch: androidx.media3.transformer.ExportException -> L21
            n24 r0 = r1.P0     // Catch: androidx.media3.transformer.ExportException -> L21
            boolean r5 = r5.e(r0)     // Catch: androidx.media3.transformer.ExportException -> L21
            if (r5 != 0) goto L31
        L2f:
            r5 = r2
            goto L49
        L31:
            boolean r5 = r1.N(r0)     // Catch: androidx.media3.transformer.ExportException -> L21
            if (r5 != 0) goto L38
            goto L2f
        L38:
            boolean r5 = r1.P(r0)     // Catch: androidx.media3.transformer.ExportException -> L21
            if (r5 == 0) goto L40
        L3e:
            r5 = r4
            goto L49
        L40:
            r1.J(r0)     // Catch: androidx.media3.transformer.ExportException -> L21
            w54 r5 = r1.J0     // Catch: androidx.media3.transformer.ExportException -> L21
            r5.g(r0)     // Catch: androidx.media3.transformer.ExportException -> L21
            goto L3e
        L49:
            r3 = r3 | r5
            if (r3 != 0) goto L16
            goto L91
        L4d:
            boolean r3 = r1.F()     // Catch: androidx.media3.transformer.ExportException -> L21
            if (r3 == 0) goto L91
        L53:
            ojc r3 = r1.I0     // Catch: androidx.media3.transformer.ExportException -> L21
            n24 r3 = r3.d()     // Catch: androidx.media3.transformer.ExportException -> L21
            if (r3 != 0) goto L5d
        L5b:
            r3 = r2
            goto L86
        L5d:
            boolean r5 = r1.S0     // Catch: androidx.media3.transformer.ExportException -> L21
            if (r5 != 0) goto L72
            boolean r5 = r1.N(r3)     // Catch: androidx.media3.transformer.ExportException -> L21
            if (r5 != 0) goto L68
            goto L5b
        L68:
            boolean r5 = r1.P(r3)     // Catch: androidx.media3.transformer.ExportException -> L21
            if (r5 == 0) goto L70
            r3 = r4
            goto L86
        L70:
            r1.S0 = r4     // Catch: androidx.media3.transformer.ExportException -> L21
        L72:
            r5 = 4
            boolean r3 = r3.f(r5)     // Catch: androidx.media3.transformer.ExportException -> L21
            ojc r5 = r1.I0     // Catch: androidx.media3.transformer.ExportException -> L21
            boolean r5 = r5.f()     // Catch: androidx.media3.transformer.ExportException -> L21
            if (r5 != 0) goto L80
            goto L5b
        L80:
            r1.S0 = r2     // Catch: androidx.media3.transformer.ExportException -> L21
            r1.K0 = r3     // Catch: androidx.media3.transformer.ExportException -> L21
            r3 = r3 ^ 1
        L86:
            if (r3 == 0) goto L91
            goto L53
        L89:
            return
        L8a:
            r1.Q0 = r2
            zs r1 = r1.O0
            r1.d(r3)
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c35.z(long, long):void");
    }
}
