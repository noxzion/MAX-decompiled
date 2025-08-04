package defpackage;

import android.app.Notification;

/* loaded from: classes.dex */
public abstract class co9 {
    public static Notification.MessagingStyle a(Notification.MessagingStyle messagingStyle, Notification.MessagingStyle.Message message) {
        return messagingStyle.addHistoricMessage(message);
    }
}
