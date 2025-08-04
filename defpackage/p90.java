package defpackage;

/* loaded from: classes.dex */
public final class p90 {
    public final ea0 a;
    public final int b;

    public p90(ea0 ea0Var, int i) {
        if (ea0Var == null) {
            throw new NullPointerException("Null packet");
        }
        this.a = ea0Var;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p90)) {
            return false;
        }
        p90 p90Var = (p90) obj;
        return this.a.equals(p90Var.a) && this.b == p90Var.b;
    }

    public final int hashCode() {
        return this.b ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("In{packet=");
        sb.append(this.a);
        sb.append(", jpegQuality=");
        return wn6.j(sb, this.b, "}");
    }
}
