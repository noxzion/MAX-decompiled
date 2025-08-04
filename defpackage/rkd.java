package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class rkd extends l5e implements i26 {
    public int X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ long Z = 100;
    public final /* synthetic */ u16 w0;
    public final /* synthetic */ hx6 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rkd(int i, okd okdVar, hx6 hx6Var, Continuation continuation) {
        super(2, continuation);
        this.Y = i;
        this.w0 = okdVar;
        this.x0 = hx6Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((rkd) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new rkd(this.Y, (okd) this.w0, this.x0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            long j = this.Y * this.Z;
            this.X = 1;
            if (ek8.q(j, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        this.w0.invoke(this.x0);
        return jue.a;
    }
}
