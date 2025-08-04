package defpackage;

import one.me.chatscreen.ChatScreen;

/* loaded from: classes.dex */
public final class pl2 implements oaa {
    public final /* synthetic */ ChatScreen a;

    public pl2(ChatScreen chatScreen) {
        this.a = chatScreen;
    }

    @Override // defpackage.oaa
    public final void I(CharSequence charSequence) {
        k77[] k77VarArr = ChatScreen.n1;
        hi2 hi2Var = this.a.F0().o;
        hi2Var.getClass();
        if (charSequence != null) {
            charSequence.toString();
        }
        String string = charSequence != null ? charSequence.toString() : null;
        if (string == null) {
            string = "";
        }
        String str = string;
        ki2 ki2Var = (ki2) hi2Var.a;
        ki2Var.getClass();
        udd.q("ki2", "Search text changed ".concat(str));
        ki2Var.a();
        ki2Var.c = str;
        if (str.length() != 0) {
            xs7.E(ki2Var.e, null, null, new ii2(ki2Var, str, 0L, null), 3);
            return;
        }
        hi2 hi2Var2 = ki2Var.g;
        if (hi2Var2 != null) {
            hi2Var2.f();
        }
    }

    @Override // defpackage.oaa
    public final void T() {
        ChatScreen chatScreen = this.a;
        if (chatScreen.getView() != null) {
            if (chatScreen.J0().b()) {
                chatScreen.J0().postDelayed(new ds1(9, chatScreen), 200L);
            } else {
                chatScreen.J0().f(true);
            }
            chatScreen.F0().q();
        }
    }

    @Override // defpackage.oaa
    public final void f() {
        k77[] k77VarArr = ChatScreen.n1;
        this.a.J0().f(false);
    }

    @Override // defpackage.oaa
    public final void n() {
        k77[] k77VarArr = ChatScreen.n1;
        this.a.F0().r(true);
    }
}
