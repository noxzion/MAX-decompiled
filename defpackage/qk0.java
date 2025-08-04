package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class qk0 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ vk0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qk0(Object obj, Continuation continuation, vk0 vk0Var) {
        super(2, continuation);
        this.Y = obj;
        this.Z = vk0Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((qk0) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new qk0(this.Y, continuation, this.Z);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            long jLongValue = ((Number) this.Y).longValue();
            ap3 ap3Var = (ap3) this.Z.e.getValue();
            this.X = 1;
            obj = ap3Var.b(jLongValue, this);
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
