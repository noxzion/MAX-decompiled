package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ef5 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ ff5 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ef5(ff5 ff5Var, Continuation continuation) {
        super(2, continuation);
        this.Y = ff5Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ef5) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ef5(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            hcd hcdVar = this.Y.b;
            cf5 cf5Var = cf5.a;
            this.X = 1;
            if (hcdVar.a(cf5Var, this) == pu3Var) {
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
