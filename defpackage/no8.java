package defpackage;

import kotlin.coroutines.Continuation;
import one.me.messages.list.ui.contextmenu.MessageContextMenuBottomSheet;

/* loaded from: classes2.dex */
public final class no8 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MessageContextMenuBottomSheet Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public no8(Continuation continuation, MessageContextMenuBottomSheet messageContextMenuBottomSheet) {
        super(2, continuation);
        this.Y = messageContextMenuBottomSheet;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        no8 no8Var = (no8) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        no8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        no8 no8Var = new no8(continuation, this.Y);
        no8Var.X = obj;
        return no8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        k77[] k77VarArr = MessageContextMenuBottomSheet.d1;
        MessageContextMenuBottomSheet messageContextMenuBottomSheet = this.Y;
        messageContextMenuBottomSheet.getClass();
        if (sg9Var instanceof a34) {
            messageContextMenuBottomSheet.r0(true);
            hq0 hq0Var = new hq0(messageContextMenuBottomSheet, new ko8(messageContextMenuBottomSheet, sg9Var));
            if (messageContextMenuBottomSheet.getRouter() != null) {
                messageContextMenuBottomSheet.getRouter().a(hq0Var);
            } else {
                messageContextMenuBottomSheet.addLifecycleListener(new s9(messageContextMenuBottomSheet, hq0Var, 7));
            }
        }
        return jue.a;
    }
}
