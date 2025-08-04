package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class dtd extends hh0 {
    public final int A0;
    public final long B0;
    public final String C0;
    public final boolean D0;
    public final int E0;
    public final String F0;
    public final int X;
    public final String Y;
    public final long Z;
    public final long c;
    public final int o;
    public final String w0;
    public final String x0;
    public final String y0;
    public final List z0;

    public dtd(ctd ctdVar) {
        super(ctdVar.a);
        this.c = ctdVar.b;
        this.o = ctdVar.c;
        this.X = ctdVar.d;
        this.Y = ctdVar.e;
        this.Z = ctdVar.f;
        this.w0 = ctdVar.g;
        this.x0 = ctdVar.h;
        this.y0 = ctdVar.i;
        this.z0 = ctdVar.j;
        this.A0 = ctdVar.k;
        this.B0 = ctdVar.l;
        this.C0 = ctdVar.m;
        this.D0 = ctdVar.n;
        this.E0 = ctdVar.o;
        this.F0 = ctdVar.p;
    }

    @Override // defpackage.hh0
    public final String toString() {
        StringBuilder sb = new StringBuilder("StickerDb{stickerId=");
        sb.append(this.c);
        sb.append(", width=");
        sb.append(this.o);
        sb.append(", height=");
        sb.append(this.X);
        sb.append(", url='");
        sb.append(this.Y);
        sb.append("', updateTime=");
        sb.append(this.Z);
        sb.append(", mp4url='");
        sb.append(this.w0);
        sb.append("', firstUrl='");
        sb.append(this.x0);
        sb.append("', previewUrl='");
        sb.append(this.y0);
        sb.append("', tags='");
        sb.append(this.z0);
        sb.append("', token='null', stickerType=");
        sb.append(c3d.s(this.A0));
        sb.append(", setId=");
        sb.append(this.B0);
        sb.append(", lottieUrl='");
        sb.append(this.C0);
        sb.append("', audio=");
        sb.append(this.D0);
        sb.append(", authorType=");
        sb.append(c3d.q(this.E0));
        sb.append(", videoUrl='");
        return wn6.l(sb, this.F0, "'}");
    }
}
