package defpackage;

/* loaded from: classes.dex */
public final class i69 extends e1 implements Runnable {
    public final Runnable w0;

    public i69(Runnable runnable) {
        runnable.getClass();
        this.w0 = runnable;
    }

    @Override // defpackage.k1
    public final String j() {
        return "task=[" + this.w0 + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.w0.run();
        } catch (Throwable th) {
            m(th);
            throw th;
        }
    }
}
