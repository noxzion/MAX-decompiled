package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;

/* loaded from: classes2.dex */
public final class wb0 extends ii0 {
    @Override // defpackage.ii0, defpackage.k1b
    public final e13 a(Bitmap bitmap, mxa mxaVar) {
        e13 e13VarC = mxaVar.c(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Bitmap bitmap2 = (Bitmap) e13VarC.e0();
        xm0 xm0Var = oad.a;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Canvas canvas = new Canvas(bitmap2);
        canvas.drawBitmap(bitmap, oad.b, null);
        int iMin = Math.min(width, height) / 2;
        Path pathB = oad.b(iMin, 4.0d);
        Matrix matrix = new Matrix();
        float f = iMin;
        matrix.postTranslate((width / 2.0f) - f, (height / 2.0f) - f);
        pathB.transform(matrix);
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        pathB.setFillType(Path.FillType.INVERSE_WINDING);
        canvas.drawPath(pathB, paint);
        return e13VarC;
    }

    @Override // defpackage.k1b
    public final ov0 b() {
        return new ngd("AvatarAsSquirclePostProcessor");
    }
}
