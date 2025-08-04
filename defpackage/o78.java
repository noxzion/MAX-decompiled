package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class o78 extends l5e implements i26 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ xm8 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o78(Object obj, Continuation continuation, xm8 xm8Var) {
        super(2, continuation);
        this.X = obj;
        this.Y = xm8Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((o78) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new o78(this.X, continuation, this.Y);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        o10 o10Var = (o10) this.X;
        if ((o10Var != null ? o10Var.g : null) == null) {
            return null;
        }
        long jHashCode = o10Var.q.hashCode();
        long j = this.Y.a.b;
        f10 f10Var = o10Var.g;
        return new ph8(jHashCode, j, f10Var.a, ez3.b0(o10Var), f10Var.c, f10Var.d, f10Var.b);
    }
}
