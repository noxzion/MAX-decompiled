package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class q78 extends l5e implements i26 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ xm8 Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ r78 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q78(Object obj, Continuation continuation, xm8 xm8Var, boolean z, r78 r78Var) {
        super(2, continuation);
        this.X = obj;
        this.Y = xm8Var;
        this.Z = z;
        this.w0 = r78Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((q78) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new q78(this.X, continuation, this.Y, this.Z, this.w0);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        o10 o10Var = (o10) this.X;
        long jHashCode = o10Var.q.hashCode();
        ej0 ej0Var = ej0.b;
        fj0 fj0Var = fj0.b;
        xm8 xm8Var = this.Y;
        String str = o10Var.q;
        n10 n10Var = o10Var.d;
        if (n10Var != null) {
            return new qh8(jHashCode, xm8Var.a.b, n10Var.a, mg5.r(vx3.t(n10Var.d, fj0Var, ej0Var)), 2, new Long(n10Var.c), str, this.Z, null, false);
        }
        r78 r78Var = this.w0;
        g10 g10Var = o10Var.n;
        a10 a10Var = o10Var.b;
        if (a10Var != null && a10Var.X) {
            return new qh8(jHashCode, xm8Var.a.b, a10Var.w0, mg5.r(vx3.t(a10Var.z0, fj0Var, ej0Var)), 3, null, str, this.Z, null, (r78Var.c.b(true) || g10Var.c()) ? false : true);
        }
        if (a10Var != null) {
            return new qh8(jHashCode, xm8Var.a.b, a10Var.w0, mg5.r(vx3.t(a10Var.a, fj0Var, ej0Var)), 1, null, str, this.Z, ((r10) r78Var.e.getValue()).c(o10Var, false), (r78Var.c.d() || g10Var.c()) ? false : true);
        }
        throw new IllegalStateException((r78Var.getClass().getName() + ": Unknown type in PhotoVideoAttach with messageId = " + xm8Var.a.b).toString());
    }
}
