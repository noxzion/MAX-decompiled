package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class dt5 extends l5e implements i26 {
    public final /* synthetic */ ft5 X;
    public final /* synthetic */ String Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt5(ft5 ft5Var, String str, Continuation continuation) {
        super(2, continuation);
        this.X = ft5Var;
        this.Y = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        dt5 dt5Var = (dt5) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        dt5Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new dt5(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        hba hbaVar = (hba) this.X.Y.getValue();
        hbaVar.i(this.Y);
        hbaVar.f(new vba(phc.j));
        hbaVar.j();
        return jue.a;
    }
}
