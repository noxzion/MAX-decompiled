package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class mk8 extends l5e implements i26 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ pk8 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk8(Object obj, Continuation continuation, pk8 pk8Var) {
        super(2, continuation);
        this.X = obj;
        this.Y = pk8Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((mk8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new mk8(this.X, continuation, this.Y);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        i22 i22Var = (i22) this.X;
        if (!i22Var.J()) {
            throw new IllegalArgumentException("Only dialogs are supported".toString());
        }
        tf3 tf3VarK = i22Var.k();
        if (tf3VarK != null) {
            return ((mta) this.Y.e.getValue()).a(tf3VarK, false);
        }
        throw new IllegalArgumentException("Dialog contact is not found".toString());
    }
}
