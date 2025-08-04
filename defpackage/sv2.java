package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class sv2 extends l5e implements i26 {
    public final /* synthetic */ aw2 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sv2(aw2 aw2Var, Continuation continuation) {
        super(2, continuation);
        this.X = aw2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((sv2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new sv2(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        int i = aw2.Y;
        t52 t52VarL = this.X.l();
        t52VarL.getClass();
        return (i22) t52VarL.e0("create-saved-messages", new e52(t52VarL, 0));
    }
}
