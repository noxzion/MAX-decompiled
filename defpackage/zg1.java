package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.calls.ui.ui.call.CallScreen;

/* loaded from: classes.dex */
public final class zg1 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ CallScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zg1(Continuation continuation, CallScreen callScreen) {
        super(2, continuation);
        this.Y = callScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        zg1 zg1Var = (zg1) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        zg1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        zg1 zg1Var = new zg1(continuation, this.Y);
        zg1Var.X = obj;
        return zg1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        Boolean bool = (Boolean) this.X;
        boolean zF = hhd.f(bool, Boolean.TRUE);
        fh1 fh1Var = fh1.c;
        CallScreen callScreen = this.Y;
        if (zF) {
            smc smcVar = CallScreen.T0;
            oed oedVarV0 = callScreen.v0();
            int iB = callScreen.u0().k.b();
            vz0 vz0Var = new vz0(0, callScreen.z0(), aj1.class, "hideVpnSnackbar", "hideVpnSnackbar()V", 0, 4);
            oedVarV0.getClass();
            oed.b(fh1Var, new mz4(callScreen, iB, vz0Var, 3));
        } else if (hhd.f(bool, Boolean.FALSE)) {
            smc smcVar2 = CallScreen.T0;
            callScreen.v0().getClass();
            wia wiaVar = oed.b;
            if ((wiaVar != null ? (fh1) wiaVar.a : null) == fh1Var) {
                callScreen.v0().getClass();
                oed.a();
            }
        } else if (bool != null) {
            throw new NoWhenBranchMatchedException();
        }
        return jue.a;
    }
}
