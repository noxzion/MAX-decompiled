package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class n9d extends l5e implements i26 {
    public int X;
    public final /* synthetic */ t9d Y;
    public final /* synthetic */ boolean Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n9d(t9d t9dVar, boolean z, Continuation continuation) {
        super(2, continuation);
        this.Y = t9dVar;
        this.Z = z;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((n9d) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new n9d(this.Y, this.Z, continuation);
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
            boolean z = ((kp) t9dVar.s()).g.getBoolean("app.privacy.online.show", true);
            boolean z2 = this.Z;
            if (z == z2) {
                return jueVar;
            }
            ((kp) t9dVar.s()).i("app.privacy.online.show", z2);
            pk pkVarR = t9dVar.r();
            eze ezeVar = new eze();
            ezeVar.h = Boolean.valueOf(!z2);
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
