package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class x9d extends l5e implements i26 {
    public final /* synthetic */ String X;
    public final /* synthetic */ y9d Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x9d(String str, y9d y9dVar, Continuation continuation) {
        super(2, continuation);
        this.X = str;
        this.Y = y9dVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        x9d x9dVar = (x9d) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        x9dVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new x9d(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        r7e r7eVar = dy4.a;
        taf.o(this.Y.X, dy4.a(this.X));
        return jue.a;
    }
}
