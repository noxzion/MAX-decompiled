package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ue2 extends l5e implements i26 {
    public final /* synthetic */ gf2 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ue2(gf2 gf2Var, Continuation continuation) {
        super(2, continuation);
        this.X = gf2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ue2 ue2Var = (ue2) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ue2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ue2(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        gf2.s(this.X);
        return jue.a;
    }
}
