package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.chats.search.ChatsListSearchScreen;

/* loaded from: classes.dex */
public final class zr2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatsListSearchScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zr2(Continuation continuation, ChatsListSearchScreen chatsListSearchScreen) {
        super(2, continuation);
        this.Y = chatsListSearchScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        zr2 zr2Var = (zr2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        zr2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        zr2 zr2Var = new zr2(continuation, this.Y);
        zr2Var.X = obj;
        return zr2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.Y.H0.E((List) this.X);
        return jue.a;
    }
}
