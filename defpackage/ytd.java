package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class ytd {
    public final long a;
    public final String b;
    public final String c;
    public final long d;
    public final long e;
    public final long f;
    public final String g;
    public final List h;
    public final boolean i;
    public final int j;

    public ytd(wtd wtdVar) {
        this.a = wtdVar.a;
        this.b = wtdVar.b;
        this.c = wtdVar.c;
        this.d = wtdVar.d;
        this.e = wtdVar.e;
        this.f = wtdVar.f;
        this.g = wtdVar.h;
        this.h = wtdVar.g;
        this.i = wtdVar.i;
        this.j = wtdVar.j;
    }

    public static ytd a(ws8 ws8Var) {
        int iK = jjd.K(ws8Var);
        if (iK == 0) {
            return null;
        }
        wtd wtdVar = new wtd();
        for (int i = 0; i < iK; i++) {
            String strZ0 = ws8Var.z0();
            strZ0.getClass();
            switch (strZ0) {
                case "updateTime":
                    wtdVar.f = jjd.J(ws8Var, 0L);
                    break;
                case "id":
                    wtdVar.a = ws8Var.w0();
                    break;
                case "link":
                    wtdVar.h = jjd.M(ws8Var);
                    break;
                case "name":
                    wtdVar.b = jjd.M(ws8Var);
                    break;
                case "draft":
                    wtdVar.i = jjd.E(ws8Var);
                    break;
                case "createTime":
                    wtdVar.e = jjd.J(ws8Var, 0L);
                    break;
                case "authorId":
                    wtdVar.d = jjd.J(ws8Var, 0L);
                    break;
                case "stickers":
                    int iD = jjd.D(ws8Var);
                    ArrayList arrayList = new ArrayList(iD);
                    for (int i2 = 0; i2 < iD; i2++) {
                        arrayList.add(Long.valueOf(ws8Var.w0()));
                    }
                    wtdVar.g = arrayList;
                    break;
                case "iconUrl":
                    wtdVar.c = jjd.M(ws8Var);
                    break;
                case "installCount":
                    wtdVar.j = jjd.I(ws8Var);
                    break;
                default:
                    ws8Var.z();
                    break;
            }
        }
        return new ytd(wtdVar);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StickerSet{id=");
        sb.append(this.a);
        sb.append(", name='");
        sb.append(this.b);
        sb.append("', iconUrl='");
        sb.append(this.c);
        sb.append("', authorId=");
        sb.append(this.d);
        sb.append(", createTime=");
        sb.append(this.e);
        sb.append(", updateTime=");
        sb.append(this.f);
        sb.append(", link='");
        sb.append(this.g);
        sb.append("', stickers=");
        sb.append(this.h);
        sb.append(", draft=");
        sb.append(this.i);
        sb.append(", installCount=");
        return wn6.j(sb, this.j, "}");
    }
}
