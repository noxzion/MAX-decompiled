package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class vt2 extends l5e implements i26 {
    public final /* synthetic */ fu2 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vt2(fu2 fu2Var, Continuation continuation) {
        super(2, continuation);
        this.X = fu2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        vt2 vt2Var = (vt2) n((rj5) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        vt2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new vt2(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.X.b.b();
        return jue.a;
    }
}
