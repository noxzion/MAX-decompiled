package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chats.search.ChatsListSearchScreen;

/* loaded from: classes.dex */
public final class cs2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatsListSearchScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cs2(Continuation continuation, ChatsListSearchScreen chatsListSearchScreen) {
        super(2, continuation);
        this.Y = chatsListSearchScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        cs2 cs2Var = (cs2) n((sg9) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        cs2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        cs2 cs2Var = new cs2(continuation, this.Y);
        cs2Var.X = obj;
        return cs2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        bm3.p(this.Y);
        if (sg9Var instanceof gfa) {
            zu2 zu2Var = zu2.c;
            long jLongValue = ((Number) ((gfa) sg9Var).a).longValue();
            zu2Var.P1().b(":settings/folder/by-chat?id=" + jLongValue, null);
        } else if (sg9Var instanceof s69) {
            zu2.c.P1().b(us8.j(((Number) ((s69) sg9Var).a).longValue(), ":profile/change-owner?chat_id=", "&leave_chat=true"), null);
        } else if (sg9Var instanceof a34) {
            zu2.c.R1((a34) sg9Var);
        }
        return jue.a;
    }
}
