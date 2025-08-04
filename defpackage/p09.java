package defpackage;

import kotlin.coroutines.Continuation;
import one.me.messages.list.ui.MessagesListWidget;

/* loaded from: classes2.dex */
public final class p09 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MessagesListWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p09(Continuation continuation, MessagesListWidget messagesListWidget) {
        super(2, continuation);
        this.Y = messagesListWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        p09 p09Var = (p09) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        p09Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        p09 p09Var = new p09(continuation, this.Y);
        p09Var.X = obj;
        return p09Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        zue zueVar = (zue) this.X;
        long jA = zueVar.a();
        k77[] k77VarArr = MessagesListWidget.b1;
        MessagesListWidget messagesListWidget = this.Y;
        messagesListWidget.getClass();
        k77[] k77VarArr2 = MessagesListWidget.b1;
        k77 k77Var = k77VarArr2[2];
        messagesListWidget.o.b(messagesListWidget, Long.valueOf(jA));
        wue wueVar = messagesListWidget.J0;
        if (wueVar != null) {
            k77 k77Var2 = k77VarArr2[4];
            jr jrVar = messagesListWidget.Y;
            wueVar.c = ((Boolean) jrVar.a(messagesListWidget)).booleanValue() ? 0L : zueVar.a();
            k77 k77Var3 = k77VarArr2[3];
            if (((Boolean) messagesListWidget.X.a(messagesListWidget)).booleanValue()) {
                k77 k77Var4 = k77VarArr2[4];
                if (!((Boolean) jrVar.a(messagesListWidget)).booleanValue()) {
                    messagesListWidget.n0().t1(new z09(messagesListWidget, zueVar));
                }
            }
            messagesListWidget.q0().Y();
            if (zueVar instanceof yue) {
                int iJ = messagesListWidget.E0.J(((yue) zueVar).a);
                if (iJ >= 0) {
                    messagesListWidget.Q0.e = -1;
                    messagesListWidget.q0().getLinearLayoutManager().n1(iJ, messagesListWidget.q0().getMeasuredHeight() - wueVar.i().getMeasuredHeight());
                }
            }
        }
        return jue.a;
    }
}
