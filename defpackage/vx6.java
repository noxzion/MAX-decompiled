package defpackage;

import kotlin.coroutines.Continuation;
import one.me.login.confirm.ConfirmPhoneScreen;
import one.me.login.inputphone.InputPhoneScreen;

/* loaded from: classes2.dex */
public final class vx6 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ InputPhoneScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vx6(Continuation continuation, InputPhoneScreen inputPhoneScreen) {
        super(2, continuation);
        this.Y = inputPhoneScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        vx6 vx6Var = (vx6) n((sg9) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        vx6Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        vx6 vx6Var = new vx6(continuation, this.Y);
        vx6Var.X = obj;
        return vx6Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        if (sg9Var instanceof tx6) {
            sz6 sz6Var = (sz6) this.Y.E0.getValue();
            tx6 tx6Var = (tx6) sg9Var;
            String str = tx6Var.b;
            sz6Var.getClass();
            sz6Var.a(n06.f(new ConfirmPhoneScreen(str, tx6Var.c, tx6Var.d), null, null), "ConfirmPhoneScreen");
        } else if (sg9Var instanceof a34) {
            cp7.c.R1((a34) sg9Var);
        }
        return jue.a;
    }
}
