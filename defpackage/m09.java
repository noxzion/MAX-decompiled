package defpackage;

import kotlin.coroutines.Continuation;
import one.me.messages.list.ui.MessagesListWidget;

/* loaded from: classes2.dex */
public final class m09 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MessagesListWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m09(Continuation continuation, MessagesListWidget messagesListWidget) {
        super(2, continuation);
        this.Y = messagesListWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        m09 m09Var = (m09) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        m09Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        m09 m09Var = new m09(continuation, this.Y);
        m09Var.X = obj;
        return m09Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        bpc bpcVar = (bpc) this.X;
        MessagesListWidget messagesListWidget = this.Y;
        String str = messagesListWidget.a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "Got new scrollEvent=" + bpcVar, null);
        }
        if (bpcVar.b) {
            messagesListWidget.o0().b();
        } else {
            messagesListWidget.n0().t1(new j09(messagesListWidget, 0));
        }
        return jue.a;
    }
}
