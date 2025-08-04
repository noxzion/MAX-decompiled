package defpackage;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes2.dex */
public final class f92 extends lbe {
    public final Set X;
    public final List c;
    public final j22 o;

    public f92(List list, j22 j22Var, LinkedHashSet linkedHashSet) {
        this.c = list;
        this.o = j22Var;
        this.X = linkedHashSet;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f92)) {
            return false;
        }
        f92 f92Var = (f92) obj;
        return hhd.f(this.c, f92Var.c) && hhd.f(this.o, f92Var.o) && hhd.f(this.X, f92Var.X);
    }

    public final int hashCode() {
        int iHashCode = this.c.hashCode() * 31;
        j22 j22Var = this.o;
        return this.X.hashCode() + ((iHashCode + (j22Var == null ? 0 : j22Var.hashCode())) * 31);
    }

    @Override // defpackage.eae
    public final String toString() {
        StringBuilder sb = new StringBuilder("ChatHistory.Response(messages=");
        sb.append(o23.c0(this.c, ",", "[", "]", new hd1(7), 24));
        sb.append(", chat=");
        sb.append(this.o);
        if (this.c.isEmpty()) {
            sb.append(", messageIds=");
            sb.append(this.X);
        }
        sb.append(")");
        return sb.toString();
    }
}
