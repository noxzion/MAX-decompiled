package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class xga {
    public final long a;
    public final String b;
    public final zy c;
    public final zga d;
    public final boolean e;
    public final int f;
    public final boolean g;
    public final List h;
    public final nd4 i;
    public final int j;
    public final boolean k;

    public xga(wga wgaVar) {
        this.a = wgaVar.a;
        this.b = wgaVar.b;
        this.c = wgaVar.c;
        this.d = wgaVar.d;
        this.e = wgaVar.e;
        this.f = wgaVar.f;
        this.g = wgaVar.g;
        this.h = wgaVar.h;
        this.i = wgaVar.i;
        this.j = wgaVar.j;
        this.k = wgaVar.k;
    }

    public final yr a() {
        yr yrVar = new yr(0);
        yrVar.put("cid", Long.valueOf(this.a));
        yrVar.put("zoom", Integer.valueOf(this.j));
        yrVar.put("attachMEL", Boolean.valueOf(this.k));
        String str = this.b;
        if (!r1g.p(str)) {
            yrVar.put("text", str);
        }
        yrVar.put("detectShare", Boolean.valueOf(this.e));
        zy zyVar = this.c;
        if (zyVar != null && zyVar.size() > 0) {
            yrVar.put("attaches", zyVar);
        }
        zga zgaVar = this.d;
        if (zgaVar != null) {
            yrVar.put("link", zgaVar);
        }
        int i = this.f;
        if (i > 0) {
            yrVar.put("ttl", Integer.valueOf(i));
        }
        yrVar.put("isLive", Boolean.valueOf(this.g));
        List list = this.h;
        if (list != null) {
            yrVar.put("elements", list);
        }
        nd4 nd4Var = this.i;
        if (nd4Var != null) {
            yrVar.put("delayedAttributes", nd4Var.a());
        }
        return yrVar;
    }

    public final String toString() {
        cqc.Y.getClass();
        int iP = ete.p(this.h);
        StringBuilder sb = new StringBuilder("OutgoingMessage{cid=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append("***");
        sb.append(", attaches=");
        sb.append(this.c);
        sb.append(", link=");
        sb.append(this.d);
        sb.append(", detectShare=");
        sb.append(this.e);
        sb.append(", ttl=");
        sb.append(this.f);
        sb.append(", live='");
        sb.append(this.g);
        sb.append("', elements=");
        sb.append(iP);
        sb.append(", zoom=");
        sb.append(this.j);
        sb.append(", attachMEL=");
        return hr1.j(sb, this.k, "}");
    }
}
