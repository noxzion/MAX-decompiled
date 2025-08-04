package defpackage;

/* loaded from: classes.dex */
public final class mmc implements xi4, Runnable {
    public final Runnable a;
    public final omc b;
    public Thread c;

    public mmc(Runnable runnable, omc omcVar) {
        this.a = runnable;
        this.b = omcVar;
    }

    @Override // defpackage.xi4
    public final void f() {
        if (this.c == Thread.currentThread()) {
            omc omcVar = this.b;
            if (omcVar instanceof uj9) {
                uj9 uj9Var = (uj9) omcVar;
                if (uj9Var.b) {
                    return;
                }
                uj9Var.b = true;
                uj9Var.a.shutdown();
                return;
            }
        }
        this.b.f();
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.b.h();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c = Thread.currentThread();
        try {
            this.a.run();
        } finally {
        }
    }
}
