package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.Context;
import android.media.AudioAttributes;
import android.net.Uri;
import android.provider.Settings;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class en9 {
    public final Context a;
    public final h7a b;
    public final o54 c;
    public final b4a d;
    public final g2b e;
    public NotificationManager f;

    public en9(Context context, h7a h7aVar, o54 o54Var, b4a b4aVar, g2b g2bVar) {
        this.a = context;
        this.b = h7aVar;
        this.c = o54Var;
        this.d = b4aVar;
        this.e = g2bVar;
    }

    public final dn9 a() {
        this.c.getClass();
        return new dn9("ru.oneme.app.new.activeCalls", this.a.getString(avb.tt_notif_category_active_calls), false, false, null, false, null, false, 2, false);
    }

    public final dn9 b() {
        j2b j2bVar = (j2b) this.e;
        boolean z = !j2bVar.c.v("app.notification.chats.ringtone").equals("_NONE_");
        Uri uriH = h(false);
        this.c.getClass();
        return new dn9("ru.oneme.app.chats", this.a.getString(avb.tt_notif_category_chats), z, j2bVar.c.g.getBoolean("app.notification.chats.vibrate", true), uriH, j2bVar.c.g.getBoolean("app.notification.important.priority", true), null, false, -1000, true);
    }

    public final dn9 c() {
        j2b j2bVar = (j2b) this.e;
        boolean z = !j2bVar.c.v("app.notification.ringtone").equals("_NONE_");
        Uri uriH = h(true);
        this.c.getClass();
        return new dn9("ru.oneme.app.dialogs", this.a.getString(avb.tt_notif_category_dialogs), z, j2bVar.c.c("app.notification.vibrate", true), uriH, j2bVar.c.g.getBoolean("app.notification.important.priority", true), null, false, -1000, true);
    }

    public final dn9 d() {
        this.b.getClass();
        this.c.getClass();
        return new dn9("ru.oneme.app.inapp.2", this.a.getString(avb.tt_notif_category_inapp), true, ((j2b) this.e).c.g.getBoolean("app.notification.in.app.vibrate", true), null, false, new long[]{0, 100}, false, -1000, true);
    }

    public final void e(dn9 dn9Var) {
        StringBuilder sb = new StringBuilder("createChannel: ");
        String str = dn9Var.a;
        sb.append(str);
        udd.q("en9", sb.toString());
        int i = dn9Var.c ? dn9Var.f ? 4 : 3 : 2;
        if (dn9Var.h) {
            i = 5;
        }
        int i2 = dn9Var.i;
        if (i2 != -1000) {
            i = i2;
        }
        NotificationChannel notificationChannel = new NotificationChannel(str, dn9Var.b, i);
        Uri uri = dn9Var.e;
        if (uri != null) {
            this.c.getClass();
            notificationChannel.setSound(uri, new AudioAttributes.Builder().setContentType(4).setUsage(str.equals("ru.oneme.app.new.incomingCalls.") ? 6 : 5).build());
        } else {
            notificationChannel.setSound(null, null);
        }
        notificationChannel.enableVibration(dn9Var.d);
        long[] jArr = dn9Var.g;
        if (jArr != null && jArr.length > 0) {
            notificationChannel.setVibrationPattern(jArr);
        }
        notificationChannel.enableLights(true);
        this.b.d();
        notificationChannel.setLightColor(-16745729);
        String strB = this.d.b(str);
        if (strB != null) {
            notificationChannel.setGroup(strB);
        }
        notificationChannel.setShowBadge(dn9Var.j);
        i().createNotificationChannel(notificationChannel);
    }

    public final void f() {
        b4a b4aVar = this.d;
        List<NotificationChannelGroup> notificationChannelGroups = ((NotificationManager) b4aVar.e.getValue()).getNotificationChannelGroups();
        if (notificationChannelGroups != null) {
            bs bsVar = new bs(0);
            Iterator<T> it = notificationChannelGroups.iterator();
            while (it.hasNext()) {
                bsVar.add(((NotificationChannelGroup) it.next()).getId());
            }
            if (!bsVar.contains("ru.oneme.app.notifications.group.chats")) {
                b4aVar.a(whc.z, "ru.oneme.app.notifications.group.chats");
            }
            if (!bsVar.contains("ru.oneme.app.notifications.group.other")) {
                b4aVar.a(whc.A, "ru.oneme.app.notifications.group.other");
            }
            if (!bsVar.contains("ru.oneme.app.notifications.group.calls")) {
                b4aVar.a(whc.y, "ru.oneme.app.notifications.group.calls");
            }
        }
        List<NotificationChannel> notificationChannels = i().getNotificationChannels();
        HashSet hashSet = new HashSet();
        Iterator<NotificationChannel> it2 = notificationChannels.iterator();
        while (it2.hasNext()) {
            hashSet.add(it2.next().getId());
        }
        this.c.getClass();
        if (!hashSet.contains("ru.oneme.app.chats")) {
            e(b());
            hashSet.add("ru.oneme.app.chats");
        }
        if (!hashSet.contains("ru.oneme.app.dialogs")) {
            e(c());
            hashSet.add("ru.oneme.app.dialogs");
        }
        boolean zContains = hashSet.contains("ru.oneme.app.misc");
        g2b g2bVar = this.e;
        Context context = this.a;
        if (!zContains) {
            e(new dn9("ru.oneme.app.misc", context.getString(avb.tt_notif_category_misc), !r3.c.v("app.notification.ringtone").equals("_NONE_"), ((j2b) g2bVar).c.c("app.notification.vibrate", true), h(true), false, null, false, -1000, false));
            hashSet.add("ru.oneme.app.misc");
        }
        if (!hashSet.contains("ru.oneme.app.inapp.2")) {
            e(d());
            hashSet.add("ru.oneme.app.inapp.2");
        }
        if (!hashSet.contains("ru.oneme.app.fileUpload")) {
            e(new dn9("ru.oneme.app.fileUpload", context.getString(avb.tt_notif_category_file_loading), false, false, null, false, null, false, -1000, false));
            hashSet.add("ru.oneme.app.fileUpload");
        }
        if (!hashSet.contains("ru.oneme.app.media")) {
            e(new dn9("ru.oneme.app.media", context.getString(avb.tt_notif_category_media), true, false, null, false, null, false, -1000, false));
            hashSet.add("ru.oneme.app.media");
        }
        if (hashSet.contains("ru.oneme.app.incomingCalls")) {
            try {
                i().deleteNotificationChannel("ru.oneme.app.incomingCalls");
            } catch (Throwable unused) {
            }
        }
        if (hashSet.contains("ru.oneme.app.activeCalls")) {
            try {
                i().deleteNotificationChannel("ru.oneme.app.activeCalls");
            } catch (Throwable unused2) {
            }
        }
        if (!hashSet.contains("ru.oneme.app.new.incomingCalls.")) {
            e(new dn9("ru.oneme.app.new.incomingCalls.", context.getString(avb.tt_notif_category_incoming_calls), false, ((j2b) g2bVar).c.c("app.notification.vibrate", true), null, true, null, true, -1000, false));
            hashSet.add("ru.oneme.app.new.incomingCalls.");
        }
        if (!hashSet.contains("ru.oneme.app.new.activeCalls")) {
            e(a());
            hashSet.add("ru.oneme.app.new.activeCalls");
        }
        if (hashSet.contains("ru.oneme.app.liveLocation")) {
            return;
        }
        e(new dn9("ru.oneme.app.liveLocation", context.getString(avb.tt_notif_category_live_location), false, false, null, false, null, false, -1000, false));
        hashSet.add("ru.oneme.app.liveLocation");
    }

    public final NotificationChannel g(String str) {
        if (r1g.p(str)) {
            return null;
        }
        for (NotificationChannel notificationChannel : i().getNotificationChannels()) {
            if (str.equals(notificationChannel.getId())) {
                return notificationChannel;
            }
        }
        return null;
    }

    public final Uri h(boolean z) {
        j2b j2bVar = (j2b) this.e;
        String strV = z ? j2bVar.c.v("app.notification.ringtone") : j2bVar.c.v("app.notification.chats.ringtone");
        if (!"DEFAULT".equals(strV)) {
            return Uri.parse(strV);
        }
        this.b.getClass();
        return Settings.System.DEFAULT_NOTIFICATION_URI;
    }

    public final NotificationManager i() {
        if (this.f == null) {
            this.f = (NotificationManager) this.a.getSystemService("notification");
        }
        return this.f;
    }
}
