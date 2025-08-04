package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class xs9 extends AtomicInteger implements bw9, xi4 {
    public xgd X;
    public xi4 Y;
    public volatile boolean Z;
    public final bw9 a;
    public final j26 b;
    public final vs9 c;
    public final int o;
    public volatile boolean w0;
    public volatile boolean x0;
    public int y0;

    public xs9(zyc zycVar, j26 j26Var, int i) {
        this.a = zycVar;
        this.b = j26Var;
        this.o = i;
        this.c = new vs9(zycVar, this, 1);
    }

    public final void a() {
        if (getAndIncrement() != 0) {
            return;
        }
        while (!this.w0) {
            if (!this.Z) {
                boolean z = this.x0;
                try {
                    Object objPoll = this.X.poll();
                    boolean z2 = objPoll == null;
                    if (z && z2) {
                        this.w0 = true;
                        this.a.b();
                        return;
                    }
                    if (!z2) {
                        try {
                            Object objMo45apply = this.b.mo45apply(objPoll);
                            Objects.requireNonNull(objMo45apply, "The mapper returned a null ObservableSource");
                            nv9 nv9Var = (nv9) objMo45apply;
                            this.Z = true;
                            nv9Var.a(this.c);
                        } catch (Throwable th) {
                            ek8.a0(th);
                            f();
                            this.X.clear();
                            this.a.onError(th);
                            return;
                        }
                    }
                } catch (Throwable th2) {
                    ek8.a0(th2);
                    f();
                    this.X.clear();
                    this.a.onError(th2);
                    return;
                }
            }
            if (decrementAndGet() == 0) {
                return;
            }
        }
        this.X.clear();
    }

    @Override // defpackage.bw9
    public final void b() {
        if (this.x0) {
            return;
        }
        this.x0 = true;
        a();
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        if (this.x0) {
            return;
        }
        if (this.y0 == 0) {
            this.X.offer(obj);
        }
        a();
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        if (bj4.g(this.Y, xi4Var)) {
            this.Y = xi4Var;
            if (xi4Var instanceof xjb) {
                xjb xjbVar = (xjb) xi4Var;
                int iQ = xjbVar.q(3);
                if (iQ == 1) {
                    this.y0 = iQ;
                    this.X = xjbVar;
                    this.x0 = true;
                    this.a.d(this);
                    a();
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

    @Override // defpackage.xi4
    public final void f() {
        this.w0 = true;
        vs9 vs9Var = this.c;
        vs9Var.getClass();
        bj4.a(vs9Var);
        this.Y.f();
        if (getAndIncrement() == 0) {
            this.X.clear();
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.w0;
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        if (this.x0) {
            xs7.F(th);
            return;
        }
        this.x0 = true;
        f();
        this.a.onError(th);
    }
}
