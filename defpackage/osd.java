package defpackage;

import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class osd implements Serializable {
    public final String A0;
    public final boolean B0;
    public final int C0;
    public final String D0;
    public final long X;
    public final String Y;
    public final String Z;
    public final long a;
    public final int b;
    public final int c;
    public final String o;
    public final String w0;
    public final List x0;
    public final int y0;
    public final long z0;

    public osd(h10 h10Var) {
        this.a = h10Var.a;
        this.b = h10Var.b;
        this.c = h10Var.c;
        this.o = h10Var.d;
        this.X = h10Var.e;
        this.Y = h10Var.f;
        this.Z = h10Var.g;
        this.w0 = h10Var.h;
        this.x0 = h10Var.i;
        this.y0 = h10Var.j;
        this.z0 = h10Var.k;
        this.A0 = h10Var.l;
        this.B0 = h10Var.m;
        this.C0 = h10Var.n;
        this.D0 = h10Var.o;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || osd.class != obj.getClass()) {
            return false;
        }
        osd osdVar = (osd) obj;
        if (this.a != osdVar.a || this.b != osdVar.b || this.c != osdVar.c || this.X != osdVar.X || this.z0 != osdVar.z0 || this.B0 != osdVar.B0) {
            return false;
        }
        String str = osdVar.o;
        String str2 = this.o;
        if (str2 == null ? str != null : !str2.equals(str)) {
            return false;
        }
        String str3 = osdVar.Y;
        String str4 = this.Y;
        if (str4 == null ? str3 != null : !str4.equals(str3)) {
            return false;
        }
        String str5 = osdVar.Z;
        String str6 = this.Z;
        if (str6 == null ? str5 != null : !str6.equals(str5)) {
            return false;
        }
        String str7 = osdVar.w0;
        String str8 = this.w0;
        if (str8 == null ? str7 != null : !str8.equals(str7)) {
            return false;
        }
        List list = osdVar.x0;
        List list2 = this.x0;
        if (list2 == null ? list != null : !list2.equals(list)) {
            return false;
        }
        if (this.y0 != osdVar.y0) {
            return false;
        }
        String str9 = osdVar.A0;
        String str10 = this.A0;
        if (str10 == null ? str9 == null : str10.equals(str9)) {
            return Objects.equals(this.D0, osdVar.D0) && this.C0 == osdVar.C0;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        int i = ((((((int) (j ^ (j >>> 32))) * 31) + this.b) * 31) + this.c) * 31;
        String str = this.o;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        long j2 = this.X;
        int i2 = (iHashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str2 = this.Y;
        int iHashCode2 = (i2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.Z;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.w0;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        List list = this.x0;
        int iHashCode5 = (iHashCode4 + (list != null ? list.hashCode() : 0)) * 31;
        int i3 = this.y0;
        int iT = (iHashCode5 + (i3 != 0 ? hr1.t(i3) : 0)) * 961;
        long j3 = this.z0;
        int i4 = (iT + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        String str5 = this.A0;
        int iHashCode6 = (((i4 + (str5 != null ? str5.hashCode() : 0)) * 31) + (this.B0 ? 1 : 0)) * 961;
        int i5 = this.C0;
        int iT2 = (iHashCode6 + (i5 != 0 ? hr1.t(i5) : 0)) * 31;
        String str6 = this.D0;
        return iT2 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Sticker{id=");
        sb.append(this.a);
        sb.append(", width=");
        sb.append(this.b);
        sb.append(", height=");
        sb.append(this.c);
        sb.append(", url='");
        sb.append(this.o);
        sb.append("', updateTime=");
        sb.append(this.X);
        sb.append(", mp4Url='");
        sb.append(this.Y);
        sb.append("', firstUrl='");
        sb.append(this.Z);
        sb.append("', previewUrl='");
        sb.append(this.w0);
        sb.append("', tags=");
        sb.append(this.x0);
        sb.append(", stickerType=");
        sb.append(c3d.s(this.y0));
        sb.append(", external=false, setId=");
        sb.append(this.z0);
        sb.append(", lottieUrl='");
        sb.append(this.A0);
        sb.append("', audio=");
        sb.append(this.B0);
        sb.append(", photoAttach=null, stickerAuthorType=");
        sb.append(c3d.q(this.C0));
        sb.append(", videoUrl='");
        return wn6.l(sb, this.D0, "'}");
    }
}
