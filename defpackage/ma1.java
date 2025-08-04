package defpackage;

import android.graphics.drawable.Drawable;
import kotlin.coroutines.Continuation;
import one.me.calls.ui.bottomsheet.previewjoinlink.CallJoinLinkPreviewWidget;

/* loaded from: classes.dex */
public final class ma1 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ CallJoinLinkPreviewWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma1(Continuation continuation, CallJoinLinkPreviewWidget callJoinLinkPreviewWidget) {
        super(2, continuation);
        this.Y = callJoinLinkPreviewWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) throws NumberFormatException {
        ma1 ma1Var = (ma1) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ma1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ma1 ma1Var = new ma1(continuation, this.Y);
        ma1Var.X = obj;
        return ma1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws NumberFormatException {
        wx3.H(obj);
        y91 y91Var = (y91) this.X;
        k77[] k77VarArr = CallJoinLinkPreviewWidget.F0;
        CallJoinLinkPreviewWidget callJoinLinkPreviewWidget = this.Y;
        callJoinLinkPreviewWidget.getClass();
        sm1 sm1Var = (sm1) callJoinLinkPreviewWidget.z0.T0(callJoinLinkPreviewWidget, CallJoinLinkPreviewWidget.F0[6]);
        sm1Var.setAvatar(y91Var.a);
        hy7 hy7Var = hy7.b;
        hy7 hy7Var2 = y91Var.c;
        sm1Var.setButtonAction(hy7Var2 == hy7Var ? ize.b : ize.o);
        sm1Var.J(hy7Var2 == hy7Var, y91Var.d);
        sm1Var.K(null, null);
        callJoinLinkPreviewWidget.n0().setText(y91Var.e.a(callJoinLinkPreviewWidget.getContext()));
        dgc dgcVarL0 = callJoinLinkPreviewWidget.l0();
        Drawable drawable = (Drawable) callJoinLinkPreviewWidget.A0.getValue();
        Drawable drawable2 = (Drawable) callJoinLinkPreviewWidget.B0.getValue();
        hge hgeVar = new hge(ftb.call_microphone_enabled_accessibility);
        hge hgeVar2 = new hge(ftb.call_microphone_disabled_accessibility);
        callJoinLinkPreviewWidget.getClass();
        CallJoinLinkPreviewWidget.r0(dgcVarL0, drawable2, drawable, y91Var.b, hgeVar, hgeVar2);
        dgc dgcVarO0 = callJoinLinkPreviewWidget.o0();
        Drawable drawable3 = (Drawable) callJoinLinkPreviewWidget.C0.getValue();
        Drawable drawable4 = (Drawable) callJoinLinkPreviewWidget.D0.getValue();
        hge hgeVar3 = new hge(ftb.call_video_enabled_accessibility);
        hge hgeVar4 = new hge(ftb.call_video_disabled_accessibility);
        callJoinLinkPreviewWidget.getClass();
        CallJoinLinkPreviewWidget.r0(dgcVarO0, drawable4, drawable3, y91Var.c, hgeVar3, hgeVar4);
        jca jcaVarM0 = callJoinLinkPreviewWidget.m0();
        jcaVarM0.setAvatars(y91Var.f);
        jcaVarM0.setTitle(y91Var.g);
        return jue.a;
    }
}
