package defpackage;

import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class o93 extends omc {
    public volatile boolean X;
    public final ng7 a;
    public final n83 b;
    public final ng7 c;
    public final q93 o;

    public o93(q93 q93Var) {
        this.o = q93Var;
        ng7 ng7Var = new ng7();
        this.a = ng7Var;
        n83 n83Var = new n83();
        this.b = n83Var;
        ng7 ng7Var2 = new ng7();
        this.c = ng7Var2;
        ng7Var2.a(ng7Var);
        ng7Var2.a(n83Var);
    }

    @Override // defpackage.omc
    public final xi4 b(Runnable runnable) {
        return this.X ? cw4.a : this.o.e(runnable, 0L, TimeUnit.MILLISECONDS, this.a);
    }

    @Override // defpackage.omc
    public final xi4 c(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.X ? cw4.a : this.o.e(runnable, j, timeUnit, this.b);
    }

    @Override // defpackage.xi4
    public final void f() {
        if (this.X) {
            return;
        }
        this.X = true;
        this.c.f();
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.X;
    }
}
