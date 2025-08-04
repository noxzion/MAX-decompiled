package defpackage;

import one.me.profile.screens.members.ChatMembersScreen;

/* loaded from: classes2.dex */
public final /* synthetic */ class kh2 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ChatMembersScreen b;

    public /* synthetic */ kh2(ChatMembersScreen chatMembersScreen, int i) {
        this.a = i;
        this.b = chatMembersScreen;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        jue jueVar = jue.a;
        ChatMembersScreen chatMembersScreen = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = ChatMembersScreen.y0;
                chatMembersScreen.getRouter().C();
                return jueVar;
            case 1:
                ((Long) obj).getClass();
                k77[] k77VarArr2 = ChatMembersScreen.y0;
                return chatMembersScreen.m0().r();
            default:
                k77[] k77VarArr3 = ChatMembersScreen.y0;
                lj8 lj8VarN0 = chatMembersScreen.n0();
                lj8VarN0.Z.m(null, qw4.a);
                return jueVar;
        }
    }
}
