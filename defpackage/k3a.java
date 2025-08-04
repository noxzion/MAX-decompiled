package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class k3a extends l5e implements u16 {
    public int X;
    public final /* synthetic */ l3a Y;
    public final /* synthetic */ vo8 Z;
    public final /* synthetic */ i22 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3a(l3a l3aVar, vo8 vo8Var, i22 i22Var, Continuation continuation) {
        super(1, continuation);
        this.Y = l3aVar;
        this.Z = vo8Var;
        this.w0 = i22Var;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        return new k3a(this.Y, this.Z, this.w0, (Continuation) obj).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            k61 k61Var = new k61(this.Y, this.Z, this.w0, 5);
            this.X = 1;
            obj = udd.M(k61Var, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return obj;
    }
}
