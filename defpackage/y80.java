package defpackage;

/* loaded from: classes.dex */
public final class y80 extends d03 {
    public final c03 a = c03.a;
    public final ld b;

    public y80(j80 j80Var) {
        this.b = j80Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d03)) {
            return false;
        }
        d03 d03Var = (d03) obj;
        c03 c03Var = this.a;
        if (c03Var != null ? c03Var.equals(((y80) d03Var).a) : ((y80) d03Var).a == null) {
            ld ldVar = this.b;
            if (ldVar == null) {
                if (((y80) d03Var).b == null) {
                    return true;
                }
            } else if (ldVar.equals(((y80) d03Var).b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        c03 c03Var = this.a;
        int iHashCode = ((c03Var == null ? 0 : c03Var.hashCode()) ^ 1000003) * 1000003;
        ld ldVar = this.b;
        return iHashCode ^ (ldVar != null ? ldVar.hashCode() : 0);
    }

    public final String toString() {
        return "ClientInfo{clientType=" + this.a + ", androidClientInfo=" + this.b + "}";
    }
}
