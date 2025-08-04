package defpackage;

import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class x69 extends z69 {
    public final long a;
    public final TimeUnit b;

    public x69(long j, TimeUnit timeUnit) {
        this.a = j;
        this.b = timeUnit;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x69)) {
            return false;
        }
        x69 x69Var = (x69) obj;
        return this.a == x69Var.a && this.b == x69Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Defined(position=" + this.a + ", timeUnit=" + this.b + ")";
    }
}
