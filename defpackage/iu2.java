package defpackage;

import android.view.View;
import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.chats.list.ChatsListWidget;

/* loaded from: classes.dex */
public final class iu2 extends l5e implements o26 {
    public /* synthetic */ hq2 X;
    public /* synthetic */ List Y;
    public /* synthetic */ List Z;
    public /* synthetic */ List w0;
    public final /* synthetic */ ChatsListWidget x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iu2(Continuation continuation, ChatsListWidget chatsListWidget) {
        super(5, continuation);
        this.x0 = chatsListWidget;
    }

    @Override // defpackage.o26
    public final Object m(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        iu2 iu2Var = new iu2((Continuation) obj5, this.x0);
        iu2Var.X = (hq2) obj;
        iu2Var.Y = (List) obj2;
        iu2Var.Z = (List) obj3;
        iu2Var.w0 = (List) obj4;
        jue jueVar = jue.a;
        iu2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        hq2 hq2Var = this.X;
        List list = this.Y;
        List list2 = this.Z;
        List list3 = this.w0;
        hq2 hq2Var2 = hq2.c;
        hw4 hw4Var = hw4.a;
        ChatsListWidget chatsListWidget = this.x0;
        if (hq2Var == hq2Var2) {
            chatsListWidget.E0.E(hw4Var);
        } else {
            chatsListWidget.E0.E(list);
        }
        chatsListWidget.D0.E(hq2Var.a);
        View view = chatsListWidget.getView();
        boolean z = hq2Var.b;
        if (view != null) {
            chatsListWidget.n0().setRefreshingNext(z);
        }
        chatsListWidget.F0.E(list2);
        cpf cpfVar = chatsListWidget.G0;
        if (z) {
            cpfVar.E(hw4Var);
        } else if (hhd.f(chatsListWidget.b, "all.chat.folder")) {
            cpfVar.E(list3);
        }
        return jue.a;
    }
}
