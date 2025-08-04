package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.WeakHashMap;
import kotlin.coroutines.Continuation;
import one.me.chats.forward.ForwardPickerScreen;
import one.me.keyboardmedia.MediaKeyboardWidget;

/* loaded from: classes.dex */
public final class aw5 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ForwardPickerScreen Y;
    public final /* synthetic */ View Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aw5(ForwardPickerScreen forwardPickerScreen, ViewGroup viewGroup, Continuation continuation) {
        super(2, continuation);
        this.Y = forwardPickerScreen;
        this.Z = viewGroup;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        aw5 aw5Var = (aw5) n((kt8) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        aw5Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        aw5 aw5Var = new aw5(this.Y, (ViewGroup) this.Z, continuation);
        aw5Var.X = obj;
        return aw5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        kt8 kt8Var = (kt8) this.X;
        ForwardPickerScreen forwardPickerScreen = this.Y;
        sgc sgcVar = forwardPickerScreen.I0;
        if (sgcVar != null) {
            int iT = hr1.t(kt8Var.a);
            View view = this.Z;
            if (iT == 0) {
                z68 z68Var = forwardPickerScreen.K0;
                if (z68Var != null) {
                    k77[] k77VarArr = z68.m;
                    z68Var.e(true);
                }
                forwardPickerScreen.x0().setLeftIcon(phc.Z0);
                ek8.g(view, ForwardPickerScreen.N0, null);
            } else if (iT == 1) {
                if (!sgcVar.n()) {
                    sgcVar.R(n06.f(new MediaKeyboardWidget(forwardPickerScreen.b, 0L, true, 2, null), null, null));
                }
                WeakHashMap weakHashMap = eaf.a;
                t9f.u(view, null);
                z68 z68Var2 = forwardPickerScreen.K0;
                if (z68Var2 != null) {
                    z68Var2.f();
                }
                forwardPickerScreen.x0().setLeftIcon(phc.d1);
            } else if (iT == 2) {
                nl0 nl0Var = ((ForwardPickerScreen) forwardPickerScreen.J0.b).E0;
                if (nl0Var.a()) {
                    ((jq8) nl0Var.getValue()).e(true);
                }
                forwardPickerScreen.x0().setLeftIcon(phc.Z0);
                ez3.N(new ck5(ez3.e0(new ik5(e87.f, 3), 1), new dw5((ViewGroup) view, null), 5), forwardPickerScreen.getViewLifecycleScope());
            }
        }
        return jue.a;
    }
}
