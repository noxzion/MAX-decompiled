package defpackage;

import one.me.login.inputphone.InputPhoneScreen;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.phoneutils.SelectCountryBottomSheet;

/* loaded from: classes2.dex */
public final /* synthetic */ class ux6 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ InputPhoneScreen b;

    public /* synthetic */ ux6(InputPhoneScreen inputPhoneScreen, int i) {
        this.a = i;
        this.b = inputPhoneScreen;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.s16
    public final Object invoke() {
        InputPhoneScreen inputPhoneScreen = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = InputPhoneScreen.I0;
                return new sz6(inputPhoneScreen.getRouter());
            default:
                k77[] k77VarArr2 = InputPhoneScreen.I0;
                k77[] k77VarArr3 = BottomSheetWidget.B0;
                SelectCountryBottomSheet selectCountryBottomSheet = new SelectCountryBottomSheet(jjd.j(new wia("is_narnia_available", Boolean.FALSE)));
                selectCountryBottomSheet.setTargetController(inputPhoneScreen);
                rr3 parentController = inputPhoneScreen;
                while (parentController.getParentController() != null) {
                    parentController = parentController.getParentController();
                }
                ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
                sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
                selectCountryBottomSheet.y0(inputPhoneScreen);
                if (sgcVarS != null) {
                    vgc vgcVar = new vgc(selectCountryBottomSheet, null, null, null, false, -1);
                    rf0.k(false, vgcVar, true, "BottomSheetWidget");
                    sgcVarS.G(vgcVar);
                }
                return jue.a;
        }
    }
}
