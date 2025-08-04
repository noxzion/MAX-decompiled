package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.WeakHashMap;
import kotlin.coroutines.Continuation;
import one.me.keyboardmedia.MediaKeyboardWidget;
import one.me.sharedata.ShareDataPickerScreen;

/* loaded from: classes2.dex */
public final class dbd extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ShareDataPickerScreen Y;
    public final /* synthetic */ View Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dbd(ShareDataPickerScreen shareDataPickerScreen, ViewGroup viewGroup, Continuation continuation) {
        super(2, continuation);
        this.Y = shareDataPickerScreen;
        this.Z = viewGroup;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        dbd dbdVar = (dbd) n((kt8) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        dbdVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        dbd dbdVar = new dbd(this.Y, (ViewGroup) this.Z, continuation);
        dbdVar.X = obj;
        return dbdVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        kt8 kt8Var = (kt8) this.X;
        ShareDataPickerScreen shareDataPickerScreen = this.Y;
        sgc sgcVar = shareDataPickerScreen.E0;
        if (sgcVar != null) {
            int iT = hr1.t(kt8Var.a);
            View view = this.Z;
            if (iT == 0) {
                z68 z68Var = shareDataPickerScreen.G0;
                if (z68Var != null) {
                    k77[] k77VarArr = z68.m;
                    z68Var.e(true);
                }
                shareDataPickerScreen.w0().setLeftIcon(phc.Z0);
                ek8.g(view, ShareDataPickerScreen.I0, null);
            } else if (iT == 1) {
                if (!sgcVar.n()) {
                    sgcVar.R(n06.f(new MediaKeyboardWidget(shareDataPickerScreen.b, 0L, true, 2, null), null, null));
                }
                WeakHashMap weakHashMap = eaf.a;
                t9f.u(view, null);
                z68 z68Var2 = shareDataPickerScreen.G0;
                if (z68Var2 != null) {
                    z68Var2.f();
                }
                shareDataPickerScreen.w0().setLeftIcon(phc.d1);
            } else if (iT == 2) {
                nl0 nl0Var = ((ShareDataPickerScreen) shareDataPickerScreen.F0.b).B0;
                if (nl0Var.a()) {
                    ((jq8) nl0Var.getValue()).e(true);
                }
                shareDataPickerScreen.w0().setLeftIcon(phc.Z0);
                ez3.N(new ck5(ez3.e0(new u09(e87.f, 26), 1), new fbd((ViewGroup) view, null), 5), shareDataPickerScreen.getViewLifecycleScope());
            }
        }
        return jue.a;
    }
}
