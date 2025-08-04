package defpackage;

/* loaded from: classes.dex */
public final class t80 {
    public final int a;
    public final u80 b;

    public t80(int i, u80 u80Var) {
        if (i == 0) {
            throw new NullPointerException("Null type");
        }
        this.a = i;
        this.b = u80Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t80)) {
            return false;
        }
        t80 t80Var = (t80) obj;
        if (hr1.c(this.a, t80Var.a)) {
            u80 u80Var = t80Var.b;
            u80 u80Var2 = this.b;
            if (u80Var2 == null) {
                if (u80Var == null) {
                    return true;
                }
            } else if (u80Var2.equals(u80Var)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iT = (hr1.t(this.a) ^ 1000003) * 1000003;
        u80 u80Var = this.b;
        return (u80Var == null ? 0 : u80Var.hashCode()) ^ iT;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CameraState{type=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "CLOSED" : "CLOSING" : "OPEN" : "OPENING" : "PENDING_OPEN");
        sb.append(", error=");
        sb.append(this.b);
        sb.append("}");
        return sb.toString();
    }
}
