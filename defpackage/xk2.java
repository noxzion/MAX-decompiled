package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatscreen.ChatScreen;

/* loaded from: classes.dex */
public final class xk2 extends l5e implements i26 {
    public final /* synthetic */ ChatScreen X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk2(Continuation continuation, ChatScreen chatScreen) {
        super(2, continuation);
        this.X = chatScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        xk2 xk2Var = (xk2) n(bool, (Continuation) obj2);
        jue jueVar = jue.a;
        xk2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new xk2(continuation, this.X);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k77[] k77VarArr = ChatScreen.n1;
        this.X.w0();
        return jue.a;
    }
}
