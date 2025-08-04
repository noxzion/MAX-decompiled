package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class cz1 {
    public final qz1 a;
    public final List b;

    public cz1(qz1 qz1Var, List list) {
        this.a = qz1Var;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cz1)) {
            return false;
        }
        cz1 cz1Var = (cz1) obj;
        return hhd.f(this.a, cz1Var.a) && hhd.f(this.b, cz1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "State(screenState=" + this.a + ", items=" + this.b + ")";
    }
}
