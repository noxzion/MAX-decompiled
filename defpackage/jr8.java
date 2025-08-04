package defpackage;

/* loaded from: classes2.dex */
public final class jr8 implements Cloneable {
    public int a;
    public int b;
    public int c;
    public boolean o;

    public final Object clone() {
        jr8 jr8Var = new jr8();
        jr8Var.a = 512;
        jr8Var.b = 8192;
        jr8Var.c = 8192;
        jr8Var.o = true;
        jr8Var.a = this.a;
        jr8Var.b = this.b;
        jr8Var.c = this.c;
        jr8Var.o = this.o;
        return jr8Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jr8)) {
            return false;
        }
        jr8 jr8Var = (jr8) obj;
        return this.a == jr8Var.a && this.b == jr8Var.b && this.c == jr8Var.c && this.o == jr8Var.o;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + (this.o ? 1 : 0);
    }
}
