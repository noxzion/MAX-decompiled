package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class vsc {
    public final bqc a;
    public final String b;
    public final String c;
    public final List d;
    public final List e;
    public final List f;
    public final long g;
    public final int h;
    public final boolean i;
    public final long j;
    public final List k;
    public final List l;
    public final String m;
    public final List n;

    public vsc(usc uscVar) {
        this.a = uscVar.a;
        this.b = uscVar.b;
        this.c = uscVar.c;
        this.d = uscVar.d;
        this.e = uscVar.e;
        this.f = uscVar.f;
        this.g = uscVar.g;
        this.i = uscVar.i;
        this.h = uscVar.h;
        this.j = uscVar.j;
        this.k = uscVar.k;
        this.l = uscVar.l;
        this.m = uscVar.m;
        this.n = uscVar.n;
    }

    public final String toString() {
        int iP = ete.p(this.d);
        int iP2 = ete.p(this.e);
        int iP3 = ete.p(this.k);
        int iP4 = ete.p(this.l);
        int iP5 = ete.p(this.n);
        StringBuilder sb = new StringBuilder("Section{type=");
        sb.append(this.a);
        sb.append(", id='");
        sb.append(this.b);
        sb.append("', title='");
        sb.append(this.c);
        sb.append("', stickers=");
        sb.append(iP);
        sb.append(", stickerSets=");
        sb.append(iP2);
        sb.append(", marker=");
        sb.append(this.g);
        sb.append(", totalCount=");
        sb.append(this.h);
        sb.append(", collapsed=");
        sb.append(this.i);
        sb.append(", updateTime=");
        sb.append(this.j);
        sb.append(", recentEmojiList=");
        sb.append(iP3);
        sb.append(", recentsList=");
        sb.append(iP4);
        sb.append(", animojiSets=");
        sb.append(iP5);
        sb.append(", mode='");
        return wn6.l(sb, this.m, "'}");
    }
}
