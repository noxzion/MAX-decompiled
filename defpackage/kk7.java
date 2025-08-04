package defpackage;

import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.text.TextUtils;

/* loaded from: classes2.dex */
public final class kk7 extends wy5 {
    public final jk0 f;
    public c97 g;
    public final MediaMetadataRetriever h;
    public final int i;
    public volatile long j;

    public kk7(mbe mbeVar, g15 g15Var, tf4 tf4Var) {
        super(mbeVar, g15Var);
        this.f = new jk0(null);
        this.h = new MediaMetadataRetriever();
        vf4 vf4VarB = tf4Var.b();
        int iOrdinal = vf4VarB.ordinal();
        if (iOrdinal == 0) {
            this.i = 5;
            return;
        }
        if (iOrdinal == 1) {
            this.i = 10;
        } else if (iOrdinal == 2) {
            this.i = 20;
        } else {
            throw new IllegalStateException("unknown performance class " + vf4VarB);
        }
    }

    public final boolean b() {
        u2f u2fVar = this.e;
        if (u2fVar != null) {
            Uri uriL = ((jj0) u2fVar).l();
            int i = mze.a;
            String scheme = uriL.getScheme();
            if (TextUtils.isEmpty(scheme) || "file".equals(scheme)) {
                return true;
            }
        }
        return false;
    }
}
