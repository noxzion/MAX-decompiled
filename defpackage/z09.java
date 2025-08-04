package defpackage;

import one.me.messages.list.ui.MessagesListWidget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

/* loaded from: classes2.dex */
public final class z09 implements iw8 {
    public final ue3 a;
    public final /* synthetic */ MessagesListWidget b;

    public z09(MessagesListWidget messagesListWidget, zue zueVar) {
        this.b = messagesListWidget;
        this.a = new ue3(messagesListWidget, this, zueVar, 4);
    }

    @Override // defpackage.iw8
    public final void a() {
        k77[] k77VarArr = MessagesListWidget.b1;
        MessagesListWidget messagesListWidget = this.b;
        EndlessRecyclerView2 endlessRecyclerView2Q0 = messagesListWidget.q0();
        ue3 ue3Var = this.a;
        endlessRecyclerView2Q0.removeCallbacks(ue3Var);
        messagesListWidget.q0().postDelayed(ue3Var, 350L);
    }

    @Override // defpackage.iw8
    public final void b() {
        k77[] k77VarArr = MessagesListWidget.b1;
        MessagesListWidget messagesListWidget = this.b;
        EndlessRecyclerView2 endlessRecyclerView2Q0 = messagesListWidget.q0();
        ue3 ue3Var = this.a;
        endlessRecyclerView2Q0.removeCallbacks(ue3Var);
        messagesListWidget.q0().postDelayed(ue3Var, 350L);
    }

    @Override // defpackage.iw8
    public final String getTag() {
        return "AfterOnDetach scroll to new message";
    }
}
