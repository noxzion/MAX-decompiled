package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class p5f extends l5e implements i26 {
    public final /* synthetic */ u5f X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5f(u5f u5fVar, Continuation continuation) {
        super(2, continuation);
        this.X = u5fVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        p5f p5fVar = (p5f) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        p5fVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new p5f(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.X.d().a().pause();
        return jue.a;
    }
}
