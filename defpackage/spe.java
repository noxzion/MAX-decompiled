package defpackage;

/* loaded from: classes.dex */
public final class spe {
    public static final spe b;
    public static final String c;
    public final ws6 a;

    static {
        po5 po5Var = ws6.b;
        b = new spe(e8c.X);
        int i = oze.a;
        c = Integer.toString(0, 36);
    }

    public spe(e8c e8cVar) {
        this.a = ws6.j(e8cVar);
    }

    public final ws6 a() {
        return this.a;
    }

    public final boolean b(int i) {
        int i2 = 0;
        while (true) {
            ws6 ws6Var = this.a;
            if (i2 >= ws6Var.size()) {
                return false;
            }
            rpe rpeVar = (rpe) ws6Var.get(i2);
            if (rpeVar.f() && rpeVar.e() == i) {
                return true;
            }
            i2++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || spe.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((spe) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
