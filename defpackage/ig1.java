package defpackage;

import one.me.calls.ui.ui.call.CallScreen;

/* loaded from: classes.dex */
public final /* synthetic */ class ig1 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ CallScreen b;

    public /* synthetic */ ig1(CallScreen callScreen, int i) {
        this.a = i;
        this.b = callScreen;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        jue jueVar = jue.a;
        CallScreen callScreen = this.b;
        switch (this.a) {
            case 0:
                smc smcVar = CallScreen.T0;
                callScreen.z0().c.a((raf) obj);
                break;
            case 1:
                if (((Boolean) obj).booleanValue() && !callScreen.x0) {
                    callScreen.z0().t(true);
                }
                callScreen.B0.c();
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                smc smcVar2 = CallScreen.T0;
                if (!zBooleanValue) {
                    callScreen.z0().t(false);
                    break;
                }
                break;
        }
        return jueVar;
    }
}
