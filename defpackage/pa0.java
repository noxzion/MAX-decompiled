package defpackage;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class pa0 {
    public final eye a;
    public final Map b;

    public pa0(eye eyeVar, HashMap map) {
        this.a = eyeVar;
        this.b = map;
    }

    public final long a(t3b t3bVar, long j, int i) {
        long jA = j - this.a.a();
        qa0 qa0Var = (qa0) this.b.get(t3bVar);
        long j2 = qa0Var.a;
        return Math.min(Math.max((long) (Math.pow(3.0d, i - 1) * j2 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j2 > 1 ? j2 : 2L) * r12))), jA), qa0Var.b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pa0)) {
            return false;
        }
        pa0 pa0Var = (pa0) obj;
        return this.a.equals(pa0Var.a) && this.b.equals(pa0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.a + ", values=" + this.b + "}";
    }
}
