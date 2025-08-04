package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatscreen.ChatScreen;

/* loaded from: classes.dex */
public final class jl2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jl2(Continuation continuation, ChatScreen chatScreen) {
        super(2, continuation);
        this.Y = chatScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        jl2 jl2Var = (jl2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        jl2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        jl2 jl2Var = new jl2(continuation, this.Y);
        jl2Var.X = obj;
        return jl2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        y99 y99Var = (y99) this.X;
        k77[] k77VarArr = ChatScreen.n1;
        ChatScreen chatScreen = this.Y;
        chatScreen.getClass();
        if (y99Var.a > 0) {
            chatScreen.J0().c(String.valueOf(y99Var.a), y99Var.b, new gk2(chatScreen, 3), new ik2(chatScreen, 1));
        } else if (chatScreen.J0().b()) {
            chatScreen.J0().a();
        }
        return jue.a;
    }
}
