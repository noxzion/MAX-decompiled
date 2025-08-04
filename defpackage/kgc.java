package defpackage;

/* loaded from: classes.dex */
public final class kgc extends udd {
    @Override // defpackage.udd
    public final void y(nad nadVar, float f, float f2) {
        nadVar.d(0.0f, f2 * f, 180.0f, 90.0f);
        float f3 = f2 * 2.0f * f;
        jad jadVar = new jad(0.0f, 0.0f, f3, f3);
        jadVar.f = 180.0f;
        jadVar.g = 90.0f;
        nadVar.g.add(jadVar);
        had hadVar = new had(jadVar);
        nadVar.a(180.0f);
        nadVar.h.add(hadVar);
        nadVar.e = 270.0f;
        float f4 = (0.0f + f3) * 0.5f;
        float f5 = (f3 - 0.0f) / 2.0f;
        double d = 270.0f;
        nadVar.c = (((float) Math.cos(Math.toRadians(d))) * f5) + f4;
        nadVar.d = (f5 * ((float) Math.sin(Math.toRadians(d)))) + f4;
    }
}
