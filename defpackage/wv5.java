package defpackage;

import one.me.chats.forward.ForwardPickerScreen;

/* loaded from: classes.dex */
public final /* synthetic */ class wv5 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ForwardPickerScreen b;

    public /* synthetic */ wv5(ForwardPickerScreen forwardPickerScreen, int i) {
        this.a = i;
        this.b = forwardPickerScreen;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        jue jueVar = jue.a;
        ForwardPickerScreen forwardPickerScreen = this.b;
        switch (this.a) {
            case 0:
                break;
            case 1:
                k77[] k77VarArr = ForwardPickerScreen.M0;
                jq8 jq8Var = new jq8(forwardPickerScreen.getContext());
                jq8Var.setId(c2a.a);
                jq8Var.setInputHint(e2a.a);
                jq8Var.setRightOuterIconActionState(cq8.a);
                jq8Var.setRightOuterIconTouchListener(xie.a(jq8Var.getContext(), new zu4(forwardPickerScreen, 11, jq8Var)));
                jq8Var.setLeftInnerIconTouchListener(xie.a(jq8Var.getContext(), new wv5(forwardPickerScreen, 3)));
                break;
            case 2:
                forwardPickerScreen.J0.m();
                break;
            case 3:
                k77[] k77VarArr2 = ForwardPickerScreen.M0;
                ((pv5) forwardPickerScreen.u0().c).r.K(0);
                break;
            default:
                k77[] k77VarArr3 = ForwardPickerScreen.M0;
                ForwardPickerScreen.w0(forwardPickerScreen, forwardPickerScreen.y0(), new hge(rhc.h0), true);
                forwardPickerScreen.C0 = new fs5(6);
                break;
        }
        return jueVar;
    }
}
