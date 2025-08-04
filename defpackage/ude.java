package defpackage;

/* loaded from: classes2.dex */
public final class ude {
    public final long a;
    public final String b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final String g;
    public final boolean h;
    public final boolean i;
    public final long j;
    public final String k;
    public final int l;
    public final boolean m;
    public final boolean n;
    public final long o;

    public ude(tde tdeVar) {
        long j = tdeVar.a;
        this.a = j;
        this.b = tdeVar.b;
        this.c = tdeVar.c;
        this.d = tdeVar.d;
        this.e = tdeVar.e;
        this.f = tdeVar.f;
        this.j = tdeVar.j;
        this.k = tdeVar.k;
        this.g = tdeVar.g;
        this.h = tdeVar.h;
        this.i = tdeVar.i;
        this.l = tdeVar.l;
        this.m = tdeVar.m;
        this.n = tdeVar.n;
        this.o = (j * 31) + r2.hashCode();
    }

    public final boolean a() {
        return this.c > 0 || this.d > 0 || this.e > 0 || this.j > 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TaskAttachDownloadData{messageId=");
        sb.append(this.a);
        sb.append(", attachId='");
        sb.append(this.b);
        sb.append("', videoId=");
        sb.append(this.c);
        sb.append(", audioId=");
        sb.append(this.d);
        sb.append(", mp4GifId=");
        sb.append(this.e);
        sb.append(", stickerId=");
        sb.append(this.f);
        sb.append(", url='");
        sb.append(this.g);
        sb.append("', notifyProgress=");
        sb.append(this.h);
        sb.append(", checkAutoLoadConnection=");
        sb.append(this.i);
        sb.append(", fileId=");
        sb.append(this.j);
        sb.append(", fileName='");
        sb.append(this.k);
        sb.append("', invalidateCount=");
        sb.append(this.l);
        sb.append(", useOriginalExtension=");
        sb.append(this.m);
        sb.append(", notCopyVideoToGallery=");
        return hr1.j(sb, this.n, "}");
    }
}
