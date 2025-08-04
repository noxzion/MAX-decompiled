package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class bb2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ j60 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb2(j60 j60Var, Continuation continuation) {
        super(2, continuation);
        this.Y = j60Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((bb2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new bb2(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            j60 j60Var = this.Y;
            bv2 bv2Var = (bv2) ((t97) j60Var.X).getValue();
            this.X = 1;
            obj = bv2Var.d(j60Var.a, this);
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
