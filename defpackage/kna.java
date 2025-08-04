package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class kna extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ mna Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kna(mna mnaVar, Continuation continuation) {
        super(2, continuation);
        this.Y = mnaVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        kna knaVar = (kna) n((nna) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        knaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        kna knaVar = new kna(this.Y, continuation);
        knaVar.X = obj;
        return knaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        nna nnaVar = (nna) this.X;
        mna mnaVar = this.Y;
        mna.a(mnaVar, "microphone", mna.b(mnaVar, nnaVar));
        return jue.a;
    }
}
