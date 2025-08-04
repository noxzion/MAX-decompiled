package defpackage;

/* loaded from: classes.dex */
public final class sx3 extends udd {
    @Override // defpackage.udd
    public final void y(nad nadVar, float f, float f2) {
        nadVar.d(0.0f, f2 * f, 180.0f, 90.0f);
        double d = f2;
        double d2 = f;
        nadVar.c((float) (Math.sin(Math.toRadians(90.0f)) * d * d2), (float) (Math.sin(Math.toRadians(0.0f)) * d * d2));
    }
}
