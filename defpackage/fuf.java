package defpackage;

/* loaded from: classes.dex */
public final class fuf implements Runnable {
    public final guf a;
    public final btf b;

    public fuf(guf gufVar, btf btfVar) {
        this.a = gufVar;
        this.b = btfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.a.d) {
            try {
                if (((fuf) this.a.b.remove(this.b)) != null) {
                    euf eufVar = (euf) this.a.c.remove(this.b);
                    if (eufVar != null) {
                        btf btfVar = this.b;
                        kd4 kd4Var = (kd4) eufVar;
                        a24.B().t(kd4.B0, "Exceeded time limits on execution for " + btfVar);
                        kd4Var.w0.execute(new jd4(kd4Var, 0));
                    }
                } else {
                    a24.B().t("WrkTimerRunnable", "Timer with " + this.b + " is already marked as complete.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
