package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class fl9 {
    public final long a;
    public final e00 b;

    public fl9(long j, e00 e00Var) {
        this.a = j;
        this.b = e00Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fl9)) {
            return false;
        }
        fl9 fl9Var = (fl9) obj;
        return this.a == fl9Var.a && this.b == fl9Var.b;
    }

    public final int hashCode() {
        return Objects.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }
}
