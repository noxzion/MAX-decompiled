package defpackage;

/* loaded from: classes2.dex */
public final class ur8 {
    public final long a;
    public final ryb b;

    public ur8(long j, ryb rybVar) {
        this.a = j;
        this.b = rybVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ur8)) {
            return false;
        }
        ur8 ur8Var = (ur8) obj;
        return this.a == ur8Var.a && hhd.f(this.b, ur8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "MessageReactionEntryData(userId=" + this.a + ", reaction=" + ((Object) this.b) + ")";
    }
}
