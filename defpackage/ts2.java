package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ts2 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ bt2 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ts2(bt2 bt2Var, Continuation continuation) {
        super(2, continuation);
        this.Z = bt2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ts2) n((dp6) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ts2 ts2Var = new ts2(this.Z, continuation);
        ts2Var.Y = obj;
        return ts2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            dp6 dp6Var = (dp6) this.Y;
            grd grdVar = this.Z.I0;
            js2 js2Var = new js2(is2.c, "", dp6Var, hw4.a, false);
            this.X = 1;
            grdVar.m(null, js2Var);
            if (jueVar == pu3Var) {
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
