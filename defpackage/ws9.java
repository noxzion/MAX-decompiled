package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class ws9 extends AtomicInteger implements bw9, xi4 {
    public int A0;
    public final vs9 X;
    public final boolean Y;
    public xgd Z;
    public final bw9 a;
    public final j26 b;
    public final int c;
    public final ey o = new ey();
    public xi4 w0;
    public volatile boolean x0;
    public volatile boolean y0;
    public volatile boolean z0;

    public ws9(bw9 bw9Var, j26 j26Var, int i, boolean z) {
        this.a = bw9Var;
        this.b = j26Var;
        this.c = i;
        this.Y = z;
        this.X = new vs9(bw9Var, this, 0);
    }

    public final void a() {
        if (getAndIncrement() != 0) {
            return;
        }
        bw9 bw9Var = this.a;
        xgd xgdVar = this.Z;
        ey eyVar = this.o;
        while (true) {
            if (!this.x0) {
                if (this.z0) {
                    xgdVar.clear();
                    return;
                }
                if (!this.Y && ((Throwable) eyVar.get()) != null) {
                    xgdVar.clear();
                    this.z0 = true;
                    eyVar.d(bw9Var);
                    return;
                }
                boolean z = this.y0;
                try {
                    Object objPoll = xgdVar.poll();
                    boolean z2 = objPoll == null;
                    if (z && z2) {
                        this.z0 = true;
                        eyVar.d(bw9Var);
                        return;
                    }
                    if (!z2) {
                        try {
                            Object objMo45apply = this.b.mo45apply(objPoll);
                            Objects.requireNonNull(objMo45apply, "The mapper returned a null ObservableSource");
                            nv9 nv9Var = (nv9) objMo45apply;
                            if (nv9Var instanceof q3e) {
                                try {
                                    Object obj = ((q3e) nv9Var).get();
                                    if (obj != null && !this.z0) {
                                        bw9Var.c(obj);
                                    }
                                } catch (Throwable th) {
                                    ek8.a0(th);
                                    eyVar.a(th);
                                }
                            } else {
                                this.x0 = true;
                                nv9Var.a(this.X);
                            }
                        } catch (Throwable th2) {
                            ek8.a0(th2);
                            this.z0 = true;
                            this.w0.f();
                            xgdVar.clear();
                            eyVar.a(th2);
                            eyVar.d(bw9Var);
                            return;
                        }
                    }
                } catch (Throwable th3) {
                    ek8.a0(th3);
                    this.z0 = true;
                    this.w0.f();
                    eyVar.a(th3);
                    eyVar.d(bw9Var);
                    return;
                }
            }
            if (decrementAndGet() == 0) {
                return;
            }
        }
    }

    @Override // defpackage.bw9
    public final void b() {
        this.y0 = true;
        a();
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        if (this.A0 == 0) {
            this.Z.offer(obj);
        }
        a();
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        if (bj4.g(this.w0, xi4Var)) {
            this.w0 = xi4Var;
            if (xi4Var instanceof xjb) {
                xjb xjbVar = (xjb) xi4Var;
                int iQ = xjbVar.q(3);
                if (iQ == 1) {
                    this.A0 = iQ;
                    this.Z = xjbVar;
                    this.y0 = true;
                    this.a.d(this);
                    a();
                    return;
                }
                if (iQ == 2) {
                    this.A0 = iQ;
                    this.Z = xjbVar;
                    this.a.d(this);
                    return;
                }
            }
            this.Z = new knd(this.c);
            this.a.d(this);
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        this.z0 = true;
        this.w0.f();
        vs9 vs9Var = this.X;
        vs9Var.getClass();
        bj4.a(vs9Var);
        this.o.b();
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.z0;
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        if (this.o.a(th)) {
            this.y0 = true;
            a();
        }
    }
}
