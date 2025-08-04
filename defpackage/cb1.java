package defpackage;

import one.me.calllist.ui.callinfo.CallLinkInfoScreen;

/* loaded from: classes.dex */
public final /* synthetic */ class cb1 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ CallLinkInfoScreen b;

    public /* synthetic */ cb1(CallLinkInfoScreen callLinkInfoScreen, int i) {
        this.a = i;
        this.b = callLinkInfoScreen;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        int i = 0;
        CallLinkInfoScreen callLinkInfoScreen = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = CallLinkInfoScreen.F0;
                return callLinkInfoScreen.getRouter();
            case 1:
                k77[] k77VarArr2 = CallLinkInfoScreen.F0;
                return new rc0(gq3.b(callLinkInfoScreen.getContext(), h1a.c), fz9.a, km4.y0.n(callLinkInfoScreen.getContext()).g(), new o8(26), new o8(27));
            case 2:
                k77[] k77VarArr3 = CallLinkInfoScreen.F0;
                return new oc0(gq3.b(callLinkInfoScreen.getContext(), h1a.a), dz9.a, callLinkInfoScreen.getContext(), new o8(21), new o8(22));
            default:
                k77[] k77VarArr4 = CallLinkInfoScreen.F0;
                return new we1(new r7e(new cb1(callLinkInfoScreen, i)), new jrf(callLinkInfoScreen, 0));
        }
    }
}
