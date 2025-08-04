package defpackage;

/* loaded from: classes2.dex */
public final class s53 {
    public final r53 a;
    public final t53 b;
    public final u53 c;

    public s53(r53 r53Var, t53 t53Var, u53 u53Var) {
        this.a = r53Var;
        this.b = t53Var;
        this.c = u53Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s53)) {
            return false;
        }
        s53 s53Var = (s53) obj;
        return hhd.f(this.a, s53Var.a) && hhd.f(this.b, s53Var.b) && hhd.f(this.c, s53Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "CommonStatesColors(backgroundActive=" + this.a + ", iconDisabled=" + this.b + ", textDisabled=" + this.c + ")";
    }
}
