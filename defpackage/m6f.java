package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class m6f extends l5e implements i26 {
    public /* synthetic */ boolean X;

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((m6f) n(bool, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        m6f m6fVar = new m6f(2, continuation);
        m6fVar.X = ((Boolean) obj).booleanValue();
        return m6fVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        return Boolean.valueOf(this.X);
    }
}
