package defpackage;

import one.me.messages.list.ui.MessagesListWidget;
import one.me.messages.list.ui.contextmenu.MessageContextMenuBottomSheet;

/* loaded from: classes2.dex */
public final /* synthetic */ class ko8 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ sg9 b;

    public /* synthetic */ ko8(sg9 sg9Var, int i) {
        this.a = i;
        this.b = sg9Var;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        jue jueVar = jue.a;
        sg9 sg9Var = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = MessageContextMenuBottomSheet.d1;
                bx8.c.R1((a34) sg9Var);
                break;
            case 1:
                k77[] k77VarArr2 = MessagesListWidget.b1;
                rfa rfaVar = (rfa) sg9Var;
                bx8.c.P1().b(":call-user?opponent_id=" + rfaVar.b + "&video_enabled=" + rfaVar.c, null);
                break;
            default:
                k77[] k77VarArr3 = MessagesListWidget.b1;
                bx8.c.P1().b(":call-join-link?link=".concat(((ffa) sg9Var).d), null);
                break;
        }
        return jueVar;
    }

    public /* synthetic */ ko8(MessageContextMenuBottomSheet messageContextMenuBottomSheet, sg9 sg9Var) {
        this.a = 0;
        this.b = sg9Var;
    }
}
