package defpackage;

import androidx.work.WorkRequest;

/* loaded from: classes2.dex */
public final class ly7 {
    public final double a = 90.0d;
    public final double b = 0.02d;
    public final double c = 700.0d;
    public final double d = 0.02d;
    public final long e = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ly7)) {
            return false;
        }
        ly7 ly7Var = (ly7) obj;
        return Double.compare(this.a, ly7Var.a) == 0 && Double.compare(this.b, ly7Var.b) == 0 && Double.compare(this.c, ly7Var.c) == 0 && Double.compare(this.d, ly7Var.d) == 0 && this.e == ly7Var.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + at7.a(at7.a(at7.a(Double.hashCode(this.a) * 31, this.b), this.c), this.d);
    }

    public final String toString() {
        return "GoodNetworkCondition(rttLowBound=" + this.a + ", lostPacketsLimitForRttLowBound=" + this.b + ", rttHighBound=" + this.c + ", lostPacketsLimitForRttHighBound=" + this.d + ", recoveryTimeoutMs=" + this.e + ")";
    }
}
