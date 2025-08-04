package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class su9 extends AtomicReference implements Runnable, of3 {
    public final uu9 a;
    public long b;
    public boolean c;
    public boolean o;

    public su9(uu9 uu9Var) {
        this.a = uu9Var;
    }

    @Override // defpackage.of3
    public final void accept(Object obj) {
        bj4.c(this, (xi4) obj);
        synchronized (this.a) {
            try {
                if (this.o) {
                    this.a.a.y();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.y(this);
    }
}
