package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class d86 extends l5e implements i26 {
    public bv2 X;
    public int Y;
    public final /* synthetic */ g86 Z;
    public final /* synthetic */ z63 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d86(g86 g86Var, a73 a73Var, Continuation continuation) {
        super(2, continuation);
        this.Z = g86Var;
        this.w0 = a73Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((d86) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new d86(this.Z, (a73) this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        bv2 bv2Var;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        if (i == 0) {
            wx3.H(obj);
            bv2Var = (bv2) this.Z.b.getValue();
            this.X = bv2Var;
            this.Y = 1;
            obj = ((a73) this.w0).awaitInternal(this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    wx3.H(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bv2Var = this.X;
            wx3.H(obj);
        }
        long jLongValue = ((Number) obj).longValue();
        this.X = null;
        this.Y = 2;
        obj = bv2Var.d(jLongValue, this);
        return obj == pu3Var ? pu3Var : obj;
    }
}
