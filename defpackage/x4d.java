package defpackage;

import kotlin.coroutines.Continuation;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;
import one.me.settings.privacy.ui.SettingMediaScreen;

/* loaded from: classes2.dex */
public final class x4d extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ SettingMediaScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x4d(Continuation continuation, SettingMediaScreen settingMediaScreen) {
        super(2, continuation);
        this.Y = settingMediaScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        x4d x4dVar = (x4d) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        x4dVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        x4d x4dVar = new x4d(continuation, this.Y);
        x4dVar.X = obj;
        return x4dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        if (sg9Var instanceof l8d) {
            l8d l8dVar = (l8d) sg9Var;
            k77[] k77VarArr = SettingMediaScreen.Y;
            SettingMediaScreen settingMediaScreen = this.Y;
            settingMediaScreen.getClass();
            k77[] k77VarArr2 = BottomSheetWidget.B0;
            jc3 jc3VarA = a24.a(l8dVar.b, null, 4);
            for (k8d k8dVar : l8dVar.c) {
                boolean z = k8dVar.c;
                mge mgeVar = k8dVar.a;
                int i = k8dVar.b;
                if (z) {
                    jc3VarA.b(i, (hge) mgeVar);
                } else {
                    jc3VarA.d(i, (hge) mgeVar);
                }
            }
            ConfirmationBottomSheet confirmationBottomSheetE = jc3VarA.e();
            confirmationBottomSheetE.setTargetController(settingMediaScreen);
            rr3 parentController = settingMediaScreen;
            while (parentController.getParentController() != null) {
                parentController = parentController.getParentController();
            }
            ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
            sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
            confirmationBottomSheetE.y0(settingMediaScreen);
            if (sgcVarS != null) {
                vgc vgcVar = new vgc(confirmationBottomSheetE, null, null, null, false, -1);
                rf0.k(false, vgcVar, true, "BottomSheetWidget");
                sgcVarS.G(vgcVar);
            }
        } else if (sg9Var instanceof a34) {
            w4d.c.R1((a34) sg9Var);
        } else if (sg9Var instanceof j8d) {
            w4d.c.P1().b(":settings/caching", null);
        }
        return jue.a;
    }
}
