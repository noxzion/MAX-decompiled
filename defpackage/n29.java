package defpackage;

import kotlin.coroutines.Continuation;
import one.me.messages.settings.MessagesSettingsScreen;

/* loaded from: classes2.dex */
public final class n29 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MessagesSettingsScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n29(Continuation continuation, MessagesSettingsScreen messagesSettingsScreen) {
        super(2, continuation);
        this.Y = messagesSettingsScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        n29 n29Var = (n29) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        n29Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        n29 n29Var = new n29(continuation, this.Y);
        n29Var.X = obj;
        return n29Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        if (sg9Var instanceof a34) {
            l29.c.R1((a34) sg9Var);
        }
        return jue.a;
    }
}
