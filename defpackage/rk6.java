package defpackage;

import org.json.HTTP;

/* loaded from: classes.dex */
public final class rk6 implements fjd {
    public final bx5 a;
    public boolean b;
    public final /* synthetic */ b9 c;

    public rk6(b9 b9Var) {
        this.c = b9Var;
        this.a = new bx5(((zs0) b9Var.Z).p());
    }

    @Override // defpackage.fjd
    public final void N(wr0 wr0Var, long j) {
        if (!(!this.b)) {
            throw new IllegalStateException("closed".toString());
        }
        if (j == 0) {
            return;
        }
        b9 b9Var = this.c;
        ((zs0) b9Var.Z).P(j);
        zs0 zs0Var = (zs0) b9Var.Z;
        zs0Var.L(HTTP.CRLF);
        zs0Var.N(wr0Var, j);
        zs0Var.L(HTTP.CRLF);
    }

    @Override // defpackage.fjd, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.b) {
            return;
        }
        this.b = true;
        ((zs0) this.c.Z).L("0\r\n\r\n");
        b9 b9Var = this.c;
        bx5 bx5Var = this.a;
        b9Var.getClass();
        xje xjeVar = bx5Var.e;
        bx5Var.e = xje.d;
        xjeVar.a();
        xjeVar.b();
        this.c.b = 3;
    }

    @Override // defpackage.fjd, java.io.Flushable
    public final synchronized void flush() {
        if (this.b) {
            return;
        }
        ((zs0) this.c.Z).flush();
    }

    @Override // defpackage.fjd
    public final xje p() {
        return this.a;
    }
}
