package defpackage;

import java.util.ArrayList;
import one.me.calls.ui.ui.call.CallScreen;

/* loaded from: classes.dex */
public final class og1 implements vr3 {
    public final /* synthetic */ CallScreen a;

    public og1(CallScreen callScreen) {
        this.a = callScreen;
    }

    @Override // defpackage.vr3
    public final void a(rr3 rr3Var, rr3 rr3Var2, boolean z) {
        smc smcVar = CallScreen.T0;
        CallScreen callScreen = this.a;
        callScreen.v0().getClass();
        wia wiaVar = oed.b;
        if ((wiaVar != null ? (fh1) wiaVar.a : null) == fh1.c && z) {
            callScreen.v0().getClass();
            oed.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.vr3
    public final void b(rr3 rr3Var, rr3 rr3Var2, boolean z) {
        grd grdVar;
        Object value;
        CallScreen callScreen = this.a;
        if (!z && rr3Var == null) {
            smc smcVar = CallScreen.T0;
            if (callScreen.z0().K0.a.getValue() == vye.a) {
                oed oedVarV0 = callScreen.v0();
                int iB = callScreen.u0().k.b();
                vz0 vz0Var = new vz0(0, callScreen.z0(), aj1.class, "hideVpnSnackbar", "hideVpnSnackbar()V", 0, 3);
                oedVarV0.getClass();
                oed.b(fh1.c, new mz4(callScreen, iB, vz0Var, 3));
            }
        }
        smc smcVar2 = CallScreen.T0;
        aj1 aj1VarZ0 = callScreen.z0();
        rr3 parentController = callScreen;
        while (parentController.getParentController() != null) {
            parentController = parentController.getParentController();
        }
        ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
        sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
        ArrayList arrayListE = sgcVarS != null ? sgcVarS.e() : null;
        boolean z2 = true ^ (arrayListE == null || arrayListE.isEmpty());
        do {
            grdVar = aj1VarZ0.M0;
            value = grdVar.getValue();
            ((Boolean) value).getClass();
        } while (!grdVar.b(value, Boolean.valueOf(z2)));
    }
}
