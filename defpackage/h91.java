package defpackage;

import android.app.Application;
import android.app.PendingIntent;
import android.content.Intent;
import android.util.Base64;
import java.nio.charset.StandardCharsets;
import one.me.android.calls.CallNotifierBroadcastReceiver;
import one.me.android.calls.CallNotifierFixActivity;

/* loaded from: classes.dex */
public final class h91 {
    public final t97 a;

    public h91(t97 t97Var) {
        this.a = t97Var;
    }

    public static void b(Intent intent, k11 k11Var, boolean z) {
        intent.setAction("action-open-incoming");
        CharSequence charSequence = k11Var.b;
        if (charSequence == null) {
            charSequence = "";
        }
        intent.putExtra("incoming_param_name", charSequence);
        String str = k11Var.c;
        intent.putExtra("incoming_param_avatar", str != null ? Base64.encodeToString(str.getBytes(StandardCharsets.UTF_8), 0) : null);
        Long l = k11Var.a;
        intent.putExtra("incoming_param_chat_id", l != null ? l.longValue() : 0L);
        intent.putExtra("incoming_param_is_video", z);
        intent.setFlags(268435456);
    }

    public final PendingIntent a(Application application, u16 u16Var) {
        if (d1f.a >= 31) {
            Intent intent = new Intent(application, (Class<?>) CallNotifierFixActivity.class);
            u16Var.invoke(intent);
            return PendingIntent.getActivity(application, 0, intent, 201326592);
        }
        Intent intent2 = new Intent(application, (Class<?>) CallNotifierBroadcastReceiver.class);
        u16Var.invoke(intent2);
        return PendingIntent.getBroadcast(application, 0, intent2, 201326592);
    }

    public final Application c() {
        return (Application) this.a.getValue();
    }

    public final PendingIntent d() {
        Application applicationC = c();
        if (d1f.a >= 31) {
            Intent intent = new Intent(applicationC, (Class<?>) CallNotifierFixActivity.class);
            intent.setAction("action-microphone-state");
            return PendingIntent.getActivity(applicationC, 0, intent, 201326592);
        }
        Intent intent2 = new Intent(applicationC, (Class<?>) CallNotifierBroadcastReceiver.class);
        intent2.setAction("action-microphone-state");
        return PendingIntent.getBroadcast(applicationC, 0, intent2, 201326592);
    }
}
