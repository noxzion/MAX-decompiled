package defpackage;

/* loaded from: classes2.dex */
public final class j53 {
    public final b43 a;
    public final w53 b;
    public final k53 c;
    public final v53 d;
    public final z33 e;
    public final p53 f;
    public final s53 g;

    public j53(b43 b43Var, w53 w53Var, k53 k53Var, v53 v53Var, z33 z33Var, p53 p53Var, s53 s53Var) {
        this.a = b43Var;
        this.b = w53Var;
        this.c = k53Var;
        this.d = v53Var;
        this.e = z33Var;
        this.f = p53Var;
        this.g = s53Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j53)) {
            return false;
        }
        j53 j53Var = (j53) obj;
        return hhd.f(this.a, j53Var.a) && hhd.f(this.b, j53Var.b) && hhd.f(this.c, j53Var.c) && hhd.f(this.d, j53Var.d) && hhd.f(this.e, j53Var.e) && hhd.f(this.f, j53Var.f) && hhd.f(this.g, j53Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CommonColors(background=" + this.a + ", text=" + this.b + ", icon=" + this.c + ", stroke=" + this.d + ", action=" + this.e + ", shadows=" + this.f + ", states=" + this.g + ")";
    }
}
