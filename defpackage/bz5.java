package defpackage;

/* loaded from: classes.dex */
public final class bz5 {
    public final z23 a;
    public final int b;
    public final int c;
    public final float d;
    public final long e;

    public bz5(z23 z23Var, int i, int i2, float f, long j) {
        oyb.c("width must be positive, but is: " + i, i > 0);
        oyb.c("height must be positive, but is: " + i2, i2 > 0);
        this.a = z23Var;
        this.b = i;
        this.c = i2;
        this.d = f;
        this.e = j;
    }
}
