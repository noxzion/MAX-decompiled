package defpackage;

import io.reactivex.rxjava3.exceptions.QueueOverflowException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class gn5 extends AtomicInteger implements d1e, ko5 {
    public long B0;
    public int C0;
    public Object D0;
    public volatile int E0;
    public d1e X;
    public volatile boolean Y;
    public volatile boolean Z;
    public final int b;
    public final int c;
    public xgd o;
    public boolean w0;
    public final b1e x0;
    public final j26 y0;
    public final ey a = new ey();
    public final AtomicLong z0 = new AtomicLong();
    public final fn5 A0 = new fn5(0, this);

    public gn5(b1e b1eVar, j26 j26Var, int i, int i2) {
        this.c = i2;
        this.b = i;
        this.x0 = b1eVar;
        this.y0 = j26Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0037, code lost:
    
        r3.clear();
        r17.D0 = null;
        r4.e(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003f, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a() {
        /*
            r17 = this;
            r1 = r17
            int r0 = r17.getAndIncrement()
            if (r0 == 0) goto L9
            return
        L9:
            b1e r2 = r1.x0
            int r0 = r1.c
            xgd r3 = r1.o
            ey r4 = r1.a
            java.util.concurrent.atomic.AtomicLong r5 = r1.z0
            int r6 = r1.b
            int r7 = r6 >> 1
            int r6 = r6 - r7
            boolean r7 = r1.w0
            r8 = 1
            r9 = r8
        L1c:
            boolean r10 = r1.Z
            r11 = 0
            if (r10 == 0) goto L28
            r3.clear()
            r1.D0 = r11
            goto Lc0
        L28:
            int r10 = r1.E0
            java.lang.Object r12 = r4.get()
            r13 = 2
            if (r12 == 0) goto L40
            if (r0 == r8) goto L37
            if (r0 != r13) goto L40
            if (r10 != 0) goto L40
        L37:
            r3.clear()
            r1.D0 = r11
            r4.e(r2)
            return
        L40:
            r12 = 0
            if (r10 != 0) goto La4
            boolean r10 = r1.Y
            java.lang.Object r11 = r3.poll()     // Catch: java.lang.Throwable -> L93
            if (r11 != 0) goto L4d
            r13 = r8
            goto L4e
        L4d:
            r13 = r12
        L4e:
            if (r10 == 0) goto L56
            if (r13 == 0) goto L56
            r4.e(r2)
            return
        L56:
            if (r13 == 0) goto L59
            goto Lc0
        L59:
            if (r7 != 0) goto L6b
            int r10 = r1.C0
            int r10 = r10 + r8
            if (r10 != r6) goto L69
            r1.C0 = r12
            d1e r10 = r1.X
            long r12 = (long) r6
            r10.i(r12)
            goto L6b
        L69:
            r1.C0 = r10
        L6b:
            j26 r10 = r1.y0     // Catch: java.lang.Throwable -> L80
            java.lang.Object r10 = r10.mo45apply(r11)     // Catch: java.lang.Throwable -> L80
            java.lang.String r11 = "The mapper returned a null SingleSource"
            java.util.Objects.requireNonNull(r10, r11)     // Catch: java.lang.Throwable -> L80
            dhd r10 = (defpackage.dhd) r10     // Catch: java.lang.Throwable -> L80
            r1.E0 = r8
            fn5 r11 = r1.A0
            r10.k(r11)
            goto Lc0
        L80:
            r0 = move-exception
            defpackage.ek8.a0(r0)
            d1e r1 = r1.X
            r1.cancel()
            r3.clear()
            r4.a(r0)
            r4.e(r2)
            return
        L93:
            r0 = move-exception
            r3 = r0
            defpackage.ek8.a0(r3)
            d1e r0 = r1.X
            r0.cancel()
            r4.a(r3)
            r4.e(r2)
            return
        La4:
            if (r10 != r13) goto Lc0
            long r13 = r1.B0
            long r15 = r5.get()
            int r10 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r10 == 0) goto Lc0
            java.lang.Object r10 = r1.D0
            r1.D0 = r11
            r2.c(r10)
            r10 = 1
            long r13 = r13 + r10
            r1.B0 = r13
            r1.E0 = r12
            goto L1c
        Lc0:
            int r9 = -r9
            int r9 = r1.addAndGet(r9)
            if (r9 != 0) goto L1c
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gn5.a():void");
    }

    @Override // defpackage.b1e
    public final void b() {
        this.Y = true;
        a();
    }

    @Override // defpackage.b1e
    public final void c(Object obj) {
        if (obj == null || this.o.offer(obj)) {
            a();
        } else {
            this.X.cancel();
            onError(new QueueOverflowException());
        }
    }

    @Override // defpackage.d1e
    public final void cancel() {
        this.Z = true;
        this.X.cancel();
        fn5 fn5Var = this.A0;
        fn5Var.getClass();
        bj4.a(fn5Var);
        this.a.b();
        if (getAndIncrement() == 0) {
            this.o.clear();
            this.D0 = null;
        }
    }

    @Override // defpackage.b1e
    public final void e(d1e d1eVar) {
        if (f1e.e(this.X, d1eVar)) {
            this.X = d1eVar;
            if (d1eVar instanceof zjb) {
                zjb zjbVar = (zjb) d1eVar;
                int iQ = zjbVar.q(7);
                if (iQ == 1) {
                    this.o = zjbVar;
                    this.w0 = true;
                    this.Y = true;
                    this.x0.e(this);
                    a();
                    return;
                }
                if (iQ == 2) {
                    this.o = zjbVar;
                    this.x0.e(this);
                    this.X.i(this.b);
                    return;
                }
            }
            this.o = new jnd(this.b);
            this.x0.e(this);
            this.X.i(this.b);
        }
    }

    @Override // defpackage.d1e
    public final void i(long j) {
        z3d.b(this.z0, j);
        a();
    }

    @Override // defpackage.b1e
    public final void onError(Throwable th) {
        if (this.a.a(th)) {
            if (this.c == 1) {
                fn5 fn5Var = this.A0;
                fn5Var.getClass();
                bj4.a(fn5Var);
            }
            this.Y = true;
            a();
        }
    }
}
