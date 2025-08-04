package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class as8 {
    public final List a;
    public final yr8 b;
    public final ur8 c;
    public final long d;

    public as8(List list, yr8 yr8Var, ur8 ur8Var, long j) {
        this.a = list;
        this.b = yr8Var;
        this.c = ur8Var;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof as8)) {
            return false;
        }
        as8 as8Var = (as8) obj;
        return hhd.f(this.a, as8Var.a) && hhd.f(this.b, as8Var.b) && hhd.f(this.c, as8Var.c) && this.d == as8Var.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        yr8 yr8Var = this.b;
        int iHashCode2 = (iHashCode + (yr8Var == null ? 0 : yr8Var.hashCode())) * 31;
        ur8 ur8Var = this.c;
        return Long.hashCode(this.d) + ((iHashCode2 + (ur8Var != null ? ur8Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "MessageReactionsDetailedData(reactionEntries=" + this.a + ", reactionsInfo=" + this.b + ", yourReactionEntry=" + this.c + ", markerForNextQuery=" + this.d + ")";
    }
}
