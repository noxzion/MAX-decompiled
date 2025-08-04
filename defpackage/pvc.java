package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class pvc extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ pj5 Z;
    public final /* synthetic */ qvc w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pvc(mvc mvcVar, Continuation continuation, qvc qvcVar) {
        super(2, continuation);
        this.Z = mvcVar;
        this.w0 = qvcVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((pvc) n((rj5) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        pvc pvcVar = new pvc((mvc) this.Z, continuation, this.w0);
        pvcVar.Y = obj;
        return pvcVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            h42 h42Var = new h42((rj5) this.Y, this.w0, 10);
            this.X = 1;
            if (this.Z.c(h42Var, this) == pu3Var) {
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
