package defpackage;

import one.me.login.inputname.InputNameScreen;

/* loaded from: classes2.dex */
public final /* synthetic */ class mx6 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ InputNameScreen b;

    public /* synthetic */ mx6(InputNameScreen inputNameScreen, int i) {
        this.a = i;
        this.b = inputNameScreen;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        jue jueVar = jue.a;
        InputNameScreen inputNameScreen = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = InputNameScreen.F0;
                inputNameScreen.q0();
                break;
            case 1:
                CharSequence charSequence = (CharSequence) obj;
                k77[] k77VarArr2 = InputNameScreen.F0;
                boolean z = charSequence.length() > 0;
                String string = charSequence.toString();
                k77 k77Var = InputNameScreen.F0[5];
                inputNameScreen.D0.b(inputNameScreen, string);
                nf nfVarL0 = inputNameScreen.l0();
                nfVarL0.c = true;
                nfVarL0.setEnabled(z);
                sx6 sx6VarP0 = inputNameScreen.p0();
                sx6VarP0.getClass();
                taf.o(sx6VarP0.w0, new uf6(1));
                break;
            case 2:
                CharSequence charSequence2 = (CharSequence) obj;
                k77[] k77VarArr3 = InputNameScreen.F0;
                sx6 sx6VarP02 = inputNameScreen.p0();
                sx6VarP02.getClass();
                taf.o(sx6VarP02.w0, new uf6(2));
                String string2 = charSequence2.toString();
                k77 k77Var2 = InputNameScreen.F0[6];
                inputNameScreen.E0.b(inputNameScreen, string2);
                inputNameScreen.p0().q(charSequence2.toString(), inputNameScreen.n0().a.isFocused());
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                k77[] k77VarArr4 = InputNameScreen.F0;
                if (!inputNameScreen.n0().c()) {
                    inputNameScreen.p0().q(inputNameScreen.o0(), zBooleanValue);
                    break;
                }
                break;
        }
        return jueVar;
    }
}
