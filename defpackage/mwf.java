package defpackage;

import android.os.SystemClock;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class mwf {
    public final u39 a;
    public final long b;
    public long c = SystemClock.elapsedRealtime();

    public mwf(long j, u39 u39Var) {
        this.a = u39Var;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || mwf.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.a, ((mwf) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
