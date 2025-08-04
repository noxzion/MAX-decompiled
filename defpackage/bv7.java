package defpackage;

/* loaded from: classes.dex */
public final class bv7 extends qr4 {
    public final float Y;

    public bv7(float f) {
        super(0);
        this.Y = f - 0.001f;
    }

    @Override // defpackage.qr4
    public final void q(float f, float f2, float f3, nad nadVar) {
        double d = this.Y;
        float fSqrt = (float) ((Math.sqrt(2.0d) * d) / 2.0d);
        float fSqrt2 = (float) Math.sqrt(Math.pow(d, 2.0d) - Math.pow(fSqrt, 2.0d));
        nadVar.d(f2 - fSqrt, ((float) (-((Math.sqrt(2.0d) * d) - d))) + fSqrt2, 270.0f, 0.0f);
        nadVar.c(f2, (float) (-((Math.sqrt(2.0d) * d) - d)));
        nadVar.c(f2 + fSqrt, ((float) (-((Math.sqrt(2.0d) * d) - d))) + fSqrt2);
    }
}
