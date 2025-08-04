package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class p65 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ q65 Y;
    public final /* synthetic */ o65 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p65(q65 q65Var, Continuation continuation) {
        super(2, continuation);
        o65 o65Var = o65.a;
        this.Y = q65Var;
        this.Z = o65Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((p65) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new p65(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            hcd hcdVar = this.Y.b;
            this.X = 1;
            if (hcdVar.a(this.Z, this) == pu3Var) {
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
