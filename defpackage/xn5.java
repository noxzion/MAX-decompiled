package defpackage;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class xn5 extends AtomicLong implements ko5, d1e {
    public final b1e a;
    public d1e b;
    public boolean c;

    public xn5(b1e b1eVar) {
        this.a = b1eVar;
    }

    @Override // defpackage.b1e
    public final void b() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.a.b();
    }

    @Override // defpackage.b1e
    public final void c(Object obj) {
        if (this.c) {
            return;
        }
        if (get() != 0) {
            this.a.c(obj);
            z3d.J(this, 1L);
        } else {
            this.b.cancel();
            onError(new MissingBackpressureException("Could not emit value due to lack of requests"));
        }
    }

    @Override // defpackage.d1e
    public final void cancel() {
        this.b.cancel();
    }

    @Override // defpackage.b1e
    public final void e(d1e d1eVar) {
        if (f1e.e(this.b, d1eVar)) {
            this.b = d1eVar;
            this.a.e(this);
            d1eVar.i(Long.MAX_VALUE);
        }
    }

    @Override // defpackage.d1e
    public final void i(long j) {
        if (f1e.d(j)) {
            z3d.b(this, j);
        }
    }

    @Override // defpackage.b1e
    public final void onError(Throwable th) {
        if (this.c) {
            xs7.F(th);
        } else {
            this.c = true;
            this.a.onError(th);
        }
    }
}
