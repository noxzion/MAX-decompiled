package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class p43 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ r43 Y;
    public final /* synthetic */ gv6 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p43(r43 r43Var, gv6 gv6Var, Continuation continuation) {
        super(2, continuation);
        this.Y = r43Var;
        this.Z = gv6Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((p43) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        p43 p43Var = new p43(this.Y, this.Z, continuation);
        p43Var.X = obj;
        return p43Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object kccVar;
        wx3.H(obj);
        r43 r43Var = this.Y;
        gv6 gv6Var = this.Z;
        try {
            sk7 sk7Var = (sk7) r43Var.d.getValue();
            long j = gv6Var.c;
            sk7Var.getClass();
            kccVar = (xm8) sk7.b(sk7Var, j, false, 26).e();
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        if (kccVar instanceof kcc) {
            return null;
        }
        return kccVar;
    }
}
