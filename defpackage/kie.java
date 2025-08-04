package defpackage;

import java.lang.Thread;
import java.util.EnumMap;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class kie implements pf4 {
    public final long a = System.nanoTime();
    public final long b = System.nanoTime();
    public final long c = System.nanoTime();
    public final long d = System.nanoTime();
    public final EnumMap e = new EnumMap(Thread.State.class);
    public final ContextScope f;
    public i47 g;
    public final iie h;

    public kie(t97 t97Var) {
        this.f = n1g.a(((n3a) ((pae) t97Var.getValue())).a());
        jue jueVar = jue.a;
        a73 a73Var = new a73(null);
        a73Var.makeCompleting$kotlinx_coroutines_core(jueVar);
        this.g = a73Var;
        this.h = new iie(this);
    }

    @Override // defpackage.pf4
    public final zqd c() {
        return this.h;
    }

    @Override // defpackage.pf4
    public final void d(z14 z14Var) {
        long j = z14Var.a;
        if (j == this.a && !this.g.isActive()) {
            this.g = xs7.E(this.f, null, null, new jie(2, null), 3);
        } else if (j == this.d) {
            hf4.c.P1().b(":settings/dev/threadsviewer", null);
        }
    }
}
