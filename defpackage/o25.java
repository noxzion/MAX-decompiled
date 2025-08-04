package defpackage;

/* loaded from: classes.dex */
public final class o25 {
    public int a;
    public int b;
    public int c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o25.class != obj.getClass()) {
            return false;
        }
        o25 o25Var = (o25) obj;
        return this.a == o25Var.a && this.b == o25Var.b && this.c == o25Var.c;
    }

    public final int hashCode() {
        return (((this.a * 31) + this.b) * 31) + this.c;
    }
}
