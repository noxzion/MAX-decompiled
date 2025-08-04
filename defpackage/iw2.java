package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chats.tab.ChatsTabWidget;

/* loaded from: classes.dex */
public final class iw2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatsTabWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iw2(Continuation continuation, ChatsTabWidget chatsTabWidget) {
        super(2, continuation);
        this.Y = chatsTabWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        iw2 iw2Var = (iw2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        iw2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        iw2 iw2Var = new iw2(continuation, this.Y);
        iw2Var.X = obj;
        return iw2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        int iIntValue = ((Number) this.X).intValue();
        k77[] k77VarArr = ChatsTabWidget.F0;
        ChatsTabWidget chatsTabWidget = this.Y;
        if (chatsTabWidget.m0().getCurrentItem() != iIntValue || chatsTabWidget.l0().getSelectedTabPosition() != iIntValue) {
            chatsTabWidget.m0().e(iIntValue, false);
            chatsTabWidget.l0().q(iIntValue, 0.0f, true, true, true);
        }
        return jue.a;
    }
}
