package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class jka extends l5e implements i26 {
    public final /* synthetic */ oka X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jka(oka okaVar, Continuation continuation) {
        super(2, continuation);
        this.X = okaVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        jka jkaVar = (jka) n(bool, (Continuation) obj2);
        jue jueVar = jue.a;
        jkaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new jka(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.X.d();
        return jue.a;
    }
}
