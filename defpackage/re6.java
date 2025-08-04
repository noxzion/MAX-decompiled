package defpackage;

/* loaded from: classes.dex */
public final class re6 {
    public static final uu0 d = s59.l(":");
    public static final uu0 e = s59.l(":status");
    public static final uu0 f = s59.l(":method");
    public static final uu0 g = s59.l(":path");
    public static final uu0 h = s59.l(":scheme");
    public static final uu0 i = s59.l(":authority");
    public final int a;
    public final uu0 b;
    public final uu0 c;

    public re6(uu0 uu0Var, uu0 uu0Var2) {
        this.b = uu0Var;
        this.c = uu0Var2;
        this.a = uu0Var2.c() + uu0Var.c() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof re6)) {
            return false;
        }
        re6 re6Var = (re6) obj;
        return hhd.f(this.b, re6Var.b) && hhd.f(this.c, re6Var.c);
    }

    public final int hashCode() {
        uu0 uu0Var = this.b;
        int iHashCode = (uu0Var != null ? uu0Var.hashCode() : 0) * 31;
        uu0 uu0Var2 = this.c;
        return iHashCode + (uu0Var2 != null ? uu0Var2.hashCode() : 0);
    }

    public final String toString() {
        return this.b.j() + ": " + this.c.j();
    }

    public re6(uu0 uu0Var, String str) {
        uu0 uu0Var2 = new uu0(str.getBytes(e22.a));
        uu0Var2.b = str;
        this(uu0Var, uu0Var2);
    }

    public re6(String str, String str2) {
        uu0 uu0Var = new uu0(str.getBytes(e22.a));
        uu0Var.b = str;
        uu0 uu0Var2 = new uu0(str2.getBytes(e22.a));
        uu0Var2.b = str2;
        this(uu0Var, uu0Var2);
    }
}
