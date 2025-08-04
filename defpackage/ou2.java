package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chats.list.ChatsListWidget;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes.dex */
public final class ou2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatsListWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ou2(Continuation continuation, ChatsListWidget chatsListWidget) {
        super(2, continuation);
        this.Y = chatsListWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ou2 ou2Var = (ou2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ou2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ou2 ou2Var = new ou2(continuation, this.Y);
        ou2Var.X = obj;
        return ou2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        boolean zBooleanValue = ((Boolean) this.X).booleanValue();
        k77[] k77VarArr = ChatsListWidget.O0;
        ChatsListWidget chatsListWidget = this.Y;
        if (zBooleanValue) {
            OneMeButton oneMeButton = chatsListWidget.m0().N0;
            oneMeButton.setText((CharSequence) null);
            oneMeButton.setOnClickListener(null);
            oneMeButton.setVisibility(8);
        } else {
            chatsListWidget.m0().x(chatsListWidget.getContext().getString(jtb.chats_list_empty_state_action), new d5(18, chatsListWidget));
        }
        return jue.a;
    }
}
