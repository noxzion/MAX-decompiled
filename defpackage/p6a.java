package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class p6a extends l5e implements i26 {
    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        p6a p6aVar = (p6a) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        p6aVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new p6a(2, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        return jue.a;
    }
}
