package defpackage;

import kotlin.coroutines.Continuation;
import one.me.settings.privacy.ui.pincode.EnterPinCodeScreen;

/* loaded from: classes2.dex */
public final class fz4 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ EnterPinCodeScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz4(Continuation continuation, EnterPinCodeScreen enterPinCodeScreen) {
        super(2, continuation);
        this.Y = enterPinCodeScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        fz4 fz4Var = (fz4) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        fz4Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        fz4 fz4Var = new fz4(continuation, this.Y);
        fz4Var.X = obj;
        return fz4Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ex9 onBackPressedDispatcher = this.Y.getOnBackPressedDispatcher();
        if (onBackPressedDispatcher != null) {
            onBackPressedDispatcher.d();
        }
        return jue.a;
    }
}
