package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class as4 {
    public final x7b a;
    public final List b;

    public as4(x7b x7bVar, List list) {
        this.a = x7bVar;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof as4)) {
            return false;
        }
        as4 as4Var = (as4) obj;
        return hhd.f(this.a, as4Var.a) && hhd.f(this.b, as4Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "State(appBarState=" + this.a + ", items=" + this.b + ")";
    }
}
