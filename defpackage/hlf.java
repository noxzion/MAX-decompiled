package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.ValueCallback;
import java.util.Arrays;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;
import one.me.webapp.rootscreen.WebAppRootScreen;

/* loaded from: classes2.dex */
public final class hlf extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ WebAppRootScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hlf(Continuation continuation, WebAppRootScreen webAppRootScreen) {
        super(2, continuation);
        this.Y = webAppRootScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        hlf hlfVar = (hlf) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        hlfVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        hlf hlfVar = new hlf(continuation, this.Y);
        hlfVar.X = obj;
        return hlfVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [rr3] */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45, types: [rr3] */
    /* JADX WARN: Type inference failed for: r1v66 */
    /* JADX WARN: Type inference failed for: r1v67, types: [rr3] */
    /* JADX WARN: Type inference failed for: r1v74 */
    /* JADX WARN: Type inference failed for: r1v75 */
    /* JADX WARN: Type inference failed for: r1v76 */
    @Override // defpackage.bh0
    public final Object o(Object obj) throws Resources.NotFoundException {
        sgc sgcVarS;
        wx3.H(obj);
        wlf wlfVar = (wlf) this.X;
        k77[] k77VarArr = WebAppRootScreen.K0;
        WebAppRootScreen webAppRootScreen = this.Y;
        webAppRootScreen.getClass();
        if (wlfVar instanceof mlf) {
            mlf mlfVar = (mlf) wlfVar;
            webAppRootScreen.z0().loadUrl(mlfVar.a);
            webAppRootScreen.getArgs().putString("web_root_screen:url", mlfVar.a);
        } else {
            if (wlfVar instanceof qlf) {
                String str = ((qlf) wlfVar).a;
                Bundle bundleG = wn6.g(1, "dialog_id");
                String string = webAppRootScreen.getContext().getResources().getString(vub.web_app_root_close_dialog_subtitle, str);
                k77[] k77VarArr2 = BottomSheetWidget.B0;
                jc3 jc3VarC = rf0.c(vub.web_app_root_close_dialog_title, 4, bundleG);
                jc3VarC.f(new lge(string));
                jc3VarC.a(new kc3(1, new hge(vub.web_app_root_close_dialog_accept), 3, false));
                jc3VarC.a(new kc3(2, new hge(vub.web_app_root_close_dialog_decline), 2, false));
                ConfirmationBottomSheet confirmationBottomSheetE = jc3VarC.e();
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
            } else if (wlfVar instanceof klf) {
                webAppRootScreen.r0(true);
                webAppRootScreen.B0(((klf) wlfVar).a);
            } else if (wlfVar instanceof plf) {
                k77 k77Var = WebAppRootScreen.K0[8];
                vpf vpfVar = (vpf) webAppRootScreen.I0.getValue();
                plf plfVar = (plf) wlfVar;
                String str2 = plfVar.a;
                vpfVar.getClass();
                vpfVar.a.evaluateJavascript(String.format("\n            (() => {\n                WebApp.sendEvent(\"%s\", \"%s\");\n            })();\n        ", Arrays.copyOf(new Object[]{str2, p0e.P(plfVar.b, "\"", "\\\"")}, 2)), null);
            } else if (wlfVar instanceof tlf) {
                String str3 = ((tlf) wlfVar).a;
                Bundle bundleG2 = wn6.g(2, "dialog_id");
                String string2 = webAppRootScreen.getContext().getResources().getString(vub.web_app_root_phone_request_dialog_subtitle, str3);
                k77[] k77VarArr3 = BottomSheetWidget.B0;
                jc3 jc3VarC2 = rf0.c(vub.web_app_root_phone_request_dialog_title, 4, bundleG2);
                jc3VarC2.f(new lge(string2));
                jc3VarC2.a(new kc3(1, new hge(vub.web_app_root_phone_request_dialog_accept), 3, false));
                jc3VarC2.a(new kc3(2, new hge(vub.web_app_root_phone_request_dialog_decline), 2, false));
                ConfirmationBottomSheet confirmationBottomSheetE2 = jc3VarC2.e();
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
            } else if (wlfVar instanceof nlf) {
                String str4 = ((nlf) wlfVar).a;
                if (str4.length() != 0) {
                    try {
                        webAppRootScreen.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str4)));
                    } catch (ActivityNotFoundException e) {
                        e.getMessage();
                    }
                }
            } else if (wlfVar instanceof llf) {
                webAppRootScreen.B0(true);
                webAppRootScreen.s0();
                lkf.c.P1().b(":link-intercept", jjd.j(new wia("link", ((llf) wlfVar).a)));
            } else if (wlfVar instanceof ulf) {
                ulf ulfVar = (ulf) wlfVar;
                webAppRootScreen.G0.o1(webAppRootScreen, WebAppRootScreen.K0[6], xs7.E(webAppRootScreen.getViewLifecycleScope(), null, ru3.b, new jlf(ulfVar.a, webAppRootScreen, ulfVar.b, null), 1));
            } else if (wlfVar instanceof slf) {
                webAppRootScreen.startActivityForResult(((slf) wlfVar).a.createIntent(), 1013);
            } else if (wlfVar instanceof vlf) {
                String str5 = ((vlf) wlfVar).a;
                Uri[] uriArr = str5 != null ? new Uri[]{Uri.parse(str5)} : null;
                ValueCallback<Uri[]> filePathCallback = webAppRootScreen.z0().getFilePathCallback();
                if (filePathCallback != null) {
                    filePathCallback.onReceiveValue(uriArr);
                    webAppRootScreen.z0().setFilePathCallback(null);
                }
            } else if (wlfVar instanceof rlf) {
                String str6 = ((rlf) wlfVar).a;
                Bundle bundleG3 = wn6.g(3, "dialog_id");
                k77[] k77VarArr4 = BottomSheetWidget.B0;
                jc3 jc3VarC3 = rf0.c(vub.web_app_root_download_file_bottomsheet_title, 4, bundleG3);
                jc3VarC3.f(new jge(vub.web_app_root_download_file_bottomsheet_subtitle, cs.g0(new Object[]{str6})));
                jc3VarC3.a(new kc3(1, new hge(vub.web_app_root_download_file_bottomsheet_accept), 4, false));
                jc3VarC3.a(new kc3(2, new hge(vub.web_app_root_download_file_bottomsheet_decline), 2, false));
                ConfirmationBottomSheet confirmationBottomSheetE3 = jc3VarC3.e();
                confirmationBottomSheetE3.setTargetController(webAppRootScreen);
                ?? parentController3 = webAppRootScreen;
                while (parentController3.getParentController() != null) {
                    parentController3 = parentController3.getParentController();
                }
                ygc ygcVar3 = parentController3 instanceof ygc ? (ygc) parentController3 : null;
                sgcVarS = ygcVar3 != null ? ygcVar3.S() : null;
                confirmationBottomSheetE3.y0(webAppRootScreen);
                if (sgcVarS != null) {
                    vgc vgcVar3 = new vgc(confirmationBottomSheetE3, null, null, null, false, -1);
                    rf0.k(false, vgcVar3, true, "BottomSheetWidget");
                    sgcVarS.G(vgcVar3);
                }
            } else {
                if (!hhd.f(wlfVar, olf.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                webAppRootScreen.z0().reload();
            }
        }
        return jue.a;
    }
}
