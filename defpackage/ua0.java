package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class ua0 {
    public static final ua0 d = new ua0(0, 2, null);
    public static final Set e = Collections.unmodifiableSet(new HashSet(Arrays.asList(0, -1)));
    public static final ie3 f = new ie3(new ua0(0, 1, null));
    public final int a;
    public final int b;
    public final cb0 c;

    public ua0(int i, int i2, cb0 cb0Var) {
        this.a = i;
        if (i2 == 0) {
            throw new NullPointerException("Null streamState");
        }
        this.b = i2;
        this.c = cb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ua0)) {
            return false;
        }
        ua0 ua0Var = (ua0) obj;
        if (this.a == ua0Var.a && hr1.c(this.b, ua0Var.b)) {
            cb0 cb0Var = ua0Var.c;
            cb0 cb0Var2 = this.c;
            if (cb0Var2 == null) {
                if (cb0Var == null) {
                    return true;
                }
            } else if (cb0Var2.equals(cb0Var)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iT = (((this.a ^ 1000003) * 1000003) ^ hr1.t(this.b)) * 1000003;
        cb0 cb0Var = this.c;
        return (cb0Var == null ? 0 : cb0Var.hashCode()) ^ iT;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StreamInfo{id=");
        sb.append(this.a);
        sb.append(", streamState=");
        int i = this.b;
        sb.append(i != 1 ? i != 2 ? "null" : "INACTIVE" : "ACTIVE");
        sb.append(", inProgressTransformationInfo=");
        sb.append(this.c);
        sb.append("}");
        return sb.toString();
    }
}
