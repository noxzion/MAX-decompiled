package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class j85 extends l5e implements i26 {
    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((j85) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new j85(2, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        return Boolean.valueOf(((zy9) spf.a.getAccessor().c(zy9.class)).d());
    }
}
