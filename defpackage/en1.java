package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class en1 {
    public final int a;
    public final List b;
    public final List c;

    public en1(int i, List list, List list2) {
        this.a = i;
        this.b = list;
        this.c = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof en1)) {
            return false;
        }
        en1 en1Var = (en1) obj;
        return this.a == en1Var.a && hhd.f(this.b, en1Var.b) && hhd.f(this.c, en1Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + c3d.f(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Attendee(totalCount=");
        sb.append(this.a);
        sb.append(", addedParticipantIds=");
        sb.append(this.b);
        sb.append(", removedParticipantIds=");
        return hr1.i(sb, this.c, ")");
    }
}
