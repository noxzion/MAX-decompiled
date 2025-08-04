package defpackage;

/* loaded from: classes.dex */
public final class aa0 extends ph9 {
    public final oh9 a;
    public final nh9 b;

    public aa0(oh9 oh9Var, nh9 nh9Var) {
        this.a = oh9Var;
        this.b = nh9Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ph9)) {
            return false;
        }
        ph9 ph9Var = (ph9) obj;
        oh9 oh9Var = this.a;
        if (oh9Var != null ? oh9Var.equals(((aa0) ph9Var).a) : ((aa0) ph9Var).a == null) {
            nh9 nh9Var = this.b;
            if (nh9Var == null) {
                if (((aa0) ph9Var).b == null) {
                    return true;
                }
            } else if (nh9Var.equals(((aa0) ph9Var).b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        oh9 oh9Var = this.a;
        int iHashCode = ((oh9Var == null ? 0 : oh9Var.hashCode()) ^ 1000003) * 1000003;
        nh9 nh9Var = this.b;
        return iHashCode ^ (nh9Var != null ? nh9Var.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
