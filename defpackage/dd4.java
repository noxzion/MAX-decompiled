package defpackage;

/* loaded from: classes.dex */
public abstract class dd4 extends rj0 {
    public final b1e a;
    public Object b;

    public dd4(b1e b1eVar) {
        this.a = b1eVar;
    }

    public void a(Object obj) {
        f(obj);
    }

    @Override // defpackage.xgd
    public final void clear() {
        lazySet(32);
        this.b = null;
    }

    public final void f(Object obj) {
        int i = get();
        do {
            b1e b1eVar = this.a;
            if (i == 8) {
                this.b = obj;
                lazySet(16);
                b1eVar.c(null);
                if (get() != 4) {
                    b1eVar.b();
                    return;
                }
                return;
            }
            if ((i & (-3)) != 0) {
                return;
            }
            if (i == 2) {
                lazySet(3);
                b1eVar.c(obj);
                if (get() != 4) {
                    b1eVar.b();
                    return;
                }
                return;
            }
            this.b = obj;
            if (compareAndSet(0, 1)) {
                return;
            } else {
                i = get();
            }
        } while (i != 4);
        this.b = null;
    }

    @Override // defpackage.d1e
    public final void i(long j) {
        Object obj;
        if (f1e.d(j)) {
            do {
                int i = get();
                if ((i & (-2)) != 0) {
                    return;
                }
                if (i == 1) {
                    if (!compareAndSet(1, 3) || (obj = this.b) == null) {
                        return;
                    }
                    this.b = null;
                    b1e b1eVar = this.a;
                    b1eVar.c(obj);
                    if (get() != 4) {
                        b1eVar.b();
                        return;
                    }
                    return;
                }
            } while (!compareAndSet(0, 2));
        }
    }

    @Override // defpackage.xgd
    public final boolean isEmpty() {
        return get() != 16;
    }

    @Override // defpackage.xgd
    public final Object poll() {
        if (get() != 16) {
            return null;
        }
        lazySet(32);
        Object obj = this.b;
        this.b = null;
        return obj;
    }

    @Override // defpackage.yjb
    public final int q(int i) {
        lazySet(8);
        return 2;
    }
}
