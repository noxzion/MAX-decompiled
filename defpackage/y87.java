package defpackage;

/* loaded from: classes.dex */
public final class y87 {
    public static final String c;
    public static final String d;
    public final String a;
    public final String b;

    static {
        int i = oze.a;
        c = Integer.toString(0, 36);
        d = Integer.toString(1, 36);
    }

    public y87(String str, String str2) {
        this.a = oze.T(str);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || y87.class != obj.getClass()) {
            return false;
        }
        y87 y87Var = (y87) obj;
        return oze.a(this.a, y87Var.a) && oze.a(this.b, y87Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        String str = this.a;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
