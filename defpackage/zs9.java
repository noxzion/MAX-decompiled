package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class zs9 extends AtomicInteger implements bw9, xi4 {
    public volatile int A0;
    public xi4 X;
    public volatile boolean Y;
    public volatile boolean Z;
    public xgd o;
    public final bw9 w0;
    public final j26 x0;
    public Object z0;
    public final int c = 1;
    public final ey a = new ey();
    public final int b = 2;
    public final fn5 y0 = new fn5(1, this);

    public zs9(bw9 bw9Var, j26 j26Var) {
        this.w0 = bw9Var;
        this.x0 = j26Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
    
        r2.clear();
        r10.z0 = null;
        r3.d(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a() {
        /*
            r10 = this;
            int r0 = r10.getAndIncrement()
            if (r0 == 0) goto L7
            return
        L7:
            bw9 r0 = r10.w0
            int r1 = r10.c
            xgd r2 = r10.o
            ey r3 = r10.a
            r4 = 1
            r5 = r4
        L11:
            boolean r6 = r10.Z
            r7 = 0
            if (r6 == 0) goto L1d
            r2.clear()
            r10.z0 = r7
            goto L93
        L1d:
            int r6 = r10.A0
            java.lang.Object r8 = r3.get()
            r9 = 2
            if (r8 == 0) goto L35
            if (r1 == r4) goto L2c
            if (r1 != r9) goto L35
            if (r6 != 0) goto L35
        L2c:
            r2.clear()
            r10.z0 = r7
            r3.d(r0)
            return
        L35:
            r8 = 0
            if (r6 != 0) goto L86
            boolean r6 = r10.Y
            java.lang.Object r7 = r2.poll()     // Catch: java.lang.Throwable -> L74
            if (r7 != 0) goto L41
            r8 = r4
        L41:
            if (r6 == 0) goto L49
            if (r8 == 0) goto L49
            r3.d(r0)
            return
        L49:
            if (r8 == 0) goto L4c
            goto L93
        L4c:
            j26 r6 = r10.x0     // Catch: java.lang.Throwable -> L61
            java.lang.Object r6 = r6.mo45apply(r7)     // Catch: java.lang.Throwable -> L61
            java.lang.String r7 = "The mapper returned a null SingleSource"
            java.util.Objects.requireNonNull(r6, r7)     // Catch: java.lang.Throwable -> L61
            dhd r6 = (defpackage.dhd) r6     // Catch: java.lang.Throwable -> L61
            r10.A0 = r4
            fn5 r7 = r10.y0
            r6.k(r7)
            goto L93
        L61:
            r1 = move-exception
            defpackage.ek8.a0(r1)
            xi4 r10 = r10.X
            r10.f()
            r2.clear()
            r3.a(r1)
            r3.d(r0)
            return
        L74:
            r1 = move-exception
            defpackage.ek8.a0(r1)
            r10.Z = r4
            xi4 r10 = r10.X
            r10.f()
            r3.a(r1)
            r3.d(r0)
            return
        L86:
            if (r6 != r9) goto L93
            java.lang.Object r6 = r10.z0
            r10.z0 = r7
            r0.c(r6)
            r10.A0 = r8
            goto L11
        L93:
            int r5 = -r5
            int r5 = r10.addAndGet(r5)
            if (r5 != 0) goto L11
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zs9.a():void");
    }

    @Override // defpackage.bw9
    public final void b() {
        this.Y = true;
        a();
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        if (obj != null) {
            this.o.offer(obj);
        }
        a();
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        if (bj4.g(this.X, xi4Var)) {
            this.X = xi4Var;
            if (xi4Var instanceof xjb) {
                xjb xjbVar = (xjb) xi4Var;
                int iQ = xjbVar.q(7);
                if (iQ == 1) {
                    this.o = xjbVar;
                    this.Y = true;
                    this.w0.d(this);
                    a();
                    return;
                }
                if (iQ == 2) {
                    this.o = xjbVar;
                    this.w0.d(this);
                    return;
                }
            }
            this.o = new knd(this.b);
            this.w0.d(this);
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        this.Z = true;
        this.X.f();
        fn5 fn5Var = this.y0;
        fn5Var.getClass();
        bj4.a(fn5Var);
        this.a.b();
        if (getAndIncrement() == 0) {
            this.o.clear();
            this.z0 = null;
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.Z;
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        if (this.a.a(th)) {
            if (this.c == 1) {
                fn5 fn5Var = this.y0;
                fn5Var.getClass();
                bj4.a(fn5Var);
            }
            this.Y = true;
            a();
        }
    }
}
