package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes2.dex */
public final class ae5 {
    public final Context a;
    public final o7a b;
    public final h7a c;
    public final o54 d;
    public final int e = avb.tt_notification_file_downloading_title;
    public final int f = avb.tt_worker_draft_sync;
    public final int g = avb.tt_worker_gif_upload;
    public final int h = avb.tt_worker_attach_upload;

    public ae5(Context context, o7a o7aVar, h7a h7aVar, o54 o54Var) {
        this.a = context;
        this.b = o7aVar;
        this.c = h7aVar;
        this.d = o54Var;
    }

    public final Notification a(String str, String str2, Long l, boolean z, int i, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
        o7a o7aVar = this.b;
        o7aVar.c();
        this.d.getClass();
        un9 un9VarH = o7aVar.h("ru.oneme.app.fileUpload", true, true);
        un9VarH.e = un9.c(str);
        un9VarH.f = un9.c(str2);
        long jLongValue = l != null ? l.longValue() : 0L;
        Notification notification = un9VarH.F;
        notification.when = jLongValue;
        this.c.getClass();
        notification.icon = z ? zhc.o0 : zhc.k0;
        boolean z2 = i == -1;
        un9VarH.o = 100;
        un9VarH.p = i;
        un9VarH.q = z2;
        un9VarH.k = 0;
        un9VarH.g(0);
        un9VarH.p(null);
        un9VarH.i(2, true);
        un9VarH.i(16, false);
        un9VarH.b.add(new gn9(0, this.a.getString(avb.tt_worker_cancel), pendingIntent2));
        un9VarH.v = "progress";
        un9VarH.g = pendingIntent;
        return un9VarH.b();
    }

    public final Notification b(long j, Long l, Long l2, String str, String str2, int i, boolean z, PendingIntent pendingIntent) {
        Intent intentK;
        int iHashCode = Long.hashCode(j);
        o7a o7aVar = this.b;
        if (j == 0) {
            intentK = o7aVar.f(false);
        } else {
            long jLongValue = l != null ? l.longValue() : 0L;
            long jLongValue2 = l2 != null ? l2.longValue() : 0L;
            o7aVar.getClass();
            sr7 sr7Var = sr7.c;
            Long lValueOf = Long.valueOf(jLongValue);
            Long lValueOf2 = Long.valueOf(jLongValue2);
            sr7Var.getClass();
            intentK = o7aVar.k(sr7.Z1(j, lValueOf, lValueOf2));
        }
        return a(str, str2, l, z, i, d8.p(this.a, iHashCode, intentK), pendingIntent);
    }
}
