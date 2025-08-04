package defpackage;

/* loaded from: classes.dex */
public final class uf4 {
    public static final uf4 e = new mu0(0).b();
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final int b;
    public final int c;
    public final String d;

    static {
        int i2 = oze.a;
        f = Integer.toString(0, 36);
        g = Integer.toString(1, 36);
        h = Integer.toString(2, 36);
        i = Integer.toString(3, 36);
    }

    public uf4(mu0 mu0Var) {
        this.a = mu0Var.b;
        this.b = mu0Var.c;
        this.c = mu0Var.d;
        this.d = (String) mu0Var.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uf4)) {
            return false;
        }
        uf4 uf4Var = (uf4) obj;
        return this.a == uf4Var.a && this.b == uf4Var.b && this.c == uf4Var.c && oze.a(this.d, uf4Var.d);
    }

    public final int hashCode() {
        int i2 = (((((527 + this.a) * 31) + this.b) * 31) + this.c) * 31;
        String str = this.d;
        return i2 + (str == null ? 0 : str.hashCode());
    }
}
