package defpackage;

import java.io.IOException;

/* loaded from: classes.dex */
public abstract class qk6 implements tld {
    public final bx5 a;
    public boolean b;
    public final /* synthetic */ b9 c;

    public qk6(b9 b9Var) {
        this.c = b9Var;
        this.a = new bx5(((at0) b9Var.Y).p());
    }

    @Override // defpackage.tld
    public long c(wr0 wr0Var, long j) throws IOException {
        b9 b9Var = this.c;
        try {
            return ((at0) b9Var.Y).c(wr0Var, j);
        } catch (IOException e) {
            ((c1c) b9Var.X).k();
            this.m();
            throw e;
        }
    }

    public final void m() {
        b9 b9Var = this.c;
        int i = b9Var.b;
        if (i == 6) {
            return;
        }
        if (i != 5) {
            throw new IllegalStateException("state: " + b9Var.b);
        }
        bx5 bx5Var = this.a;
        xje xjeVar = bx5Var.e;
        bx5Var.e = xje.d;
        xjeVar.a();
        xjeVar.b();
        b9Var.b = 6;
    }

    @Override // defpackage.tld
    public final xje p() {
        return this.a;
    }
}
