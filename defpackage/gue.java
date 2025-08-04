package defpackage;

/* loaded from: classes.dex */
public final class gue extends rj0 {
    public final /* synthetic */ hue a;

    public gue(hue hueVar) {
        this.a = hueVar;
    }

    @Override // defpackage.d1e
    public final void cancel() {
        if (this.a.w0) {
            return;
        }
        this.a.w0 = true;
        Runnable runnable = (Runnable) this.a.c.getAndSet(null);
        if (runnable != null) {
            runnable.run();
        }
        this.a.Z.lazySet(null);
        if (this.a.y0.getAndIncrement() == 0) {
            this.a.Z.lazySet(null);
            hue hueVar = this.a;
            if (hueVar.A0) {
                return;
            }
            hueVar.b.clear();
        }
    }

    @Override // defpackage.xgd
    public final void clear() {
        this.a.b.clear();
    }

    @Override // defpackage.d1e
    public final void i(long j) {
        if (f1e.d(j)) {
            hue hueVar = this.a;
            z3d.b(hueVar.z0, j);
            hueVar.i();
        }
    }

    @Override // defpackage.xgd
    public final boolean isEmpty() {
        return this.a.b.isEmpty();
    }

    @Override // defpackage.xgd
    public final Object poll() {
        return this.a.b.poll();
    }

    @Override // defpackage.yjb
    public final int q(int i) {
        this.a.A0 = true;
        return 2;
    }
}
