package defpackage;

import one.me.chats.list.ChatsListWidget;

/* loaded from: classes.dex */
public final /* synthetic */ class gu2 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ChatsListWidget b;

    public /* synthetic */ gu2(ChatsListWidget chatsListWidget, int i) {
        this.a = i;
        this.b = chatsListWidget;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        boolean z = true;
        z = true;
        ChatsListWidget chatsListWidget = this.b;
        switch (this.a) {
            case 0:
                if (hhd.f(chatsListWidget.b, "all.chat.folder")) {
                    return (ok3) co3.a.getAccessor().c(ok3.class);
                }
                ok3.a.getClass();
                return nk3.b;
            case 1:
                k77[] k77VarArr = ChatsListWidget.O0;
                return chatsListWidget.getRouter();
            case 2:
                k77[] k77VarArr2 = ChatsListWidget.O0;
                p54 p54Var = (p54) zf0.a.getAccessor().c(p54.class);
                hk2 hk2Var = new hk2(9);
                p54Var.getClass();
                return new fw2(chatsListWidget.b, hk2Var);
            case 3:
                k77[] k77VarArr3 = ChatsListWidget.O0;
                if (((hq2) chatsListWidget.o0().J0.getValue()).b && !chatsListWidget.n0().O0()) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 4:
                k77[] k77VarArr4 = ChatsListWidget.O0;
                return new fu2((ok3) chatsListWidget.X.getValue(), chatsListWidget.b, (we1) chatsListWidget.L0.getValue());
            case 5:
                k77[] k77VarArr5 = ChatsListWidget.O0;
                return new xf0(new r7e(new gu2(chatsListWidget, 2)), false, null, 62);
            case 6:
                k77[] k77VarArr6 = ChatsListWidget.O0;
                p4a p4aVar = new p4a(chatsListWidget.getContext(), null);
                p4aVar.setIcon(phc.A0);
                p4aVar.setTitle(new hge(jtb.chats_list_empty_state_title));
                afa.a(p4aVar, new re(10, p4aVar, chatsListWidget));
                return p4aVar;
            case 7:
                k77[] k77VarArr7 = ChatsListWidget.O0;
                zu2.c.P1().b(":settings/folder/members-picker?folder_id=".concat(chatsListWidget.b), null);
                return jue.a;
            case 8:
                k77[] k77VarArr8 = ChatsListWidget.O0;
                return new we1(new r7e(new gu2(chatsListWidget, z ? 1 : 0)), new jrf(chatsListWidget, 0));
            default:
                k77[] k77VarArr9 = ChatsListWidget.O0;
                return new sr2(chatsListWidget.n0(), new gu2(chatsListWidget, 3));
        }
    }
}
