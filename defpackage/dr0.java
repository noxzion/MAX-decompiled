package defpackage;

/* loaded from: classes2.dex */
public final class dr0 {
    public final xq0 a;
    public final gr0 b;
    public final er0 c;
    public final fr0 d;

    public dr0(xq0 xq0Var, gr0 gr0Var, er0 er0Var, fr0 fr0Var) {
        this.a = xq0Var;
        this.b = gr0Var;
        this.c = er0Var;
        this.d = fr0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dr0)) {
            return false;
        }
        dr0 dr0Var = (dr0) obj;
        return hhd.f(this.a, dr0Var.a) && hhd.f(this.b, dr0Var.b) && hhd.f(this.c, dr0Var.c) && hhd.f(this.d, dr0Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "BubbleColors(background=" + this.a + ", text=" + this.b + ", icon=" + this.c + ", stroke=" + this.d + ")";
    }
}
