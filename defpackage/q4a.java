package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class q4a extends l5e implements i26 {
    public int X;
    public final /* synthetic */ t97 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4a(t97 t97Var, Continuation continuation) {
        super(2, continuation);
        this.Y = t97Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((q4a) n(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new q4a(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            i6a i6aVar = (i6a) this.Y.getValue();
            this.X = 1;
            if (i6aVar.k(this) == pu3Var) {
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
