package defpackage;

import android.content.ActivityNotFoundException;
import kotlin.coroutines.Continuation;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;
import one.me.settings.SettingsListScreen;

/* loaded from: classes2.dex */
public final class b8d extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ SettingsListScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b8d(SettingsListScreen settingsListScreen, Continuation continuation) {
        super(2, continuation);
        this.Y = settingsListScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((b8d) n((sg9) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        b8d b8dVar = new b8d(this.Y, continuation);
        b8dVar.X = obj;
        return b8dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        boolean z = sg9Var instanceof p8d;
        jue jueVar = jue.a;
        if (z) {
            w7d.c.P1().b(us8.j(((p8d) sg9Var).b, ":profile/edit?id=", "&type=contact"), null);
        } else if (sg9Var instanceof q8d) {
            w7d.c.P1().b(us8.j(((q8d) sg9Var).b, ":profile/avatars?id=", "&type=contact"), null);
        } else {
            boolean zF = hhd.f(sg9Var, m8d.b);
            SettingsListScreen settingsListScreen = this.Y;
            if (zF) {
                k77[] k77VarArr = SettingsListScreen.D0;
                settingsListScreen.getClass();
                k77[] k77VarArr2 = BottomSheetWidget.B0;
                jc3 jc3VarC = rf0.c(zaa.r, 6, null);
                jc3VarC.a(new kc3(yaa.d, new hge(zaa.u), 3, false));
                jc3VarC.a(new kc3(yaa.c, new hge(zaa.t), 3, false));
                jc3VarC.a(new kc3(yaa.b, new hge(zaa.s), 3, false));
                jc3VarC.a(new kc3(yaa.a, new hge(zaa.o), 2, false));
                ConfirmationBottomSheet confirmationBottomSheetE = jc3VarC.e();
                confirmationBottomSheetE.setTargetController(settingsListScreen);
                rr3 parentController = settingsListScreen;
                while (parentController.getParentController() != null) {
                    parentController = parentController.getParentController();
                }
                ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
                sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
                confirmationBottomSheetE.y0(settingsListScreen);
                if (sgcVarS != null) {
                    vgc vgcVar = new vgc(confirmationBottomSheetE, null, null, null, false, -1);
                    rf0.k(false, vgcVar, true, "BottomSheetWidget");
                    sgcVarS.G(vgcVar);
                }
            } else if (hhd.f(sg9Var, n8d.b)) {
                k77[] k77VarArr3 = SettingsListScreen.D0;
                ((qna) settingsListScreen.x0.getValue()).g(new jrf(settingsListScreen, 1));
            } else if (sg9Var instanceof o8d) {
                settingsListScreen.startActivityForResult(((o8d) sg9Var).b, 666);
            } else if (sg9Var instanceof r8d) {
                try {
                    settingsListScreen.startActivityForResult(((r8d) sg9Var).b, 333);
                    xg9.g((xg9) settingsListScreen.y0.getValue(), mnc.AVATAR_PICKER_CAMERA);
                } catch (ActivityNotFoundException unused) {
                    udd.s(settingsListScreen.getClass().getName(), "failed open camera", null);
                    settingsListScreen.p0().v();
                }
            } else if (hhd.f(sg9Var, s8d.b)) {
                w7d.c.P1().b(":media-picker/select/photo", null);
            } else if (sg9Var instanceof t8d) {
                t8d t8dVar = (t8d) sg9Var;
                CharSequence charSequenceA = t8dVar.b.a(settingsListScreen.getContext());
                if (charSequenceA == null) {
                    return jueVar;
                }
                hba hbaVar = (hba) settingsListScreen.w0.getValue();
                hbaVar.i(charSequenceA);
                Integer num = t8dVar.c;
                hbaVar.f(num != null ? new vba(num.intValue()) : wba.a);
                hbaVar.j();
            } else if (sg9Var instanceof a34) {
                w7d.c.R1((a34) sg9Var);
            }
        }
        return jueVar;
    }
}
