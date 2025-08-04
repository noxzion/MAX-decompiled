package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class yq9 extends l5e implements i26 {
    public final /* synthetic */ cr9 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq9(cr9 cr9Var, Continuation continuation) {
        super(2, continuation);
        this.X = cr9Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        yq9 yq9Var = (yq9) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        yq9Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new yq9(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k77[] k77VarArr = cr9.G0;
        cr9 cr9Var = this.X;
        ((kp) cr9Var.q()).i("app.notification.show.text", !((kp) cr9Var.q()).g.getBoolean("app.notification.show.text", true));
        ((p7a) cr9Var.Y.getValue()).c();
        grd grdVar = cr9Var.B0;
        grdVar.m(null, new Integer(((Number) grdVar.getValue()).intValue() + 1));
        return jue.a;
    }
}
