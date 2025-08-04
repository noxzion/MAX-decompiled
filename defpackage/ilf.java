package defpackage;

import android.os.Bundle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;
import one.me.webapp.rootscreen.WebAppRootScreen;

/* loaded from: classes2.dex */
public final class ilf extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ WebAppRootScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ilf(Continuation continuation, WebAppRootScreen webAppRootScreen) {
        super(2, continuation);
        this.Y = webAppRootScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ilf ilfVar = (ilf) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ilfVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ilf ilfVar = new ilf(continuation, this.Y);
        ilfVar.X = obj;
        return ilfVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [rr3] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [rr3] */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        sgc sgcVarS;
        wx3.H(obj);
        cgf cgfVar = (cgf) this.X;
        k77[] k77VarArr = WebAppRootScreen.K0;
        WebAppRootScreen webAppRootScreen = this.Y;
        webAppRootScreen.getClass();
        if (cgfVar instanceof yff) {
            mif mifVar = webAppRootScreen.D0;
            if (mifVar != null) {
                yff yffVar = (yff) cgfVar;
                mifVar.c(yffVar.c, yffVar.a, yffVar.b);
            }
        } else {
            if (hhd.f(cgfVar, zff.a)) {
                lkf lkfVar = lkf.c;
                k77 k77Var = WebAppRootScreen.K0[1];
                long jLongValue = ((Number) webAppRootScreen.x0.a(webAppRootScreen)).longValue();
                lkfVar.P1().d();
                lkfVar.P1().b(":settings/webapp?bot_id=" + jLongValue, null);
            } else if (cgfVar instanceof agf) {
                Bundle bundleG = wn6.g(4, "dialog_id");
                k77[] k77VarArr2 = BottomSheetWidget.B0;
                agf agfVar = (agf) cgfVar;
                jc3 jc3VarA = a24.a(agfVar.a, bundleG, 4);
                jc3VarA.f(agfVar.b);
                jc3VarA.a.putInt("icon", phc.B);
                agfVar.c.forEach(new fh2(new hh2(1, jc3VarA, jc3.class, "addButton", "addButton([Lone/me/sdk/bottomsheet/ConfirmationBottomSheet$Button;)Lone/me/sdk/bottomsheet/ConfirmationBottomSheet$Builder;", 8, 14), 12));
                ConfirmationBottomSheet confirmationBottomSheetE = jc3VarA.e();
                confirmationBottomSheetE.setTargetController(webAppRootScreen);
                ?? parentController = webAppRootScreen;
                while (parentController.getParentController() != null) {
                    parentController = parentController.getParentController();
                }
                ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
                sgcVarS = ygcVar != null ? ygcVar.S() : null;
                confirmationBottomSheetE.y0(webAppRootScreen);
                if (sgcVarS != null) {
                    vgc vgcVar = new vgc(confirmationBottomSheetE, null, null, null, false, -1);
                    rf0.k(false, vgcVar, true, "BottomSheetWidget");
                    sgcVarS.G(vgcVar);
                }
            } else {
                if (!(cgfVar instanceof bgf)) {
                    throw new NoWhenBranchMatchedException();
                }
                Bundle bundleG2 = wn6.g(5, "dialog_id");
                k77[] k77VarArr3 = BottomSheetWidget.B0;
                bgf bgfVar = (bgf) cgfVar;
                jc3 jc3VarA2 = a24.a(bgfVar.a, bundleG2, 4);
                bgfVar.b.forEach(new fh2(new hh2(1, jc3VarA2, jc3.class, "addButton", "addButton([Lone/me/sdk/bottomsheet/ConfirmationBottomSheet$Button;)Lone/me/sdk/bottomsheet/ConfirmationBottomSheet$Builder;", 8, 15), 13));
                ConfirmationBottomSheet confirmationBottomSheetE2 = jc3VarA2.e();
                confirmationBottomSheetE2.setTargetController(webAppRootScreen);
                ?? parentController2 = webAppRootScreen;
                while (parentController2.getParentController() != null) {
                    parentController2 = parentController2.getParentController();
                }
                ygc ygcVar2 = parentController2 instanceof ygc ? (ygc) parentController2 : null;
                sgcVarS = ygcVar2 != null ? ygcVar2.S() : null;
                confirmationBottomSheetE2.y0(webAppRootScreen);
                if (sgcVarS != null) {
                    vgc vgcVar2 = new vgc(confirmationBottomSheetE2, null, null, null, false, -1);
                    rf0.k(false, vgcVar2, true, "BottomSheetWidget");
                    sgcVarS.G(vgcVar2);
                }
            }
        }
        return jue.a;
    }
}
