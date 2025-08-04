package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;

/* loaded from: classes.dex */
public final class vh9 extends cf3 {
    public final ConnectivityManager Y;
    public final id3 Z;

    public vh9(Context context, duf dufVar) {
        super(context, dufVar);
        this.Y = (ConnectivityManager) ((Context) this.b).getSystemService("connectivity");
        this.Z = new id3(1, this);
    }

    @Override // defpackage.cf3
    public final Object i() {
        return wh9.a(this.Y);
    }

    @Override // defpackage.cf3
    public final void r() {
        try {
            a24.B().t(wh9.a, "Registering network callback");
            lh9.a(this.Y, this.Z);
        } catch (IllegalArgumentException e) {
            a24.B().y(wh9.a, "Received exception while registering network callback", e);
        } catch (SecurityException e2) {
            a24.B().y(wh9.a, "Received exception while registering network callback", e2);
        }
    }

    @Override // defpackage.cf3
    public final void s() {
        try {
            a24.B().t(wh9.a, "Unregistering network callback");
            jh9.c(this.Y, this.Z);
        } catch (IllegalArgumentException e) {
            a24.B().y(wh9.a, "Received exception while unregistering network callback", e);
        } catch (SecurityException e2) {
            a24.B().y(wh9.a, "Received exception while unregistering network callback", e2);
        }
    }
}
