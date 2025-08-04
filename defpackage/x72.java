package defpackage;

/* loaded from: classes2.dex */
public final class x72 {
    public final /* synthetic */ b92 a;

    public x72(b92 b92Var) {
        this.a = b92Var;
    }

    @a1e
    public final void onEvent(to7 to7Var) {
        udd.q(b92.O0 + "/bus", "LoginEvent");
        b92 b92Var = this.a;
        qod qodVar = b92Var.C0;
        if (qodVar != null && qodVar.isCancelled()) {
            b92Var.i();
        }
        c97 c97Var = b92Var.E0;
        if (c97Var == null || !c97Var.h()) {
            return;
        }
        b92Var.h();
    }
}
