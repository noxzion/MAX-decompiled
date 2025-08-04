package defpackage;

import kotlin.coroutines.Continuation;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.settings.privacy.ui.ForgotPinCodeDialog;
import one.me.settings.privacy.ui.pincode.EnterPinCodeScreen;

/* loaded from: classes2.dex */
public final class gz4 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ EnterPinCodeScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz4(Continuation continuation, EnterPinCodeScreen enterPinCodeScreen) {
        super(2, continuation);
        this.Y = enterPinCodeScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        gz4 gz4Var = (gz4) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        gz4Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        gz4 gz4Var = new gz4(continuation, this.Y);
        gz4Var.X = obj;
        return gz4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k77[] k77VarArr = BottomSheetWidget.B0;
        ForgotPinCodeDialog forgotPinCodeDialog = new ForgotPinCodeDialog();
        EnterPinCodeScreen enterPinCodeScreen = this.Y;
        forgotPinCodeDialog.setTargetController(enterPinCodeScreen);
        rr3 parentController = enterPinCodeScreen;
        while (parentController.getParentController() != null) {
            parentController = parentController.getParentController();
        }
        ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
        sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
        forgotPinCodeDialog.y0(enterPinCodeScreen);
        if (sgcVarS != null) {
            vgc vgcVar = new vgc(forgotPinCodeDialog, null, null, null, false, -1);
            rf0.k(false, vgcVar, true, "forgot-pin");
            sgcVarS.G(vgcVar);
        }
        return jue.a;
    }
}
