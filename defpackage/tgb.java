package defpackage;

import java.io.IOException;

/* loaded from: classes.dex */
public final class tgb implements xjc {
    public final int a;
    public final /* synthetic */ xgb b;

    public tgb(xgb xgbVar, int i) {
        this.b = xgbVar;
        this.a = i;
    }

    @Override // defpackage.xjc
    public final void c() throws IOException {
        xgb xgbVar = this.b;
        xgbVar.H0[this.a].v();
        int iH = xgbVar.o.h(xgbVar.Q0);
        jj7 jj7Var = xgbVar.z0;
        IOException iOException = (IOException) jj7Var.c;
        if (iOException != null) {
            throw iOException;
        }
        ej7 ej7Var = (ej7) jj7Var.b;
        if (ej7Var != null) {
            if (iH == Integer.MIN_VALUE) {
                iH = ej7Var.b;
            }
            IOException iOException2 = ej7Var.o;
            if (iOException2 != null && ej7Var.X > iH) {
                throw iOException2;
            }
        }
    }

    @Override // defpackage.xjc
    public final boolean d() {
        xgb xgbVar = this.b;
        return !xgbVar.x() && xgbVar.H0[this.a].t(xgbVar.Z0);
    }

    @Override // defpackage.xjc
    public final int e(long j) {
        xgb xgbVar = this.b;
        if (xgbVar.x()) {
            return 0;
        }
        int i = this.a;
        xgbVar.m(i);
        vjc vjcVar = xgbVar.H0[i];
        int iQ = vjcVar.q(j, xgbVar.Z0);
        vjcVar.B(iQ);
        if (iQ == 0) {
            xgbVar.n(i);
        }
        return iQ;
    }

    @Override // defpackage.xjc
    public final int h(otf otfVar, m24 m24Var, int i) {
        xgb xgbVar = this.b;
        if (xgbVar.x()) {
            return -3;
        }
        int i2 = this.a;
        xgbVar.m(i2);
        int iY = xgbVar.H0[i2].y(otfVar, m24Var, i, xgbVar.Z0);
        if (iY == -3) {
            xgbVar.n(i2);
        }
        return iY;
    }
}
