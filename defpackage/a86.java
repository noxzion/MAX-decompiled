package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class a86 extends l5e implements i26 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ Long Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a86(Object obj, Continuation continuation, Long l) {
        super(2, continuation);
        this.X = obj;
        this.Y = l;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((a86) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new a86(this.X, continuation, this.Y);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        vo8 vo8Var = ((xm8) this.X).a;
        return new p0d(new o0d(vo8Var.x0, vo8Var.b, this.Y.longValue()));
    }
}
