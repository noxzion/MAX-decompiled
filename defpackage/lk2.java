package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatscreen.ChatScreen;

/* loaded from: classes.dex */
public final class lk2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lk2(Continuation continuation, ChatScreen chatScreen) {
        super(2, continuation);
        this.Y = chatScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        lk2 lk2Var = (lk2) n((iq0) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        lk2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        lk2 lk2Var = new lk2(continuation, this.Y);
        lk2Var.X = obj;
        return lk2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object value;
        wx3.H(obj);
        iq0 iq0Var = (iq0) this.X;
        k77[] k77VarArr = ChatScreen.n1;
        ChatScreen chatScreen = this.Y;
        nx8 nx8VarD0 = chatScreen.D0();
        boolean zF = hhd.f(iq0Var.name(), "SEARCH");
        grd grdVar = nx8VarD0.b;
        do {
            value = grdVar.getValue();
            ((Boolean) value).getClass();
        } while (!grdVar.b(value, Boolean.valueOf(zF)));
        ChatScreen.v0(chatScreen, iq0Var);
        return jue.a;
    }
}
