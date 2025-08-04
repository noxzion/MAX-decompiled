package defpackage;

/* loaded from: classes2.dex */
public final class icb extends mcb {
    public final long a;

    public icb(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof icb) && this.a == ((icb) obj).a;
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return 4096;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    @Override // defpackage.pg7
    public final int l() {
        return 4096;
    }

    public final String toString() {
        return wn6.k(new StringBuilder("DebugProfileInfo(id="), this.a, ")");
    }
}
