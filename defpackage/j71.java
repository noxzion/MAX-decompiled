package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import one.me.calls.ui.ui.incoming.CallIncomingScreen;

/* loaded from: classes.dex */
public final class j71 extends FrameLayout implements bi1 {
    public final /* synthetic */ CallIncomingScreen a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j71(CallIncomingScreen callIncomingScreen, Context context) {
        super(context);
        this.a = callIncomingScreen;
        setId(uob.call_screen_incoming_container_id);
        setBackgroundColor(-15263716);
        gm1 gm1Var = new gm1(getContext(), null);
        gm1Var.setId(uob.call_incoming_avatar);
        gm1Var.setMode(cm1.a);
        gm1Var.setBackgroundState(dm1.b);
        addView(gm1Var, -1, -1);
    }

    @Override // defpackage.bi1
    public final void a(boolean z) {
        if (z) {
            CallIncomingScreen callIncomingScreen = this.a;
            if (callIncomingScreen.getView() == null) {
                return;
            }
            ((gm1) callIncomingScreen.c.T0(callIncomingScreen, CallIncomingScreen.w0[0])).a(z);
        }
    }

    @Override // defpackage.bi1
    public final void h(lg7 lg7Var, boolean z, long j) {
        mk9 mk9Var = CallIncomingScreen.Z;
        CallIncomingScreen callIncomingScreen = this.a;
        callIncomingScreen.getClass();
        ((gm1) callIncomingScreen.c.T0(callIncomingScreen, CallIncomingScreen.w0[0])).h(lg7Var, z, j);
    }
}
