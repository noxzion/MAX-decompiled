package defpackage;

import one.me.calllist.ui.CallHistoryScreen;

/* loaded from: classes.dex */
public final /* synthetic */ class y61 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ CallHistoryScreen b;

    public /* synthetic */ y61(CallHistoryScreen callHistoryScreen, int i) {
        this.a = i;
        this.b = callHistoryScreen;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        grd grdVar;
        Object value;
        CallHistoryScreen callHistoryScreen = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = CallHistoryScreen.G0;
                e71 e71VarM0 = callHistoryScreen.m0();
                do {
                    grdVar = e71VarM0.Z;
                    value = grdVar.getValue();
                } while (!grdVar.b(value, new c71()));
                ((nea) callHistoryScreen.Y.T0(callHistoryScreen, CallHistoryScreen.G0[1])).a();
                return jue.a;
            case 1:
                k77[] k77VarArr2 = CallHistoryScreen.G0;
                t97 t97Var = mqc.a;
                nxc nxcVar = new nxc(callHistoryScreen.a);
                we1 we1Var = (we1) callHistoryScreen.o.getValue();
                return new e71(callHistoryScreen.b, nqc.a.getAccessor().d(jb5.class), nxcVar, we1Var);
            case 2:
                k77[] k77VarArr3 = CallHistoryScreen.G0;
                return new we1(new r7e(new y61(callHistoryScreen, 3)), new jrf(callHistoryScreen, 0));
            default:
                k77[] k77VarArr4 = CallHistoryScreen.G0;
                return callHistoryScreen.getRouter();
        }
    }
}
