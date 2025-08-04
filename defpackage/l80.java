package defpackage;

import android.media.MediaFormat;

/* loaded from: classes.dex */
public final class l80 implements kx4 {
    public final String a;
    public final int b;
    public final kje c;
    public final int d;
    public final int e;
    public final int f;

    public l80(String str, int i, kje kjeVar, int i2, int i3, int i4) {
        this.a = str;
        this.b = i;
        this.c = kjeVar;
        this.d = i2;
        this.e = i3;
        this.f = i4;
    }

    @Override // defpackage.kx4
    public final String a() {
        return this.a;
    }

    @Override // defpackage.kx4
    public final MediaFormat b() {
        String str = this.a;
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(str, this.e, this.f);
        mediaFormatCreateAudioFormat.setInteger("bitrate", this.d);
        int i = this.b;
        if (i != -1) {
            if (str.equals("audio/mp4a-latm")) {
                mediaFormatCreateAudioFormat.setInteger("aac-profile", i);
            } else {
                mediaFormatCreateAudioFormat.setInteger("profile", i);
            }
        }
        return mediaFormatCreateAudioFormat;
    }

    @Override // defpackage.kx4
    public final kje c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l80)) {
            return false;
        }
        l80 l80Var = (l80) obj;
        return this.a.equals(l80Var.a) && this.b == l80Var.b && this.c.equals(l80Var.c) && this.d == l80Var.d && this.e == l80Var.e && this.f == l80Var.f;
    }

    public final int hashCode() {
        return this.f ^ ((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AudioEncoderConfig{mimeType=");
        sb.append(this.a);
        sb.append(", profile=");
        sb.append(this.b);
        sb.append(", inputTimebase=");
        sb.append(this.c);
        sb.append(", bitrate=");
        sb.append(this.d);
        sb.append(", sampleRate=");
        sb.append(this.e);
        sb.append(", channelCount=");
        return wn6.j(sb, this.f, "}");
    }
}
