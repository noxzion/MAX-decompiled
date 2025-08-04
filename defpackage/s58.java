package defpackage;

/* loaded from: classes.dex */
public abstract class s58 implements lt0 {
    public static final x48 Y;
    public final boolean X;
    public final long a;
    public final long b;
    public final boolean c;
    public final boolean o;

    static {
        new r58().b();
        Y = new x48(2);
    }

    public s58(r58 r58Var) {
        this.a = r58Var.a;
        this.b = r58Var.b;
        this.c = r58Var.c;
        this.o = r58Var.d;
        this.X = r58Var.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s58)) {
            return false;
        }
        s58 s58Var = (s58) obj;
        return this.a == s58Var.a && this.b == s58Var.b && this.c == s58Var.c && this.o == s58Var.o && this.X == s58Var.X;
    }

    public final int hashCode() {
        long j = this.a;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.b;
        return ((((((i + ((int) ((j2 >>> 32) ^ j2))) * 31) + (this.c ? 1 : 0)) * 31) + (this.o ? 1 : 0)) * 31) + (this.X ? 1 : 0);
    }
}
