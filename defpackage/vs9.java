package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class vs9 extends AtomicReference implements bw9 {
    public final /* synthetic */ int a;
    public final bw9 b;
    public final AtomicInteger c;

    public /* synthetic */ vs9(bw9 bw9Var, AtomicInteger atomicInteger, int i) {
        this.a = i;
        this.b = bw9Var;
        this.c = atomicInteger;
    }

    @Override // defpackage.bw9
    public final void b() {
        switch (this.a) {
            case 0:
                ws9 ws9Var = (ws9) this.c;
                ws9Var.x0 = false;
                ws9Var.a();
                break;
            default:
                xs9 xs9Var = (xs9) this.c;
                xs9Var.Z = false;
                xs9Var.a();
                break;
        }
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        switch (this.a) {
            case 0:
                this.b.c(obj);
                break;
            default:
                this.b.c(obj);
                break;
        }
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        switch (this.a) {
            case 0:
                bj4.c(this, xi4Var);
                break;
            default:
                bj4.c(this, xi4Var);
                break;
        }
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        switch (this.a) {
            case 0:
                ws9 ws9Var = (ws9) this.c;
                if (ws9Var.o.a(th)) {
                    if (!ws9Var.Y) {
                        ws9Var.w0.f();
                    }
                    ws9Var.x0 = false;
                    ws9Var.a();
                    break;
                }
                break;
            default:
                ((xs9) this.c).f();
                this.b.onError(th);
                break;
        }
    }
}
