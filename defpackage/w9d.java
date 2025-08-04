package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class w9d extends l5e implements i26 {
    public /* synthetic */ Object X;

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        w9d w9dVar = (w9d) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        w9dVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        w9d w9dVar = new w9d(2, continuation);
        w9dVar.X = obj;
        return w9dVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        c9d.c.P1().b(":settings/privacy/pincode?mode=confirm&hash=".concat((String) this.X), null);
        return jue.a;
    }
}
