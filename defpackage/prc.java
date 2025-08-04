package defpackage;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public final class prc implements Serializable, Comparable {
    public final tf3 X;
    public final ym8 Y;
    public final long Z;
    public final int a;
    public final String b;
    public final List c;
    public final i22 o;
    public final yib w0;

    public prc(int i, String str, List list, i22 i22Var, tf3 tf3Var, ym8 ym8Var, long j, yib yibVar) {
        this.a = i;
        this.b = str;
        this.c = list;
        this.o = i22Var;
        this.X = tf3Var;
        this.Y = ym8Var;
        this.Z = j;
        this.w0 = yibVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        prc prcVar = (prc) obj;
        if (prcVar == null) {
            return 0;
        }
        i22 i22Var = this.o;
        i22 i22Var2 = prcVar.o;
        return (i22Var == null || i22Var2 == null) ? (i22Var == null || i22Var2 != null) ? 0 : -1 : Long.compare(i22Var2.l(), i22Var.l());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchResult{type=");
        sb.append(m4b.l(this.a));
        sb.append(", feedback='");
        sb.append(this.b);
        sb.append("', highlights=");
        sb.append(this.c.size());
        sb.append(", chat=");
        sb.append(this.o);
        sb.append(", contact=");
        sb.append(this.X);
        sb.append(", message=");
        sb.append(this.Y);
        sb.append(", chatId=");
        return m4b.i(sb, this.Z, '}');
    }
}
