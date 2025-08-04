package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class gn1 {
    public final int a;
    public final List b;
    public final List c;

    public gn1(int i, List list, List list2) {
        this.a = i;
        this.b = list;
        this.c = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gn1)) {
            return false;
        }
        gn1 gn1Var = (gn1) obj;
        return this.a == gn1Var.a && hhd.f(this.b, gn1Var.b) && hhd.f(this.c, gn1Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + c3d.f(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HandUp(totalCount=");
        sb.append(this.a);
        sb.append(", addedParticipantIds=");
        sb.append(this.b);
        sb.append(", removedParticipantIds=");
        return hr1.i(sb, this.c, ")");
    }
}
