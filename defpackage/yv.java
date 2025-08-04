package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class yv extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ pj5 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yv(q02 q02Var, Continuation continuation) {
        super(2, continuation);
        this.Z = q02Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((yv) n((rj5) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        yv yvVar = new yv((q02) this.Z, continuation);
        yvVar.Y = obj;
        return yvVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            tv tvVar = new tv((rj5) this.Y, 3);
            this.X = 1;
            if (this.Z.c(tvVar, this) == pu3Var) {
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
