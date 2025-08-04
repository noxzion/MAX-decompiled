package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class mi8 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ long Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mi8(long j, Continuation continuation) {
        super(2, continuation);
        this.Y = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((mi8) n((tf3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        mi8 mi8Var = new mi8(this.Y, continuation);
        mi8Var.X = obj;
        return mi8Var;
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
