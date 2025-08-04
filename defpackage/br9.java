package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class br9 extends l5e implements i26 {
    public final /* synthetic */ cr9 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public br9(cr9 cr9Var, Continuation continuation) {
        super(2, continuation);
        this.X = cr9Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        br9 br9Var = (br9) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        br9Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new br9(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k77[] k77VarArr = cr9.G0;
        cr9 cr9Var = this.X;
        kp kpVar = (kp) cr9Var.q();
        kpVar.k("app.notification.dontDisturbUntil", 0L);
        kpVar.i("app.notification.show.text", true);
        kpVar.l("app.notification.ringtone", null);
        kpVar.i("app.notification.vibrate", true);
        kpVar.j(kpVar.t(), "app.notification.led.color");
        kpVar.j(0, "app.notification.dialogs.show");
        kpVar.j.c(0);
        kpVar.l("app.notification.dialogs.ringtone", null);
        kpVar.i("app.notification.dialogs.vibrate", true);
        kpVar.j(kpVar.t(), "app.notification.dialogs.led.color");
        kpVar.r(0);
        kpVar.l("app.notification.chats.ringtone", null);
        kpVar.i("app.notification.chats.vibrate", true);
        kpVar.j(kpVar.t(), "app.notification.chats.led.color");
        kpVar.l("app.group.chat.call.notification.status", "ON");
        kpVar.i("app.notification.in.app.sound", true);
        kpVar.i("app.notification.in.app.vibrate", true);
        kpVar.i("app.notification.show.new.users", true);
        kpVar.i("app.notification.show.drafts", true);
        pk pkVar = (pk) cr9Var.o.getValue();
        pkVar.getClass();
        ((gy9) pkVar).t(null, true);
        grd grdVar = cr9Var.B0;
        grdVar.m(null, new Integer(((Number) grdVar.getValue()).intValue() + 1));
        return jue.a;
    }
}
