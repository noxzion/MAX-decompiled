package defpackage;

import android.net.Uri;
import android.text.TextUtils;

/* loaded from: classes2.dex */
public final class zy5 extends wy5 {
    public final fr6 f;
    public final tf4 g;
    public kk7 h;
    public q8c i;

    public zy5(mbe mbeVar, g15 g15Var, fr6 fr6Var, tf4 tf4Var) {
        super(mbeVar, g15Var);
        this.f = fr6Var;
        this.g = tf4Var;
    }

    @Override // defpackage.wy5
    public final void a(u2f u2fVar, int i, int i2) {
        super.a(u2fVar, i, i2);
        Uri uriL = ((jj0) u2fVar).l();
        int i3 = mze.a;
        String scheme = uriL.getScheme();
        boolean z = TextUtils.isEmpty(scheme) || "file".equals(scheme);
        g15 g15Var = this.b;
        mbe mbeVar = this.a;
        if (z) {
            if (this.h == null) {
                this.h = new kk7(mbeVar, g15Var, this.g);
            }
            this.h.a(u2fVar, i, i2);
        } else {
            if (this.i == null) {
                this.i = new q8c(mbeVar, g15Var, this.f);
            }
            this.i.a(u2fVar, i, i2);
        }
    }

    public final boolean b() {
        u2f u2fVar = this.e;
        if (u2fVar == null) {
            udd.s("zy5", "You should call setVideoContent before prepare!", null);
            return false;
        }
        Uri uriL = ((jj0) u2fVar).l();
        int i = mze.a;
        String scheme = uriL.getScheme();
        return (TextUtils.isEmpty(scheme) || "file".equals(scheme)) ? this.h.b() : this.i.b();
    }
}
