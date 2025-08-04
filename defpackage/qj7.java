package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class qj7 {
    public final long a;
    public final float b;
    public final long c;

    public qj7(pj7 pj7Var) {
        this.a = pj7Var.a;
        this.b = pj7Var.b;
        this.c = pj7Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qj7)) {
            return false;
        }
        qj7 qj7Var = (qj7) obj;
        return this.a == qj7Var.a && this.b == qj7Var.b && this.c == qj7Var.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Float.valueOf(this.b), Long.valueOf(this.c)});
    }
}
