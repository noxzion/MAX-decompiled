package defpackage;

/* loaded from: classes2.dex */
public final class twf {
    public final long a;
    public final u4b b;

    public twf(long j, u4b u4bVar) {
        this.a = j;
        this.b = u4bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof twf)) {
            return false;
        }
        twf twfVar = (twf) obj;
        return this.a == twfVar.a && hhd.f(this.b, twfVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "State(uptime=" + this.a + ", processorInfo=" + this.b + ")";
    }
}
