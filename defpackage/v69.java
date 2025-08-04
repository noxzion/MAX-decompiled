package defpackage;

import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class v69 extends gt0 {
    public final long h;
    public final TimeUnit i;

    public v69(long j, TimeUnit timeUnit) {
        this.h = j;
        this.i = timeUnit;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v69)) {
            return false;
        }
        v69 v69Var = (v69) obj;
        return this.h == v69Var.h && this.i == v69Var.i;
    }

    public final int hashCode() {
        return this.i.hashCode() + (Long.hashCode(this.h) * 31);
    }

    public final String toString() {
        return "Value(value=" + this.h + ", timeUnit=" + this.i + ")";
    }
}
