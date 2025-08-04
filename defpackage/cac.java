package defpackage;

/* loaded from: classes2.dex */
public final class cac {
    public final double a;
    public final int b;
    public final int c;

    public cac(int i, int i2, double d) {
        this.a = d;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cac)) {
            return false;
        }
        cac cacVar = (cac) obj;
        return Double.compare(this.a, cacVar.a) == 0 && this.b == cacVar.b && this.c == cacVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + am7.a(this.b, Double.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ReportNetworkStatusConfig(networkStatusReportThreshold=" + this.a + ", networkStatusReportIntervalMs=" + this.b + ", networkStatusReportForceIntervalMs=" + this.c + ")";
    }
}
