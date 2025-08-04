package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class l76 extends l5e implements i26 {
    public /* synthetic */ Object X;

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((l76) n((tf3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        l76 l76Var = new l76(2, continuation);
        l76Var.X = obj;
        return l76Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        tf3 tf3Var = (tf3) this.X;
        return Boolean.valueOf((tf3Var == null || tf3Var.w()) ? false : true);
    }
}
