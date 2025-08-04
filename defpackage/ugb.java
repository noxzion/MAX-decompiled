package defpackage;

import java.io.IOException;

/* loaded from: classes.dex */
public final class ugb implements yjc {
    public final int a;
    public final /* synthetic */ ygb b;

    public ugb(ygb ygbVar, int i) {
        this.b = ygbVar;
        this.a = i;
    }

    @Override // defpackage.yjc
    public final void c() throws IOException {
        ygb ygbVar = this.b;
        ygbVar.I0[this.a].u();
        int iK = ygbVar.o.k(ygbVar.S0);
        ul7 ul7Var = ygbVar.A0;
        IOException iOException = (IOException) ul7Var.c;
        if (iOException != null) {
            throw iOException;
        }
        ej7 ej7Var = (ej7) ul7Var.b;
        if (ej7Var != null) {
            if (iK == Integer.MIN_VALUE) {
                iK = ej7Var.b;
            }
            IOException iOException2 = ej7Var.o;
            if (iOException2 != null && ej7Var.X > iK) {
                throw iOException2;
            }
        }
    }

    @Override // defpackage.yjc
    public final boolean d() {
        ygb ygbVar = this.b;
        return !ygbVar.A() && ygbVar.I0[this.a].s(ygbVar.b1);
    }

    @Override // defpackage.yjc
    public final int e(long j) {
        ygb ygbVar = this.b;
        if (ygbVar.A()) {
            return 0;
        }
        int i = this.a;
        ygbVar.t(i);
        wjc wjcVar = ygbVar.I0[i];
        int iP = wjcVar.p(j, ygbVar.b1);
        wjcVar.B(iP);
        if (iP == 0) {
            ygbVar.v(i);
        }
        return iP;
    }

    @Override // defpackage.yjc
    public final int j(qe4 qe4Var, n24 n24Var, int i) {
        ygb ygbVar = this.b;
        if (ygbVar.A()) {
            return -3;
        }
        int i2 = this.a;
        ygbVar.t(i2);
        int iX = ygbVar.I0[i2].x(qe4Var, n24Var, i, ygbVar.b1);
        if (iX == -3) {
            ygbVar.v(i2);
        }
        return iX;
    }
}
