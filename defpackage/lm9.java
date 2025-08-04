package defpackage;

import java.util.Set;

/* loaded from: classes2.dex */
public final class lm9 extends lbe {
    public final boolean X;
    public final j22 c;
    public final Set o;

    public lm9(j22 j22Var, Set set, boolean z) {
        this.c = j22Var;
        this.o = set;
        this.X = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lm9)) {
            return false;
        }
        lm9 lm9Var = (lm9) obj;
        return hhd.f(this.c, lm9Var.c) && hhd.f(this.o, lm9Var.o) && this.X == lm9Var.X;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.X) + ((this.o.hashCode() + (this.c.hashCode() * 31)) * 31);
    }

    @Override // defpackage.eae
    public final String toString() {
        StringBuilder sb = new StringBuilder("Response(chat=");
        sb.append(this.c);
        sb.append(", messageIds=");
        sb.append(this.o);
        sb.append(", isTtl=");
        return hr1.j(sb, this.X, ")");
    }
}
