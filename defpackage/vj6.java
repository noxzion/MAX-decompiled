package defpackage;

import android.net.Uri;

/* loaded from: classes2.dex */
public final class vj6 implements v2f {
    public final String a;
    public final xx b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final int h;
    public final int i;
    public final Uri j;
    public final long k;

    public vj6(int i, int i2, long j, long j2, long j3, xx xxVar, String str, boolean z, boolean z2) {
        this.a = str;
        this.b = xxVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = z;
        this.g = z2;
        this.h = i;
        this.i = i2;
        this.j = Uri.parse(str);
        this.k = j2;
    }

    @Override // defpackage.v2f
    public final v2f a(long j) {
        String str = this.a;
        xx xxVar = this.b;
        return new vj6(this.h, this.i, this.c, this.d, j, xxVar, str, this.f, this.g);
    }

    @Override // defpackage.v2f
    public final xx b() {
        return this.b;
    }

    @Override // defpackage.v2f
    public final long c() {
        return this.d;
    }

    @Override // defpackage.v2f
    public final boolean c0() {
        return this.f;
    }

    @Override // defpackage.v2f
    public final long d() {
        return this.e;
    }

    @Override // defpackage.v2f
    public final long e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vj6)) {
            return false;
        }
        vj6 vj6Var = (vj6) obj;
        return hhd.f(this.a, vj6Var.a) && hhd.f(this.b, vj6Var.b) && this.c == vj6Var.c && this.d == vj6Var.d && this.e == vj6Var.e && this.f == vj6Var.f && this.g == vj6Var.g && this.h == vj6Var.h && this.i == vj6Var.i;
    }

    @Override // defpackage.v2f
    public final int getHeight() {
        return this.i;
    }

    @Override // defpackage.v2f
    public final int getWidth() {
        return this.h;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        xx xxVar = this.b;
        return Integer.hashCode(this.i) + c3d.d(this.h, th2.f(th2.f(sxe.m(sxe.m(sxe.m((iHashCode + (xxVar == null ? 0 : xxVar.hashCode())) * 31, 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31);
    }

    @Override // defpackage.v2f
    public final long k() {
        return this.k;
    }

    @Override // defpackage.v2f
    public final Uri l() {
        return this.j;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HlsVideoContent(url=");
        sb.append(this.a);
        sb.append(", videoCollage=");
        sb.append(this.b);
        sb.append(", videoId=");
        sb.append(this.c);
        sb.append(", duration=");
        sb.append(this.d);
        sb.append(", initSeekPos=");
        sb.append(this.e);
        sb.append(", isLive=");
        sb.append(this.f);
        sb.append(", isMute=");
        sb.append(this.g);
        sb.append(", width=");
        sb.append(this.h);
        sb.append(", height=");
        return wn6.j(sb, this.i, ")");
    }
}
