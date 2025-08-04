package defpackage;

import android.graphics.Matrix;

/* loaded from: classes.dex */
public final class q90 implements pq6 {
    public final s9e a;
    public final long b;
    public final int c;
    public final Matrix d;

    public q90(s9e s9eVar, long j, int i, Matrix matrix) {
        if (s9eVar == null) {
            throw new NullPointerException("Null tagBundle");
        }
        this.a = s9eVar;
        this.b = j;
        this.c = i;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransformMatrix");
        }
        this.d = matrix;
    }

    @Override // defpackage.pq6
    public final void c(m25 m25Var) {
        m25Var.d(this.c);
    }

    @Override // defpackage.pq6
    public final s9e e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q90)) {
            return false;
        }
        q90 q90Var = (q90) obj;
        return this.a.equals(q90Var.a) && this.b == q90Var.b && this.c == q90Var.c && this.d.equals(q90Var.d);
    }

    @Override // defpackage.pq6
    public final long getTimestamp() {
        return this.b;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        long j = this.b;
        return this.d.hashCode() ^ ((((iHashCode ^ ((int) ((j >>> 32) ^ j))) * 1000003) ^ this.c) * 1000003);
    }

    public final String toString() {
        return "ImmutableImageInfo{tagBundle=" + this.a + ", timestamp=" + this.b + ", rotationDegrees=" + this.c + ", sensorToBufferTransformMatrix=" + this.d + "}";
    }
}
