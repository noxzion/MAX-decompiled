package defpackage;

import kotlin.coroutines.Continuation;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;
import one.me.settings.privacy.ui.blacklist.SettingsBlacklistScreen;

/* loaded from: classes2.dex */
public final class e6d extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ SettingsBlacklistScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6d(Continuation continuation, SettingsBlacklistScreen settingsBlacklistScreen) {
        super(2, continuation);
        this.Y = settingsBlacklistScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        e6d e6dVar = (e6d) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        e6dVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        e6d e6dVar = new e6d(continuation, this.Y);
        e6dVar.X = obj;
        return e6dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        if (sg9Var instanceof a34) {
            c9d.c.R1((a34) sg9Var);
        } else {
            boolean z = sg9Var instanceof v5d;
            SettingsBlacklistScreen settingsBlacklistScreen = this.Y;
            if (z) {
                v5d v5dVar = (v5d) sg9Var;
                k77[] k77VarArr = SettingsBlacklistScreen.Z;
                settingsBlacklistScreen.getClass();
                k77[] k77VarArr2 = BottomSheetWidget.B0;
                jc3 jc3VarA = a24.a(v5dVar.b, v5dVar.e, 4);
                for (u5d u5dVar : v5dVar.c) {
                    boolean z2 = u5dVar.c;
                    mge mgeVar = u5dVar.a;
                    int i = u5dVar.b;
                    if (z2) {
                        jc3VarA.d(i, (hge) mgeVar);
                    } else {
                        jc3VarA.c(i, (hge) mgeVar);
                    }
                }
                ConfirmationBottomSheet confirmationBottomSheetE = jc3VarA.e();
                confirmationBottomSheetE.setTargetController(settingsBlacklistScreen);
                rr3 parentController = settingsBlacklistScreen;
                while (parentController.getParentController() != null) {
                    parentController = parentController.getParentController();
                }
                ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
                sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
                confirmationBottomSheetE.y0(settingsBlacklistScreen);
                if (sgcVarS != null) {
                    vgc vgcVar = new vgc(confirmationBottomSheetE, null, null, null, false, -1);
                    rf0.k(false, vgcVar, true, "BottomSheetWidget");
                    sgcVarS.G(vgcVar);
                }
            } else if (sg9Var instanceof w5d) {
                hba hbaVar = new hba(settingsBlacklistScreen);
                hbaVar.h(((w5d) sg9Var).b);
                hbaVar.j();
            } else if (sg9Var instanceof x5d) {
                hba hbaVar2 = new hba(settingsBlacklistScreen);
                hbaVar2.f(new vba(uaa.b));
                hbaVar2.h(((x5d) sg9Var).b);
                hbaVar2.j();
            }
        }
        return jue.a;
    }
}
