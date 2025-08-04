package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class ftd {
    public final long a;
    public final long b;
    public final int c;
    public final int d;
    public final String e;
    public final long f;
    public final String g;
    public final String h;
    public final String i;
    public final List j;
    public final int k;
    public final long l;
    public final String m;
    public final boolean n;
    public final int o;
    public final String p;

    public ftd(long j, long j2, int i, int i2, String str, long j3, String str2, String str3, String str4, List list, int i3, long j4, String str5, boolean z, int i4, String str6) {
        this.a = j;
        this.b = j2;
        this.c = i;
        this.d = i2;
        this.e = str;
        this.f = j3;
        this.g = str2;
        this.h = str3;
        this.i = str4;
        this.j = list;
        this.k = i3;
        this.l = j4;
        this.m = str5;
        this.n = z;
        this.o = i4;
        this.p = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ftd)) {
            return false;
        }
        ftd ftdVar = (ftd) obj;
        return this.a == ftdVar.a && this.b == ftdVar.b && this.c == ftdVar.c && this.d == ftdVar.d && hhd.f(this.e, ftdVar.e) && this.f == ftdVar.f && hhd.f(this.g, ftdVar.g) && hhd.f(this.h, ftdVar.h) && hhd.f(this.i, ftdVar.i) && hhd.f(this.j, ftdVar.j) && this.k == ftdVar.k && this.l == ftdVar.l && hhd.f(this.m, ftdVar.m) && this.n == ftdVar.n && this.o == ftdVar.o && hhd.f(this.p, ftdVar.p);
    }

    public final int hashCode() {
        int iD = c3d.d(this.d, c3d.d(this.c, sxe.m(Long.hashCode(this.a) * 31, 31, this.b), 31), 31);
        String str = this.e;
        int iM = sxe.m((iD + (str == null ? 0 : str.hashCode())) * 31, 31, this.f);
        String str2 = this.g;
        int iHashCode = (iM + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.h;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.i;
        int iM2 = sxe.m(us8.h(this.k, c3d.f(this.j, (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31, 31), 31), 31, this.l);
        String str5 = this.m;
        int iH = us8.h(this.o, th2.f((iM2 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.n), 31);
        String str6 = this.p;
        return iH + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StickerEntity(id=");
        sb.append(this.a);
        sb.append(", stickerId=");
        sb.append(this.b);
        sb.append(", width=");
        sb.append(this.c);
        sb.append(", height=");
        sb.append(this.d);
        sb.append(", url=");
        sb.append(this.e);
        sb.append(", updateTime=");
        sb.append(this.f);
        sb.append(", mp4Url=");
        sb.append(this.g);
        sb.append(", firstUrl=");
        sb.append(this.h);
        sb.append(", previewUrl=");
        sb.append(this.i);
        sb.append(", tags=");
        sb.append(this.j);
        sb.append(", stickerType=");
        sb.append(c3d.s(this.k));
        sb.append(", setId=");
        sb.append(this.l);
        sb.append(", lottieUrl=");
        sb.append(this.m);
        sb.append(", audio=");
        sb.append(this.n);
        sb.append(", authorType=");
        sb.append(c3d.q(this.o));
        sb.append(", videoUrl=");
        return wn6.l(sb, this.p, ")");
    }
}
