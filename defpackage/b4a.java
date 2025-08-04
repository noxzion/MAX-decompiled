package defpackage;

import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.Context;

/* loaded from: classes.dex */
public final class b4a {
    public final Context a;
    public final bs b;
    public final bs c;
    public final bs d;
    public final r7e e;

    public b4a(Context context, o54 o54Var) {
        this.a = context;
        o54Var.getClass();
        this.b = kjd.d("ru.oneme.app.dialogs", "ru.oneme.app.chats", "ru.oneme.app.inapp.2");
        this.c = kjd.d("ru.oneme.app.new.incomingCalls.", "ru.oneme.app.new.activeCalls");
        this.d = kjd.d("ru.oneme.app.misc", "ru.oneme.app.fileUpload", "ru.oneme.app.media");
        this.e = new r7e(new qk8(13, this));
    }

    public final void a(int i, String str) {
        ((NotificationManager) this.e.getValue()).createNotificationChannelGroup(new NotificationChannelGroup(str, this.a.getString(i)));
    }

    public final String b(String str) {
        if (this.b.contains(str)) {
            return "ru.oneme.app.notifications.group.chats";
        }
        if (this.d.contains(str)) {
            return "ru.oneme.app.notifications.group.other";
        }
        if (this.c.contains(str)) {
            return "ru.oneme.app.notifications.group.calls";
        }
        return null;
    }
}
