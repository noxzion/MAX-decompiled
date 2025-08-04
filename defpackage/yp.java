package defpackage;

import android.content.Context;

/* loaded from: classes2.dex */
public final class yp implements vp {
    public final y3g b;

    public yp(Context context) {
        fte fteVar;
        synchronized (n1g.class) {
            try {
                if (n1g.b == null) {
                    Context applicationContext = context.getApplicationContext();
                    n1g.b = new fte(new vbe(applicationContext != null ? applicationContext : context));
                }
                fteVar = n1g.b;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.b = (y3g) ((c1g) fteVar.a).n();
    }
}
