package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class e27 extends omc implements Runnable {
    public final d27 b;
    public final f27 c;
    public final AtomicBoolean o = new AtomicBoolean();
    public final n83 a = new n83();

    public e27(d27 d27Var) {
        f27 f27Var;
        f27 f27Var2;
        this.b = d27Var;
        if (d27Var.c.b) {
            f27Var2 = g27.h;
        } else {
            while (true) {
                if (d27Var.b.isEmpty()) {
                    f27Var = new f27(d27Var.Y);
                    d27Var.c.a(f27Var);
                    break;
                } else {
                    f27Var = (f27) d27Var.b.poll();
                    if (f27Var != null) {
                        break;
                    }
                }
            }
            f27Var2 = f27Var;
        }
        this.c = f27Var2;
    }

    @Override // defpackage.omc
    public final xi4 c(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.a.b ? cw4.a : this.c.e(runnable, j, timeUnit, this.a);
    }

    @Override // defpackage.xi4
    public final void f() {
        if (this.o.compareAndSet(false, true)) {
            this.a.f();
            if (g27.i) {
                this.c.e(this, 0L, TimeUnit.NANOSECONDS, null);
                return;
            }
            d27 d27Var = this.b;
            d27Var.getClass();
            long jNanoTime = System.nanoTime() + d27Var.a;
            f27 f27Var = this.c;
            f27Var.c = jNanoTime;
            d27Var.b.offer(f27Var);
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.o.get();
    }

    @Override // java.lang.Runnable
    public final void run() {
        d27 d27Var = this.b;
        d27Var.getClass();
        long jNanoTime = System.nanoTime() + d27Var.a;
        f27 f27Var = this.c;
        f27Var.c = jNanoTime;
        d27Var.b.offer(f27Var);
    }
}
