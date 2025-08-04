package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class ib6 {
    public final gb6 a;
    public final mb6 b;
    public final hb6 c;
    public final jb6 d;
    public final kb6 e;
    public final lb6 f;
    public final nb6 g;

    public ib6(gb6 gb6Var, mb6 mb6Var, hb6 hb6Var, jb6 jb6Var, kb6 kb6Var, lb6 lb6Var, nb6 nb6Var) {
        this.a = gb6Var;
        this.b = mb6Var;
        this.c = hb6Var;
        this.d = jb6Var;
        this.e = kb6Var;
        this.f = lb6Var;
        this.g = nb6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ib6)) {
            return false;
        }
        ib6 ib6Var = (ib6) obj;
        return hhd.f(this.a, ib6Var.a) && hhd.f(this.b, ib6Var.b) && hhd.f(this.c, ib6Var.c) && hhd.f(this.d, ib6Var.d) && hhd.f(this.e, ib6Var.e) && hhd.f(this.f, ib6Var.f) && hhd.f(this.g, ib6Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((Arrays.hashCode(this.d.a) + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "GradientsColors(bannerDk=" + this.a + ", overlay=" + this.b + ", buttonTextPromo=" + this.c + ", complex=" + this.d + ", emptyBlockIconWrapper=" + this.e + ", loadingIcon=" + this.f + ", skeleton=" + this.g + ")";
    }
}
