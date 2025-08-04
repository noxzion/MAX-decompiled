package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class zq9 extends l5e implements o26 {
    public final /* synthetic */ cr9 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zq9(cr9 cr9Var, Continuation continuation) {
        super(5, continuation);
        this.X = cr9Var;
    }

    @Override // defpackage.o26
    public final Object m(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        ((Boolean) obj3).getClass();
        ((Number) obj4).intValue();
        return new zq9(this.X, (Continuation) obj5).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k77[] k77VarArr = cr9.G0;
        cr9 cr9Var = this.X;
        cr9Var.getClass();
        lg7 lg7VarC = hwf.c();
        boolean z = ((kp) cr9Var.q()).g.getLong("app.notification.dontDisturbUntil", 0L) == 0;
        hge hgeVarR = cr9.r(((qpc) cr9Var.q()).o());
        hge hgeVarR2 = cr9.r(((qpc) cr9Var.q()).n());
        boolean z2 = ((kp) cr9Var.q()).g.getBoolean("app.notification.show.text", true);
        lg7VarC.add(new o7d(q7a.m, 0, new hge(r7a.j), null, null, null, new z6d(z, true), null, null, 0, null, 1976));
        if (z) {
            lg7VarC.add(new o7d(q7a.k, 1, new hge(r7a.h), null, null, null, new x6d(hgeVarR, null), null, null, 0, null, 1976));
            lg7VarC.add(new o7d(q7a.d, 1, new hge(r7a.c), null, null, null, new x6d(hgeVarR2, null), null, null, 0, null, 1976));
            long j = q7a.s;
            hge hgeVar = new hge(r7a.n);
            w6d w6dVar = w6d.a;
            lg7VarC.add(new o7d(j, 1, hgeVar, null, null, null, w6dVar, null, null, 0, null, 1976));
            lg7VarC.add(new o7d(q7a.w, 0, new hge(r7a.q), null, null, null, new z6d(z2, true), null, null, 0, null, 1976));
            lg7VarC.add(new o7d(q7a.o, 2, new hge(r7a.l), null, new hge(r7a.k), null, w6dVar, null, null, 0, null, 1832));
        }
        return hwf.a(lg7VarC);
    }
}
