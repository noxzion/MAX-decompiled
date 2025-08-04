package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatscreen.ChatScreen;

/* loaded from: classes.dex */
public final class gl2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gl2(Continuation continuation, ChatScreen chatScreen) {
        super(2, continuation);
        this.Y = chatScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        gl2 gl2Var = (gl2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        gl2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        gl2 gl2Var = new gl2(continuation, this.Y);
        gl2Var.X = obj;
        return gl2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        nt8 nt8Var = (nt8) this.X;
        k77[] k77VarArr = ChatScreen.n1;
        ChatScreen chatScreen = this.Y;
        if (chatScreen.L0().e1.a.getValue() != null) {
            if (nt8Var == null) {
                ChatScreen.v0(chatScreen, iq0.c);
            } else {
                ChatScreen.v0(chatScreen, iq0.a);
            }
        }
        return jue.a;
    }
}
