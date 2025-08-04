package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.notifications.settings.screens.other.OtherNotificationsSettingsScreen;

/* loaded from: classes2.dex */
public final class sga extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ OtherNotificationsSettingsScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sga(Continuation continuation, OtherNotificationsSettingsScreen otherNotificationsSettingsScreen) {
        super(2, continuation);
        this.Y = otherNotificationsSettingsScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        sga sgaVar = (sga) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        sgaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        sga sgaVar = new sga(continuation, this.Y);
        sgaVar.X = obj;
        return sgaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.Y.c.E((List) this.X);
        return jue.a;
    }
}
