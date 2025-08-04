package defpackage;

import one.me.login.confirm.ConfirmPhoneScreen;

/* loaded from: classes2.dex */
public final /* synthetic */ class bb3 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ConfirmPhoneScreen b;

    public /* synthetic */ bb3(ConfirmPhoneScreen confirmPhoneScreen, int i) {
        this.a = i;
        this.b = confirmPhoneScreen;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        jue jueVar = jue.a;
        ConfirmPhoneScreen confirmPhoneScreen = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = ConfirmPhoneScreen.G0;
                confirmPhoneScreen.getRouter().C();
                break;
            default:
                ec3 ec3Var = (ec3) obj;
                k77[] k77VarArr2 = ConfirmPhoneScreen.G0;
                if (ec3Var == ec3.SUCCESS) {
                    confirmPhoneScreen.q0().F0.m(null, Boolean.TRUE);
                    break;
                }
                break;
        }
        return jueVar;
    }
}
