package defpackage;

import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class nz6 implements Runnable {
    public final float X;
    public final float Y;
    public final float Z;
    public final WeakReference a;
    public final float o;
    public final long c = System.currentTimeMillis();
    public final long b = 200;

    public nz6(oz6 oz6Var, float f, float f2, float f3, float f4) {
        this.a = new WeakReference(oz6Var);
        this.o = f;
        this.X = f2;
        this.Y = f3;
        this.Z = f4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        oz6 oz6Var = (oz6) this.a.get();
        if (oz6Var == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
        long j = this.b;
        float fMin = Math.min(j, jCurrentTimeMillis);
        float f = j;
        float fH = js.h(fMin, this.X, f);
        if (fMin >= f) {
            oz6Var.setImageToWrapCropBounds(true);
        } else {
            oz6Var.k(this.o + fH, this.Y, this.Z);
            oz6Var.post(this);
        }
    }
}
