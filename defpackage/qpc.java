package defpackage;

import android.content.Context;

/* loaded from: classes2.dex */
public abstract class qpc extends f3 implements ip {
    public final jk0 h;
    public final jk0 i;
    public final jk0 j;
    public final jk0 k;

    public qpc(Context context, we5 we5Var) {
        super(context, "app.prefs", we5Var);
        this.h = jk0.z(Float.valueOf(this.g.getFloat("app.extra.text.size.sp", 0.0f)));
        this.i = jk0.z(Integer.valueOf(d("app.extra.text.size.mode", 1)));
        this.j = jk0.z(Integer.valueOf(o()));
        this.k = jk0.z(Integer.valueOf(n()));
    }

    public final boolean m() {
        return this.g.getBoolean("app.media.load.roaming", false);
    }

    public final int n() {
        return d("app.notification.chats.show", 0);
    }

    public final int o() {
        return d("app.notification.dialogs.show", 0);
    }

    public final n2f p() {
        String string = this.g.getString("app.media.video.compress", null);
        return string == null ? n2f.c : n2f.valueOf(string);
    }

    public final boolean q() {
        return this.g.getBoolean("app.privacy.safe_mode", false);
    }

    public final void r(int i) {
        j(i, "app.notification.chats.show");
        if (i != 1) {
            j(i, "app.notification.chats.show.last");
        }
        this.k.c(Integer.valueOf(i));
    }
}
