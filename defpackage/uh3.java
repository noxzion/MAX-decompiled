package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class uh3 extends l5e implements i26 {
    public final /* synthetic */ yh3 X;
    public final /* synthetic */ String Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uh3(yh3 yh3Var, String str, Continuation continuation) {
        super(2, continuation);
        this.X = yh3Var;
        this.Y = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        uh3 uh3Var = (uh3) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        uh3Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new uh3(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        yh3 yh3Var = this.X;
        yh3Var.p.set(((gy9) ((pk) yh3Var.l.getValue())).I(2, 0L, null, null, null, null, null, this.Y));
        return jue.a;
    }
}
