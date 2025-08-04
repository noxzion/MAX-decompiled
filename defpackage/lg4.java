package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.notifications.settings.screens.dialog.DialogNotificationsSettingsScreen;

/* loaded from: classes2.dex */
public final class lg4 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ DialogNotificationsSettingsScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lg4(Continuation continuation, DialogNotificationsSettingsScreen dialogNotificationsSettingsScreen) {
        super(2, continuation);
        this.Y = dialogNotificationsSettingsScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        lg4 lg4Var = (lg4) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        lg4Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        lg4 lg4Var = new lg4(continuation, this.Y);
        lg4Var.X = obj;
        return lg4Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.Y.c.E((List) this.X);
        return jue.a;
    }
}
