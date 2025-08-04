package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class j19 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ k19 Y;
    public final /* synthetic */ i19 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j19(k19 k19Var, i19 i19Var, Continuation continuation) {
        super(2, continuation);
        this.Y = k19Var;
        this.Z = i19Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((j19) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new j19(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            hcd hcdVar = this.Y.a;
            this.X = 1;
            if (hcdVar.a(this.Z, this) == pu3Var) {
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
