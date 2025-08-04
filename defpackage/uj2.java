package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class uj2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ dk2 Y;
    public final /* synthetic */ i22 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj2(dk2 dk2Var, i22 i22Var, Continuation continuation) {
        super(2, continuation);
        this.Y = dk2Var;
        this.Z = i22Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((uj2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new uj2(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            r59 r59Var = (r59) ((t97) this.Y.n.getValue()).getValue();
            this.X = 1;
            if (r59Var.o(this.Z, this) == pu3Var) {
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
