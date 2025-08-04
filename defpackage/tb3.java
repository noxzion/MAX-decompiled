package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.settings.privacy.ui.pincode.ConfirmPinCodeScreen;

/* loaded from: classes2.dex */
public final class tb3 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ConfirmPinCodeScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb3(Continuation continuation, ConfirmPinCodeScreen confirmPinCodeScreen) {
        super(2, continuation);
        this.Y = confirmPinCodeScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        tb3 tb3Var = (tb3) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        tb3Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        tb3 tb3Var = new tb3(continuation, this.Y);
        tb3Var.X = obj;
        return tb3Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        int iOrdinal = ((wb3) this.X).ordinal();
        ConfirmPinCodeScreen confirmPinCodeScreen = this.Y;
        if (iOrdinal == 0) {
            ConfirmPinCodeScreen.l0(confirmPinCodeScreen).setErrorText(null);
            hc3 hc3Var = ConfirmPinCodeScreen.l0(confirmPinCodeScreen).N0;
            int childCount = hc3Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                hx6 hx6VarH0 = hc3Var.H0(i);
                if (hx6VarH0 != null) {
                    ((jkd) hx6VarH0).L0.setText((CharSequence) null);
                }
            }
            hc3Var.K0();
            ConfirmPinCodeScreen.l0(confirmPinCodeScreen).setState(ec3.NORMAL);
        } else if (iOrdinal == 1) {
            ConfirmPinCodeScreen.l0(confirmPinCodeScreen).setErrorText(null);
            ConfirmPinCodeScreen.l0(confirmPinCodeScreen).setState(ec3.SUCCESS);
        } else {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            ConfirmPinCodeScreen.l0(confirmPinCodeScreen).setErrorText(d8.u(confirmPinCodeScreen.getContext(), oub.oneme_settings_privacy_onboarding_error_pin_code_equals));
            ConfirmPinCodeScreen.l0(confirmPinCodeScreen).setState(ec3.ERROR);
        }
        return jue.a;
    }
}
