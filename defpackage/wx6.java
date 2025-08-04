package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import kotlin.coroutines.Continuation;
import one.me.login.inputphone.InputPhoneScreen;

/* loaded from: classes2.dex */
public final class wx6 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ pda Y;
    public final /* synthetic */ InputPhoneScreen Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wx6(InputPhoneScreen inputPhoneScreen, Continuation continuation, int i) {
        super(3, continuation);
        this.X = i;
        this.Z = inputPhoneScreen;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.X) {
            case 0:
                wx6 wx6Var = new wx6(this.Z, (Continuation) obj3, 0);
                wx6Var.Y = (pda) obj2;
                jue jueVar = jue.a;
                wx6Var.o(jueVar);
                return jueVar;
            default:
                wx6 wx6Var2 = new wx6(this.Z, (Continuation) obj3, 1);
                wx6Var2.Y = (pda) obj2;
                jue jueVar2 = jue.a;
                wx6Var2.o(jueVar2);
                return jueVar2;
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        jue jueVar = jue.a;
        InputPhoneScreen inputPhoneScreen = this.Z;
        switch (this.X) {
            case 0:
                wx3.H(obj);
                pda pdaVar = this.Y;
                k77[] k77VarArr = InputPhoneScreen.I0;
                inputPhoneScreen.o0().onThemeChanged(pdaVar);
                break;
            default:
                wx3.H(obj);
                pda pdaVar2 = this.Y;
                k77[] k77VarArr2 = InputPhoneScreen.I0;
                inputPhoneScreen.getClass();
                Drawable background = ((View) inputPhoneScreen.x0.T0(inputPhoneScreen, InputPhoneScreen.I0[2])).getBackground();
                c59 c59Var = background instanceof c59 ? (c59) background : null;
                if (c59Var != null) {
                    c59Var.onThemeChanged(pdaVar2);
                    break;
                }
                break;
        }
        return jueVar;
    }
}
