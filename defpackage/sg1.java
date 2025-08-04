package defpackage;

import kotlin.coroutines.Continuation;
import one.me.calls.ui.ui.call.CallScreen;
import one.me.calls.ui.ui.call.panels.CallTopPanelWidget;

/* loaded from: classes.dex */
public final class sg1 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ CallScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sg1(Continuation continuation, CallScreen callScreen) {
        super(2, continuation);
        this.Y = callScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        sg1 sg1Var = (sg1) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        sg1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        sg1 sg1Var = new sg1(continuation, this.Y);
        sg1Var.X = obj;
        return sg1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        yk1 yk1Var = (yk1) this.X;
        smc smcVar = CallScreen.T0;
        CallScreen callScreen = this.Y;
        callScreen.getClass();
        int i = yk1Var != null ? yk1Var.a : 0;
        int i2 = i == 0 ? -1 : mg1.$EnumSwitchMapping$0[hr1.t(i)];
        if (i2 == 1) {
            kl1 kl1VarS0 = callScreen.s0();
            if (kl1VarS0 != null) {
                CharSequence charSequence = yk1Var.b;
                CallTopPanelWidget callTopPanelWidget = (CallTopPanelWidget) kl1VarS0;
                if (callTopPanelWidget.getView() != null) {
                    callTopPanelWidget.l0().setTitle(charSequence);
                }
            }
            kl1 kl1VarS02 = callScreen.s0();
            if (kl1VarS02 != null) {
                CharSequence charSequence2 = yk1Var.c;
                CallTopPanelWidget callTopPanelWidget2 = (CallTopPanelWidget) kl1VarS02;
                if (callTopPanelWidget2.getView() != null) {
                    callTopPanelWidget2.l0().setStatus(charSequence2);
                }
            }
        } else if (i2 == 2) {
            kl1 kl1VarS03 = callScreen.s0();
            if (kl1VarS03 != null) {
                CallTopPanelWidget callTopPanelWidget3 = (CallTopPanelWidget) kl1VarS03;
                if (callTopPanelWidget3.getView() != null) {
                    callTopPanelWidget3.l0().setTitle(null);
                }
            }
            kl1 kl1VarS04 = callScreen.s0();
            if (kl1VarS04 != null) {
                CallTopPanelWidget callTopPanelWidget4 = (CallTopPanelWidget) kl1VarS04;
                if (callTopPanelWidget4.getView() != null) {
                    callTopPanelWidget4.l0().setStatus(null);
                }
            }
        }
        return jue.a;
    }
}
