package defpackage;

import java.util.ArrayList;
import java.util.Set;

/* loaded from: classes.dex */
public final class iy1 {
    public static final iy1 c = new iy1(o23.w0(new ArrayList()), null);
    public final Set a;
    public final n06 b;

    public iy1(Set set, n06 n06Var) {
        this.a = set;
        this.b = n06Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof iy1) {
            iy1 iy1Var = (iy1) obj;
            if (hhd.f(iy1Var.a, this.a) && hhd.f(iy1Var.b, this.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() + 1517) * 41;
        n06 n06Var = this.b;
        return iHashCode + (n06Var != null ? n06Var.hashCode() : 0);
    }
}
