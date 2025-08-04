package defpackage;

/* loaded from: classes.dex */
public final class st6 {
    public final qt6 a;
    public final int b;

    public st6(qt6 qt6Var, int i) {
        this.a = qt6Var;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof st6)) {
            return false;
        }
        st6 st6Var = (st6) obj;
        return this.a == st6Var.a && this.b == st6Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TriggeredCondition(key=");
        sb.append(this.a);
        sb.append(", quantity=");
        return wn6.j(sb, this.b, ")");
    }
}
