package defpackage;

import android.widget.EditText;
import kotlin.coroutines.Continuation;
import one.me.login.inputphone.InputPhoneScreen;

/* loaded from: classes2.dex */
public final class yx6 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ InputPhoneScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yx6(Continuation continuation, InputPhoneScreen inputPhoneScreen) {
        super(2, continuation);
        this.Y = inputPhoneScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        yx6 yx6Var = (yx6) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        yx6Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        yx6 yx6Var = new yx6(continuation, this.Y);
        yx6Var.X = obj;
        return yx6Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k77[] k77VarArr = InputPhoneScreen.I0;
        y7a y7aVarO0 = this.Y.o0();
        if (y7aVarO0.hasWindowFocus()) {
            EditText editText = y7aVarO0.A0;
            editText.requestFocus();
            editText.post(new hg9(y7aVarO0, 4, editText));
        } else {
            y7aVarO0.setOnWindowFocusChanged(new ty0(5, y7aVarO0));
        }
        return jue.a;
    }
}
