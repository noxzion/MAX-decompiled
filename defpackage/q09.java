package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.messages.list.ui.MessagesListWidget;

/* loaded from: classes2.dex */
public final class q09 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MessagesListWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q09(Continuation continuation, MessagesListWidget messagesListWidget) {
        super(2, continuation);
        this.Y = messagesListWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        q09 q09Var = (q09) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        q09Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        q09 q09Var = new q09(continuation, this.Y);
        q09Var.X = obj;
        return q09Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        vzb vzbVar;
        wx3.H(obj);
        ozb ozbVar = (ozb) this.X;
        k77[] k77VarArr = MessagesListWidget.b1;
        MessagesListWidget messagesListWidget = this.Y;
        messagesListWidget.getClass();
        if (!(ozbVar instanceof ozb)) {
            throw new NoWhenBranchMatchedException();
        }
        if ((!ozbVar.e || messagesListWidget.o0().a(ozbVar.c)) && (vzbVar = messagesListWidget.a1) != null) {
            vzbVar.e(ozbVar.b, ozbVar.a, ozbVar.d);
        }
        return jue.a;
    }
}
