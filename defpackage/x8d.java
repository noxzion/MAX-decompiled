package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class x8d extends l5e implements i26 {
    public int X;
    public final /* synthetic */ w4 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x8d(w4 w4Var, Continuation continuation) {
        super(2, continuation);
        this.Y = w4Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((x8d) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new x8d(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            tve tveVar = (tve) this.Y.c(tve.class);
            this.X = 1;
            if (tveVar.a(false, this) == pu3Var) {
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
