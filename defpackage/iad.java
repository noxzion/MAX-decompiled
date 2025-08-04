package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;

/* loaded from: classes.dex */
public final class iad extends mad {
    public final kad c;
    public final float d;
    public final float e;

    public iad(kad kadVar, float f, float f2) {
        this.c = kadVar;
        this.d = f;
        this.e = f2;
    }

    @Override // defpackage.mad
    public final void a(Matrix matrix, cad cadVar, int i, Canvas canvas) {
        kad kadVar = this.c;
        float f = kadVar.c;
        float f2 = this.e;
        float f3 = kadVar.b;
        float f4 = this.d;
        RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f - f2, f3 - f4), 0.0f);
        Matrix matrix2 = this.a;
        matrix2.set(matrix);
        matrix2.preTranslate(f4, f2);
        matrix2.preRotate(b());
        cadVar.getClass();
        rectF.bottom += i;
        rectF.offset(0.0f, -i);
        int[] iArr = cad.i;
        iArr[0] = cadVar.f;
        iArr[1] = cadVar.e;
        iArr[2] = cadVar.d;
        Paint paint = cadVar.c;
        float f5 = rectF.left;
        paint.setShader(new LinearGradient(f5, rectF.top, f5, rectF.bottom, iArr, cad.j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawRect(rectF, paint);
        canvas.restore();
    }

    public final float b() {
        kad kadVar = this.c;
        return (float) Math.toDegrees(Math.atan((kadVar.c - this.e) / (kadVar.b - this.d)));
    }
}
