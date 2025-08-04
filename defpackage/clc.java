package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class clc extends AtomicInteger implements zjb {
    public final Object a;
    public final b1e b;

    public clc(b1e b1eVar, Object obj) {
        this.b = b1eVar;
        this.a = obj;
    }

    @Override // defpackage.d1e
    public final void cancel() {
        lazySet(2);
    }

    @Override // defpackage.xgd
    public final void clear() {
        lazySet(1);
    }

    @Override // defpackage.d1e
    public final void i(long j) {
        if (f1e.d(j) && compareAndSet(0, 1)) {
            Object obj = this.a;
            b1e b1eVar = this.b;
            b1eVar.c(obj);
            if (get() != 2) {
                b1eVar.b();
            }
        }
    }

    @Override // defpackage.xgd
    public final boolean isEmpty() {
        return get() != 0;
    }

    @Override // defpackage.xgd
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // defpackage.xgd
    public final Object poll() {
        if (get() != 0) {
            return null;
        }
        lazySet(1);
        return this.a;
    }

    @Override // defpackage.yjb
    public final int q(int i) {
        return 1;
    }
}
