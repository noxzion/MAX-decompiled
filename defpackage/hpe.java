package defpackage;

/* loaded from: classes.dex */
public final class hpe implements lt0 {
    public static final hpe b = new hpe(j8c.w0);
    public final zs6 a;

    public hpe(j8c j8cVar) {
        this.a = zs6.b(j8cVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hpe.class != obj.getClass()) {
            return false;
        }
        zs6 zs6Var = this.a;
        zs6Var.getClass();
        return ct0.j(zs6Var, ((hpe) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
