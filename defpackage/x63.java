package defpackage;

import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class x63 extends AtomicReference implements b73, xi4, bw9, g73 {
    public static final Object c = new Object();
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ x63(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public boolean a(Throwable th) {
        xi4 xi4Var;
        if (th == null) {
            th = i15.b("onError called with a null Throwable.");
        }
        Object obj = get();
        bj4 bj4Var = bj4.a;
        if (obj == bj4Var || (xi4Var = (xi4) getAndSet(bj4Var)) == bj4Var) {
            return false;
        }
        try {
            ((g73) this.b).onError(th);
        } finally {
            if (xi4Var != null) {
                xi4Var.f();
            }
        }
    }

    @Override // defpackage.bw9
    public final void b() {
        xi4 xi4Var;
        switch (this.a) {
            case 0:
                Object obj = get();
                bj4 bj4Var = bj4.a;
                if (obj == bj4Var || (xi4Var = (xi4) getAndSet(bj4Var)) == bj4Var) {
                    return;
                }
                try {
                    ((g73) this.b).b();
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
                ((Queue) this.b).offer(ap9.a);
                return;
            default:
                xt9 xt9Var = (xt9) this.b;
                xt9Var.X.c(this);
                xt9Var.b();
                return;
        }
    }

    @Override // defpackage.bw9
    public void c(Object obj) {
        ((Queue) this.b).offer(obj);
    }

    @Override // defpackage.bw9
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
                if (bj4.a(this)) {
                    ((Queue) this.b).offer(c);
                    break;
                }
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

    @Override // defpackage.bw9
    public void onError(Throwable th) {
        switch (this.a) {
            case 1:
                ((Queue) this.b).offer(new yo9(th));
                break;
            default:
                xt9 xt9Var = (xt9) this.b;
                xt9Var.X.c(this);
                xt9Var.onError(th);
                break;
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        switch (this.a) {
            case 0:
                return x63.class.getSimpleName() + "{" + super.toString() + "}";
            default:
                return super.toString();
        }
    }

    public x63(xt9 xt9Var) {
        this.a = 2;
        this.b = xt9Var;
    }
}
