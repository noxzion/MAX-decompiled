package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class r9d extends l5e implements i26 {
    public int X;
    public final /* synthetic */ t9d Y;
    public final /* synthetic */ int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r9d(t9d t9dVar, int i, Continuation continuation) {
        super(2, continuation);
        this.Y = t9dVar;
        this.Z = i;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((r9d) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new r9d(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            k77[] k77VarArr = t9d.Q0;
            t9d t9dVar = this.Y;
            int iD = sxe.d(((kp) t9dVar.s()).g.getString("app.privacy.incoming.call", "ALL"));
            int i2 = this.Z;
            if (iD == i2) {
                return jueVar;
            }
            ((kp) t9dVar.s()).l("app.privacy.incoming.call", sxe.k(i2));
            pk pkVarR = t9dVar.r();
            eze ezeVar = new eze();
            ezeVar.p = i2;
            pkVarR.a(new gze(ezeVar));
            this.X = 1;
            if (t9d.q(t9dVar, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
