package defpackage;

import one.me.messages.list.ui.MessagesListWidget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

/* loaded from: classes2.dex */
public final class a19 implements iw8 {
    public final /* synthetic */ MessagesListWidget a;

    public a19(MessagesListWidget messagesListWidget) {
        this.a = messagesListWidget;
    }

    @Override // defpackage.iw8
    public final void b() {
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "AutoPlayRegulator", "Player autoplay. Try start autoplay after recycler layout.", null);
        }
        MessagesListWidget messagesListWidget = this.a;
        k77[] k77VarArr = MessagesListWidget.b1;
        EndlessRecyclerView2 endlessRecyclerView2Q0 = messagesListWidget.q0();
        afa.a(endlessRecyclerView2Q0, new s09(endlessRecyclerView2Q0, this.a, 1));
        this.a.n0().I.f(this);
    }

    @Override // defpackage.iw8
    public final String getTag() {
        return "AutoPlayRegulator";
    }
}
