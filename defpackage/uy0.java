package defpackage;

import kotlin.coroutines.Continuation;
import one.me.calls.ui.bottomsheet.exit.RecordExitBottomSheet;
import one.me.calls.ui.ui.settings.CallAdminSettingsScreen;
import one.me.sdk.bottomsheet.BottomSheetWidget;

/* loaded from: classes.dex */
public final class uy0 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ CallAdminSettingsScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uy0(Continuation continuation, CallAdminSettingsScreen callAdminSettingsScreen) {
        super(2, continuation);
        this.Y = callAdminSettingsScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        uy0 uy0Var = (uy0) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        uy0Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        uy0 uy0Var = new uy0(continuation, this.Y);
        uy0Var.X = obj;
        return uy0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        int i = 1;
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        boolean z = sg9Var instanceof ph1;
        int i2 = 0;
        CallAdminSettingsScreen callAdminSettingsScreen = this.Y;
        if (z) {
            k77[] k77VarArr = BottomSheetWidget.B0;
            RecordExitBottomSheet recordExitBottomSheet = new RecordExitBottomSheet(y4c.b, Boolean.FALSE);
            recordExitBottomSheet.setTargetController(callAdminSettingsScreen);
            rr3 parentController = callAdminSettingsScreen;
            while (parentController.getParentController() != null) {
                parentController = parentController.getParentController();
            }
            ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
            sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
            recordExitBottomSheet.y0(callAdminSettingsScreen);
            if (sgcVarS != null) {
                vgc vgcVar = new vgc(recordExitBottomSheet, null, null, null, false, -1);
                rf0.k(false, vgcVar, true, "BottomSheetWidget");
                sgcVarS.G(vgcVar);
            }
        } else if (sg9Var instanceof uh1) {
            k77[] k77VarArr2 = CallAdminSettingsScreen.x0;
            ((oed) callAdminSettingsScreen.Y.getValue()).getClass();
            oed.b(fh1.a, new mz4((uh1) sg9Var, callAdminSettingsScreen, i2, i));
        }
        return jue.a;
    }
}
