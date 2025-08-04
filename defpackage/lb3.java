package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class lb3 extends l5e implements i26 {
    public /* synthetic */ boolean X;

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((lb3) n(bool, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        lb3 lb3Var = new lb3(2, continuation);
        lb3Var.X = ((Boolean) obj).booleanValue();
        return lb3Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        return Boolean.valueOf(this.X);
    }
}
