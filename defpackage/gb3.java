package defpackage;

import kotlin.coroutines.Continuation;
import one.me.login.confirm.ConfirmPhoneScreen;

/* loaded from: classes2.dex */
public final class gb3 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ConfirmPhoneScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb3(ConfirmPhoneScreen confirmPhoneScreen, Continuation continuation) {
        super(2, continuation);
        this.Y = confirmPhoneScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((gb3) n((String) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        gb3 gb3Var = new gb3(this.Y, continuation);
        gb3Var.X = obj;
        return gb3Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        String str = (String) this.X;
        k77[] k77VarArr = ConfirmPhoneScreen.G0;
        ConfirmPhoneScreen confirmPhoneScreen = this.Y;
        confirmPhoneScreen.getClass();
        g37 g37Var = (g37) confirmPhoneScreen.F0.T0(confirmPhoneScreen, ConfirmPhoneScreen.G0[7]);
        jue jueVar = jue.a;
        if ((g37Var != null && g37Var.isActive()) || confirmPhoneScreen.E0 != null) {
            return jueVar;
        }
        confirmPhoneScreen.r0(str);
        return jueVar;
    }
}
