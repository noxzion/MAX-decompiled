package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import one.me.image.crop.view.ImageCropView;

/* loaded from: classes.dex */
public abstract class oz6 extends gqe {
    public final RectF G0;
    public final Matrix H0;
    public final RectF I0;
    public float J0;
    public float K0;
    public jw3 L0;
    public iw3 M0;
    public mz6 N0;
    public nz6 O0;
    public float P0;
    public float Q0;

    public oz6(Context context) {
        super(context);
        this.G0 = new RectF();
        this.H0 = new Matrix();
        this.I0 = new RectF();
        this.K0 = 10.0f;
        this.L0 = null;
        this.O0 = null;
    }

    private void setupInitialCropState(jw3 jw3Var) {
        Matrix matrix = this.y0;
        matrix.setValues(jw3Var.c);
        Matrix matrix2 = this.H0;
        matrix.invert(matrix2);
        RectF rectF = this.I0;
        RectF rectF2 = this.G0;
        rectF.set(rectF2);
        matrix2.mapRect(rectF);
        float fWidth = rectF.width();
        RectF rectF3 = jw3Var.a;
        float fMax = Math.max(fWidth / rectF3.width(), rectF.height() / rectF3.height());
        matrix.postScale(fMax, fMax, 0.0f, 0.0f);
        matrix.postTranslate(-e07.v(matrix, 2), -e07.v(matrix, 5));
        matrix.mapRect(rectF3);
        matrix.postTranslate(rectF2.left - rectF3.left, rectF2.top - rectF3.top);
        setImageMatrix(matrix);
    }

    @Override // defpackage.gqe
    public final void f() {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            float intrinsicWidth = drawable.getIntrinsicWidth();
            float intrinsicHeight = drawable.getIntrinsicHeight();
            String.format("Image size: [%d:%d]", Integer.valueOf((int) intrinsicWidth), Integer.valueOf((int) intrinsicHeight));
            RectF rectF = new RectF(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
            this.z0 = js.o(rectF);
            this.A0 = new float[]{rectF.centerX(), rectF.centerY()};
            this.C0 = true;
        }
        Drawable drawable2 = getDrawable();
        if (drawable2 == null) {
            return;
        }
        float intrinsicWidth2 = drawable2.getIntrinsicWidth();
        float intrinsicHeight2 = drawable2.getIntrinsicHeight();
        if (this.J0 == 0.0f) {
            this.J0 = intrinsicWidth2 / intrinsicHeight2;
        }
        jw3 jw3Var = this.L0;
        if (jw3Var != null) {
            this.J0 = jw3Var.b;
        }
        iw3 iw3Var = this.M0;
        if (iw3Var != null) {
            ((ImageCropView) iw3Var).b.setTargetAspectRatio(this.J0);
        }
        h(intrinsicWidth2, intrinsicHeight2);
        Matrix matrix = this.y0;
        matrix.set(getInitialMatrix());
        setImageMatrix(matrix);
        jw3 jw3Var2 = this.L0;
        if (jw3Var2 != null) {
            setupInitialCropState(jw3Var2);
            this.L0 = null;
        }
    }

    public jw3 getCropState() {
        Matrix matrix = this.y0;
        Matrix matrix2 = this.H0;
        matrix.invert(matrix2);
        RectF rectF = this.I0;
        RectF rectF2 = this.G0;
        rectF.set(rectF2);
        float[] fArr = {rectF2.centerX(), rectF2.centerY()};
        matrix2.mapRect(rectF);
        matrix2.mapPoints(fArr);
        float[] fArr2 = new float[9];
        matrix.getValues(fArr2);
        return new jw3(rectF, rectF2.width() / rectF2.height(), fArr2);
    }

