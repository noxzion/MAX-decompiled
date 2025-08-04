package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class u15 extends AtomicBoolean implements Runnable, xi4 {
    public final Runnable a;

    public u15(Runnable runnable) {
        this.a = runnable;
    }

    @Override // defpackage.xi4
    public final void f() {
        lazySet(true);
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return get();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (get()) {
            return;
        }
        try {
            this.a.run();
        } finally {
        }
    }
}
