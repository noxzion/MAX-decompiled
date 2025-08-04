package defpackage;

import kotlin.coroutines.Continuation;
import one.me.login.inputphone.InputPhoneScreen;

/* loaded from: classes2.dex */
public final class xx6 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ InputPhoneScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xx6(Continuation continuation, InputPhoneScreen inputPhoneScreen) {
        super(2, continuation);
        this.Y = inputPhoneScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        xx6 xx6Var = (xx6) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        xx6Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        xx6 xx6Var = new xx6(continuation, this.Y);
        xx6Var.X = obj;
        return xx6Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        boolean zBooleanValue = ((Boolean) this.X).booleanValue();
        k77[] k77VarArr = InputPhoneScreen.I0;
        this.Y.n0().setEnabled(zBooleanValue);
        return jue.a;
    }
}
