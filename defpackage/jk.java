package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class jk extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ duf Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jk(duf dufVar, Continuation continuation) {
        super(2, continuation);
        this.Z = dufVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((jk) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        jk jkVar = new jk(this.Z, continuation);
        jkVar.Y = obj;
        return jkVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var = (ou3) this.Y;
            this.Y = ou3Var;
            duf dufVar = this.Z;
            this.X = 1;
            zv1 zv1Var = new zv1(1, urd.y(this));
            zv1Var.n();
            ((zr7) dufVar.b).mo16dispatch(ou3Var.getCoroutineContext(), new re(2, zv1Var));
            if (zv1Var.m() == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
