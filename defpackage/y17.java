package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes.dex */
public final class y17 extends t37 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(y17.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final u16 b;

    public y17(u16 u16Var) {
        this.b = u16Var;
    }

    @Override // defpackage.t37
    public final boolean c() {
        return true;
    }

    @Override // defpackage.t37
    public final void d(Throwable th) {
        if (c.compareAndSet(this, 0, 1)) {
            this.b.invoke(th);
        }
    }
}
