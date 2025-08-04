package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.GestureDetector;
import android.view.ScaleGestureDetector;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;

/* loaded from: classes.dex */
public abstract class gqe extends AppCompatImageView {
    public float[] A0;
    public boolean B0;
    public boolean C0;
    public int D0;
    public String E0;
    public float F0;
    public final float[] o;
    public final float[] w0;
    public final float[] x0;
    public final Matrix y0;
    public float[] z0;

    public gqe(Context context) {
        super(context, null, 0);
        this.o = new float[8];
        this.w0 = new float[2];
        this.x0 = new float[9];
        this.y0 = new Matrix();
        this.B0 = false;
        this.C0 = false;
        this.D0 = 0;
        j76 j76Var = (j76) this;
        j76Var.setScaleType(ImageView.ScaleType.MATRIX);
        j76Var.T0 = new GestureDetector(j76Var.getContext(), new tz(11, j76Var), null, true);
        j76Var.R0 = new ScaleGestureDetector(j76Var.getContext(), new i76(j76Var));
        wwc wwcVar = new wwc(13, j76Var);
        qfc qfcVar = new qfc();
        qfcVar.i = wwcVar;
        qfcVar.e = -1;
        qfcVar.f = -1;
        j76Var.S0 = qfcVar;
    }

    public abstract void f();

    public final void g(float f, float f2) {
        if (f == 0.0f && f2 == 0.0f) {
            return;
        }
        Matrix matrix = this.y0;
        matrix.postTranslate(f, f2);
        setImageMatrix(matrix);
    }

    public float getCurrentAngle() {
        Matrix matrix = this.y0;
        double dV = e07.v(matrix, 1);
        matrix.getValues(e07.d);
        return (float) (-(Math.atan2(dV, r2[0]) * 57.29577951308232d));
    }

    public float[] getCurrentImageCorners() {
        return this.o;
    }

    public Matrix getCurrentImageMatrix() {
        return this.y0;
    }

    public float[] getCurrentMatrixValues() {
        Matrix matrix = this.y0;
        float[] fArr = this.x0;
        matrix.getValues(fArr);
        return fArr;
    }

    public float getCurrentScale() {
        return e07.u(this.y0);
    }

    public String getImageOutputPath() {
        return this.E0;
    }

    public float[] getInitialImageCorners() {
        return this.z0;
    }

    public int getMaxBitmapSize() {
        if (this.D0 <= 0) {
            this.D0 = xy6.f(getContext());
        }
        return this.D0;
    }

    public float getMinOverlaySize() {
        if (this.F0 == 0.0f) {
            return Float.MAX_VALUE;
        }
        return getCurrentScale() * this.F0;
    }

    public Bitmap getViewBitmap() {
        if (getDrawable() == null || !(getDrawable() instanceof n85)) {
            return null;
        }
        return ((n85) getDrawable()).b;
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z || (this.B0 && !this.C0)) {
            getPaddingLeft();
            getPaddingTop();
            getWidth();
            getPaddingRight();
            getHeight();
            getPaddingBottom();
            f();
        }
    }

    public void setCurrentMatrixValues(float[] fArr) {
        Matrix matrix = this.y0;
        matrix.setValues(fArr);
        setImageMatrix(matrix);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        setImageDrawable(new n85(bitmap));
    }

    @Override // android.widget.ImageView
    public void setImageMatrix(Matrix matrix) {
        super.setImageMatrix(matrix);
        Matrix matrix2 = this.y0;
        matrix2.set(matrix);
        try {
            matrix2.mapPoints(this.o, this.z0);
            matrix2.mapPoints(this.w0, this.A0);
        } catch (Exception unused) {
        }
    }

    public void setMaxBitmapSize(int i) {
        this.D0 = i;
    }

    public void setMinImageSize(float f) {
        this.F0 = f;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == ImageView.ScaleType.MATRIX) {
            super.setScaleType(scaleType);
        }
    }

    public void setTransformImageListener(fqe fqeVar) {
    }
}
