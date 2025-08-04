package defpackage;

import android.content.Context;
import android.content.Intent;
import kotlin.coroutines.Continuation;
import one.me.notifications.settings.NotificationsSettingsScreen;

/* loaded from: classes2.dex */
public final class uq9 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ NotificationsSettingsScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uq9(Continuation continuation, NotificationsSettingsScreen notificationsSettingsScreen) {
        super(2, continuation);
        this.Y = notificationsSettingsScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        uq9 uq9Var = (uq9) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        uq9Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        uq9 uq9Var = new uq9(continuation, this.Y);
        uq9Var.X = obj;
        return uq9Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object kccVar;
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        boolean z = sg9Var instanceof a34;
        jue jueVar = jue.a;
        if (z) {
            lp9.c.R1((a34) sg9Var);
        } else if (sg9Var instanceof oq9) {
            String str = oyb.g;
            Context context = this.Y.getContext();
            try {
                Intent intent = new Intent();
                intent.setFlags(268435456);
                intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
                intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
                context.startActivity(intent);
                kccVar = jueVar;
            } catch (Throwable th) {
                kccVar = new kcc(th);
            }
            Throwable thA = mcc.a(kccVar);
            if (thA != null) {
                udd.s(oyb.g, "openNotificationsSettings: failed", thA);
            }
        }
        return jueVar;
    }
}
