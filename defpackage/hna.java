package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class hna extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ mna Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hna(mna mnaVar, Continuation continuation) {
        super(2, continuation);
        this.Y = mnaVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        hna hnaVar = (hna) n((nna) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        hnaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        hna hnaVar = new hna(this.Y, continuation);
        hnaVar.X = obj;
        return hnaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        nna nnaVar = (nna) this.X;
        mna mnaVar = this.Y;
        mna.a(mnaVar, "contacts", mna.b(mnaVar, nnaVar));
        return jue.a;
    }
}
