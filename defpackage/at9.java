package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class at9 extends AtomicReference implements qt9, xi4, zhd {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ at9(AtomicInteger atomicInteger, int i) {
        this.a = i;
        this.b = atomicInteger;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00fc  */
    @Override // defpackage.zhd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.lang.Object r6) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.at9.a(java.lang.Object):void");
    }

    public void b() {
        if (h()) {
            return;
        }
        try {
            ((bw9) this.b).b();
        } finally {
            bj4.a(this);
        }
    }

    public void c(Object obj) {
        if (obj != null) {
            if (h()) {
                return;
            }
            ((bw9) this.b).c(obj);
        } else {
            NullPointerException nullPointerExceptionB = i15.b("onNext called with a null value.");
            if (e(nullPointerExceptionB)) {
                return;
            }
            xs7.F(nullPointerExceptionB);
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

    public boolean e(Throwable th) {
        if (h()) {
            return false;
        }
        try {
            ((bw9) this.b).onError(th);
            bj4.a(this);
            return true;
        } catch (Throwable th2) {
            bj4.a(this);
            throw th2;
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
        }
        return bj4.b((xi4) get());
    }

    @Override // defpackage.zhd
    public void onError(Throwable th) {
        switch (this.a) {
            case 1:
                on5 on5Var = (on5) this.b;
                n83 n83Var = on5Var.X;
                n83Var.c(this);
                if (on5Var.Z.a(th)) {
                    if (!on5Var.b) {
                        on5Var.y0.cancel();
                        n83Var.f();
                    } else if (on5Var.c != Integer.MAX_VALUE) {
                        on5Var.y0.i(1L);
                    }
                    on5Var.Y.decrementAndGet();
                    on5Var.d();
                    break;
                }
                break;
            default:
                zt9 zt9Var = (zt9) this.b;
                n83 n83Var2 = zt9Var.o;
                n83Var2.c(this);
                if (zt9Var.Y.a(th)) {
                    if (!zt9Var.c) {
                        zt9Var.x0.f();
                        n83Var2.f();
                    }
                    zt9Var.X.decrementAndGet();
                    if (zt9Var.getAndIncrement() == 0) {
                        zt9Var.a();
                        break;
                    }
                }
                break;
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        switch (this.a) {
            case 0:
                return at9.class.getSimpleName() + "{" + super.toString() + "}";
            default:
                return super.toString();
        }
    }

    public at9(bw9 bw9Var) {
        this.a = 0;
        this.b = bw9Var;
    }
}
