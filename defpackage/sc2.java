package defpackage;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.a;
import kotlin.coroutines.Continuation;
import one.me.profile.screens.media.ChatMediaListWidget;

/* loaded from: classes2.dex */
public final class sc2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatMediaListWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sc2(Continuation continuation, ChatMediaListWidget chatMediaListWidget) {
        super(2, continuation);
        this.Y = chatMediaListWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        sc2 sc2Var = (sc2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        sc2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        sc2 sc2Var = new sc2(continuation, this.Y);
        sc2Var.X = obj;
        return sc2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        le2 le2Var = (le2) this.X;
        ChatMediaListWidget chatMediaListWidget = this.Y;
        ChatMediaListWidget.l0(chatMediaListWidget).setRefreshingNext(false);
        a layoutManager = ChatMediaListWidget.l0(chatMediaListWidget).getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        Integer num = linearLayoutManager != null ? new Integer(linearLayoutManager.T0()) : null;
        f6c adapter = ChatMediaListWidget.l0(chatMediaListWidget).getAdapter();
        pc2 pc2Var = adapter instanceof pc2 ? (pc2) adapter : null;
        if (pc2Var != null) {
            pc2Var.E(le2Var.a);
        }
        if (num != null && num.intValue() == 0) {
            ChatMediaListWidget.l0(chatMediaListWidget).B0(0);
        }
        return jue.a;
    }
}
