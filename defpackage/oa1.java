package defpackage;

/* loaded from: classes2.dex */
public final class oa1 {
    public final String a;
    public final String b;
    public final long c;

    public oa1(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oa1)) {
            return false;
        }
        oa1 oa1Var = (oa1) obj;
        return hhd.f(this.a, oa1Var.a) && hhd.f(this.b, oa1Var.b) && this.c == oa1Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + me4.d(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CallLink(conversationId=");
        sb.append(this.a);
        sb.append(", joinLink=");
        sb.append(this.b);
        sb.append(", startedAt=");
        return wn6.k(sb, this.c, ")");
    }
}
