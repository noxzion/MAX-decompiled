package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class n10 {
    public static final n10 r = new k10().a();
    public final long a;
    public final int b;
    public final long c;
    public final String d;
    public final int e;
    public final int f;
    public final boolean g;
    public final String h;
    public final String i;
    public final byte[] j;
    public final long k;
    public final m10 l;
    public final String m;
    public final xx n;
    public final boolean o;
    public final int p;
    public final int q;

    public n10(k10 k10Var) {
        this.a = k10Var.a;
        this.b = k10Var.q;
        this.c = k10Var.b;
        this.d = k10Var.c;
        this.e = k10Var.d;
        this.f = k10Var.e;
        this.g = k10Var.f;
        this.h = k10Var.g;
        this.i = k10Var.h;
        this.j = k10Var.i;
        this.k = k10Var.j;
        this.l = k10Var.k;
        this.m = k10Var.l;
        this.n = k10Var.m;
        this.o = k10Var.n;
        this.p = k10Var.o;
        this.q = k10Var.p;
    }

    public final k10 a() {
        k10 k10Var = new k10();
        k10Var.a = this.a;
        k10Var.q = this.b;
        k10Var.b = this.c;
        k10Var.c = this.d;
        k10Var.d = this.e;
        k10Var.e = this.f;
        k10Var.f = this.g;
        k10Var.g = this.h;
        k10Var.h = this.i;
        k10Var.i = this.j;
        k10Var.j = this.k;
        k10Var.k = this.l;
        k10Var.l = this.m;
        k10Var.m = this.n;
        k10Var.n = this.o;
        k10Var.o = this.p;
        k10Var.p = this.q;
        return k10Var;
    }

    public final String toString() {
        String string = Arrays.toString(this.j);
        StringBuilder sb = new StringBuilder("Video{videoId=");
        sb.append(this.a);
        sb.append(", videoType=");
        int i = this.b;
        sb.append(i != 1 ? i != 2 ? "null" : "VIDEO_MESSAGE" : "VIDEO");
        sb.append(", duration=");
        sb.append(this.c);
        sb.append(", thumbnail='");
        sb.append(this.d);
        sb.append("', width=");
        sb.append(this.e);
        sb.append(", height=");
        sb.append(this.f);
        sb.append(", live=");
        sb.append(this.g);
        sb.append(", externalUrl='");
        sb.append(this.h);
        sb.append("', externalSiteName='");
        sb.append(this.i);
        sb.append("', previewData=");
        sb.append(string);
        sb.append(", startTime=");
        sb.append(this.k);
        sb.append(", convertOptions=");
        sb.append(this.l);
        sb.append(", token='");
        sb.append(this.m);
        sb.append("', videoCollage=");
        sb.append(this.n);
        sb.append(", ignoreAutoplay=");
        sb.append(this.o);
        sb.append(", audioTrackIndex=");
        sb.append(this.p);
        sb.append(", audioGroupIndex=");
        return wn6.j(sb, this.q, "}");
    }
}
