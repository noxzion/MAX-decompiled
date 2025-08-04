package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class mg4 extends l5e implements i26 {
    public final /* synthetic */ ng4 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mg4(ng4 ng4Var, Continuation continuation) {
        super(2, continuation);
        this.X = ng4Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        mg4 mg4Var = (mg4) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        mg4Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new mg4(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k77[] k77VarArr = ng4.w0;
        ng4 ng4Var = this.X;
        int i = ((qpc) ((ip) ng4Var.c.getValue())).o() == 1 ? 0 : 1;
        String str = i != 1 ? i != 2 ? "ON" : "REPLY" : "OFF";
        qpc qpcVar = (qpc) ((ip) ng4Var.c.getValue());
        qpcVar.j(i, "app.notification.dialogs.show");
        qpcVar.j.c(Integer.valueOf(i));
        pk pkVar = (pk) ng4Var.b.getValue();
        eze ezeVar = new eze();
        ezeVar.c = str;
        pkVar.a(new gze(ezeVar));
        ng4Var.X.setValue(ng4Var.q());
        return jue.a;
    }
}
