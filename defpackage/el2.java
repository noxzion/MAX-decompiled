package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatscreen.ChatScreen;

/* loaded from: classes.dex */
public final class el2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public el2(Continuation continuation, ChatScreen chatScreen) {
        super(2, continuation);
        this.Y = chatScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        el2 el2Var = (el2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        el2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        el2 el2Var = new el2(continuation, this.Y);
        el2Var.X = obj;
        return el2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ut8 ut8Var = (ut8) this.X;
        boolean z = true;
        if (ut8Var.b.getAction() != 3 && ut8Var.b.getAction() != 1) {
            z = false;
        }
        this.Y.D0 = z;
        return jue.a;
    }
}
