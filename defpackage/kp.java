package defpackage;

import android.content.Context;
import android.provider.Settings;
import java.util.WeakHashMap;

/* loaded from: classes2.dex */
public final class kp extends qpc {
    public static int[] m;
    public final WeakHashMap l;

    public kp(Context context, we5 we5Var) {
        super(context, we5Var);
        this.l = new WeakHashMap(1);
    }

    public final boolean s() {
        return this.g.getBoolean("app.messages.enable.animations", true);
    }

    public final int t() {
        return u()[3];
    }

    public final int[] u() {
        if (m == null) {
            Context context = this.f;
            m = new int[]{context.getResources().getColor(imb.led_1), context.getResources().getColor(imb.led_2), context.getResources().getColor(imb.led_3), context.getResources().getColor(imb.led_4), context.getResources().getColor(imb.led_5), context.getResources().getColor(imb.led_6), context.getResources().getColor(imb.led_7)};
        }
        return m;
    }

    public final String v(String str) {
        x97 x97Var = this.g;
        String string = x97Var.getString(str, "DEFAULT");
        if (!string.equals("DEFAULT") && !string.equals("_NONE_")) {
            if (x97Var.getBoolean("app.oldSounds", false)) {
                this.f.getResources();
                throw null;
            }
            if (string.equals(Settings.System.DEFAULT_NOTIFICATION_URI.toString())) {
                return "DEFAULT";
            }
        }
        return string;
    }

    public final void w(gze gzeVar) {
        udd.p("kp", "updateUserSettings, settings = %s", gzeVar);
        Long l = gzeVar.b;
        if (l != null) {
            k("app.notification.dontDisturbUntil", l);
        }
        Boolean bool = gzeVar.a;
        if (bool != null) {
            i("app.notification.show.new.users", bool.booleanValue());
        }
        int i = 2;
        String str = gzeVar.c;
        if (str != null) {
            int i2 = !str.equals("OFF") ? !str.equals("REPLY") ? 0 : 2 : 1;
            j(i2, "app.notification.dialogs.show");
            this.j.c(Integer.valueOf(i2));
        }
        String str2 = gzeVar.d;
        if (str2 != null) {
            if (str2.equals("OFF")) {
                i = 1;
            } else if (!str2.equals("REPLY")) {
                i = 0;
            }
            r(i);
        }
        String str3 = gzeVar.e;
        if (str3 != null) {
            l("app.notification.ringtone", str3);
        }
        String str4 = gzeVar.f;
        if (str4 != null) {
            l("app.notification.dialogs.ringtone", str4);
        }
        String str5 = gzeVar.g;
        if (str5 != null) {
            l("app.notification.chats.ringtone", str5);
        }
        Integer num = gzeVar.i;
        if (num != null) {
            j(h2g.o(num.intValue()), "app.notification.led.color");
        }
        if (gzeVar.h != null) {
            i("app.privacy.online.show", !r0.booleanValue());
        }
        Integer num2 = gzeVar.j;
        if (num2 != null) {
            j(h2g.o(num2.intValue()), "app.notification.dialogs.led.color");
        }
        Integer num3 = gzeVar.k;
        if (num3 != null) {
            j(h2g.o(num3.intValue()), "app.notification.chats.led.color");
        }
        Boolean bool2 = gzeVar.l;
        if (bool2 != null) {
            i("app.notification.vibrate", bool2.booleanValue());
        }
        Boolean bool3 = gzeVar.m;
        if (bool3 != null) {
            i("app.notification.dialogs.vibrate", bool3.booleanValue());
        }
        Boolean bool4 = gzeVar.n;
        if (bool4 != null) {
            i("app.notification.chats.vibrate", bool4.booleanValue());
        }
        int i3 = gzeVar.p;
        if (i3 != 0) {
            l("app.privacy.incoming.call", sxe.k(i3));
        }
        int i4 = gzeVar.o;
        if (i4 != 0) {
            l("app.privacy.chats.invite", sxe.k(i4));
        }
        fze fzeVar = gzeVar.q;
        if (fzeVar != null) {
            l("app.privacy.inactive.ttl", fzeVar.a);
        }
        int i5 = gzeVar.r;
        if (i5 != 0) {
            l("app.group.chat.call.notification.status", sxe.j(i5));
        }
        int i6 = gzeVar.s;
        if (i6 != 0) {
            l("app.suggest.stickers.status", sxe.l(i6));
        }
        Boolean bool5 = gzeVar.t;
        if (bool5 != null) {
            i("audio.transcription.enabled", bool5.booleanValue());
        }
        Boolean bool6 = gzeVar.u;
        if (bool6 != null) {
            i("app.privacy.safe_mode", bool6.booleanValue());
        }
        int i7 = gzeVar.v;
        if (i7 != 0) {
            l("app.privacy.search_by_phone", sxe.k(i7));
        }
    }
}
