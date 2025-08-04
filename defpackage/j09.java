package defpackage;

import one.me.messages.list.ui.MessagesListWidget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

/* loaded from: classes2.dex */
public final class j09 implements iw8 {
    public final /* synthetic */ int a;
    public final /* synthetic */ MessagesListWidget b;

    public /* synthetic */ j09(MessagesListWidget messagesListWidget, int i) {
        this.a = i;
        this.b = messagesListWidget;
    }

    @Override // defpackage.iw8
    public final void a() {
        switch (this.a) {
            case 0:
                MessagesListWidget messagesListWidget = this.b;
                if (messagesListWidget.getView() != null) {
                    if (!messagesListWidget.o0().b()) {
                        udd.T("ScrollEvent", "Can't process itemsChangedCallback because scroll is not meet requirements", new Object[0]);
                        break;
                    } else {
                        messagesListWidget.n0().I.f(this);
                        break;
                    }
                } else {
                    udd.T("ScrollEvent", "Can't process itemsChangedCallback because root view is null", new Object[0]);
                    break;
                }
            default:
                MessagesListWidget messagesListWidget2 = this.b;
                e09 e09Var = messagesListWidget2.S0;
                EndlessRecyclerView2 endlessRecyclerView2Q0 = messagesListWidget2.q0();
                if (!e09Var.c) {
                    e09Var.b(endlessRecyclerView2Q0, 0, 0);
                }
                messagesListWidget2.Q0.b(messagesListWidget2.q0(), 0, 0);
                break;
        }
    }

    @Override // defpackage.iw8
    public final String getTag() {
        switch (this.a) {
            case 0:
                return "ScrollEvent";
            default:
                return "ReadMarkUpdater";
        }
    }
}
