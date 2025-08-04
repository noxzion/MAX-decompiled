package defpackage;

import one.me.messages.list.ui.MessagesListWidget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

/* loaded from: classes2.dex */
public final class s09 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ MessagesListWidget b;

    public /* synthetic */ s09(EndlessRecyclerView2 endlessRecyclerView2, MessagesListWidget messagesListWidget, int i) {
        this.a = i;
        this.b = messagesListWidget;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                MessagesListWidget messagesListWidget = this.b;
                vzb vzbVar = messagesListWidget.a1;
                if (vzbVar != null) {
                    messagesListWidget.q0().s0(vzbVar);
                    messagesListWidget.q0().m(vzbVar);
                    vzb vzbVar2 = messagesListWidget.a1;
                    if (vzbVar2 != null) {
                        vzbVar2.g = true;
                        break;
                    }
                }
                break;
            default:
                MessagesListWidget messagesListWidget2 = this.b;
                messagesListWidget2.U0.e(messagesListWidget2.q0(), true);
                break;
        }
    }
}
