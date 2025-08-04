package defpackage;

/* loaded from: classes.dex */
public final class cc6 {
    public static final cc6 e = dc6.l(Integer.MIN_VALUE, 1, dc6.J0, 0.0f);
    public final boolean a;
    public final zb6 b;
    public final n1g c;
    public final float d;

    public cc6(boolean z, zb6 zb6Var, n1g n1gVar, float f) {
        this.a = z;
        this.b = zb6Var;
        this.c = n1gVar;
        this.d = f;
    }

    public final n1g a(boolean z) {
        sb6 sb6Var = dc6.J0;
        n1g n1gVar = this.c;
        return n1gVar != sb6Var ? n1gVar : this.d == 0.0f ? z ? dc6.M0 : dc6.R0 : dc6.S0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cc6.class != obj.getClass()) {
            return false;
        }
        cc6 cc6Var = (cc6) obj;
        return this.c.equals(cc6Var.c) && this.b.equals(cc6Var.b);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
