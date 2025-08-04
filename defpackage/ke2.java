package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ke2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ gf2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ke2(gf2 gf2Var, Continuation continuation) {
        super(2, continuation);
        this.Y = gf2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ke2 ke2Var = (ke2) n((s78) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ke2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ke2 ke2Var = new ke2(this.Y, continuation);
        ke2Var.X = obj;
        return ke2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.Y.F0.updateAndGet(new zx0(6, (s78) this.X));
        return jue.a;
    }
}
