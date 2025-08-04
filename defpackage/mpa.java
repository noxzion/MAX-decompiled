package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;

/* loaded from: classes2.dex */
public final class mpa extends ii0 {
    public final /* synthetic */ int c;
    public final int d;

    public /* synthetic */ mpa(int i, int i2) {
        this.c = i2;
        this.d = i;
    }

    @Override // defpackage.ii0, defpackage.k1b
    public final e13 a(Bitmap bitmap, mxa mxaVar) {
        switch (this.c) {
            case 0:
                Matrix matrix = new Matrix();
                int i = this.d;
                if (i > 0) {
                    matrix.postRotate(i, bitmap.getWidth() / 2, bitmap.getHeight() / 2);
                }
                return e13.p0(Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true), new dd9(29), e13.Y);
            default:
                Matrix matrix2 = new Matrix();
                int i2 = this.d;
                if (i2 > 0) {
                    matrix2.postRotate(i2, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
                }
                return e13.p0(Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix2, true), new lpa(0), e13.Y);
        }
    }

    @Override // defpackage.k1b
    public final ov0 b() {
        switch (this.c) {
        }
        return new ngd(String.valueOf(this.d));
    }
}
