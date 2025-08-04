package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import one.me.messages.list.ui.MessagesListWidget;

/* loaded from: classes2.dex */
public final class h09 implements iw8 {
    public final /* synthetic */ MessagesListWidget a;
    public final /* synthetic */ AtomicInteger b;
    public final /* synthetic */ int c;
    public final /* synthetic */ jpc d;
    public final /* synthetic */ l7c e;

    public h09(MessagesListWidget messagesListWidget, AtomicInteger atomicInteger, int i, jpc jpcVar, l7c l7cVar) {
        this.a = messagesListWidget;
        this.b = atomicInteger;
        this.c = i;
        this.d = jpcVar;
        this.e = l7cVar;
    }

    @Override // defpackage.iw8
    public final void b() {
        k77[] k77VarArr = MessagesListWidget.b1;
        MessagesListWidget messagesListWidget = this.a;
        if (messagesListWidget.n0().w() != 0) {
            int i = this.c;
            if (this.b.compareAndSet(i, i + 1)) {
                MessagesListWidget.l0(messagesListWidget, this.d);
                z63 z63Var = (z63) this.e.a;
                if (z63Var != null) {
                    ((a73) z63Var).makeCompleting$kotlinx_coroutines_core(jue.a);
                }
            }
            messagesListWidget.n0().I.f(this);
        }
    }

    @Override // defpackage.iw8
    public final String getTag() {
        return "ScrollButton";
    }
}
