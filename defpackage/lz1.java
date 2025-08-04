package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class lz1 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ pz1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lz1(pz1 pz1Var, Continuation continuation) {
        super(2, continuation);
        this.Y = pz1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        lz1 lz1Var = (lz1) n((sg9) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        lz1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        lz1 lz1Var = new lz1(this.Y, continuation);
        lz1Var.X = obj;
        return lz1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        taf.o(this.Y.Z, (sg9) this.X);
        return jue.a;
    }
}
