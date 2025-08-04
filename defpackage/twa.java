package defpackage;

import android.view.ViewGroup;
import one.me.calls.ui.ui.pip.PipScreen;

/* loaded from: classes.dex */
public final /* synthetic */ class twa implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ PipScreen b;

    public /* synthetic */ twa(PipScreen pipScreen, int i) {
        this.a = i;
        this.b = pipScreen;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        PipScreen pipScreen = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = PipScreen.o;
                cf1 cf1Var = new cf1(pipScreen.getContext());
                cf1Var.setPipTheme(qda.a);
                cf1Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                cf1Var.setVideoLayoutUpdatesControllerProvider(new twa(pipScreen, 2));
                cf1Var.setBackgroundCorners(0.0f);
                return cf1Var;
            case 1:
                k77[] k77VarArr2 = PipScreen.o;
                z11 z11Var = z11.a;
                return new nwa((aka) z11Var.getAccessor().c(aka.class), z11Var.c(), z11Var.b(), new gvf(22, pipScreen), bh1.a.getAccessor().d(xk1.class));
            default:
                k77[] k77VarArr3 = PipScreen.o;
                return (f5f) ((nwa) pipScreen.b.getValue()).Y.getValue();
        }
    }
}
