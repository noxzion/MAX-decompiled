package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class wec extends l5e implements i26 {
    public int X;
    public final /* synthetic */ zec Y;
    public final /* synthetic */ u16 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wec(zec zecVar, lxc lxcVar, Continuation continuation) {
        super(2, continuation);
        this.Y = zecVar;
        this.Z = lxcVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((wec) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new wec(this.Y, (lxc) this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            zec zecVar = this.Y;
            aec aecVarM = zecVar.b.m();
            k14 k14Var = new k14(zecVar, (lxc) this.Z, null, 2);
            this.X = 1;
            if (a24.m0(aecVarM, k14Var, this) == pu3Var) {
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
