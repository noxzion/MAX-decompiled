package defpackage;

import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class ex7 extends AtomicReference implements gx7, xi4, zhd, wx7 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ ex7(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004b  */
    @Override // defpackage.zhd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.lang.Object r4) {
        /*
            r3 = this;
            int r0 = r3.a
            switch(r0) {
                case 0: goto La0;
                case 1: goto L8a;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r3.b
            zt9 r0 = (defpackage.zt9) r0
            n83 r1 = r0.o
            r1.c(r3)
            int r3 = r0.get()
            if (r3 != 0) goto L4b
            r3 = 0
            r1 = 1
            boolean r2 = r0.compareAndSet(r3, r1)
            if (r2 == 0) goto L4b
            bw9 r2 = r0.b
            r2.c(r4)
            java.util.concurrent.atomic.AtomicInteger r4 = r0.X
            int r4 = r4.decrementAndGet()
            if (r4 != 0) goto L2a
            r3 = r1
        L2a:
            java.util.concurrent.atomic.AtomicReference r4 = r0.w0
            java.lang.Object r4 = r4.get()
            knd r4 = (defpackage.knd) r4
            if (r3 == 0) goto L44
            if (r4 == 0) goto L3c
            boolean r3 = r4.isEmpty()
            if (r3 == 0) goto L44
        L3c:
            ey r3 = r0.Y
            bw9 r4 = r0.b
            r3.d(r4)
            goto L86
        L44:
            int r3 = r0.decrementAndGet()
            if (r3 != 0) goto L83
            goto L86
        L4b:
            java.util.concurrent.atomic.AtomicReference r1 = r0.w0
            java.lang.Object r3 = r1.get()
            knd r3 = (defpackage.knd) r3
            if (r3 == 0) goto L56
            goto L72
        L56:
            knd r2 = new knd
            int r3 = defpackage.an5.a
            r2.<init>(r3)
        L5d:
            r3 = 0
            boolean r3 = r1.compareAndSet(r3, r2)
            if (r3 == 0) goto L66
            r3 = r2
            goto L72
        L66:
            java.lang.Object r3 = r1.get()
            if (r3 == 0) goto L5d
            java.lang.Object r3 = r1.get()
            knd r3 = (defpackage.knd) r3
        L72:
            monitor-enter(r3)
            r3.offer(r4)     // Catch: java.lang.Throwable -> L87
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L87
            java.util.concurrent.atomic.AtomicInteger r3 = r0.X
            r3.decrementAndGet()
            int r3 = r0.getAndIncrement()
            if (r3 == 0) goto L83
            goto L86
        L83:
            r0.a()
        L86:
            return
        L87:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L87
            throw r4
        L8a:
            bj4 r0 = defpackage.bj4.a     // Catch: java.lang.Throwable -> L98
            r3.lazySet(r0)     // Catch: java.lang.Throwable -> L98
            java.lang.Object r3 = r3.b     // Catch: java.lang.Throwable -> L98
            lk0 r3 = (defpackage.lk0) r3     // Catch: java.lang.Throwable -> L98
            r0 = 0
            r3.accept(r4, r0)     // Catch: java.lang.Throwable -> L98
            goto L9f
        L98:
            r3 = move-exception
            defpackage.ek8.a0(r3)
            defpackage.xs7.F(r3)
        L9f:
            return
        La0:
            java.lang.Object r0 = r3.get()
            bj4 r1 = defpackage.bj4.a
            if (r0 == r1) goto Ld1
            java.lang.Object r0 = r3.getAndSet(r1)
            xi4 r0 = (defpackage.xi4) r0
            if (r0 == r1) goto Ld1
            java.lang.Object r3 = r3.b
            wx7 r3 = (defpackage.wx7) r3
            if (r4 != 0) goto Lc2
            java.lang.String r4 = "onSuccess called with a null value."
            java.lang.NullPointerException r4 = defpackage.i15.b(r4)     // Catch: java.lang.Throwable -> Lc0
            r3.onError(r4)     // Catch: java.lang.Throwable -> Lc0
            goto Lc5
        Lc0:
            r3 = move-exception
            goto Lcb
        Lc2:
            r3.a(r4)     // Catch: java.lang.Throwable -> Lc0
        Lc5:
            if (r0 == 0) goto Ld1
            r0.f()
            goto Ld1
        Lcb:
            if (r0 == 0) goto Ld0
            r0.f()
        Ld0:
            throw r3
        Ld1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ex7.a(java.lang.Object):void");
    }

    @Override // defpackage.wx7
    public void b() {
        xi4 xi4Var;
        switch (this.a) {
            case 0:
                Object obj = get();
                bj4 bj4Var = bj4.a;
                if (obj == bj4Var || (xi4Var = (xi4) getAndSet(bj4Var)) == bj4Var) {
                    return;
                }
                try {
                    ((wx7) this.b).b();
                    if (xi4Var != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (xi4Var != null) {
                        xi4Var.f();
                    }
                }
            default:
                zt9 zt9Var = (zt9) this.b;
                zt9Var.o.c(this);
                int i = zt9Var.get();
                AtomicInteger atomicInteger = zt9Var.X;
                if (i == 0) {
                    if (zt9Var.compareAndSet(0, 1)) {
                        boolean z = atomicInteger.decrementAndGet() == 0;
                        knd kndVar = (knd) zt9Var.w0.get();
                        if (z && (kndVar == null || kndVar.isEmpty())) {
                            zt9Var.Y.d(zt9Var.b);
                            return;
                        } else {
                            if (zt9Var.decrementAndGet() == 0) {
                                return;
                            }
                            zt9Var.a();
                            return;
                        }
                    }
                }
                atomicInteger.decrementAndGet();
                if (zt9Var.getAndIncrement() == 0) {
                    zt9Var.a();
                    return;
                }
                return;
        }
    }

    @Override // defpackage.zhd
    public void d(xi4 xi4Var) {
        switch (this.a) {
            case 1:
                bj4.e(this, xi4Var);
                break;
            default:
                bj4.e(this, xi4Var);
                break;
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        switch (this.a) {
            case 0:
                bj4.a(this);
                break;
            case 1:
                bj4.a(this);
                break;
            default:
                bj4.a(this);
                break;
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        switch (this.a) {
            case 1:
                if (get() == bj4.a) {
                }
                break;
        }
        return bj4.b((xi4) get());
    }

    @Override // defpackage.zhd
    public final void onError(Throwable th) {
        xi4 xi4Var;
        switch (this.a) {
            case 0:
                Throwable thB = th == null ? i15.b("onError called with a null Throwable.") : th;
                Object obj = get();
                bj4 bj4Var = bj4.a;
                if (obj == bj4Var || (xi4Var = (xi4) getAndSet(bj4Var)) == bj4Var) {
                    xs7.F(th);
                    return;
                }
                try {
                    ((wx7) this.b).onError(thB);
                    if (xi4Var != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (xi4Var != null) {
                        xi4Var.f();
                    }
                }
            case 1:
                try {
                    lazySet(bj4.a);
                    ((lk0) this.b).accept(null, th);
                    return;
                } catch (Throwable th2) {
                    ek8.a0(th2);
                    xs7.F(new CompositeException(th, th2));
                    return;
                }
            default:
                zt9 zt9Var = (zt9) this.b;
                n83 n83Var = zt9Var.o;
                n83Var.c(this);
                if (zt9Var.Y.a(th)) {
                    if (!zt9Var.c) {
                        zt9Var.x0.f();
                        n83Var.f();
                    }
                    zt9Var.X.decrementAndGet();
                    if (zt9Var.getAndIncrement() == 0) {
                        zt9Var.a();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        switch (this.a) {
            case 0:
                return ex7.class.getSimpleName() + "{" + super.toString() + "}";
            default:
                return super.toString();
        }
    }

    public ex7(zt9 zt9Var) {
        this.a = 2;
        this.b = zt9Var;
    }
}
