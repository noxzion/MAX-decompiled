package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.messages.list.loader.MessageModel;
import one.me.messages.list.ui.MessagesListWidget;

/* loaded from: classes2.dex */
public final class l09 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MessagesListWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l09(Continuation continuation, MessagesListWidget messagesListWidget) {
        super(2, continuation);
        this.Y = messagesListWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        l09 l09Var = (l09) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        l09Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        l09 l09Var = new l09(continuation, this.Y);
        l09Var.X = obj;
        return l09Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        List list = (List) this.X;
        String str = this.Y.a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            tn7 tn7Var = tn7.X;
            int size = list.size();
            Object objX = o23.X(list);
            MessageModel messageModel = objX instanceof MessageModel ? (MessageModel) objX : null;
            String strM = messageModel != null ? messageModel.m() : null;
            Object objF0 = o23.f0(list);
            MessageModel messageModel2 = objF0 instanceof MessageModel ? (MessageModel) objF0 : null;
            fn6Var.d(tn7Var, str, "Got new messages on UI, size=" + size + ", first=" + strM + ", last=" + (messageModel2 != null ? messageModel2.m() : null), null);
        }
        this.Y.E0.E(list);
        return jue.a;
    }
}
