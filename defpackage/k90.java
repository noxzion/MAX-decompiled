package defpackage;

/* loaded from: classes.dex */
public final class k90 {
    public static final k90 c = new k90(ma0.j, 0);
    public final ma0 a;
    public final int b;

    public k90(ma0 ma0Var, int i) {
        if (ma0Var == null) {
            throw new NullPointerException("Null fallbackQuality");
        }
        this.a = ma0Var;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k90)) {
            return false;
        }
        k90 k90Var = (k90) obj;
        return this.a.equals(k90Var.a) && this.b == k90Var.b;
    }

    public final int hashCode() {
        return this.b ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RuleStrategy{fallbackQuality=");
        sb.append(this.a);
        sb.append(", fallbackRule=");
        return wn6.j(sb, this.b, "}");
    }
}
