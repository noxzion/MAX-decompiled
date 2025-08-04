package defpackage;

import java.util.Set;

/* loaded from: classes.dex */
public final class qv5 implements uv5 {
    public final Long a;
    public final Set b;
    public final Long c;
    public final boolean d;
    public final gv5 e;

    public qv5(Long l, Set set, Long l2, boolean z, gv5 gv5Var, int i) {
        set = (i & 2) != 0 ? null : set;
        l2 = (i & 4) != 0 ? null : l2;
        z = (i & 8) != 0 ? false : z;
        gv5Var = (i & 16) != 0 ? null : gv5Var;
        this.a = l;
        this.b = set;
        this.c = l2;
        this.d = z;
        this.e = gv5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qv5)) {
            return false;
        }
        qv5 qv5Var = (qv5) obj;
        return hhd.f(this.a, qv5Var.a) && hhd.f(this.b, qv5Var.b) && hhd.f(this.c, qv5Var.c) && this.d == qv5Var.d && hhd.f(this.e, qv5Var.e);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Set set = this.b;
        int iHashCode2 = (iHashCode + (set == null ? 0 : set.hashCode())) * 31;
        Long l2 = this.c;
        int iF = th2.f((iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31, 31, this.d);
        gv5 gv5Var = this.e;
        return iF + (gv5Var != null ? gv5Var.hashCode() : 0);
    }

    public final String toString() {
        return "ClosePicker(destinationId=" + this.a + ", fwdMsgIds=" + this.b + ", fwdAttachId=" + this.c + ", isForwardAttach=" + this.d + ", inAppReviewData=" + this.e + ")";
    }
}
