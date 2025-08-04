package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class xta extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ long Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xta(long j, Continuation continuation) {
        super(2, continuation);
        this.Y = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((xta) n((tf3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        xta xtaVar = new xta(this.Y, continuation);
        xtaVar.X = obj;
        return xtaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        tf3 tf3Var = (tf3) this.X;
        long jN = tf3Var.n();
        String strD = tf3Var.d();
        String str = strD == null ? "" : strD;
        String strP = tf3Var.p(fj0.a);
        return new kta(this.Y, jN, tf3Var.m(), str, strP == null ? "" : strP);
    }
}
