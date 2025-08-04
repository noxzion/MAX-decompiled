package defpackage;

import kotlin.coroutines.Continuation;
import one.me.settings.privacy.ui.pincode.ConfirmPinCodeScreen;

/* loaded from: classes2.dex */
public final class vb3 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ConfirmPinCodeScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb3(Continuation continuation, ConfirmPinCodeScreen confirmPinCodeScreen) {
        super(2, continuation);
        this.Y = confirmPinCodeScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        vb3 vb3Var = (vb3) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        vb3Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        vb3 vb3Var = new vb3(continuation, this.Y);
        vb3Var.X = obj;
        return vb3Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        String str = (String) this.X;
        hba hbaVar = new hba(this.Y);
        hbaVar.i(p0e.I(str));
        hbaVar.j();
        return jue.a;
    }
}
