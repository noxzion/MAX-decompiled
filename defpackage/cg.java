package defpackage;

import android.net.Uri;

/* loaded from: classes.dex */
public final class cg implements ov0 {
    public final boolean a;
    public final String b;

    public cg(int i, boolean z) {
        this.a = z;
        this.b = wn6.h(i, "anim://");
    }

    @Override // defpackage.ov0
    public final boolean a(Uri uri) {
        return p0e.Q(uri.toString(), this.b, false);
    }

    @Override // defpackage.ov0
    public final boolean b() {
        return false;
    }

    @Override // defpackage.ov0
    public final String c() {
        return this.b;
    }

    @Override // defpackage.ov0
    public final boolean equals(Object obj) {
        if (!this.a) {
            return super.equals(obj);
        }
        if (this == obj) {
            return true;
        }
        if (obj == null || !cg.class.equals(obj.getClass())) {
            return false;
        }
        return hhd.f(this.b, ((cg) obj).b);
    }

    @Override // defpackage.ov0
    public final int hashCode() {
        return !this.a ? super.hashCode() : this.b.hashCode();
    }
}
