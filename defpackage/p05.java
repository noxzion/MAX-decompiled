package defpackage;

/* loaded from: classes.dex */
public final class p05 extends q05 {
    public final Runnable c;

    public p05(Runnable runnable, long j) {
        super(j);
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.run();
    }

    @Override // defpackage.q05
    public final String toString() {
        return super.toString() + this.c;
    }
}
