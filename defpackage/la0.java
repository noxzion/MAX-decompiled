package defpackage;

/* loaded from: classes.dex */
public final class la0 {
    public final ma0 a;
    public final int b;

    public la0(ma0 ma0Var, int i) {
        if (ma0Var == null) {
            throw new NullPointerException("Null quality");
        }
        this.a = ma0Var;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof la0)) {
            return false;
        }
        la0 la0Var = (la0) obj;
        return this.a.equals(la0Var.a) && this.b == la0Var.b;
    }

    public final int hashCode() {
        return this.b ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QualityRatio{quality=");
        sb.append(this.a);
        sb.append(", aspectRatio=");
        return wn6.j(sb, this.b, "}");
    }
}
