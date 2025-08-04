package defpackage;

import one.me.members.list.MembersListWidget;
import one.me.profile.screens.members.compact.ChatMembersCompactWidget;

/* loaded from: classes2.dex */
public final /* synthetic */ class eh2 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ChatMembersCompactWidget b;

    public /* synthetic */ eh2(ChatMembersCompactWidget chatMembersCompactWidget, int i) {
        this.a = i;
        this.b = chatMembersCompactWidget;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        ChatMembersCompactWidget chatMembersCompactWidget = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = ChatMembersCompactWidget.Z;
                return new MembersListWidget(chatMembersCompactWidget.b, new aj8(chatMembersCompactWidget.l0(), ch2.MEMBER, (Integer) 10, 4), null);
            case 1:
                k77[] k77VarArr2 = ChatMembersCompactWidget.Z;
                return new di2(60, chatMembersCompactWidget.l0(), true);
            default:
                k77[] k77VarArr3 = ChatMembersCompactWidget.Z;
                vz0 vz0Var = new vz0(0, chatMembersCompactWidget.m0(), di2.class, "getMemberListActions", "getMemberListActions()Lkotlinx/coroutines/flow/Flow;", 0, 7);
                long jL0 = chatMembersCompactWidget.l0();
                i6b i6bVar = i6b.a;
                return new lj8(new l(22, chatMembersCompactWidget), new h9(jL0, i6bVar.c(), i6bVar.getAccessor().d(o2b.class), i6bVar.d(), i6bVar.getAccessor().d(s2b.class), 1), vz0Var);
        }
    }
}
