package defpackage;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.service.notification.StatusBarNotification;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import one.me.android.MainActivity;
import ru.ok.tamtam.android.services.NotificationTamService;

/* loaded from: classes.dex */
public final class o7a {
    public final Context a;
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public final t97 f;
    public final t97 g;
    public ip9 h;
    public NotificationManager i;
    public final String j;
    public final String k;

    public o7a(String str, String str2, Context context, t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6) {
        this.a = context;
        this.d = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        this.e = t97Var4;
        this.f = t97Var6;
        this.g = t97Var5;
        c();
        this.j = str;
        this.k = str2;
    }

    public final void a(int i) {
        ((h7a) this.d.getValue()).getClass();
        b(i, null);
    }

    public final void b(int i, String str) {
        Locale locale = Locale.ENGLISH;
        udd.q("o7a", "cancel: notificationId = " + i + ", notificationTag = " + str);
        j(true).b.cancel(str, i);
    }

    public final void c() {
        try {
            ((en9) this.e.getValue()).f();
        } catch (Throwable th) {
            udd.s("o7a", "fail to create missing channels", th);
            ((g15) this.f.getValue()).a(th);
        }
    }

    public final List d(String str) {
        try {
            List listAsList = Arrays.asList(i().getActiveNotifications());
            if (r1g.p(str)) {
                return listAsList;
            }
            if ((listAsList instanceof Collection) && listAsList.isEmpty()) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : listAsList) {
                try {
                    if (str.equals(((StatusBarNotification) obj).getTag())) {
                        arrayList.add(obj);
                    }
                } catch (Throwable th) {
                    throw new RuntimeException(th);
                }
            }
            return arrayList;
        } catch (Throwable unused) {
            return Collections.emptyList();
        }
    }

    public final fn9 e(si2 si2Var, int i, int i2) {
        int i3 = NotificationTamService.y0;
        Context context = this.a;
        Intent intent = new Intent(context, (Class<?>) NotificationTamService.class);
        intent.setAction("ru.ok.tamtam.action.DIRECT_REPLY");
        intent.putExtra("ru.ok.tamtam.extra.CHAT_SERVER_ID", si2Var.c);
        intent.putExtra("ru.ok.tamtam.extra.PUSH_ID", si2Var.a);
        intent.putExtra("ru.ok.tamtam.extra.EVENT_KEY", si2Var.b);
        intent.putExtra("ru.ok.tamtam.extra.MESSAGE_SERVER_ID", si2Var.l);
        PendingIntent service = PendingIntent.getService(context, i, intent, d8.I(intent, d8.l(134217728)));
        HashSet hashSet = new HashSet();
        u8c u8cVar = new u8c("ru.ok.tamtam.extra.TEXT_REPLY", context.getString(avb.tt_reply), null, true, 0, new Bundle(), hashSet);
        fn9 fn9Var = new fn9(i2, context.getString(avb.tt_reply), service);
        fn9Var.f = new ArrayList();
        fn9Var.f.add(u8cVar);
        fn9Var.g = 1;
        fn9Var.h = false;
        return fn9Var;
    }

    public final Intent f(boolean z) {
        sr7.c.getClass();
        Intent intentK = k(sr7.a2(null, z));
        if (z) {
            intentK.putExtra("push_action", "push_action_open_chats");
        }
        return intentK;
    }

    public final fn9 g(si2 si2Var, int i, int i2) {
        int i3 = NotificationTamService.y0;
        Context context = this.a;
        Intent intent = new Intent(context, (Class<?>) NotificationTamService.class);
        intent.setAction("ru.ok.tamtam.action.MARK_AS_READ");
        intent.putExtra("ru.ok.tamtam.extra.CHAT_SERVER_ID", si2Var.c);
        intent.putExtra("ru.ok.tamtam.extra.MARK", si2Var.m);
        intent.putExtra("ru.ok.tamtam.extra.PUSH_ID", si2Var.a);
        intent.putExtra("ru.ok.tamtam.extra.EVENT_KEY", si2Var.b);
        intent.putExtra("ru.ok.tamtam.extra.MESSAGE_SERVER_ID", si2Var.l);
        fn9 fn9Var = new fn9(i2, context.getString(avb.tt_mark_as_read), PendingIntent.getService(context, i, intent, d8.I(intent, d8.l(201326592))));
        fn9Var.g = 2;
        fn9Var.h = false;
        return fn9Var;
    }

    public final un9 h(String str, boolean z, boolean z2) {
        boolean zC;
        String strV;
        Uri uri;
        c();
        un9 un9Var = new un9(this.a, str);
        t97 t97Var = this.d;
        ((h7a) t97Var.getValue()).getClass();
        un9Var.F.icon = dob.ic_notification;
        ((h7a) t97Var.getValue()).d();
        un9Var.x = -16745729;
        un9Var.i(16, true);
        un9Var.f(((h7a) t97Var.getValue()).a.getString(ysb.oneme_app_name));
        un9Var.z = str;
        kp kpVar = ((j2b) ((g2b) this.b.getValue())).c;
        t97 t97Var2 = this.c;
        if (((kdf) ((aq) t97Var2.getValue())).c()) {
            zC = kpVar.g.getBoolean("app.notification.in.app.vibrate", true);
            strV = kpVar.c("app.notification.in.app.sound", true) ? kpVar.v("app.notification.ringtone") : null;
        } else {
            zC = kpVar.c("app.notification.vibrate", true);
            strV = kpVar.v("app.notification.ringtone");
        }
        int i = 0;
        boolean z3 = kpVar.g.getBoolean("app.notification.important.priority", true) && !((kdf) ((aq) t97Var2.getValue())).c();
        int iD = kpVar.d("app.notification.led.color", kpVar.t());
        if (z) {
            if (zC) {
                i = 2;
            } else {
                un9Var.F.vibrate = new long[0];
            }
            if (strV == null || "_NONE_".equals(strV)) {
                un9Var.p(null);
            } else {
                if ("DEFAULT".equals(strV)) {
                    ((h7a) t97Var.getValue()).getClass();
                    uri = Settings.System.DEFAULT_NOTIFICATION_URI;
                } else {
                    uri = Uri.parse(strV);
                }
                un9Var.p(uri);
            }
            un9Var.g(i);
        }
        if (iD != 0) {
            Notification notification = un9Var.F;
            notification.ledARGB = iD;
            notification.ledOnMS = 1000;
            notification.ledOffMS = 1000;
            notification.flags = (notification.flags & (-2)) | 1;
        }
        if (z3) {
            un9Var.k = 2;
        }
        un9Var.u = z2;
        return un9Var;
    }

    public final NotificationManager i() {
        if (this.i == null) {
            this.i = (NotificationManager) this.a.getSystemService("notification");
            c();
        }
        return this.i;
    }

    public final ip9 j(boolean z) {
        if (this.h == null) {
            this.h = new ip9(this.a);
        }
        if (z) {
            c();
        }
        return this.h;
    }

    public final Intent k(a34 a34Var) {
        sr7.c.getClass();
        Context context = this.a;
        String str = this.j;
        String str2 = this.k;
        Intent intent = new Intent(context, (Class<?>) MainActivity.class);
        intent.setAction("CUSTOM_DEEP_LINK");
        sr7.c.getClass();
        intent.setData(Uri.parse(str + "://" + str2 + "/" + a34Var.b));
        return intent;
    }

    public final void l(un9 un9Var, Intent intent, Intent intent2, int i, String str) {
        Context context = this.a;
        un9Var.g = d8.p(context, i, intent);
        if (intent2 != null) {
            un9Var.F.deleteIntent = PendingIntent.getService(context, i, intent2, d8.I(intent2, d8.l(134217728)));
        }
        Notification notificationB = un9Var.b();
        ((h7a) this.d.getValue()).e();
        j(true).a(str, i, notificationB);
        udd.P("o7a", "notify: tag = %s, id = %d, %s", str, Integer.valueOf(i), notificationB);
    }

    public final void m() {
        try {
            en9 en9Var = (en9) this.e.getValue();
            en9Var.c.getClass();
            NotificationChannel notificationChannelG = en9Var.g("ru.oneme.app.new.activeCalls");
            dn9 dn9VarA = en9Var.a();
            if (notificationChannelG == null) {
                en9Var.e(dn9VarA);
            } else if (notificationChannelG.getSound() != null || notificationChannelG.shouldVibrate() || notificationChannelG.getAudioAttributes() != null || notificationChannelG.getImportance() != 2) {
                en9Var.i().deleteNotificationChannel("ru.oneme.app.new.activeCalls");
                en9Var.e(dn9VarA);
            }
            udd.q("o7a", "recreateActiveCallChannelIfNeeded: created = $created");
        } catch (Throwable th) {
            udd.s("o7a", "recreateActiveCallChannelIfNeeded", th);
        }
    }
}
