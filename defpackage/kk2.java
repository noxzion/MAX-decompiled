package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatscreen.ChatScreen;

/* loaded from: classes.dex */
public final class kk2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk2(Continuation continuation, ChatScreen chatScreen) {
        super(2, continuation);
        this.Y = chatScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        kk2 kk2Var = (kk2) n((cg6) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        kk2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        kk2 kk2Var = new kk2(continuation, this.Y);
        kk2Var.X = obj;
        return kk2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        cg6 cg6Var = (cg6) this.X;
        wia wiaVar = cg6Var == null ? null : new wia(new Long(cg6Var.b), cg6Var.d);
        k77[] k77VarArr = ChatScreen.n1;
        this.Y.D0().q(wiaVar);
        return jue.a;
    }
}
