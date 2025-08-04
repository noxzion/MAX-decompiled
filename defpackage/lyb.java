package defpackage;

/* loaded from: classes2.dex */
public final class lyb extends nyb {
    public final long a;
    public final long b;

    public lyb(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lyb)) {
            return false;
        }
        lyb lybVar = (lyb) obj;
        return this.a == lybVar.a && this.b == lybVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Success(messageId=");
        sb.append(this.a);
        sb.append(", totalBytes=");
        return wn6.k(sb, this.b, ")");
    }
}
