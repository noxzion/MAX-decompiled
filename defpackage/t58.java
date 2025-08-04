package defpackage;

/* loaded from: classes.dex */
public class t58 {
    public static final t58 h = new r58().a();
    public static final String i = Integer.toString(0, 36);
    public static final String j = Integer.toString(1, 36);
    public static final String k = Integer.toString(2, 36);
    public static final String l = Integer.toString(3, 36);
    public static final String m = Integer.toString(4, 36);
    public static final String n = Integer.toString(5, 36);
    public static final String o = Integer.toString(6, 36);
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    public t58(r58 r58Var) {
        this.a = oze.h0(r58Var.a);
        this.c = oze.h0(r58Var.b);
        this.b = r58Var.a;
        this.d = r58Var.b;
        this.e = r58Var.c;
        this.f = r58Var.d;
        this.g = r58Var.e;
    }

    public final r58 a() {
        r58 r58Var = new r58();
        r58Var.a = this.b;
        r58Var.b = this.d;
        r58Var.c = this.e;
        r58Var.d = this.f;
        r58Var.e = this.g;
        return r58Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t58)) {
            return false;
        }
        t58 t58Var = (t58) obj;
        return this.b == t58Var.b && this.d == t58Var.d && this.e == t58Var.e && this.f == t58Var.f && this.g == t58Var.g;
    }

    public final int hashCode() {
        long j2 = this.b;
        int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
        long j3 = this.d;
        return ((((((i2 + ((int) ((j3 >>> 32) ^ j3))) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0);
    }
}
