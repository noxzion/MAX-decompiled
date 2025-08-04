package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class km5 extends l5e implements i26 {
    public /* synthetic */ int X;

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((km5) n(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        km5 km5Var = new km5(2, continuation);
        km5Var.X = ((Number) obj).intValue();
        return km5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        return Boolean.valueOf(this.X > 0);
    }
}
