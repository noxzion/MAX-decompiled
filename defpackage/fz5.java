package defpackage;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public final class fz5 extends ii0 {
    public final v2f c;
    public final long d;
    public final String e = fz5.class.getName();

    public fz5(v2f v2fVar, long j) {
        this.c = v2fVar;
        this.d = j;
    }

    @Override // defpackage.ii0, defpackage.k1b
    public final e13 a(Bitmap bitmap, mxa mxaVar) {
        v2f v2fVar = this.c;
        xx xxVarB = v2fVar.b();
        if (xxVarB == null) {
            udd.T(this.e, "No video collage", new Object[0]);
            mxaVar.getClass();
            return mxaVar.b(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), null);
        }
        int iC = (int) v2fVar.c();
        int i = xxVarB.X;
        int width = bitmap.getWidth();
        int i2 = xxVarB.o;
        int i3 = width / i2;
        int i4 = ((int) this.d) / (iC / i);
        int i5 = i - 1;
        int iMin = (Math.min(i4, i5) % i3) * i2;
        int iMin2 = Math.min(i4, i5) / i3;
        int i6 = xxVarB.c;
        return mxaVar.b(bitmap, iMin, iMin2 * i6, xxVarB.o, i6, null);
    }

    @Override // defpackage.k1b
    public final ov0 b() {
        StringBuilder sbK = hr1.k(this.c.e(), "videoId=", ", millis=");
        sbK.append(this.d);
        return new ngd(sbK.toString());
    }

    @Override // defpackage.ii0, defpackage.k1b
    public final String getName() {
        return fz5.class.getSimpleName();
    }
}
