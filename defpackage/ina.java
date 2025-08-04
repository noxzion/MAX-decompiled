package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ina extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ mna Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ina(mna mnaVar, Continuation continuation) {
        super(2, continuation);
        this.Y = mnaVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ina inaVar = (ina) n((nna) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        inaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ina inaVar = new ina(this.Y, continuation);
        inaVar.X = obj;
        return inaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        nna nnaVar = (nna) this.X;
        mna mnaVar = this.Y;
        mna.a(mnaVar, "gallery", mna.b(mnaVar, nnaVar));
        return jue.a;
    }
}
