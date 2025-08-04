package defpackage;

/* loaded from: classes.dex */
public final class ipe {
    public static final ipe d = new ipe(new me9());
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final boolean b;
    public final boolean c;

    static {
        int i = oze.a;
        e = Integer.toString(1, 36);
        f = Integer.toString(2, 36);
        g = Integer.toString(3, 36);
    }

    public ipe(me9 me9Var) {
        this.a = me9Var.a;
        this.b = me9Var.b;
        this.c = me9Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ipe.class != obj.getClass()) {
            return false;
        }
        ipe ipeVar = (ipe) obj;
        return this.a == ipeVar.a && this.b == ipeVar.b && this.c == ipeVar.c;
    }

    public final int hashCode() {
        return ((((this.a + 31) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0);
    }
}
