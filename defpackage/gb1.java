package defpackage;

import android.widget.TextView;
import kotlin.coroutines.Continuation;
import one.me.calllist.ui.callinfo.CallLinkInfoScreen;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes.dex */
public final class gb1 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ CallLinkInfoScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb1(Continuation continuation, CallLinkInfoScreen callLinkInfoScreen) {
        super(2, continuation);
        this.Y = callLinkInfoScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        gb1 gb1Var = (gb1) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        gb1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        gb1 gb1Var = new gb1(continuation, this.Y);
        gb1Var.X = obj;
        return gb1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        za1 za1Var = (za1) this.X;
        k77[] k77VarArr = CallLinkInfoScreen.F0;
        CallLinkInfoScreen callLinkInfoScreen = this.Y;
        callLinkInfoScreen.getClass();
        k77[] k77VarArr2 = CallLinkInfoScreen.F0;
        ((TextView) callLinkInfoScreen.y0.T0(callLinkInfoScreen, k77VarArr2[3])).setText(za1Var.e.a(callLinkInfoScreen.getContext()));
        ((TextView) callLinkInfoScreen.z0.T0(callLinkInfoScreen, k77VarArr2[4])).setText(za1Var.f.a(callLinkInfoScreen.getContext()));
        callLinkInfoScreen.D0.E(za1Var.g);
        nea neaVar = (nea) callLinkInfoScreen.x0.T0(callLinkInfoScreen, k77VarArr2[2]);
        CharSequence charSequenceA = za1Var.e.a(callLinkInfoScreen.getContext());
        if (charSequenceA == null) {
            charSequenceA = "";
        }
        neaVar.setTitle(charSequenceA);
        mz9 mz9Var = (mz9) callLinkInfoScreen.C0.T0(callLinkInfoScreen, k77VarArr2[7]);
        int i = mz9.O0;
        ub0 ub0Var = za1Var.b;
        mz9Var.g(ub0Var, true);
        mz9Var.setAvatarUrl(za1Var.a);
        if (ub0Var == null) {
            mz9Var.setCustomPlaceholder((rc0) callLinkInfoScreen.o.getValue());
            mz9Var.setCustomOverlay(null);
        } else {
            mz9Var.setCustomPlaceholder(null);
            mz9Var.setCustomOverlay((oc0) callLinkInfoScreen.X.getValue());
        }
        TextView textView = (TextView) callLinkInfoScreen.A0.T0(callLinkInfoScreen, k77VarArr2[5]);
        textView.setText(za1Var.d.getText().a(textView.getContext()));
        textView.setOnLongClickListener(new eb1(za1Var, 0, callLinkInfoScreen));
        a24.Z(textView, 300L, new bb1(za1Var, callLinkInfoScreen));
        OneMeButton oneMeButton = (OneMeButton) callLinkInfoScreen.B0.T0(callLinkInfoScreen, k77VarArr2[6]);
        oneMeButton.setText(za1Var.h.getTitle().a(oneMeButton.getContext()));
        a24.Z(oneMeButton, 300L, new bb1(callLinkInfoScreen, za1Var));
        return jue.a;
    }
}
