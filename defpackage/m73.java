package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class m73 extends v63 {
    public final v63 a;
    public final TimeUnit c;
    public final qmc o;
    public final long b = 3;
    public final v63 X = null;

    public m73(y63 y63Var, TimeUnit timeUnit, qmc qmcVar) {
        this.a = y63Var;
        this.c = timeUnit;
        this.o = qmcVar;
    }

    @Override // defpackage.v63
    public final void j(g73 g73Var) {
        n83 n83Var = new n83();
        g73Var.d(n83Var);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        n83Var.a(this.o.c(new kuf(this, atomicBoolean, n83Var, g73Var, 2), this.b, this.c));
        this.a.i(new ul7(n83Var, atomicBoolean, g73Var));
    }
}
