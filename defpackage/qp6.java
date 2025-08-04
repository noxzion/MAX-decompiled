package defpackage;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class qp6 extends lp6 {
    public final Executor C0;
    public final Object D0 = new Object();
    public lr6 E0;
    public pp6 F0;

    public qp6(Executor executor) {
        this.C0 = executor;
    }

    @Override // defpackage.lp6
    public final lr6 a(nr6 nr6Var) {
        return nr6Var.c();
    }

    @Override // defpackage.lp6
    public final void c() {
        synchronized (this.D0) {
            try {
                lr6 lr6Var = this.E0;
                if (lr6Var != null) {
                    lr6Var.close();
                    this.E0 = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.lp6
    public final void e(lr6 lr6Var) {
        synchronized (this.D0) {
            try {
                if (!this.B0) {
                    lr6Var.close();
                    return;
                }
                if (this.F0 == null) {
                    pp6 pp6Var = new pp6(lr6Var, this);
                    this.F0 = pp6Var;
                    ct0.a(b(pp6Var), new lhd(17, pp6Var), pa2.j());
                } else {
                    if (lr6Var.getImageInfo().getTimestamp() <= this.F0.b.getImageInfo().getTimestamp()) {
                        lr6Var.close();
                    } else {
                        lr6 lr6Var2 = this.E0;
                        if (lr6Var2 != null) {
                            lr6Var2.close();
                        }
                        this.E0 = lr6Var;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
