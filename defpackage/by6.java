package defpackage;

import kotlin.coroutines.Continuation;
import one.me.login.inputphone.InputPhoneScreen;

/* loaded from: classes2.dex */
public final class by6 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ InputPhoneScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public by6(Continuation continuation, InputPhoneScreen inputPhoneScreen) {
        super(2, continuation);
        this.Y = inputPhoneScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        by6 by6Var = (by6) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        by6Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        by6 by6Var = new by6(continuation, this.Y);
        by6Var.X = obj;
        return by6Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        iv3 iv3Var = (iv3) this.X;
        InputPhoneScreen inputPhoneScreen = this.Y;
        ((c70) inputPhoneScreen.F0.getValue()).a(new b70("phone_country_changed", 3, llc.b(new wia("phoneCountry", iv3Var.a.a))));
        v3a v3aVar = iv3Var.a;
        if ("".equals(v3aVar.a)) {
            inputPhoneScreen.o0().A0.removeTextChangedListener(inputPhoneScreen.D0);
            inputPhoneScreen.D0 = null;
        } else {
            b07 b07Var = inputPhoneScreen.D0;
            int i = v3aVar.b;
            String str = v3aVar.a;
            int i2 = iv3Var.b;
            if (b07Var == null) {
                b07 b07Var2 = new b07((loa) inputPhoneScreen.C0.getValue(), str, i, i2);
                inputPhoneScreen.D0 = b07Var2;
                inputPhoneScreen.o0().A0.addTextChangedListener(b07Var2);
            } else {
                b07Var.b(i, str);
                b07 b07Var3 = inputPhoneScreen.D0;
                if (b07Var3 != null) {
                    b07Var3.Y = i2;
                }
            }
        }
        CharSequence charSequenceA = iv3Var.c.a(inputPhoneScreen.getContext());
        CharSequence charSequence = charSequenceA != null ? charSequenceA : "";
        y7a y7aVarO0 = inputPhoneScreen.o0();
        y7aVarO0.setHint(charSequence);
        y7aVarO0.setCountry(v3aVar);
        return jue.a;
    }
}
