package defpackage;

import java.io.Serializable;
import java.util.Map;

/* loaded from: classes2.dex */
public final class nd4 implements Serializable {
    public final long a;
    public final boolean b;

    public nd4(long j, boolean z) {
        this.a = j;
        this.b = z;
    }

    public final Map a() {
        return ju7.T(new wia("timeToFire", Long.valueOf(this.a)), new wia("notifySender", Boolean.valueOf(this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nd4)) {
            return false;
        }
        nd4 nd4Var = (nd4) obj;
        return this.a == nd4Var.a && this.b == nd4Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "DelayedAttributes(timeToFire=" + ez3.T(Long.valueOf(this.a)) + ", notifySender=" + this.b + ")";
    }
}
