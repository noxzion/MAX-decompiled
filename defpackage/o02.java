package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class o02 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ p02 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o02(p02 p02Var, Continuation continuation) {
        super(2, continuation);
        this.Z = p02Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((o02) n((d5b) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        o02 o02Var = new o02(this.Z, continuation);
        o02Var.Y = obj;
        return o02Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            d5b d5bVar = (d5b) this.Y;
            this.X = 1;
            if (this.Z.h(d5bVar, this) == pu3Var) {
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
