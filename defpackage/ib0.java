package defpackage;

import android.media.MediaFormat;
import android.util.Size;

/* loaded from: classes.dex */
public final class ib0 implements kx4 {
    public final String a;
    public final int b;
    public final kje c;
    public final Size d;
    public final int e;
    public final jb0 f;
    public final int g;
    public final int h;
    public final int i;

    public ib0(String str, int i, kje kjeVar, Size size, int i2, jb0 jb0Var, int i3, int i4, int i5) {
        this.a = str;
        this.b = i;
        this.c = kjeVar;
        this.d = size;
        this.e = i2;
        this.f = jb0Var;
        this.g = i3;
        this.h = i4;
        this.i = i5;
    }

    public static km4 d() {
        km4 km4Var = new km4();
        km4Var.b = -1;
        km4Var.w0 = 1;
        km4Var.X = 2130708361;
        km4Var.Y = jb0.d;
        return km4Var;
    }

    @Override // defpackage.kx4
    public final String a() {
        return this.a;
    }

    @Override // defpackage.kx4
    public final MediaFormat b() {
        Size size = this.d;
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(this.a, size.getWidth(), size.getHeight());
        mediaFormatCreateVideoFormat.setInteger("color-format", this.e);
        mediaFormatCreateVideoFormat.setInteger("bitrate", this.i);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", this.g);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", this.h);
        int i = this.b;
        if (i != -1) {
            mediaFormatCreateVideoFormat.setInteger("profile", i);
        }
        jb0 jb0Var = this.f;
        int i2 = jb0Var.a;
        if (i2 != 0) {
            mediaFormatCreateVideoFormat.setInteger("color-standard", i2);
        }
        int i3 = jb0Var.b;
        if (i3 != 0) {
            mediaFormatCreateVideoFormat.setInteger("color-transfer", i3);
        }
        int i4 = jb0Var.c;
        if (i4 != 0) {
            mediaFormatCreateVideoFormat.setInteger("color-range", i4);
        }
        return mediaFormatCreateVideoFormat;
    }

    @Override // defpackage.kx4
    public final kje c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ib0)) {
            return false;
        }
        ib0 ib0Var = (ib0) obj;
        return this.a.equals(ib0Var.a) && this.b == ib0Var.b && this.c.equals(ib0Var.c) && this.d.equals(ib0Var.d) && this.e == ib0Var.e && this.f.equals(ib0Var.f) && this.g == ib0Var.g && this.h == ib0Var.h && this.i == ib0Var.i;
    }

    public final int hashCode() {
        return this.i ^ ((((((((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e) * 1000003) ^ this.f.hashCode()) * 1000003) ^ this.g) * 1000003) ^ this.h) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoEncoderConfig{mimeType=");
        sb.append(this.a);
        sb.append(", profile=");
        sb.append(this.b);
        sb.append(", inputTimebase=");
        sb.append(this.c);
        sb.append(", resolution=");
        sb.append(this.d);
        sb.append(", colorFormat=");
        sb.append(this.e);
        sb.append(", dataSpace=");
        sb.append(this.f);
        sb.append(", frameRate=");
        sb.append(this.g);
        sb.append(", IFrameInterval=");
        sb.append(this.h);
        sb.append(", bitrate=");
        return wn6.j(sb, this.i, "}");
    }
}
