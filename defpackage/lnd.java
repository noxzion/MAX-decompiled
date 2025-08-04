package defpackage;

/* loaded from: classes2.dex */
public final class lnd {
    public final int a;
    public final double b = 4.0d;

    public lnd(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lnd)) {
            return false;
        }
        lnd lndVar = (lnd) obj;
        return this.a == lndVar.a && Double.compare(this.b, lndVar.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "SquircleParams(radius=" + this.a + ", curvature=" + this.b + ")";
    }
}
