package defpackage;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import one.me.messages.list.loader.MessageModel;
import one.me.messages.list.ui.MessagesListWidget;

/* loaded from: classes2.dex */
public final class d09 extends r6c {
    public int a = -1;
    public int b = -1;
    public final /* synthetic */ MessagesListWidget c;

    public d09(MessagesListWidget messagesListWidget) {
        this.c = messagesListWidget;
    }

    @Override // defpackage.r6c
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ipc ipcVar;
        LinearLayoutManager linearLayoutManagerQ = gp0.q(recyclerView);
        if (linearLayoutManagerQ == null) {
            throw new IllegalStateException("Only linear layout manger supported");
        }
        int iW0 = linearLayoutManagerQ.W0();
        int iY0 = linearLayoutManagerQ.Y0();
        if (iW0 == -1 || iY0 == -1) {
            return;
        }
        if (iW0 == this.a && iY0 == this.b) {
            return;
        }
        this.a = iW0;
        this.b = iY0;
        k77[] k77VarArr = MessagesListWidget.b1;
        MessagesListWidget messagesListWidget = this.c;
        zz8 zz8VarT0 = messagesListWidget.t0();
        uw8 uw8Var = messagesListWidget.E0;
        pg7 pg7Var = (pg7) o23.Y(iW0, uw8Var.o.f);
        MessageModel messageModelK = pg7Var instanceof MessageModel ? (MessageModel) pg7Var : pg7Var instanceof y62 ? uw8Var.K(iW0 + 1) : null;
        MessageModel messageModelK2 = uw8Var.K(iY0);
        zz8VarT0.getClass();
        if (messageModelK == null || messageModelK2 == null || (ipcVar = ((jpc) zz8VarT0.w1.a.getValue()).d) == null) {
            return;
        }
        long j = messageModelK.c;
        long j2 = ipcVar.b;
        if (j > j2 || j2 > messageModelK2.c) {
            return;
        }
        xs7.E(zz8VarT0.a, ((n3a) zz8VarT0.Y).b(), null, new my8(zz8VarT0, null), 2);
    }
}
