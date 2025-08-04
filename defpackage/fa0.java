package defpackage;

/* loaded from: classes.dex */
public final class fa0 {
    public final long a;
    public final hb0 b;
    public final i90 c;

    public fa0(long j, hb0 hb0Var, i90 i90Var) {
        this.a = j;
        this.b = hb0Var;
        this.c = i90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fa0)) {
            return false;
        }
        fa0 fa0Var = (fa0) obj;
        return this.a == fa0Var.a && this.b.equals(fa0Var.b) && this.c.equals(fa0Var.c);
    }

    public final int hashCode() {
        long j = this.a;
        return this.c.hashCode() ^ ((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.a + ", transportContext=" + this.b + ", event=" + this.c + "}";
    }
}
