package defpackage;

import java.util.Objects;

/* loaded from: classes.dex */
public final class jd8 implements hc8 {
    public final pd8 a;

    public jd8(pd8 pd8Var) {
        this.a = pd8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != jd8.class) {
            return false;
        }
        return oze.a(this.a, ((jd8) obj).a);
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
