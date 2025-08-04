package defpackage;

/* loaded from: classes2.dex */
public final class e25 implements Runnable {
    public final Runnable a;
    public final z15 b;
    public final a25 c;

    public e25(Runnable runnable, z15 z15Var, a25 a25Var) {
        this.a = runnable;
        this.b = z15Var;
        this.c = a25Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a25 a25Var = this.c;
        long jA = this.b.a();
        try {
            this.a.run();
        } finally {
            a25Var.a(jA);
        }
    }
}
