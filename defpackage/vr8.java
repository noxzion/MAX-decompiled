package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class vr8 implements Serializable {
    public final List a;
    public final int b;
    public final rr8 c;

    public vr8(ArrayList arrayList, int i, rr8 rr8Var) {
        this.a = arrayList;
        this.b = i;
        this.c = rr8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vr8)) {
            return false;
        }
        vr8 vr8Var = (vr8) obj;
        return hhd.f(this.a, vr8Var.a) && this.b == vr8Var.b && hhd.f(this.c, vr8Var.c);
    }

    public final int hashCode() {
        int iD = c3d.d(this.b, this.a.hashCode() * 31, 31);
        rr8 rr8Var = this.c;
        return iD + (rr8Var == null ? 0 : rr8Var.hashCode());
    }

    public final String toString() {
        return "MessageReactionInfo(counters=" + this.a + ", totalCount=" + this.b + ", yourReaction=" + this.c + ")";
    }
}
