package defpackage;

/* loaded from: classes2.dex */
public final class ema {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final String e;
    public final gma f;
    public final int g;
    public final int h;
    public final String i;

    public ema(int i, int i2, int i3, int i4, String str, gma gmaVar, int i5, int i6, String str2) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = str;
        this.f = gmaVar;
        this.g = i5;
        this.h = i6;
        this.i = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !ema.class.equals(obj.getClass())) {
            return false;
        }
        ema emaVar = (ema) obj;
        if (this.a == emaVar.a && this.b == emaVar.b && this.c == emaVar.c && this.d == emaVar.d && this.h == emaVar.h && hhd.f(this.i, emaVar.i) && hhd.f(this.f, emaVar.f) && this.g == emaVar.g) {
            return hhd.f(this.e, emaVar.e);
        }
        return false;
    }

    public final int hashCode() {
        int i = ((((((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.h) * 31;
        String str = this.e;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        gma gmaVar = this.f;
        int iHashCode2 = (((iHashCode + (gmaVar != null ? gmaVar.a.hashCode() : 0)) * 31) + this.g) * 31;
        String str2 = this.i;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PeerVideoSettings{maxDimension=");
        sb.append(this.a);
        sb.append(", initialMaxDimension=");
        sb.append(this.b);
        sb.append(", maxBitrateK=");
        sb.append(this.c);
        sb.append(", maxFrameRate=");
        sb.append(this.d);
        sb.append(", temporalLayersCount=");
        sb.append(this.h);
        sb.append(", degradationPreference='");
        sb.append(this.e);
        sb.append("', bitrateTable=");
        sb.append(this.f);
        sb.append(", mediaAdaptationScale=");
        sb.append(this.g);
        sb.append(", source='");
        return wn6.l(sb, this.i, "'}");
    }
}
