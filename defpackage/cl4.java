package defpackage;

/* loaded from: classes2.dex */
public final class cl4 implements dl4 {
    public final float a;
    public final long b;
    public final long c;

    public cl4(float f, long j, long j2) {
        this.a = f;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cl4)) {
            return false;
        }
        cl4 cl4Var = (cl4) obj;
        return Float.compare(this.a, cl4Var.a) == 0 && this.b == cl4Var.b && this.c == cl4Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + sxe.m(Float.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "Loading(progress=" + this.a + ", time=" + this.b + ", botId=" + this.c + ")";
    }
}
