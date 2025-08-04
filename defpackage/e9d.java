package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;
import one.me.settings.privacy.ui.ChangeDisabledDialog;
import one.me.settings.privacy.ui.SettingsPrivacyScreen;
import one.me.settings.privacy.ui.pincode.EnterPinCodeScreen;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

/* loaded from: classes2.dex */
public final class e9d extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ SettingsPrivacyScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e9d(Continuation continuation, SettingsPrivacyScreen settingsPrivacyScreen) {
        super(2, continuation);
        this.Y = settingsPrivacyScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        e9d e9dVar = (e9d) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        e9dVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        e9d e9dVar = new e9d(continuation, this.Y);
        e9dVar.X = obj;
        return e9dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21, types: [rr3] */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [rr3] */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        sgc sgcVarS;
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        boolean z = sg9Var instanceof v5d;
        SettingsPrivacyScreen settingsPrivacyScreen = this.Y;
        if (z) {
            v5d v5dVar = (v5d) sg9Var;
            k77[] k77VarArr = SettingsPrivacyScreen.Z;
            settingsPrivacyScreen.getClass();
            k77[] k77VarArr2 = BottomSheetWidget.B0;
            mge mgeVar = v5dVar.b;
            Bundle bundle = new Bundle();
            bundle.putParcelable("title", mgeVar);
            bundle.putBundle(ApiProtocol.PARAM_PAYLOAD, null);
            mnc mncVar = v5dVar.d;
            if (mncVar != null) {
                bundle.putString("stat_screen", mncVar.name());
            }
            for (u5d u5dVar : v5dVar.c) {
                boolean z2 = u5dVar.c;
                mge mgeVar2 = u5dVar.a;
                int i = u5dVar.b;
                if (z2) {
                    ArrayList<? extends Parcelable> parcelableArrayList = bundle.getParcelableArrayList("buttons");
                    if (parcelableArrayList == null) {
                        parcelableArrayList = new ArrayList<>();
                    }
                    parcelableArrayList.add(new kc3(i, mgeVar2, 1, false));
                    bundle.putParcelableArrayList("buttons", parcelableArrayList);
                } else {
                    ArrayList<? extends Parcelable> parcelableArrayList2 = bundle.getParcelableArrayList("buttons");
                    if (parcelableArrayList2 == null) {
                        parcelableArrayList2 = new ArrayList<>();
                    }
                    parcelableArrayList2.add(new kc3(i, mgeVar2, 3, false));
                    bundle.putParcelableArrayList("buttons", parcelableArrayList2);
                }
            }
            ConfirmationBottomSheet confirmationBottomSheet = new ConfirmationBottomSheet(bundle);
            confirmationBottomSheet.setTargetController(settingsPrivacyScreen);
            ?? parentController = settingsPrivacyScreen;
            while (parentController.getParentController() != null) {
                parentController = parentController.getParentController();
            }
            ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
            sgcVarS = ygcVar != null ? ygcVar.S() : null;
            confirmationBottomSheet.y0(settingsPrivacyScreen);
            if (sgcVarS != null) {
                vgc vgcVar = new vgc(confirmationBottomSheet, null, null, null, false, -1);
                rf0.k(false, vgcVar, true, "BottomSheetWidget");
                sgcVarS.G(vgcVar);
            }
        } else if (sg9Var instanceof a34) {
            c9d.c.R1((a34) sg9Var);
        } else if (sg9Var instanceof w5d) {
            hba hbaVar = new hba(settingsPrivacyScreen);
            hbaVar.h(((w5d) sg9Var).b);
            hbaVar.j();
        } else if (sg9Var instanceof t5d) {
            EnterPinCodeScreen enterPinCodeScreen = new EnterPinCodeScreen();
            enterPinCodeScreen.setTargetController(settingsPrivacyScreen);
            settingsPrivacyScreen.getRouter().G(n06.f(enterPinCodeScreen, new j1f(), new j1f()));
        } else if (sg9Var instanceof s5d) {
            k77[] k77VarArr3 = BottomSheetWidget.B0;
            ChangeDisabledDialog changeDisabledDialog = new ChangeDisabledDialog();
            changeDisabledDialog.setTargetController(settingsPrivacyScreen);
            ?? parentController2 = settingsPrivacyScreen;
            while (parentController2.getParentController() != null) {
                parentController2 = parentController2.getParentController();
            }
            ygc ygcVar2 = parentController2 instanceof ygc ? (ygc) parentController2 : null;
            sgcVarS = ygcVar2 != null ? ygcVar2.S() : null;
            changeDisabledDialog.y0(settingsPrivacyScreen);
            if (sgcVarS != null) {
                vgc vgcVar2 = new vgc(changeDisabledDialog, null, null, null, false, -1);
                rf0.k(false, vgcVar2, true, "change-disabled");
                sgcVarS.G(vgcVar2);
            }
        }
        k77[] k77VarArr4 = SettingsPrivacyScreen.Z;
        settingsPrivacyScreen.l0().N0.f();
        return jue.a;
    }
}
