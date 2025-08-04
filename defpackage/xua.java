package defpackage;

import android.view.View;
import android.view.ViewGroup;
import kotlin.coroutines.Continuation;
import one.me.pinbars.PinBarsWidget;

/* loaded from: classes2.dex */
public final class xua extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ PinBarsWidget Y;
    public final /* synthetic */ View Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xua(View view, Continuation continuation, PinBarsWidget pinBarsWidget) {
        super(2, continuation);
        this.Y = pinBarsWidget;
        this.Z = view;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) throws NumberFormatException {
        xua xuaVar = (xua) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        xuaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        xua xuaVar = new xua(this.Z, continuation, this.Y);
        xuaVar.X = obj;
        return xuaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws NumberFormatException {
        wx3.H(obj);
        wc6 wc6Var = (wc6) this.X;
        ViewGroup viewGroup = (ViewGroup) this.Z;
        int i = PinBarsWidget.x0;
        PinBarsWidget pinBarsWidget = this.Y;
        pinBarsWidget.getClass();
        if (wc6Var instanceof uc6) {
            if (pinBarsWidget.w0 == null) {
                xc6 xc6Var = new xc6(pinBarsWidget.getContext());
                xc6Var.setId(z7a.a);
                xc6Var.setJoinAction(new tua(pinBarsWidget, 0));
                pinBarsWidget.w0 = xc6Var;
                viewGroup.addView(xc6Var, viewGroup.getChildCount());
            }
            xc6 xc6Var2 = pinBarsWidget.w0;
            if (xc6Var2 != null) {
                uc6 uc6Var = (uc6) wc6Var;
                xc6Var2.K0.setAvatars(uc6Var.c);
                xc6Var2.M0.setText(uc6Var.b.c(xc6Var2));
            }
        } else {
            viewGroup.removeView(viewGroup.findViewById(z7a.a));
            pinBarsWidget.w0 = null;
        }
        return jue.a;
    }
}
