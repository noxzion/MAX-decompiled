package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ibb extends l5e implements i26 {
    public int X;
    public final /* synthetic */ ubb Y;
    public final /* synthetic */ i22 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ibb(ubb ubbVar, i22 i22Var, Continuation continuation) {
        super(2, continuation);
        this.Y = ubbVar;
        this.Z = i22Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ibb) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ibb(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        ubb ubbVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            if (((ed3) ubbVar.Z.getValue()).f()) {
                pk pkVar = (pk) ubbVar.X.getValue();
                i22 i22Var = this.Z;
                ubbVar.B0.set(((gy9) pkVar).l(i22Var.a, i22Var.b.a, 0, null, true, null));
                return jueVar;
            }
            this.X = 1;
            if (ek8.q(500L, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    wx3.H(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        hcd hcdVar = ubbVar.Y;
        aw3 aw3Var = aw3.a;
        this.X = 2;
        return hcdVar.a(aw3Var, this) == pu3Var ? pu3Var : jueVar;
    }
}
