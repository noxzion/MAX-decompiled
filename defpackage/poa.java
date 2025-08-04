package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class poa extends l5e implements i26 {
    public int X;
    public final /* synthetic */ voa Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public poa(voa voaVar, Continuation continuation) {
        super(2, continuation);
        this.Y = voaVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((poa) n(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new poa(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            this.X = 1;
            voa voaVar = this.Y;
            voaVar.getClass();
            Object objF = n1g.f(new qoa(voaVar, null), this);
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
