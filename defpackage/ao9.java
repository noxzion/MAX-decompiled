package defpackage;

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat;
import android.widget.RemoteViews;

/* loaded from: classes.dex */
public final class ao9 extends io9 {
    public int[] e;
    public MediaSessionCompat.Token f;

    @Override // defpackage.io9
    public final void b(b0d b0dVar) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) b0dVar.c;
        if (i >= 34) {
            in9.d(builder, in9.b(on9.a(in9.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            in9.d(builder, in9.b(in9.a(), this.e, this.f));
        }
    }

    @Override // defpackage.io9
    public final RemoteViews h() {
        return null;
    }

    @Override // defpackage.io9
    public final RemoteViews i() {
        return null;
    }
}
