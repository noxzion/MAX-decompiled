package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class mv5 extends l5e implements i26 {
    public final /* synthetic */ pv5 X;
    public final /* synthetic */ StringBuilder Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mv5(pv5 pv5Var, StringBuilder sb, Continuation continuation) {
        super(2, continuation);
        this.X = pv5Var;
        this.Y = sb;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((mv5) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new mv5(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        hba hbaVar = (hba) this.X.k.getValue();
        hbaVar.i(this.Y);
        return hbaVar.j();
    }
}
