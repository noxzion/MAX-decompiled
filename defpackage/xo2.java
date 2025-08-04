package defpackage;

import kotlin.coroutines.Continuation;
import one.me.startconversation.chattitleicon.ChatTitleIconScreen;

/* loaded from: classes2.dex */
public final class xo2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatTitleIconScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xo2(Continuation continuation, ChatTitleIconScreen chatTitleIconScreen) {
        super(2, continuation);
        this.Y = chatTitleIconScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        xo2 xo2Var = (xo2) n((yo2) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        xo2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        xo2 xo2Var = new xo2(continuation, this.Y);
        xo2Var.X = obj;
        return xo2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        if (hhd.f((yo2) this.X, yo2.a)) {
            k77[] k77VarArr = ChatTitleIconScreen.D0;
            ChatTitleIconScreen chatTitleIconScreen = this.Y;
            chatTitleIconScreen.o0().setProgressEnabled(false);
            hba hbaVar = new hba(chatTitleIconScreen);
            hbaVar.h(new hge(lca.b));
            hbaVar.j();
        }
        return jue.a;
    }
}
