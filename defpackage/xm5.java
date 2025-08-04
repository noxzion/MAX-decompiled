package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class xm5 extends l5e implements i26 {
    public final /* synthetic */ yh7 X;
    public final /* synthetic */ cw9 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xm5(yh7 yh7Var, cw9 cw9Var, Continuation continuation) {
        super(2, continuation);
        this.X = yh7Var;
        this.Y = cw9Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        xm5 xm5Var = (xm5) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        xm5Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new xm5(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.X.j(this.Y);
        return jue.a;
    }
}
