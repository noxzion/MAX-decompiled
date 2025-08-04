package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class y43 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ a53 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y43(a53 a53Var, Continuation continuation) {
        super(2, continuation);
        this.Y = a53Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((y43) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new y43(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            this.X = 1;
            if (a53.b(this.Y, this) == pu3Var) {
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
