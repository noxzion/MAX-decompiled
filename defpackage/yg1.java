package defpackage;

import android.content.Context;
import android.content.Intent;
import one.me.calls.ui.ui.call.CallScreen;
import org.apache.http.protocol.HTTP;

/* loaded from: classes.dex */
public final class yg1 implements gk1 {
    public final /* synthetic */ CallScreen a;

    public yg1(CallScreen callScreen) {
        this.a = callScreen;
    }

    @Override // defpackage.qj1
    public final void c() {
        CallScreen callScreen = this.a;
        Context context = callScreen.getContext();
        String strW = at7.W(callScreen.z0().s().k);
        stf stfVar = new stf(context);
        stfVar.L(context.getString(ftb.call_link_share_dialog_share_link_description, strW));
        stfVar.c = context.getString(ftb.call_link_share_dialog_share_link_dialog_intent_title);
        ((Intent) stfVar.b).setType(HTTP.PLAIN_TEXT_TYPE);
        stfVar.M();
    }

    @Override // defpackage.qj1
    public final void d() {
        smc smcVar = CallScreen.T0;
        CallScreen callScreen = this.a;
        hhd.q(callScreen.getContext(), at7.W(callScreen.z0().s().k));
        if (hhd.y()) {
            String string = callScreen.getContext().getString(ftb.call_link_share_dialog_share_link_copy);
            hba hbaVar = new hba(callScreen);
            hbaVar.i(string);
            hbaVar.d(new bm1(3, null));
            hbaVar.c(new pba(0, 0, 3));
            hbaVar.j();
        }
    }

    @Override // defpackage.qj1
    public final void h() {
        smc smcVar = CallScreen.T0;
        this.a.z0().r();
    }

    @Override // defpackage.i91
    public final void j() {
        oc1.c.getClass();
    }

    @Override // defpackage.qj1
    public final void l() {
        smc smcVar = CallScreen.T0;
        aj1 aj1VarZ0 = this.a.z0();
        aj1VarZ0.getClass();
        taf.o(aj1VarZ0.Q0, new qh1(at7.W(aj1VarZ0.s().k)));
    }
}
