package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class rx7 extends rj0 implements wx7 {
    public final int Y;
    public volatile boolean Z;
    public final b1e a;
    public final tx7 o;
    public boolean w0;
    public long x0;
    public final n83 b = new n83();
    public final AtomicLong c = new AtomicLong();
    public final ey X = new ey();

    public rx7(b1e b1eVar, int i, tx7 tx7Var) {
        this.a = b1eVar;
        this.Y = i;
        this.o = tx7Var;
    }

    @Override // defpackage.wx7
    public final void a(Object obj) {
        this.o.offer(obj);
        f();
    }

    @Override // defpackage.wx7
    public final void b() {
        this.o.offer(ap9.a);
        f();
    }

    @Override // defpackage.d1e
    public final void cancel() {
        if (this.Z) {
            return;
        }
        this.Z = true;
        this.b.f();
        if (getAndIncrement() == 0) {
            this.o.clear();
        }
    }

    @Override // defpackage.xgd
    public final void clear() {
        this.o.clear();
    }

    @Override // defpackage.wx7
    public final void d(xi4 xi4Var) {
        this.b.a(xi4Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x009d, code lost:
    
        if (r3 != r5) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a7, code lost:
    
        if (((java.lang.Throwable) r11.X.get()) == null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a9, code lost:
    
        r2.clear();
        r11.X.e(r11.a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b8, code lost:
    
        if (r2.peek() != r8) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ba, code lost:
    
        r2.m();
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00c4, code lost:
    
        if (r2.j() != r11.Y) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00c6, code lost:
    
        r0.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ca, code lost:
    
        r11.x0 = r3;
        r1 = addAndGet(-r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f() {
        /*
            r11 = this;
            int r0 = r11.getAndIncrement()
            if (r0 == 0) goto L7
            return
        L7:
            boolean r0 = r11.w0
            r1 = 1
            if (r0 == 0) goto L51
            b1e r0 = r11.a
            tx7 r2 = r11.o
            r3 = r1
        L11:
            boolean r4 = r11.Z
            if (r4 == 0) goto L1a
            r2.clear()
            goto Ld3
        L1a:
            ey r4 = r11.X
            java.lang.Object r4 = r4.get()
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            if (r4 == 0) goto L2c
            r2.clear()
            r0.onError(r4)
            goto Ld3
        L2c:
            int r4 = r2.g()
            int r5 = r11.Y
            if (r4 != r5) goto L36
            r4 = r1
            goto L37
        L36:
            r4 = 0
        L37:
            boolean r5 = r2.isEmpty()
            if (r5 != 0) goto L41
            r5 = 0
            r0.c(r5)
        L41:
            if (r4 == 0) goto L48
            r0.b()
            goto Ld3
        L48:
            int r3 = -r3
            int r3 = r11.addAndGet(r3)
            if (r3 != 0) goto L11
            goto Ld3
        L51:
            b1e r0 = r11.a
            tx7 r2 = r11.o
            long r3 = r11.x0
        L57:
            java.util.concurrent.atomic.AtomicLong r5 = r11.c
            long r5 = r5.get()
        L5d:
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            ap9 r8 = defpackage.ap9.a
            if (r7 == 0) goto L9d
            boolean r9 = r11.Z
            if (r9 == 0) goto L6c
            r2.clear()
            goto Ld3
        L6c:
            ey r9 = r11.X
            java.lang.Object r9 = r9.get()
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            if (r9 == 0) goto L81
            r2.clear()
            ey r0 = r11.X
            b1e r11 = r11.a
            r0.e(r11)
            goto Ld3
        L81:
            int r9 = r2.j()
            int r10 = r11.Y
            if (r9 != r10) goto L8d
            r0.b()
            goto Ld3
        L8d:
            java.lang.Object r9 = r2.poll()
            if (r9 != 0) goto L94
            goto L9d
        L94:
            if (r9 == r8) goto L5d
            r0.c(r9)
            r7 = 1
            long r3 = r3 + r7
            goto L5d
        L9d:
            if (r7 != 0) goto Lca
            ey r5 = r11.X
            java.lang.Object r5 = r5.get()
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            if (r5 == 0) goto Lb4
            r2.clear()
            ey r0 = r11.X
            b1e r11 = r11.a
            r0.e(r11)
            goto Ld3
        Lb4:
            java.lang.Object r5 = r2.peek()
            if (r5 != r8) goto Lbe
            r2.m()
            goto Lb4
        Lbe:
            int r5 = r2.j()
            int r6 = r11.Y
            if (r5 != r6) goto Lca
            r0.b()
            goto Ld3
        Lca:
            r11.x0 = r3
            int r1 = -r1
            int r1 = r11.addAndGet(r1)
            if (r1 != 0) goto L57
        Ld3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx7.f():void");
    }

    @Override // defpackage.d1e
    public final void i(long j) {
        if (f1e.d(j)) {
            z3d.b(this.c, j);
            f();
        }
    }

    @Override // defpackage.xgd
    public final boolean isEmpty() {
        return this.o.isEmpty();
    }

    @Override // defpackage.wx7
    public final void onError(Throwable th) {
        if (this.X.a(th)) {
            this.b.f();
            this.o.offer(ap9.a);
            f();
        }
    }

    @Override // defpackage.xgd
    public final Object poll() {
        Object objPoll;
        do {
            objPoll = this.o.poll();
        } while (objPoll == ap9.a);
        return objPoll;
    }

    @Override // defpackage.yjb
    public final int q(int i) {
        this.w0 = true;
        return 2;
    }
}
