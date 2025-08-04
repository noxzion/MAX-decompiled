package defpackage;

import one.me.messages.list.ui.contextmenu.MessageContextMenuBottomSheet;

/* loaded from: classes2.dex */
public final /* synthetic */ class jo8 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ MessageContextMenuBottomSheet b;

    public /* synthetic */ jo8(MessageContextMenuBottomSheet messageContextMenuBottomSheet, int i) {
        this.a = i;
        this.b = messageContextMenuBottomSheet;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        MessageContextMenuBottomSheet messageContextMenuBottomSheet = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = MessageContextMenuBottomSheet.d1;
                messageContextMenuBottomSheet.getClass();
                k77[] k77VarArr2 = MessageContextMenuBottomSheet.d1;
                k77 k77Var = k77VarArr2[9];
                jr jrVar = messageContextMenuBottomSheet.O0;
                if (!((Boolean) jrVar.a(messageContextMenuBottomSheet)).booleanValue()) {
                    k77 k77Var2 = k77VarArr2[9];
                    jrVar.b(messageContextMenuBottomSheet, Boolean.TRUE);
                    Object targetController = messageContextMenuBottomSheet.getTargetController();
                    tq3 tq3Var = targetController instanceof tq3 ? (tq3) targetController : null;
                    if (tq3Var != null) {
                        tq3Var.onDismiss();
                    }
                }
                return jue.a;
            case 1:
                k77[] k77VarArr3 = MessageContextMenuBottomSheet.d1;
                k77[] k77VarArr4 = MessageContextMenuBottomSheet.d1;
                k77 k77Var3 = k77VarArr4[6];
                long jLongValue = ((Number) messageContextMenuBottomSheet.L0.a(messageContextMenuBottomSheet)).longValue();
                k77 k77Var4 = k77VarArr4[7];
                long jLongValue2 = ((Number) messageContextMenuBottomSheet.M0.a(messageContextMenuBottomSheet)).longValue();
                k77 k77Var5 = k77VarArr4[8];
                return new cl8(jLongValue, jLongValue2, ((Number) messageContextMenuBottomSheet.N0.a(messageContextMenuBottomSheet)).longValue());
            default:
                k77[] k77VarArr5 = MessageContextMenuBottomSheet.d1;
                return Boolean.valueOf(messageContextMenuBottomSheet.D0().w());
        }
    }
}
