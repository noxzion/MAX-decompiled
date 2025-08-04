package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteCallbackList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class pc8 implements nc8 {
    public final MediaSession a;
    public final oc8 b;
    public final uc8 c;
    public final Bundle e;
    public cya g;
    public List h;
    public a88 i;
    public int j;
    public int k;
    public m18 l;
    public final Object d = new Object();
    public final RemoteCallbackList f = new RemoteCallbackList();

    public pc8(Context context, String str, Bundle bundle) {
        MediaSession mediaSessionB = b(context, str, bundle);
        this.a = mediaSessionB;
        oc8 oc8Var = new oc8((qc8) this);
        this.b = oc8Var;
        this.c = new uc8(mediaSessionB.getSessionToken(), oc8Var);
        this.e = bundle;
        mediaSessionB.setFlags(3);
    }

    public abstract MediaSession b(Context context, String str, Bundle bundle);

    public final void c(m18 m18Var, Handler handler) {
        synchronized (this.d) {
            try {
                this.l = m18Var;
                this.a.setCallback(m18Var == null ? null : (mc8) m18Var.b, handler);
                if (m18Var != null) {
                    m18Var.I(this, handler);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.nc8
    public final m18 getCallback() {
        m18 m18Var;
        synchronized (this.d) {
            m18Var = this.l;
        }
        return m18Var;
    }
}
