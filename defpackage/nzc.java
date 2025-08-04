package defpackage;

import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public final class nzc {
    public static final /* synthetic */ int h = 0;
    public final long a;
    public final String b;
    public final List c;
    public final List d;
    public final Long e;
    public final Long f;
    public final long g;

    public nzc(long j, String str, List list, List list2, Long l, Long l2, long j2) {
        this.a = j;
        this.b = str;
        this.c = list;
        this.d = list2;
        this.e = l;
        this.f = l2;
        this.g = j2;
    }

    public final Map a() {
        String str = this.b;
        if (!r1g.q(str)) {
            str = null;
        }
        wia wiaVar = str != null ? new wia("text", str) : null;
        List list = this.c;
        if (!(!list.isEmpty())) {
            list = null;
        }
        wia wiaVar2 = list != null ? new wia("attaches", list) : null;
        List list2 = this.d;
        if (!(!list2.isEmpty())) {
            list2 = null;
        }
        wia wiaVar3 = list2 != null ? new wia("elements", list2) : null;
        Long l = this.e;
        wia wiaVar4 = l != null ? new wia("replyTo", Long.valueOf(l.longValue())) : null;
        Long l2 = this.f;
        wia wiaVar5 = l2 != null ? new wia("editOn", Long.valueOf(l2.longValue())) : null;
        long j = this.g;
        Long lValueOf = Long.valueOf(j);
        if (j == 0) {
            lValueOf = null;
        }
        wia wiaVar6 = lValueOf != null ? new wia("saveTime", Long.valueOf(lValueOf.longValue())) : null;
        long j2 = this.a;
        Long lValueOf2 = Long.valueOf(j2);
        if (j2 == 0) {
            lValueOf2 = null;
        }
        return ju7.V(cs.X(new wia[]{wiaVar, wiaVar2, wiaVar3, wiaVar4, wiaVar5, wiaVar6, lValueOf2 != null ? new wia("cid", Long.valueOf(lValueOf2.longValue())) : null}));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nzc)) {
            return false;
        }
        nzc nzcVar = (nzc) obj;
        return this.a == nzcVar.a && hhd.f(this.b, nzcVar.b) && hhd.f(this.c, nzcVar.c) && hhd.f(this.d, nzcVar.d) && hhd.f(this.e, nzcVar.e) && hhd.f(this.f, nzcVar.f) && this.g == nzcVar.g;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        int iF = c3d.f(this.d, c3d.f(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
        Long l = this.e;
        int iHashCode2 = (iF + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.f;
        return Long.hashCode(this.g) + ((iHashCode2 + (l2 != null ? l2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ServerDraft(text=***, attaches=");
        sb.append(this.c);
        sb.append(", elements=");
        sb.append(this.d);
        sb.append(", replyTo=");
        sb.append(this.e);
        sb.append(", editOn=");
        sb.append(this.f);
        sb.append(", saveTime=");
        return wn6.k(sb, this.g, ")");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ nzc(String str, List list, Long l, Long l2, int i) {
        String str2 = (i & 2) != 0 ? null : str;
        hw4 hw4Var = hw4.a;
        this(0L, str2, hw4Var, (i & 8) != 0 ? hw4Var : list, (i & 16) != 0 ? null : l, (i & 32) != 0 ? null : l2, 0L);
    }
}
