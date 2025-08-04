package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class c5c extends l5e implements i26 {
    public final /* synthetic */ h5c X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5c(h5c h5cVar, Continuation continuation) {
        super(2, continuation);
        this.X = h5cVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        c5c c5cVar = (c5c) n((eoc) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        c5cVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new c5c(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        taf.o(this.X.y0, eh1.C);
        return jue.a;
    }
}
