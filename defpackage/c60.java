package defpackage;

import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class c60 implements ls9 {
    public final /* synthetic */ tx4 a;
    public final /* synthetic */ d60 b;

    public c60(d60 d60Var, tx4 tx4Var) {
        this.b = d60Var;
        this.a = tx4Var;
    }

    @Override // defpackage.ls9
    public final void a(Object obj) {
        gs0 gs0Var = (gs0) obj;
        Objects.requireNonNull(gs0Var);
        d60 d60Var = this.b;
        if (d60Var.l == this.a) {
            Objects.toString(d60Var.h);
            gs0Var.toString();
            if (d60Var.h != gs0Var) {
                d60Var.h = gs0Var;
                d60Var.d();
            }
        }
    }

    @Override // defpackage.ls9
    public final void onError(Throwable th) {
        d60 d60Var = this.b;
        if (d60Var.l == this.a) {
            Executor executor = d60Var.j;
            f2b f2bVar = d60Var.k;
            if (executor == null || f2bVar == null) {
                return;
            }
            executor.execute(new c(f2bVar, 8, th));
        }
    }
}
