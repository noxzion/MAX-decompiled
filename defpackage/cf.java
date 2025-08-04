package defpackage;

import android.net.Uri;

/* loaded from: classes.dex */
public final class cf implements ov0 {
    public final ov0 a;
    public final int b;

    public cf(ov0 ov0Var, int i) {
        this.a = ov0Var;
        this.b = i;
    }

    @Override // defpackage.ov0
    public final boolean a(Uri uri) {
        return this.a.a(uri);
    }

    @Override // defpackage.ov0
    public final boolean b() {
        return false;
    }

    @Override // defpackage.ov0
    public final String c() {
        return null;
    }

    @Override // defpackage.ov0
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cf)) {
            return false;
        }
        cf cfVar = (cf) obj;
        return this.b == cfVar.b && this.a.equals(cfVar.a);
    }

    @Override // defpackage.ov0
    public final int hashCode() {
        return (this.a.hashCode() * 1013) + this.b;
    }

    public final String toString() {
        jg8 jg8VarX = at7.X(this);
        jg8VarX.h(this.a, "imageCacheKey");
        jg8VarX.f(this.b, "frameIndex");
        return jg8VarX.toString();
    }
}
