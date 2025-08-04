package defpackage;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class gbc implements y4b {
    public final Executor a;
    public final qe4 b;
    public final y4b c;
    public final boolean d;
    public final wr6 e;

    public gbc(Executor executor, qe4 qe4Var, y4b y4bVar, boolean z, wr6 wr6Var) {
        executor.getClass();
        this.a = executor;
        qe4Var.getClass();
        this.b = qe4Var;
        this.c = y4bVar;
        wr6Var.getClass();
        this.e = wr6Var;
        this.d = z;
    }

    @Override // defpackage.y4b
    public final void a(ah0 ah0Var, z4b z4bVar) {
        this.c.a(new fbc(this, ah0Var, z4bVar, this.d, this.e), z4bVar);
    }
}
