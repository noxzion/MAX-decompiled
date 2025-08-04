package defpackage;

import kotlin.coroutines.Continuation;
import one.me.login.confirm.ConfirmPhoneScreen;
import one.me.login.inputname.InputNameScreen;

/* loaded from: classes2.dex */
public final class fb3 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ConfirmPhoneScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb3(ConfirmPhoneScreen confirmPhoneScreen, Continuation continuation) {
        super(2, continuation);
        this.Y = confirmPhoneScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        fb3 fb3Var = (fb3) n((sg9) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        fb3Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        fb3 fb3Var = new fb3(this.Y, continuation);
        fb3Var.X = obj;
        return fb3Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        boolean z = sg9Var instanceof za3;
        jue jueVar = jue.a;
        ConfirmPhoneScreen confirmPhoneScreen = this.Y;
        if (z) {
            ((uma) ko7.a.getAccessor().c(uma.class)).c();
            bm3.p(confirmPhoneScreen);
            cp7 cp7Var = cp7.c;
            cp7Var.getClass();
            cp7Var.P1().b(":chat-list", null);
        } else if (sg9Var instanceof ab3) {
            sz6 sz6Var = (sz6) confirmPhoneScreen.w0.getValue();
            ab3 ab3Var = (ab3) sg9Var;
            String str = ab3Var.b;
            k77 k77Var = ConfirmPhoneScreen.G0[1];
            String str2 = (String) confirmPhoneScreen.o.a(confirmPhoneScreen);
            sz6Var.getClass();
            sz6Var.a(n06.f(new InputNameScreen(str, str2, ab3Var.c), null, null), "InputNameScreen");
        } else if (sg9Var instanceof a34) {
            bm3.p(confirmPhoneScreen);
            cp7.c.R1((a34) sg9Var);
        }
        return jueVar;
    }
}
