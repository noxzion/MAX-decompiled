package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.chatscreen.ChatScreen;
import one.me.messages.list.ui.MessagesListWidget;

/* loaded from: classes.dex */
public final class sk2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ ChatScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk2(Continuation continuation, ChatScreen chatScreen) {
        super(2, continuation);
        this.Y = chatScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((sk2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new sk2(continuation, this.Y);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object objY;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        ChatScreen chatScreen = this.Y;
        if (i == 0) {
            wx3.H(obj);
            if (chatScreen.getView() != null && !chatScreen.E0().n()) {
                nn2 nn2VarL0 = chatScreen.L0();
                this.X = 1;
                objY = nn2VarL0.y(this);
                if (objY == pu3Var) {
                    return pu3Var;
                }
            }
            return jueVar;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        wx3.H(obj);
        objY = obj;
        long jLongValue = ((Number) objY).longValue();
        k77[] k77VarArr = ChatScreen.n1;
        sgc sgcVarE0 = chatScreen.E0();
        String str = chatScreen.O0;
        long j = chatScreen.getArgs().getLong("load_mark");
        long j2 = chatScreen.getArgs().getLong("message_id");
        Object obj2 = chatScreen.getArgs().get("highlights");
        List list = obj2 instanceof List ? (List) obj2 : null;
        if (list == null) {
            list = hw4.a;
        }
        MessagesListWidget messagesListWidget = new MessagesListWidget(str, jLongValue, j, list, j2, chatScreen.getArgs().getBoolean("highlight_message"), chatScreen.getArgs().getBoolean("from_forward"), null);
        messagesListWidget.M0 = chatScreen.c1;
        sgcVarE0.R(new vgc(messagesListWidget, null, null, null, false, -1));
        return jueVar;
    }
}
