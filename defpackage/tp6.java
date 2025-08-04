package defpackage;

import android.net.Uri;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes2.dex */
public final class tp6 implements q13 {
    public static final tp6 m = new tp6(0, Uri.parse("error"), -1, -1, false, -1, null, null, false, null, null, 3328);
    public final long a;
    public final Uri b;
    public final int c;
    public final int d;
    public final boolean e;
    public final int f;
    public final Uri g;
    public final hbc h;
    public final ilc i;
    public final boolean j;
    public final String k;
    public final Uri l;

    public tp6(long j, Uri uri, int i, int i2, boolean z, int i3, Uri uri2, hbc hbcVar, boolean z2, String str, Uri uri3, int i4) {
        hbc hbcVar2 = (i4 & 128) != 0 ? null : hbcVar;
        jlc jlcVar = jlc.g;
        String str2 = (i4 & LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY) != 0 ? null : str;
        Uri uri4 = (i4 & 2048) == 0 ? uri3 : null;
        this.a = j;
        this.b = uri;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.f = i3;
        this.g = uri2;
        this.h = hbcVar2;
        this.i = jlcVar;
        this.j = z2;
        this.k = str2;
        this.l = uri4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tp6)) {
            return false;
        }
        tp6 tp6Var = (tp6) obj;
        return this.a == tp6Var.a && hhd.f(this.b, tp6Var.b) && this.c == tp6Var.c && this.d == tp6Var.d && this.e == tp6Var.e && this.f == tp6Var.f && hhd.f(this.g, tp6Var.g) && hhd.f(this.h, tp6Var.h) && hhd.f(this.i, tp6Var.i) && this.j == tp6Var.j && hhd.f(this.k, tp6Var.k) && hhd.f(this.l, tp6Var.l);
    }

    @Override // defpackage.q13
    public final String h() {
        return this.k;
    }

    public final int hashCode() {
        int iD = c3d.d(this.f, th2.f(c3d.d(this.d, c3d.d(this.c, (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, 31), 31), 31, this.e), 31);
        Uri uri = this.g;
        int iHashCode = (iD + (uri == null ? 0 : uri.hashCode())) * 31;
        hbc hbcVar = this.h;
        int iF = th2.f((this.i.hashCode() + ((iHashCode + (hbcVar == null ? 0 : hbcVar.hashCode())) * 31)) * 31, 31, this.j);
        String str = this.k;
        int iHashCode2 = (iF + (str == null ? 0 : str.hashCode())) * 31;
        Uri uri2 = this.l;
        return iHashCode2 + (uri2 != null ? uri2.hashCode() : 0);
    }

    public final String toString() {
        return "ImageAttachConfig(photoId=" + this.a + ", uri=" + this.b + ", width=" + this.c + ", height=" + this.d + ", isGif=" + this.e + ", maxImageViewHeight=" + this.f + ", lowResUri=" + this.g + ", resizeOptions=" + this.h + ", scaleType=" + this.i + ", isAutoLoadImageDisabled=" + this.j + ", attachId=" + this.k + ", gifUri=" + this.l + ")";
    }
}
