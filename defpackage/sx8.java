package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class sx8 extends l5e implements i26 {
    public final /* synthetic */ zz8 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sx8(zz8 zz8Var, Continuation continuation) {
        super(2, continuation);
        this.X = zz8Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        sx8 sx8Var = (sx8) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        sx8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new sx8(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        lz lzVar = this.X.E0;
        qod qodVarN = ez3.N(new ck5(new ik5(lzVar.a.c, 2), new kz(lzVar, null), 5), lzVar.c);
        lzVar.d.o1(lzVar, lz.f[0], qodVarN);
        return jue.a;
    }
}
