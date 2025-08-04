package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatscreen.ChatScreen;

/* loaded from: classes.dex */
public final class vk2 extends l5e implements i26 {
    public /* synthetic */ boolean X;
    public final /* synthetic */ ChatScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vk2(Continuation continuation, ChatScreen chatScreen) {
        super(2, continuation);
        this.Y = chatScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        vk2 vk2Var = (vk2) n(bool, (Continuation) obj2);
        jue jueVar = jue.a;
        vk2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        vk2 vk2Var = new vk2(continuation, this.Y);
        vk2Var.X = ((Boolean) obj).booleanValue();
        return vk2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        if (this.X) {
            rr3 rr3Var = this.Y;
            rr3Var.getRouter().B(rr3Var);
        }
        return jue.a;
    }
}
