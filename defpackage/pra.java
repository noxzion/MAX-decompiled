package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class pra extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ xra Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pra(xra xraVar, Continuation continuation) {
        super(2, continuation);
        this.Z = xraVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((pra) n((String) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        pra praVar = new pra(this.Z, continuation);
        praVar.Y = obj;
        return praVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        String str;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            String str2 = (String) this.Y;
            if (h0e.c0(str2)) {
                return new wia(str2, hw4.a);
            }
            this.Y = str2;
            this.X = 1;
            tra traVar = xra.J0;
            xra xraVar = this.Z;
            xraVar.getClass();
            zv1 zv1Var = new zv1(1, urd.y(this));
            zv1Var.n();
            xraVar.q().d();
            xraVar.q().h = new ydc(xraVar, str2, zv1Var, 12);
            xraVar.q().f(str2);
            zv1Var.d(new ty0(7, xraVar));
            Object objM = zv1Var.m();
            if (objM == pu3Var) {
                return pu3Var;
            }
            obj = objM;
            str = str2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.Y;
            wx3.H(obj);
        }
        return new wia(str, obj);
    }
}
