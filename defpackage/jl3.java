package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class jl3 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ kl3 Y;
    public final /* synthetic */ long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jl3(kl3 kl3Var, long j, Continuation continuation) {
        super(2, continuation);
        this.Y = kl3Var;
        this.Z = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((jl3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new jl3(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            g5e g5eVar = (g5e) this.Y.z0.getValue();
            this.X = 1;
            if (g5eVar.a(this.Z, this) == pu3Var) {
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
