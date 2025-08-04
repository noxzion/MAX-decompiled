package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.chats.tab.ChatsTabWidget;

/* loaded from: classes.dex */
public final class hw2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatsTabWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw2(Continuation continuation, ChatsTabWidget chatsTabWidget) {
        super(2, continuation);
        this.Y = chatsTabWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        hw2 hw2Var = (hw2) n((List) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        hw2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        hw2 hw2Var = new hw2(continuation, this.Y);
        hw2Var.X = obj;
        return hw2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        List list = (List) this.X;
        ChatsTabWidget chatsTabWidget = this.Y;
        chatsTabWidget.B0.i(list);
        chatsTabWidget.D0.M(list);
        return jue.a;
    }
}
