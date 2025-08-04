package defpackage;

/* loaded from: classes2.dex */
public final class m5b extends kh0 {
    public final long b;
    public final long c;

    public m5b(long j, long j2) {
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m5b)) {
            return false;
        }
        m5b m5bVar = (m5b) obj;
        return this.b == m5bVar.b && this.c == m5bVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + (Long.hashCode(this.b) * 31);
    }

    @Override // defpackage.kh0
    public final String toString() {
        StringBuilder sb = new StringBuilder("ProfileAvatarUpdatedEvent(requestId=");
        sb.append(this.b);
        sb.append(", photoId=");
        return wn6.k(sb, this.c, ")");
    }
}
