package defpackage;

/* loaded from: classes.dex */
public final class z90 {
    public final mb0 a;
    public final n80 b;
    public final int c;

    public z90(mb0 mb0Var, n80 n80Var, int i) {
        this.a = mb0Var;
        this.b = n80Var;
        this.c = i;
    }

    public static jg8 a() {
        jg8 jg8Var = new jg8(2);
        jg8Var.o = -1;
        jg8Var.b = n80.a().h();
        jg8Var.c = mb0.a().a();
        return jg8Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z90)) {
            return false;
        }
        z90 z90Var = (z90) obj;
        return this.a.equals(z90Var.a) && this.b.equals(z90Var.b) && this.c == z90Var.c;
    }

    public final int hashCode() {
        return this.c ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaSpec{videoSpec=");
        sb.append(this.a);
        sb.append(", audioSpec=");
        sb.append(this.b);
        sb.append(", outputFormat=");
        return wn6.j(sb, this.c, "}");
    }
}
