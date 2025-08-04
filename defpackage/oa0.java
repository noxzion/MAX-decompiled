package defpackage;

/* loaded from: classes.dex */
public final class oa0 {
    public final long a;
    public final long b;
    public final o80 c;

    public oa0(long j, long j2, o80 o80Var) {
        this.a = j;
        this.b = j2;
        this.c = o80Var;
    }

    public static oa0 a(long j, long j2, o80 o80Var) {
        e07.j("duration must be positive value.", j >= 0);
        e07.j("bytes must be positive value.", j2 >= 0);
        return new oa0(j, j2, o80Var);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof oa0)) {
            return false;
        }
        oa0 oa0Var = (oa0) obj;
        return this.a == oa0Var.a && this.b == oa0Var.b && this.c.equals(oa0Var.c);
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        long j2 = this.b;
        return this.c.hashCode() ^ ((i ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003);
    }

    public final String toString() {
        return "RecordingStats{recordedDurationNanos=" + this.a + ", numBytesRecorded=" + this.b + ", audioStats=" + this.c + "}";
    }
}
