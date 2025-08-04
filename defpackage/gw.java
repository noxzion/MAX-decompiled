package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class gw extends l5e implements i26 {
    public int X;
    public final /* synthetic */ t97 Y;
    public final /* synthetic */ mw Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gw(t97 t97Var, mw mwVar, Continuation continuation) {
        super(2, continuation);
        this.Y = t97Var;
        this.Z = mwVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((gw) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new gw(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            b29 b29Var = (b29) this.Y.getValue();
            mw mwVar = this.Z;
            long j = mwVar.a;
            long jH = ((lh6) mwVar.e).h();
            md4 md4Var = md4.DELAYED;
            this.X = 1;
            nec necVar = b29Var.a;
            Object objU = xs7.U(((n3a) necVar.c()).b(), new fec(md4Var, necVar, j, jH, null), this);
            if (objU != pu3Var) {
                objU = jueVar;
            }
            if (objU != pu3Var) {
                objU = jueVar;
            }
            if (objU == pu3Var) {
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
