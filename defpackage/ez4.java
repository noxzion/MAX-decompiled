package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.settings.privacy.ui.SettingsPrivacyScreen;
import one.me.settings.privacy.ui.pincode.EnterPinCodeScreen;

/* loaded from: classes2.dex */
public final class ez4 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ EnterPinCodeScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez4(Continuation continuation, EnterPinCodeScreen enterPinCodeScreen) {
        super(2, continuation);
        this.Y = enterPinCodeScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ez4 ez4Var = (ez4) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ez4Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ez4 ez4Var = new ez4(continuation, this.Y);
        ez4Var.X = obj;
        return ez4Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        jz4 jz4Var = (jz4) this.X;
        EnterPinCodeScreen enterPinCodeScreen = this.Y;
        Object targetController = enterPinCodeScreen.getTargetController();
        dz4 dz4Var = targetController instanceof dz4 ? (dz4) targetController : null;
        int iOrdinal = jz4Var.ordinal();
        n0c n0cVar = enterPinCodeScreen.o;
        if (iOrdinal == 0) {
            ((hva) n0cVar.T0(enterPinCodeScreen, EnterPinCodeScreen.X[0])).setState(ec3.SUCCESS);
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            ((hva) n0cVar.T0(enterPinCodeScreen, EnterPinCodeScreen.X[0])).setState(ec3.ERROR);
        }
        if (dz4Var != null) {
            t9d t9dVarL0 = ((SettingsPrivacyScreen) dz4Var).l0();
            t9dVarL0.getClass();
            int iOrdinal2 = jz4Var.ordinal();
            if (iOrdinal2 == 0) {
                long j = t9dVarL0.M0;
                if (j == waa.g) {
                    taf.n(t9dVarL0, ((n3a) t9dVarL0.o).a(), null, new m9d(t9dVarL0, null), 2);
                } else if (j == waa.h) {
                    t9dVarL0.w(v5d.i);
                } else if (j == waa.d) {
                    t9dVarL0.w(v5d.h);
                } else if (j == waa.b) {
                    t9dVarL0.w(v5d.j);
                }
                t9dVarL0.M0 = 0L;
            } else if (iOrdinal2 != 1) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return jue.a;
    }
}
