package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class iua extends l5e implements i26 {
    public int X;
    public final /* synthetic */ kua Y;
    public final /* synthetic */ String Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iua(kua kuaVar, String str, Continuation continuation) {
        super(2, continuation);
        this.Y = kuaVar;
        this.Z = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((iua) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new iua(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            dl8 dl8Var = this.Y.o;
            this.X = 1;
            pk8 pk8Var = (pk8) dl8Var;
            pk8Var.getClass();
            Object objF = n1g.f(new jk8(pk8Var, this.Z, null), this);
            if (objF != pu3Var) {
                objF = jueVar;
            }
            if (objF == pu3Var) {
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
