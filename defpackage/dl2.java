package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatscreen.ChatScreen;

/* loaded from: classes.dex */
public final class dl2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dl2(Continuation continuation, ChatScreen chatScreen) {
        super(2, continuation);
        this.Y = chatScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        dl2 dl2Var = (dl2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        dl2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        dl2 dl2Var = new dl2(continuation, this.Y);
        dl2Var.X = obj;
        return dl2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        if (sg9Var instanceof v03) {
            this.Y.getRouter().C();
        } else if (sg9Var instanceof a34) {
            ul2.c.R1((a34) sg9Var);
        }
        return jue.a;
    }
}
