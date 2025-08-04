package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.notifications.settings.screens.chat.ChatNotificationsSettingsScreen;

/* loaded from: classes2.dex */
public final class kj2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatNotificationsSettingsScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj2(Continuation continuation, ChatNotificationsSettingsScreen chatNotificationsSettingsScreen) {
        super(2, continuation);
        this.Y = chatNotificationsSettingsScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        kj2 kj2Var = (kj2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        kj2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        kj2 kj2Var = new kj2(continuation, this.Y);
        kj2Var.X = obj;
        return kj2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.Y.c.E((List) this.X);
        return jue.a;
    }
}
