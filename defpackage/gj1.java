package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class gj1 {
    public final v2d a;
    public final String b;
    public final boolean c;
    public final List d;
    public final int e;
    public final ge1 f;
    public final Long g;

    public gj1(int i, ge1 ge1Var, v2d v2dVar, Long l, String str, List list, boolean z) {
        this.a = v2dVar;
        this.b = str;
        this.c = z;
        this.d = list;
        this.e = i;
        this.f = ge1Var;
        this.g = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gj1)) {
            return false;
        }
        gj1 gj1Var = (gj1) obj;
        return hhd.f(this.a, gj1Var.a) && hhd.f(this.b, gj1Var.b) && this.c == gj1Var.c && hhd.f(this.d, gj1Var.d) && this.e == gj1Var.e && hhd.f(this.f, gj1Var.f) && hhd.f(this.g, gj1Var.g);
    }

    public final int hashCode() {
        int iF = th2.f(me4.d(Integer.hashCode(this.a.a) * 31, 31, this.b), 31, this.c);
        List list = this.d;
        int iA = am7.a(this.e, (iF + (list == null ? 0 : list.hashCode())) * 31);
        ge1 ge1Var = this.f;
        int iHashCode = (iA + (ge1Var == null ? 0 : ge1Var.hashCode())) * 31;
        Long l = this.g;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "CallSessionRoom(id=" + this.a + ", name=" + this.b + ", isActive=" + this.c + ", participantIds=" + this.d + ", participantCount=" + this.e + ", pinnedParticipantId=" + this.f + ", timeoutMs=" + this.g + ")";
    }
}
