package defpackage;

import android.graphics.Bitmap;
import java.util.Locale;

/* loaded from: classes2.dex */
public final class ez5 extends ii0 {
    public final u2f c;
    public final long d;

    public ez5(u2f u2fVar, long j) {
        this.c = u2fVar;
        this.d = j;
    }

    @Override // defpackage.ii0, defpackage.k1b
    public final e13 a(Bitmap bitmap, mxa mxaVar) {
        jj0 jj0Var = (jj0) this.c;
        xx xxVar = jj0Var.f;
        if (xxVar == null) {
            udd.s("ez5", "No video collage", null);
            mxaVar.getClass();
            return mxaVar.b(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), null);
        }
        int i = (int) jj0Var.a;
        int i2 = xxVar.X;
        int width = bitmap.getWidth();
        int i3 = xxVar.o;
        int i4 = width / i3;
        int i5 = ((int) this.d) / (i / i2);
        int i6 = i2 - 1;
        int iMin = (Math.min(i5, i6) % i4) * i3;
        int iMin2 = Math.min(i5, i6) / i4;
        int i7 = xxVar.c;
        return mxaVar.b(bitmap, iMin, iMin2 * i7, xxVar.o, i7, null);
    }

    @Override // defpackage.k1b
    public final ov0 b() {
        Locale locale = Locale.ENGLISH;
        StringBuilder sbK = hr1.k(((jj0) this.c).e, "videoId=", ", millis=");
        sbK.append(this.d);
        return new ngd(sbK.toString());
    }

    @Override // defpackage.ii0, defpackage.k1b
    public final String getName() {
        return ez5.class.getSimpleName();
    }
}
