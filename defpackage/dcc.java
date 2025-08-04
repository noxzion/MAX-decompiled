package defpackage;

import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class dcc implements e3d, pp7 {
    public final t97 a;
    public final t97 b;
    public final ContextScope c;
    public final grd o = hrd.a(0);
    public final String X = "RestoreScheduledTaskExecutor";

    public dcc(t97 t97Var, t97 t97Var2, pae paeVar, ku3 ku3Var) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = n1g.a(((n3a) paeVar).a().limitedParallelism(1, "restore-tasks-on-connect").plus(ku3Var));
    }

    @Override // defpackage.pp7
    public final void a() {
    }

    @Override // defpackage.e3d
    public final void c(int i) {
        this.o.m(null, Integer.valueOf(i));
    }
}
