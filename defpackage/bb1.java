package defpackage;

import android.view.View;
import one.me.calllist.ui.callinfo.CallLinkInfoScreen;

/* loaded from: classes.dex */
public final /* synthetic */ class bb1 implements View.OnClickListener {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ CallLinkInfoScreen b;
    public final /* synthetic */ za1 c;

    public /* synthetic */ bb1(za1 za1Var, CallLinkInfoScreen callLinkInfoScreen) {
        this.c = za1Var;
        this.b = callLinkInfoScreen;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        za1 za1Var = this.c;
        fq1 fq1Var = fq1.a;
        CallLinkInfoScreen callLinkInfoScreen = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = CallLinkInfoScreen.F0;
                ya1 ya1Var = za1Var.d;
                if (!(ya1Var instanceof va1)) {
                    if (ya1Var instanceof xa1) {
                        callLinkInfoScreen.l0().e(fq1Var, false);
                        callLinkInfoScreen.m0().q(i1a.e);
                        break;
                    }
                } else {
                    callLinkInfoScreen.m0().q(i1a.b);
                    break;
                }
                break;
            default:
                k77[] k77VarArr2 = CallLinkInfoScreen.F0;
                callLinkInfoScreen.l0().e(fq1Var, false);
                callLinkInfoScreen.m0().q(za1Var.h.getItemId());
                break;
        }
    }

    public /* synthetic */ bb1(CallLinkInfoScreen callLinkInfoScreen, za1 za1Var) {
        this.b = callLinkInfoScreen;
        this.c = za1Var;
    }
}
