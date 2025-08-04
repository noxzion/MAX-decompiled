package defpackage;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class lo5 extends AtomicReference implements d1e, Runnable {
    public final b1e a;
    public volatile boolean b;

    public lo5(b1e b1eVar) {
        this.a = b1eVar;
    }

    @Override // defpackage.d1e
    public final void cancel() {
        bj4.a(this);
    }

    @Override // defpackage.d1e
    public final void i(long j) {
        if (f1e.d(j)) {
            this.b = true;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (get() != bj4.a) {
            boolean z = this.b;
            cw4 cw4Var = cw4.a;
            if (!z) {
                lazySet(cw4Var);
                this.a.onError(new MissingBackpressureException("Could not emit value due to lack of requests"));
            } else {
                this.a.c(0L);
                lazySet(cw4Var);
                this.a.b();
            }
        }
    }
}
