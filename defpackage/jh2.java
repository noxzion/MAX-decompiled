package defpackage;

import one.me.members.list.MembersListWidget;
import one.me.profile.screens.members.ChatMembersScreen;

/* loaded from: classes2.dex */
public final /* synthetic */ class jh2 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ChatMembersScreen b;

    public /* synthetic */ jh2(ChatMembersScreen chatMembersScreen, int i) {
        this.a = i;
        this.b = chatMembersScreen;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        ChatMembersScreen chatMembersScreen = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = ChatMembersScreen.y0;
                return new di2(62, chatMembersScreen.l0(), false);
            case 1:
                k77[] k77VarArr2 = ChatMembersScreen.y0;
                vz0 vz0Var = new vz0(0, chatMembersScreen.m0(), di2.class, "getMemberListActions", "getMemberListActions()Lkotlinx/coroutines/flow/Flow;", 0, 8);
                long jL0 = chatMembersScreen.l0();
                i6b i6bVar = i6b.a;
                return new lj8(new kh2(chatMembersScreen, 1), new h9(jL0, i6bVar.c(), i6bVar.getAccessor().d(o2b.class), i6bVar.d(), i6bVar.getAccessor().d(s2b.class), 1), vz0Var);
            default:
                k77[] k77VarArr3 = ChatMembersScreen.y0;
                long jL02 = chatMembersScreen.l0();
                String string = chatMembersScreen.getArgs().getString("profile:memberslist:type");
                if (string == null) {
                    string = "";
                }
                return new MembersListWidget(chatMembersScreen.o, new aj8(jL02, ch2.valueOf(string), (Integer) null, 12), null);
        }
    }
}
