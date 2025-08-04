package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.notifications.settings.NotificationsSettingsScreen;

/* loaded from: classes2.dex */
public final class tq9 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ NotificationsSettingsScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tq9(Continuation continuation, NotificationsSettingsScreen notificationsSettingsScreen) {
        super(2, continuation);
        this.Y = notificationsSettingsScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        tq9 tq9Var = (tq9) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        tq9Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        tq9 tq9Var = new tq9(continuation, this.Y);
        tq9Var.X = obj;
        return tq9Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.Y.X.E((List) this.X);
        return jue.a;
    }
}
