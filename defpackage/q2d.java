package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class q2d {
    public final v2d a;
    public final String b;
    public final boolean c;
    public final int d;
    public final List e;
    public final ge1 f;
    public final Long g;

    public q2d(int i, ge1 ge1Var, v2d v2dVar, Long l, String str, List list, boolean z) {
        this.a = v2dVar;
        this.b = str;
        this.c = z;
        this.d = i;
        this.e = list;
        this.f = ge1Var;
        this.g = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q2d)) {
            return false;
        }
        q2d q2dVar = (q2d) obj;
        return hhd.f(this.a, q2dVar.a) && hhd.f(this.b, q2dVar.b) && this.c == q2dVar.c && this.d == q2dVar.d && hhd.f(this.e, q2dVar.e) && hhd.f(this.f, q2dVar.f) && hhd.f(this.g, q2dVar.g);
    }

    public final int hashCode() {
        int iA = am7.a(this.d, th2.f(me4.d(Integer.hashCode(this.a.a) * 31, 31, this.b), 31, this.c));
        List list = this.e;
        int iHashCode = (iA + (list == null ? 0 : list.hashCode())) * 31;
        ge1 ge1Var = this.f;
        int iHashCode2 = (iHashCode + (ge1Var == null ? 0 : ge1Var.hashCode())) * 31;
        Long l = this.g;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "SessionRoom(id=" + this.a + ", name=" + this.b + ", isActive=" + this.c + ", participantCount=" + this.d + ", participantIds=" + this.e + ", pinnedParticipantId=" + this.f + ", timeoutMs=" + this.g + ")";
    }
}
