package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.login.inputphone.InputPhoneScreen;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes2.dex */
public final class zx6 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ InputPhoneScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zx6(Continuation continuation, InputPhoneScreen inputPhoneScreen) {
        super(2, continuation);
        this.Y = inputPhoneScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        zx6 zx6Var = (zx6) n((so7) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        zx6Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        zx6 zx6Var = new zx6(continuation, this.Y);
        zx6Var.X = obj;
        return zx6Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        so7 so7Var = (so7) this.X;
        k77[] k77VarArr = InputPhoneScreen.I0;
        InputPhoneScreen inputPhoneScreen = this.Y;
        OneMeButton oneMeButtonN0 = inputPhoneScreen.n0();
        oneMeButtonN0.setProgressEnabled(false);
        oneMeButtonN0.setClickable(true);
        if (so7Var instanceof no7) {
            InputPhoneScreen.m0(inputPhoneScreen, ((no7) so7Var).c.a(inputPhoneScreen.getContext()));
        } else if (so7Var instanceof oo7) {
            InputPhoneScreen.m0(inputPhoneScreen, ((oo7) so7Var).c.a(inputPhoneScreen.getContext()));
        } else if (so7Var instanceof po7) {
            fja.y(inputPhoneScreen);
        } else {
            if (so7Var instanceof ro7) {
                ro7 ro7Var = (ro7) so7Var;
                ((c70) inputPhoneScreen.F0.getValue()).a(new b70(ro7Var.e));
                inputPhoneScreen.a.getClass();
                CharSequence charSequenceA = ro7Var.c.a(inputPhoneScreen.getContext());
                if (charSequenceA != null) {
                    mge mgeVar = ro7Var.d;
                    CharSequence charSequenceA2 = mgeVar != null ? mgeVar.a(inputPhoneScreen.getContext()) : null;
                    hba hbaVar = new hba(inputPhoneScreen);
                    hbaVar.i(charSequenceA);
                    hbaVar.b(charSequenceA2);
                    hbaVar.e(1);
                    hbaVar.j();
                }
            } else {
                if (so7Var != null) {
                    throw new NoWhenBranchMatchedException();
                }
                InputPhoneScreen.m0(inputPhoneScreen, null);
            }
        }
        return jue.a;
    }
}
