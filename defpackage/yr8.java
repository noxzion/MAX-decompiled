package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class yr8 {
    public final List a;
    public final int b;
    public final yyb c;

    public yr8(List list, int i, yyb yybVar) {
        this.a = list;
        this.b = i;
        this.c = yybVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yr8)) {
            return false;
        }
        yr8 yr8Var = (yr8) obj;
        return hhd.f(this.a, yr8Var.a) && this.b == yr8Var.b && hhd.f(this.c, yr8Var.c);
    }

    public final int hashCode() {
        int iD = c3d.d(this.b, this.a.hashCode() * 31, 31);
        yyb yybVar = this.c;
        return iD + (yybVar == null ? 0 : yybVar.hashCode());
    }

    public final String toString() {
        return "MessageReactionsData(reactions=" + this.a + ", totalCount=" + this.b + ", yourReaction=" + this.c + ")";
    }
}
