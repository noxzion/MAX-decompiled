package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class xt9 extends AtomicInteger implements xi4, bw9 {
    public xi4 Y;
    public volatile boolean Z;
    public final g73 a;
    public final j26 c;
    public final boolean o;
    public final ey b = new ey();
    public final n83 X = new n83();

    public xt9(g73 g73Var, j26 j26Var, boolean z) {
        this.a = g73Var;
        this.c = j26Var;
        this.o = z;
        lazySet(1);
    }

    @Override // defpackage.bw9
    public final void b() {
        if (decrementAndGet() == 0) {
            this.b.c(this.a);
        }
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        try {
            Object objMo45apply = this.c.mo45apply(obj);
            Objects.requireNonNull(objMo45apply, "The mapper returned a null CompletableSource");
            v63 v63Var = (v63) objMo45apply;
            getAndIncrement();
            x63 x63Var = new x63(this);
            if (this.Z || !this.X.a(x63Var)) {
                return;
            }
            v63Var.i(x63Var);
        } catch (Throwable th) {
            ek8.a0(th);
            this.Y.f();
            onError(th);
        }
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        if (bj4.g(this.Y, xi4Var)) {
            this.Y = xi4Var;
            this.a.d(this);
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        this.Z = true;
        this.Y.f();
        this.X.f();
        this.b.b();
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.Y.h();
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        if (this.b.a(th)) {
            if (this.o) {
                if (decrementAndGet() == 0) {
                    this.b.c(this.a);
                }
            } else {
                this.Z = true;
                this.Y.f();
                this.X.f();
                this.b.c(this.a);
            }
        }
    }
}
