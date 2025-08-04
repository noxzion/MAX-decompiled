package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class tr0 extends l5e implements i26 {
    public final /* synthetic */ mw X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tr0(mw mwVar, Continuation continuation) {
        super(2, continuation);
        this.X = mwVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        tr0 tr0Var = (tr0) n((rj5) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        tr0Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new tr0(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ((AtomicBoolean) this.X.k).set(true);
        return jue.a;
    }
}
