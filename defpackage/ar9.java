package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ar9 extends l5e implements i26 {
    public final /* synthetic */ cr9 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ar9(cr9 cr9Var, Continuation continuation) {
        super(2, continuation);
        this.X = cr9Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ar9 ar9Var = (ar9) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ar9Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ar9(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k77[] k77VarArr = cr9.G0;
        cr9 cr9Var = this.X;
        long j = ((kp) cr9Var.q()).g.getLong("app.notification.dontDisturbUntil", 0L) == 0 ? -1L : 0L;
        ((kp) cr9Var.q()).k("app.notification.dontDisturbUntil", Long.valueOf(j));
        pk pkVar = (pk) cr9Var.o.getValue();
        eze ezeVar = new eze();
        ezeVar.b = new Long(j);
        pkVar.a(new gze(ezeVar));
        grd grdVar = cr9Var.B0;
        grdVar.m(null, new Integer(((Number) grdVar.getValue()).intValue() + 1));
        return jue.a;
    }
}
