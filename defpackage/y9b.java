package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class y9b extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ hab Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y9b(hab habVar, Continuation continuation) {
        super(2, continuation);
        this.Y = habVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        y9b y9bVar = (y9b) n((sg9) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        y9bVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        y9b y9bVar = new y9b(this.Y, continuation);
        y9bVar.X = obj;
        return y9bVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        taf.o(this.Y.A0, (sg9) this.X);
        return jue.a;
    }
}
