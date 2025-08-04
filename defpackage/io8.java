package defpackage;

import one.me.messages.list.ui.contextmenu.MessageContextMenuBottomSheet;

/* loaded from: classes2.dex */
public final /* synthetic */ class io8 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ MessageContextMenuBottomSheet b;

    public /* synthetic */ io8(MessageContextMenuBottomSheet messageContextMenuBottomSheet, int i) {
        this.a = i;
        this.b = messageContextMenuBottomSheet;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        jue jueVar = jue.a;
        MessageContextMenuBottomSheet messageContextMenuBottomSheet = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = MessageContextMenuBottomSheet.d1;
                messageContextMenuBottomSheet.r0(true);
                break;
            case 1:
                k77[] k77VarArr2 = MessageContextMenuBottomSheet.d1;
                messageContextMenuBottomSheet.z0(((pq3) obj).a);
                break;
            default:
                k77[] k77VarArr3 = MessageContextMenuBottomSheet.d1;
                messageContextMenuBottomSheet.z0(((pq3) obj).a);
                break;
        }
        return jueVar;
    }
}
