package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class xcb extends l5e implements i26 {
    public /* synthetic */ Object X;

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        xcb xcbVar = (xcb) n((sg9) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        xcbVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        xcb xcbVar = new xcb(2, continuation);
        xcbVar.X = obj;
        return xcbVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        if (hhd.f((sg9) this.X, v03.b)) {
            s8b.c.P1().d();
        }
        return jue.a;
    }
}
