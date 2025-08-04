package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class mz1 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ pz1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mz1(pz1 pz1Var, Continuation continuation) {
        super(2, continuation);
        this.Y = pz1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        mz1 mz1Var = (mz1) n((g6b) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        mz1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        mz1 mz1Var = new mz1(this.Y, continuation);
        mz1Var.X = obj;
        return mz1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        taf.o(this.Y.w0, (g6b) this.X);
        return jue.a;
    }
}
