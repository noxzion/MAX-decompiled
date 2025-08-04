package defpackage;

import one.me.sharedata.ShareDataPickerScreen;

/* loaded from: classes2.dex */
public final /* synthetic */ class bbd implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ShareDataPickerScreen b;

    public /* synthetic */ bbd(ShareDataPickerScreen shareDataPickerScreen, int i) {
        this.a = i;
        this.b = shareDataPickerScreen;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        jue jueVar = jue.a;
        ShareDataPickerScreen shareDataPickerScreen = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = ShareDataPickerScreen.H0;
                jq8 jq8Var = new jq8(shareDataPickerScreen.getContext());
                jq8Var.setId(bba.a);
                jq8Var.setInputHint(cba.a);
                jq8Var.setRightOuterIconActionState(cq8.a);
                jq8Var.setRightOuterIconTouchListener(xie.a(jq8Var.getContext(), new nya(shareDataPickerScreen, 18, jq8Var)));
                jq8Var.setLeftInnerIconTouchListener(xie.a(jq8Var.getContext(), new bbd(shareDataPickerScreen, 3)));
                return jq8Var;
            case 1:
                shareDataPickerScreen.F0.m();
                return jueVar;
            case 2:
                return shareDataPickerScreen.F0;
            default:
                k77[] k77VarArr2 = ShareDataPickerScreen.H0;
                ((zad) shareDataPickerScreen.u0().c).k.K(0);
                return jueVar;
        }
    }
}
