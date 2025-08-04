package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class jo9 {
    public static Notification.Action.Builder a(Notification.Action.Builder builder, Bundle bundle) {
        return builder.addExtras(bundle);
    }

    public static Notification.Action.Builder b(Notification.Action.Builder builder, RemoteInput remoteInput) {
        return builder.addRemoteInput(remoteInput);
    }

    public static Notification.Action c(Notification.Action.Builder builder) {
        return builder.build();
    }

    public static Notification.Action.Builder d(int i, CharSequence charSequence, PendingIntent pendingIntent) {
        return new Notification.Action.Builder(i, charSequence, pendingIntent);
    }

    public static gn9 e(ArrayList<Parcelable> arrayList, int i) {
        u8c[] u8cVarArr;
        int i2;
        Notification.Action action = (Notification.Action) arrayList.get(i);
        RemoteInput[] remoteInputArrG = hn9.g(action);
        if (remoteInputArrG == null) {
            u8cVarArr = null;
        } else {
            u8c[] u8cVarArr2 = new u8c[remoteInputArrG.length];
            for (int i3 = 0; i3 < remoteInputArrG.length; i3++) {
                RemoteInput remoteInput = remoteInputArrG[i3];
                u8cVarArr2[i3] = new u8c(hn9.h(remoteInput), hn9.f(remoteInput), hn9.b(remoteInput), hn9.a(remoteInput), mn9.c(remoteInput), hn9.d(remoteInput), null);
            }
            u8cVarArr = u8cVarArr2;
        }
        int i4 = Build.VERSION.SDK_INT;
        boolean z = hn9.c(action).getBoolean("android.support.allowGeneratedReplies") || kn9.a(action);
        boolean z2 = hn9.c(action).getBoolean("android.support.action.showsUserInterface", true);
        int iA = ln9.a(action);
        boolean zE = mn9.e(action);
        boolean zA = i4 >= 31 ? nn9.a(action) : false;
        if (jn9.a(action) == null && (i2 = action.icon) != 0) {
            return new gn9(i2 != 0 ? IconCompat.d(null, "", i2) : null, action.title, action.actionIntent, hn9.c(action), u8cVarArr, null, z, iA, z2, zE, zA);
        }
        if (jn9.a(action) != null) {
            Icon iconA = jn9.a(action);
            PorterDuff.Mode mode = IconCompat.k;
            if (bo6.c(iconA) != 2 || bo6.a(iconA) != 0) {
                iconCompatA = zn6.a(iconA);
            }
        }
        return new gn9(iconCompatA, action.title, action.actionIntent, hn9.c(action), u8cVarArr, null, z, iA, z2, zE, zA);
    }
}