    public Matrix getInitialMatrix() {
        if (getDrawable() == null) {
            return new Matrix();
        }
        float measuredWidth = getMeasuredWidth();
        RectF rectF = this.G0;
        float fWidth = (measuredWidth - rectF.width()) / 2.0f;
        float measuredHeight = (getMeasuredHeight() - rectF.height()) / 2.0f;
        Matrix matrix = new Matrix();
        float f = this.Q0;
        matrix.postScale(f, f);
        RectF rectF2 = this.I0;
        rectF2.set(0.0f, 0.0f, getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
        matrix.mapRect(rectF2);
        matrix.postTranslate(fWidth, measuredHeight);
        return matrix;
    }

    public float getMaxScale() {
        return this.P0;
    }

    public float getMinScale() {
        return this.Q0;
    }

    public float getTargetAspectRatio() {
        return this.J0;
    }

    public final void h(float f, float f2) {
        RectF rectF = new RectF(0.0f, 0.0f, f, f2);
        Matrix matrix = this.H0;
        matrix.reset();
        matrix.setRotate(getCurrentAngle());
        float[] fArrO = js.o(rectF);
        matrix.mapPoints(fArrO);
        RectF rectFH = js.H(fArrO);
        RectF rectF2 = this.G0;
        float fMax = Math.max(Math.abs(rectF2.width() / rectFH.width()), Math.abs(rectF2.height() / rectFH.height()));
        this.Q0 = fMax;
        this.P0 = fMax * this.K0;
    }

    public final void i(Bitmap bitmap, String str, Bitmap.CompressFormat compressFormat) throws IOException {
        jw3 cropState = getCropState();
        if (bitmap == null || bitmap.isRecycled()) {
            throw new IllegalStateException("bitmap recycled or null");
        }
        Matrix matrix = new Matrix();
        matrix.setValues(cropState.c);
        Matrix matrix2 = new Matrix();
        matrix2.set(matrix);
        float fU = 1.0f / e07.u(matrix);
        matrix2.postScale(fU, fU, 0.0f, 0.0f);
        float[] fArr = e07.d;
        matrix2.getValues(fArr);
        float f = -fArr[2];
        matrix2.getValues(fArr);
        matrix2.postTranslate(f, -fArr[5]);
        RectF rectF = cropState.a;
        matrix2.mapRect(rectF);
        matrix2.postTranslate(-rectF.left, -rectF.top);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) rectF.width(), (int) rectF.height(), Bitmap.Config.ARGB_8888);
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, matrix2, null);
        FileOutputStream fileOutputStream = new FileOutputStream(str);
        try {
            bitmapCreateBitmap.compress(compressFormat, 100, fileOutputStream);
            bitmapCreateBitmap.recycle();
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean j(float[] fArr) {
        Matrix matrix = this.H0;
        matrix.reset();
        matrix.setRotate(-getCurrentAngle());
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        matrix.mapPoints(fArrCopyOf);
        float[] fArrO = js.o(this.G0);
        matrix.mapPoints(fArrO);
        return js.H(fArrCopyOf).contains(js.H(fArrO));
    }

    public final void k(float f, float f2, float f3) {
        if (f <= getMaxScale()) {
            float currentScale = f / getCurrentScale();
            if (currentScale != 0.0f) {
                Matrix matrix = this.y0;
                matrix.postScale(currentScale, currentScale, f2, f3);
                setImageMatrix(matrix);
            }
        }
    }

    public void setCropBoundsChangeListener(iw3 iw3Var) {
        this.M0 = iw3Var;
    }

    public void setCropRect(RectF rectF) {
        this.J0 = rectF.width() / rectF.height();
        this.G0.set(rectF.left, rectF.top, rectF.right, rectF.bottom);
        if (getDrawable() == null) {
            return;
        }
        h(r5.getIntrinsicWidth(), r5.getIntrinsicHeight());
    }

    public void setImageToWrapCropBounds(boolean z) {
        float fMax;
        float f;
        float f2;
        if (this.C0) {
            float[] fArr = this.o;
            if (j(fArr)) {
                return;
            }
            float[] fArr2 = this.w0;
            float f3 = fArr2[0];
            float f4 = fArr2[1];
            float currentScale = getCurrentScale();
            RectF rectF = this.G0;
            float fCenterX = rectF.centerX() - f3;
            float fCenterY = rectF.centerY() - f4;
            Matrix matrix = this.H0;
            matrix.reset();
            matrix.setTranslate(fCenterX, fCenterY);
            float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
            matrix.mapPoints(fArrCopyOf);
            boolean zJ = j(fArrCopyOf);
            if (zJ) {
                matrix.reset();
                matrix.setRotate(-getCurrentAngle());
                float[] fArrCopyOf2 = Arrays.copyOf(fArr, fArr.length);
                float[] fArrO = js.o(rectF);
                matrix.mapPoints(fArrCopyOf2);
                matrix.mapPoints(fArrO);
                RectF rectFH = js.H(fArrCopyOf2);
                RectF rectFH2 = js.H(fArrO);
                float f5 = rectFH.left - rectFH2.left;
                float f6 = rectFH.top - rectFH2.top;
                float f7 = rectFH.right - rectFH2.right;
                float f8 = rectFH.bottom - rectFH2.bottom;
                if (f5 <= 0.0f) {
                    f5 = 0.0f;
                }
                if (f6 <= 0.0f) {
                    f6 = 0.0f;
                }
                if (f7 >= 0.0f) {
                    f7 = 0.0f;
                }
                if (f8 >= 0.0f) {
                    f8 = 0.0f;
                }
                float[] fArr3 = {f5, f6, f7, f8};
                matrix.reset();
                matrix.setRotate(getCurrentAngle());
                matrix.mapPoints(fArr3);
                float f9 = -(fArr3[0] + fArr3[2]);
                f2 = -(fArr3[1] + fArr3[3]);
                f = f9;
                fMax = 0.0f;
            } else {
                RectF rectF2 = new RectF(rectF);
                matrix.reset();
                matrix.setRotate(getCurrentAngle());
                matrix.mapRect(rectF2);
                float[] fArr4 = {(float) Math.sqrt(Math.pow(fArr[1] - fArr[3], 2.0d) + Math.pow(fArr[0] - fArr[2], 2.0d)), (float) Math.sqrt(Math.pow(fArr[3] - fArr[5], 2.0d) + Math.pow(fArr[2] - fArr[4], 2.0d))};
                fMax = (Math.max(rectF2.width() / fArr4[0], rectF2.height() / fArr4[1]) * currentScale) - currentScale;
                f = fCenterX;
                f2 = fCenterY;
            }
            if (fMax != 0.0f) {
                this.Q0 = currentScale + fMax;
            }
            if (z) {
                mz6 mz6Var = new mz6(this, f3, f4, f, f2, currentScale, fMax, zJ);
                this.N0 = mz6Var;
                post(mz6Var);
            } else {
                g(f, f2);
                if (zJ) {
                    return;
                }
                k(currentScale + fMax, rectF.centerX(), rectF.centerY());
            }
        }
    }

    public void setMaxScaleMultiplier(float f) {
        this.K0 = f;
    }
}
