package defpackage;

/* loaded from: classes.dex */
public final class mu9 extends qj0 implements bw9, Runnable {
    public xgd X;
    public xi4 Y;
    public Throwable Z;
    public final bw9 a;
    public final omc b;
    public final boolean c = false;
    public final int o;
    public volatile boolean w0;
    public volatile boolean x0;
    public int y0;
    public boolean z0;

    public mu9(bw9 bw9Var, omc omcVar, int i) {
        this.a = bw9Var;
        this.b = omcVar;
        this.o = i;
    }

    @Override // defpackage.bw9
    public final void b() {
        if (this.w0) {
            return;
        }
        this.w0 = true;
        if (getAndIncrement() == 0) {
            this.b.b(this);
        }
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        if (this.w0) {
            return;
        }
        if (this.y0 != 2) {
            this.X.offer(obj);
        }
        if (getAndIncrement() == 0) {
            this.b.b(this);
        }
    }

    @Override // defpackage.xgd
    public final void clear() {
        this.X.clear();
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        if (bj4.g(this.Y, xi4Var)) {
            this.Y = xi4Var;
            if (xi4Var instanceof xjb) {
                xjb xjbVar = (xjb) xi4Var;
                int iQ = xjbVar.q(7);
                if (iQ == 1) {
                    this.y0 = iQ;
                    this.X = xjbVar;
                    this.w0 = true;
                    this.a.d(this);
                    if (getAndIncrement() == 0) {
                        this.b.b(this);
                        return;
                    }
                    return;
                }
                if (iQ == 2) {
                    this.y0 = iQ;
                    this.X = xjbVar;
                    this.a.d(this);
                    return;
                }
            }
            this.X = new knd(this.o);
            this.a.d(this);
        }
    }

    public final boolean e(boolean z, boolean z2, bw9 bw9Var) {
        if (this.x0) {
            this.X.clear();
            return true;
        }
        if (!z) {
            return false;
        }
        Throwable th = this.Z;
        if (this.c) {
            if (!z2) {
                return false;
            }
            this.x0 = true;
            if (th != null) {
                bw9Var.onError(th);
            } else {
                bw9Var.b();
            }
            this.b.f();
            return true;
        }
        if (th != null) {
            this.x0 = true;
            this.X.clear();
            bw9Var.onError(th);
            this.b.f();
            return true;
        }
        if (!z2) {
            return false;
        }
        this.x0 = true;
        bw9Var.b();
        this.b.f();
        return true;
    }

    @Override // defpackage.xi4
    public final void f() {
        if (this.x0) {
            return;
        }
        this.x0 = true;
        this.Y.f();
        this.b.f();
        if (this.z0 || getAndIncrement() != 0) {
            return;
        }
        this.X.clear();
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.x0;
    }

    @Override // defpackage.xgd
    public final boolean isEmpty() {
        return this.X.isEmpty();
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        if (this.w0) {
            xs7.F(th);
            return;
        }
        this.Z = th;
        this.w0 = true;
        if (getAndIncrement() == 0) {
            this.b.b(this);
        }
    }

    @Override // defpackage.xgd
    public final Object poll() {
        return this.X.poll();
    }

    @Override // defpackage.yjb
    public final int q(int i) {
        this.z0 = true;
        return 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0075, code lost:
    
        r3 = addAndGet(-r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007a, code lost:
    
        if (r3 != 0) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
    
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r7 = this;
            boolean r0 = r7.z0
            r1 = 1
            if (r0 == 0) goto L4f
            r0 = r1
        L6:
            boolean r2 = r7.x0
            if (r2 == 0) goto Lc
            goto L97
        Lc:
            boolean r2 = r7.w0
            java.lang.Throwable r3 = r7.Z
            boolean r4 = r7.c
            if (r4 != 0) goto L28
            if (r2 == 0) goto L28
            if (r3 == 0) goto L28
            r7.x0 = r1
            bw9 r0 = r7.a
            java.lang.Throwable r1 = r7.Z
            r0.onError(r1)
            omc r7 = r7.b
            r7.f()
            goto L97
        L28:
            bw9 r3 = r7.a
            r4 = 0
            r3.c(r4)
            if (r2 == 0) goto L47
            r7.x0 = r1
            java.lang.Throwable r0 = r7.Z
            if (r0 == 0) goto L3c
            bw9 r1 = r7.a
            r1.onError(r0)
            goto L41
        L3c:
            bw9 r0 = r7.a
            r0.b()
        L41:
            omc r7 = r7.b
            r7.f()
            goto L97
        L47:
            int r0 = -r0
            int r0 = r7.addAndGet(r0)
            if (r0 != 0) goto L6
            goto L97
        L4f:
            xgd r0 = r7.X
            bw9 r2 = r7.a
            r3 = r1
        L54:
            boolean r4 = r7.w0
            boolean r5 = r0.isEmpty()
            boolean r4 = r7.e(r4, r5, r2)
            if (r4 == 0) goto L61
            goto L97
        L61:
            boolean r4 = r7.w0
            java.lang.Object r5 = r0.poll()     // Catch: java.lang.Throwable -> L81
            if (r5 != 0) goto L6b
            r6 = r1
            goto L6c
        L6b:
            r6 = 0
        L6c:
            boolean r4 = r7.e(r4, r6, r2)
            if (r4 == 0) goto L73
            goto L97
        L73:
            if (r6 == 0) goto L7d
            int r3 = -r3
            int r3 = r7.addAndGet(r3)
            if (r3 != 0) goto L54
            goto L97
        L7d:
            r2.c(r5)
            goto L61
        L81:
            r3 = move-exception
            defpackage.ek8.a0(r3)
            r7.x0 = r1
            xi4 r1 = r7.Y
            r1.f()
            r0.clear()
            r2.onError(r3)
            omc r7 = r7.b
            r7.f()
        L97:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mu9.run():void");
    }
}
