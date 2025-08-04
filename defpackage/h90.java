package defpackage;

/* loaded from: classes.dex */
public final class h90 {
    public final Object a;
    public final ka0 b;

    public h90(u29 u29Var, ka0 ka0Var) {
        this.a = u29Var;
        this.b = ka0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h90)) {
            return false;
        }
        h90 h90Var = (h90) obj;
        h90Var.getClass();
        if (this.a.equals(h90Var.a)) {
            Object obj2 = t3b.a;
            if (obj2.equals(obj2)) {
                ka0 ka0Var = h90Var.b;
                ka0 ka0Var2 = this.b;
                if (ka0Var2 == null) {
                    if (ka0Var == null) {
                        return true;
                    }
                } else if (ka0Var2.equals(ka0Var)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((1000003 * 1000003) ^ this.a.hashCode()) * 1000003) ^ t3b.a.hashCode()) * 1000003;
        ka0 ka0Var = this.b;
        return (ka0Var == null ? 0 : ka0Var.hashCode()) ^ iHashCode;
    }

    public final String toString() {
        return "Event{code=null, payload=" + this.a + ", priority=" + t3b.a + ", productData=" + this.b + "}";
    }
}
