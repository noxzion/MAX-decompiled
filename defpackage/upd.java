package defpackage;

import one.me.startconversation.StartConversationScreen;

/* loaded from: classes2.dex */
public final class upd implements oaa {
    public final /* synthetic */ StartConversationScreen a;

    public upd(StartConversationScreen startConversationScreen) {
        this.a = startConversationScreen;
    }

    @Override // defpackage.oaa
    public final void I(CharSequence charSequence) {
        k77[] k77VarArr = StartConversationScreen.L0;
        StartConversationScreen startConversationScreen = this.a;
        startConversationScreen.getClass();
        k77[] k77VarArr2 = StartConversationScreen.L0;
        k77 k77Var = k77VarArr2[0];
        startConversationScreen.c.b(startConversationScreen, Boolean.TRUE);
        k77 k77Var2 = k77VarArr2[1];
        startConversationScreen.o.b(startConversationScreen, charSequence);
        dqd dqdVarM0 = startConversationScreen.m0();
        String string = charSequence != null ? charSequence.toString() : null;
        if (string == null) {
            string = "";
        }
        ((mc9) dqdVarM0.x0.g.getValue()).setValue(string);
    }

    @Override // defpackage.oaa
    public final void T() {
        k77[] k77VarArr = StartConversationScreen.L0;
        StartConversationScreen startConversationScreen = this.a;
        startConversationScreen.getClass();
        k77 k77Var = StartConversationScreen.L0[2];
        startConversationScreen.X.b(startConversationScreen, Boolean.FALSE);
        startConversationScreen.K0.f(false);
    }

    @Override // defpackage.oaa
    public final void n() {
        k77[] k77VarArr = StartConversationScreen.L0;
        StartConversationScreen startConversationScreen = this.a;
        startConversationScreen.getClass();
        k77 k77Var = StartConversationScreen.L0[2];
        startConversationScreen.X.b(startConversationScreen, Boolean.TRUE);
        startConversationScreen.K0.f(true);
    }
}
