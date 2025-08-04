package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class un9 {
    public String B;
    public final boolean E;
    public final Notification F;
    public final ArrayList G;
    public final Context a;
    public CharSequence e;
    public CharSequence f;
    public PendingIntent g;
    public PendingIntent h;
    public IconCompat i;
    public int j;
    public int k;
    public boolean m;
    public io9 n;
    public int o;
    public int p;
    public boolean q;
    public String r;
    public boolean s;
    public String t;
    public String v;
    public Bundle w;
    public String z;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public boolean l = true;
    public boolean u = false;
    public int x = 0;
    public int y = 0;
    public int A = 0;
    public int C = 0;
    public int D = 0;

    public un9(Context context, String str) {
        Notification notification = new Notification();
        this.F = notification;
        this.a = context;
        this.z = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.k = 0;
        this.G = new ArrayList();
        this.E = true;
    }

    public static CharSequence c(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    public final void a(gn9 gn9Var) {
        this.b.add(gn9Var);
    }

    public final Notification b() {
        Bundle bundle;
        RemoteViews remoteViewsH;
        b0d b0dVar = new b0d(this);
        un9 un9Var = (un9) b0dVar.o;
        io9 io9Var = un9Var.n;
        if (io9Var != null) {
            io9Var.b(b0dVar);
        }
        RemoteViews remoteViewsI = io9Var != null ? io9Var.i() : null;
        Notification notificationBuild = ((Notification.Builder) b0dVar.c).build();
        if (remoteViewsI != null) {
            notificationBuild.contentView = remoteViewsI;
        }
        if (io9Var != null && (remoteViewsH = io9Var.h()) != null) {
            notificationBuild.bigContentView = remoteViewsH;
        }
        if (io9Var != null) {
            un9Var.n.getClass();
        }
        if (io9Var != null && (bundle = notificationBuild.extras) != null) {
            io9Var.a(bundle);
        }
        return notificationBuild;
    }

    public final void d(PendingIntent pendingIntent) {
        this.g = pendingIntent;
    }

    public final void e(CharSequence charSequence) {
        this.f = c(charSequence);
    }

    public final void f(CharSequence charSequence) {
        this.e = c(charSequence);
    }

    public final void g(int i) {
        Notification notification = this.F;
        notification.defaults = i;
        if ((i & 4) != 0) {
            notification.flags |= 1;
        }
    }

    public final void h(PendingIntent pendingIntent) {
        this.F.deleteIntent = pendingIntent;
    }

    public final void i(int i, boolean z) {
        Notification notification = this.F;
        if (z) {
            notification.flags = i | notification.flags;
        } else {
            notification.flags = (~i) & notification.flags;
        }
    }

    public final void j() {
        this.r = "media3_group_key";
    }

    public final void k(Bitmap bitmap) {
        this.i = bitmap == null ? null : IconCompat.b(bitmap);
    }

    public final void l() {
        i(2, false);
    }

    public final void m() {
        i(8, true);
    }

    public final void n(boolean z) {
        this.l = z;
    }

    public final void o(int i) {
        this.F.icon = i;
    }

    public final void p(Uri uri) {
        Notification notification = this.F;
        notification.sound = uri;
        notification.audioStreamType = -1;
        notification.audioAttributes = tn9.a(tn9.e(tn9.c(tn9.b(), 4), 5));
    }

    public final void q(io9 io9Var) {
        if (this.n != io9Var) {
            this.n = io9Var;
            if (io9Var != null) {
                io9Var.n(this);
            }
        }
    }

    public final void r(boolean z) {
        this.m = z;
    }

    public final void s() {
        this.y = 1;
    }

    public final void t(long j) {
        this.F.when = j;
    }
}
