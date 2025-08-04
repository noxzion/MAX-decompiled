package defpackage;

import android.net.Uri;

/* loaded from: classes2.dex */
public final class e96 implements v2f {
    public final Uri a;
    public final int b;
    public final int c;

    public e96(Uri uri, int i, int i2) {
        this.a = uri;
        this.b = i;
        this.c = i2;
    }

    @Override // defpackage.v2f
    public final long c() {
        return 0L;
    }

    @Override // defpackage.v2f
    public final boolean c0() {
        return false;
    }

    @Override // defpackage.v2f
    public final long d() {
        return 0L;
    }

    @Override // defpackage.v2f
    public final long e() {
        return 0L;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e96)) {
            return false;
        }
        e96 e96Var = (e96) obj;
        return hhd.f(this.a, e96Var.a) && this.b == e96Var.b && this.c == e96Var.c;
    }

    @Override // defpackage.v2f
    public final int getHeight() {
        return this.c;
    }

    @Override // defpackage.v2f
    public final int getWidth() {
        return this.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + c3d.d(this.b, this.a.hashCode() * 31, 31);
    }

    @Override // defpackage.v2f
    public final long k() {
        return 0L;
    }

    @Override // defpackage.v2f
    public final Uri l() {
        return this.a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GifVideoContent(contentUri=");
        sb.append(this.a);
        sb.append(", width=");
        sb.append(this.b);
        sb.append(", height=");
        return wn6.j(sb, this.c, ")");
    }
}
