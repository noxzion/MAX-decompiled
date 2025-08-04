package defpackage;

import android.net.Uri;

/* loaded from: classes2.dex */
public final class q1f implements q13 {
    public static final q1f k;
    public final long a;
    public final Uri b;
    public final int c;
    public final int d;
    public final int e;
    public final long f;
    public final String g;
    public final Uri h;
    public final hbc i;
    public final g10 j;

    static {
        Uri uri = Uri.EMPTY;
        int i = zp4.o;
        k = new q1f(0L, uri, -1, -1, -1, 0L, null, null, null, g10.a);
    }

    public q1f(long j, Uri uri, int i, int i2, int i3, long j2, String str, Uri uri2, hbc hbcVar, g10 g10Var) {
        this.a = j;
        this.b = uri;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = j2;
        this.g = str;
        this.h = uri2;
        this.i = hbcVar;
        this.j = g10Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q1f)) {
            return false;
        }
        q1f q1fVar = (q1f) obj;
        return this.a == q1fVar.a && hhd.f(this.b, q1fVar.b) && this.c == q1fVar.c && this.d == q1fVar.d && this.e == q1fVar.e && zp4.d(this.f, q1fVar.f) && hhd.f(this.g, q1fVar.g) && hhd.f(this.h, q1fVar.h) && hhd.f(this.i, q1fVar.i) && this.j == q1fVar.j;
    }

    @Override // defpackage.q13
    public final String h() {
        return this.g;
    }

    public final int hashCode() {
        int iD = c3d.d(this.e, c3d.d(this.d, c3d.d(this.c, (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, 31), 31), 31);
        int i = zp4.o;
        int iM = sxe.m(iD, 31, this.f);
        String str = this.g;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        Uri uri = this.h;
        int iHashCode2 = (iHashCode + (uri == null ? 0 : uri.hashCode())) * 31;
        hbc hbcVar = this.i;
        return this.j.hashCode() + ((iHashCode2 + (hbcVar != null ? hbcVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "VideoAttachConfig(videoId=" + this.a + ", previewUri=" + this.b + ", width=" + this.c + ", height=" + this.d + ", maxImageViewHeight=" + this.e + ", duration=" + zp4.j(this.f) + ", attachId=" + this.g + ", lowResUri=" + this.h + ", previewResizeOptions=" + this.i + ", status=" + this.j + ")";
    }
}
