package defpackage;

/* loaded from: classes2.dex */
public final class j4a {
    public final long a;
    public final h97 b;
    public final Long c;
    public final Long d;
    public final Long e;
    public final boolean f;
    public final jj7 g;

    public /* synthetic */ j4a(long j, h97 h97Var, Long l, Long l2, Long l3, boolean z, int i) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? null : h97Var, (i & 4) != 0 ? null : l, (i & 8) != 0 ? null : l2, (i & 16) == 0 ? l3 : null, (i & 32) != 0 ? false : z, (jj7) null);
    }

    public final jj7 a() {
        return this.g;
    }

    public final Long b() {
        return this.e;
    }

    public final String c() {
        h97 h97Var = this.b;
        if (h97Var != null) {
            return h97Var.a;
        }
        return null;
    }

    public final boolean d() {
        return swb.B(this.b) && this.d == null && this.c == null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j4a)) {
            return false;
        }
        j4a j4aVar = (j4a) obj;
        if (this.a != j4aVar.a) {
            return false;
        }
        h97 h97Var = this.b;
        return ((swb.B(h97Var) && swb.B(j4aVar.b)) || hhd.f(h97Var, j4aVar.b)) && hhd.f(this.c, j4aVar.c) && hhd.f(this.d, j4aVar.d);
    }

    public final int hashCode() {
        h97 h97Var = this.b;
        int iM = sxe.m((h97Var != null ? h97Var.hashCode() : 0) * 31, 31, this.a);
        Long l = this.c;
        int iHashCode = (iM + (l != null ? l.hashCode() : 0)) * 31;
        Long l2 = this.d;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        return "OneMeDraft(cid=" + this.a + ", lastInputText=" + this.b + ", replyMessageId=" + this.c + ", editMessageId=" + this.d + ", serverTime=" + this.e + ", fromServer=" + this.f + ", attaches=" + this.g + ")";
    }

    public j4a(long j, h97 h97Var, Long l, Long l2, Long l3, boolean z, jj7 jj7Var) {
        this.a = j;
        this.b = h97Var;
        this.c = l;
        this.d = l2;
        this.e = l3;
        this.f = z;
        this.g = jj7Var;
    }
}
