package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class glc extends ow5 {
    public ilc X;
    public Float Y;
    public PointF Z;
    public int w0;
    public int x0;
    public Matrix y0;
    public final Matrix z0;

    public glc(Drawable drawable, ilc ilcVar) {
        super(drawable);
        this.z0 = new Matrix();
        this.X = ilcVar;
    }

    @Override // defpackage.ow5, defpackage.eqe
    public final void d(Matrix matrix) {
        n(matrix);
        q();
        Matrix matrix2 = this.y0;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
    }

    @Override // defpackage.ow5, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        q();
        if (this.y0 == null) {
            super.draw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipRect(getBounds());
        canvas.concat(this.y0);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // defpackage.ow5
    public final Drawable o(Drawable drawable) {
        Drawable drawableO = super.o(drawable);
        p();
        return drawableO;
    }

    @Override // defpackage.ow5, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        p();
    }

    public final void p() {
        Drawable drawable = this.a;
        if (drawable == null) {
            this.x0 = 0;
            this.w0 = 0;
            this.y0 = null;
            return;
        }
        Rect bounds = getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        this.w0 = intrinsicWidth;
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.x0 = intrinsicHeight;
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            drawable.setBounds(bounds);
            this.y0 = null;
            return;
        }
        if (intrinsicWidth == iWidth && intrinsicHeight == iHeight) {
            drawable.setBounds(bounds);
            this.y0 = null;
            return;
        }
        if (this.X == jlc.m) {
            drawable.setBounds(bounds);
            this.y0 = null;
            return;
        }
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        Matrix matrix = this.z0;
        matrix.reset();
        ilc ilcVar = this.X;
        PointF pointF = this.Z;
        ilcVar.a(matrix, bounds, intrinsicWidth, intrinsicHeight, pointF != null ? pointF.x : 0.5f, pointF != null ? pointF.y : 0.5f);
        this.y0 = matrix;
    }

    public final void q() {
        boolean z;
        ilc ilcVar = this.X;
        if (ilcVar instanceof hlc) {
            Float fValueOf = Float.valueOf(((hlc) ilcVar).j);
            z = !fValueOf.equals(this.Y);
            this.Y = fValueOf;
        } else {
            z = false;
        }
        Drawable drawable = this.a;
        if (drawable == null) {
            return;
        }
        if (this.w0 == drawable.getIntrinsicWidth() && this.x0 == drawable.getIntrinsicHeight() && !z) {
            return;
        }
        p();
    }

    public final void r(PointF pointF) {
        if (at7.o(this.Z, pointF)) {
            return;
        }
        if (pointF == null) {
            this.Z = null;
        } else {
            if (this.Z == null) {
                this.Z = new PointF();
            }
            this.Z.set(pointF);
        }
        p();
        invalidateSelf();
    }
}
