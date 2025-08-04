package defpackage;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class ie3 implements ns9 {
    public static final ie3 b = new ie3(null);
    public final as6 a;

    public ie3(Object obj) {
        this.a = ct0.w(obj);
    }

    @Override // defpackage.ns9
    public final void g(Executor executor, ls9 ls9Var) {
        this.a.c(new dr1(this, 11, ls9Var), executor);
    }

    @Override // defpackage.ns9
    public final ch7 m() {
        return this.a;
    }

    @Override // defpackage.ns9
    public final void r(ls9 ls9Var) {
    }
}
