package defpackage;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class rt1 implements rf3 {
    public final /* synthetic */ Executor a;
    public final /* synthetic */ rf3 b;
    public final /* synthetic */ st1 c;

    public rt1(st1 st1Var, Executor executor, jv1 jv1Var) {
        this.c = st1Var;
        this.a = executor;
        this.b = jv1Var;
    }

    @Override // defpackage.rf3
    public final void accept(Object obj) {
        f8f f8fVar = (f8f) obj;
        if (f8fVar instanceof a8f) {
            if (gt0.C()) {
                st1 st1Var = this.c;
                a6c a6cVar = (a6c) st1Var.h.remove(this);
                if (a6cVar != null && st1Var.g == a6cVar) {
                    st1Var.g = null;
                }
            } else {
                this.a.execute(new ds1(1, this));
            }
        }
        this.b.accept(f8fVar);
    }
}
