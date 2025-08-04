package defpackage;

import android.view.View;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class om2 extends l5e implements i26 {
    public final /* synthetic */ nn2 X;
    public final /* synthetic */ View Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public om2(nn2 nn2Var, View view, Continuation continuation) {
        super(2, continuation);
        this.X = nn2Var;
        this.Y = view;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((om2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new om2(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        nn2 nn2Var = this.X;
        i22 i22Var = (i22) nn2Var.Z0.a.getValue();
        jue jueVar = jue.a;
        if (i22Var == null) {
            return jueVar;
        }
        boolean z = !i22Var.S((f03) nn2Var.z0.getValue());
        lg7 lg7VarC = hwf.c();
        if (nn2Var.w() && !i22Var.F()) {
            lg7VarC.add(new pq3(qhc.H0, new hge(rhc.M), new Integer(phc.m2), (Integer) null, 20));
        }
        boolean zJ = i22Var.J();
        o62 o62Var = i22Var.b;
        if ((zJ || o62Var.c != m62.c) && !i22Var.Q() && !i22Var.I()) {
            lg7VarC.add(new pq3(qhc.G0, new hge(rhc.L), new Integer(phc.O0), (Integer) null, 20));
        }
        if (!i22Var.P()) {
            lg7VarC.add(new pq3(z ? qhc.F0 : qhc.E0, new hge(rhc.K), new Integer(z ? phc.v1 : phc.u1), (Integer) null, 20));
            lg7VarC.add(new pq3(qhc.D0, new hge(rhc.j), new Integer(phc.c), (Integer) null, 20));
        }
        lg7 lg7VarA = hwf.a(lg7VarC);
        wia wiaVar = new wia("chat_server_id", new Long(o62Var.a));
        tf3 tf3VarK = i22Var.k();
        taf.o(nn2Var.c1, new cm2(lg7VarA, jjd.j(wiaVar, new wia("contact_id", tf3VarK != null ? new Long(tf3VarK.n()) : null)), this.Y));
        return jueVar;
    }
}
