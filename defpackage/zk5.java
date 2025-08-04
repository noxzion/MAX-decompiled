package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class zk5 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ pj5 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk5(pj5 pj5Var, Continuation continuation) {
        super(2, continuation);
        this.Z = pj5Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((zk5) n((d5b) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        zk5 zk5Var = new zk5(this.Z, continuation);
        zk5Var.Y = obj;
        return zk5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            wj5 wj5Var = new wj5((d5b) this.Y, 2);
            this.X = 1;
            if (this.Z.c(wj5Var, this) == pu3Var) {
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
