package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class v71 extends l5e implements i26 {
    public /* synthetic */ Object X;

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((v71) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        v71 v71Var = new v71(2, continuation);
        v71Var.X = obj;
        return v71Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        return xs7.E((ou3) this.X, null, null, new u71(2, null), 3);
    }
}
