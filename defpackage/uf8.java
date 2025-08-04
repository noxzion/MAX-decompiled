package defpackage;

import android.app.Notification;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;

/* loaded from: classes.dex */
public final class uf8 extends io9 {
    public final kc8 e;
    public int[] f;

    public uf8(kc8 kc8Var) {
        this.e = kc8Var;
    }

    @Override // defpackage.io9
    public final void b(b0d b0dVar) {
        if (oze.a >= 21) {
            Notification.MediaStyle mediaStyleA = tf8.a();
            int[] iArr = this.f;
            kc8 kc8Var = this.e;
            Notification.MediaStyle mediaStyleB = tf8.b(mediaStyleA, iArr, kc8Var);
            Notification.Builder builder = (Notification.Builder) b0dVar.c;
            tf8.c(builder, mediaStyleB);
            Bundle bundle = new Bundle();
            bundle.putBundle("androidx.media3.session", kc8Var.a.j.b());
            builder.addExtras(bundle);
        }
    }

    @Override // defpackage.io9
    public final RemoteViews h() {
        if (oze.a >= 21) {
            return null;
        }
        int iMin = Math.min(((un9) this.b).b.size(), 5);
        RemoteViews remoteViewsC = c(iMin <= 3 ? srb.media3_notification_template_big_media_narrow : srb.media3_notification_template_big_media);
        remoteViewsC.removeAllViews(fob.media_actions);
        if (iMin > 0) {
            for (int i = 0; i < iMin; i++) {
                remoteViewsC.addView(fob.media_actions, p((gn9) ((un9) this.b).b.get(i)));
            }
        }
        remoteViewsC.setViewVisibility(fob.cancel_action, 8);
        return remoteViewsC;
    }

    @Override // defpackage.io9
    public final RemoteViews i() {
        if (oze.a >= 21) {
            return null;
        }
        RemoteViews remoteViewsC = c(srb.media3_notification_template_media);
        int size = ((un9) this.b).b.size();
        int[] iArr = this.f;
        if (iArr != null) {
            int iMin = Math.min(iArr.length, 3);
            remoteViewsC.removeAllViews(fob.media_actions);
            if (iMin > 0) {
                for (int i = 0; i < iMin; i++) {
                    if (i >= size) {
                        throw new IllegalArgumentException(String.format("setShowActionsInCompactView: action %d out of bounds (max %d)", Integer.valueOf(i), Integer.valueOf(size - 1)));
                    }
                    remoteViewsC.addView(fob.media_actions, p((gn9) ((un9) this.b).b.get(iArr[i])));
                }
            }
        }
        remoteViewsC.setViewVisibility(fob.end_padder, 0);
        remoteViewsC.setViewVisibility(fob.cancel_action, 8);
        return remoteViewsC;
    }

    public final RemoteViews p(gn9 gn9Var) {
        boolean z = gn9Var.j == null;
        RemoteViews remoteViews = new RemoteViews(((un9) this.b).a.getPackageName(), srb.media3_notification_media_action);
        IconCompat iconCompatA = gn9Var.a();
        if (iconCompatA != null) {
            remoteViews.setImageViewResource(fob.action0, iconCompatA.e());
        }
        if (!z) {
            remoteViews.setOnClickPendingIntent(fob.action0, gn9Var.j);
        }
        remoteViews.setContentDescription(fob.action0, gn9Var.i);
        return remoteViews;
    }

    public final void q(int... iArr) {
        this.f = iArr;
    }
}
