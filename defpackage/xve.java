package defpackage;

/* loaded from: classes2.dex */
public final class xve {
    public final long a;
    public final long b;
    public long c;

    public /* synthetic */ xve(long j, long j2) {
        this(j, j2, 0L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xve)) {
            return false;
        }
        xve xveVar = (xve) obj;
        return this.a == xveVar.a && this.b == xveVar.b && this.c == xveVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + sxe.m(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        long j = this.b;
        long j2 = this.a;
        long j3 = this.c + j2;
        StringBuilder sbK = hr1.k(j2, "Chunk[", " -> ");
        sbK.append(j + j2);
        sbK.append(" (position: ");
        sbK.append(j3);
        sbK.append(")]");
        return sbK.toString();
    }

    public xve(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }
}
