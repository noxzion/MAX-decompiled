package defpackage;

import one.me.login.inputname.InputNameScreen;

/* loaded from: classes2.dex */
public final /* synthetic */ class lx6 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ InputNameScreen b;

    public /* synthetic */ lx6(InputNameScreen inputNameScreen, int i) {
        this.a = i;
        this.b = inputNameScreen;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        InputNameScreen inputNameScreen = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = InputNameScreen.F0;
                return new sz6(inputNameScreen.getRouter());
            case 1:
                k77[] k77VarArr2 = InputNameScreen.F0;
                k77[] k77VarArr3 = InputNameScreen.F0;
                k77 k77Var = k77VarArr3[0];
                String str = (String) inputNameScreen.b.a(inputNameScreen);
                k77 k77Var2 = k77VarArr3[1];
                return new sx6(str, (String) inputNameScreen.c.a(inputNameScreen), ko7.a.getAccessor().d(ed3.class));
            default:
                k77[] k77VarArr4 = InputNameScreen.F0;
                sx6 sx6VarP0 = inputNameScreen.p0();
                k77 k77Var3 = InputNameScreen.F0[5];
                String str2 = (String) inputNameScreen.D0.a(inputNameScreen);
                String strO0 = inputNameScreen.o0();
                boolean zR = sx6VarP0.r(1, str2);
                boolean zR2 = sx6VarP0.r(2, strO0);
                if (zR && zR2) {
                    taf.o(sx6VarP0.Y, new kx6(new z7c(sx6VarP0.c, sx6VarP0.o, str2, strO0, null)));
                }
                inputNameScreen.l0().setActiveButtonLoaderState(!(inputNameScreen.m0().c() || inputNameScreen.n0().c()));
                return jue.a;
        }
    }
}
