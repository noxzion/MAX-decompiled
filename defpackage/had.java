package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* loaded from: classes.dex */
public final class had extends mad {
    public final jad c;

    public had(jad jadVar) {
        this.c = jadVar;
    }

    @Override // defpackage.mad
    public final void a(Matrix matrix, cad cadVar, int i, Canvas canvas) {
        jad jadVar = this.c;
        float f = jadVar.f;
        float f2 = jadVar.g;
        RectF rectF = new RectF(jadVar.b, jadVar.c, jadVar.d, jadVar.e);
        cadVar.getClass();
        boolean z = f2 < 0.0f;
        Path path = cadVar.g;
        int[] iArr = cad.k;
        if (z) {
            iArr[0] = 0;
            iArr[1] = cadVar.f;
            iArr[2] = cadVar.e;
            iArr[3] = cadVar.d;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f, f2);
            path.close();
            float f3 = -i;
            rectF.inset(f3, f3);
            iArr[0] = 0;
            iArr[1] = cadVar.d;
            iArr[2] = cadVar.e;
            iArr[3] = cadVar.f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f4 = 1.0f - (i / fWidth);
        float[] fArr = cad.l;
        fArr[1] = f4;
        fArr[2] = ((1.0f - f4) / 2.0f) + f4;
        RadialGradient radialGradient = new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, iArr, fArr, Shader.TileMode.CLAMP);
        Paint paint = cadVar.b;
        paint.setShader(radialGradient);
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, cadVar.h);
        }
        canvas.drawArc(rectF, f, f2, true, paint);
        canvas.restore();
    }
}
