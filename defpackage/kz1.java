package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class kz1 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ pz1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kz1(pz1 pz1Var, Continuation continuation) {
        super(2, continuation);
        this.Y = pz1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        kz1 kz1Var = (kz1) n((cz1) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        kz1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        kz1 kz1Var = new kz1(this.Y, continuation);
        kz1Var.X = obj;
        return kz1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        cz1 cz1Var = (cz1) this.X;
        pz1 pz1Var = this.Y;
        pz1Var.X.setValue(cz1Var.a);
        pz1Var.c.setValue(cz1Var.b);
        return jue.a;
    }
}
