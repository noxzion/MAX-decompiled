package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.SeekBar;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class pjd extends xi0 {
    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    public int getActiveThumbIndex() {
        return this.l1;
    }

    public int getFocusedThumbIndex() {
        return this.m1;
    }

    public int getHaloRadius() {
        return this.Y0;
    }

    public ColorStateList getHaloTintList() {
        return this.v1;
    }

    public int getLabelBehavior() {
        return this.T0;
    }

    public float getStepSize() {
        return this.n1;
    }

    public float getThumbElevation() {
        return this.D1.a.n;
    }

    public int getThumbHeight() {
        return this.X0;
    }

    @Override // defpackage.xi0
    public int getThumbRadius() {
        return this.W0 / 2;
    }

    public ColorStateList getThumbStrokeColor() {
        return this.D1.a.d;
    }

    public float getThumbStrokeWidth() {
        return this.D1.a.k;
    }

    public ColorStateList getThumbTintList() {
        return this.D1.a.c;
    }

    public int getThumbTrackGapSize() {
        return this.Z0;
    }

    public int getThumbWidth() {
        return this.W0;
    }

    public int getTickActiveRadius() {
        return this.q1;
    }

    public ColorStateList getTickActiveTintList() {
        return this.w1;
    }

    public int getTickInactiveRadius() {
        return this.r1;
    }

    public ColorStateList getTickInactiveTintList() {
        return this.x1;
    }

    public ColorStateList getTickTintList() {
        if (this.x1.equals(this.w1)) {
            return this.w1;
        }
        throw new IllegalStateException("The inactive and active ticks are different colors. Use the getTickColorInactive() and getTickColorActive() methods instead.");
    }

    public ColorStateList getTrackActiveTintList() {
        return this.y1;
    }

    public int getTrackHeight() {
        return this.U0;
    }

    public ColorStateList getTrackInactiveTintList() {
        return this.z1;
    }

    public int getTrackInsideCornerSize() {
        return this.d1;
    }

    public int getTrackSidePadding() {
        return this.V0;
    }

    public int getTrackStopIndicatorSize() {
        return this.c1;
    }

    public ColorStateList getTrackTintList() {
        if (this.z1.equals(this.y1)) {
            return this.y1;
        }
        throw new IllegalStateException("The inactive and active parts of the track are different colors. Use the getInactiveTrackColor() and getActiveTrackColor() methods instead.");
    }

    public int getTrackWidth() {
        return this.s1;
    }

    public float getValue() {
        return getValues().get(0).floatValue();
    }

    @Override // defpackage.xi0
    public float getValueFrom() {
        return this.i1;
    }

    @Override // defpackage.xi0
    public float getValueTo() {
        return this.j1;
    }

    public void setCustomThumbDrawable(int i) {
        setCustomThumbDrawable(getResources().getDrawable(i));
    }

    @Override // defpackage.xi0, android.view.View
    public /* bridge */ /* synthetic */ void setEnabled(boolean z) {
        super.setEnabled(z);
    }

    public void setFocusedThumbIndex(int i) {
        if (i < 0 || i >= this.k1.size()) {
            throw new IllegalArgumentException("index out of range");
        }
        this.m1 = i;
        this.z0.w(i);
        postInvalidate();
    }

    @Override // defpackage.xi0
    public void setHaloRadius(int i) {
        if (i == this.Y0) {
            return;
        }
        this.Y0 = i;
        Drawable background = getBackground();
        if ((!(getBackground() instanceof RippleDrawable)) || !(background instanceof RippleDrawable)) {
            postInvalidate();
        } else {
            ((RippleDrawable) background).setRadius(this.Y0);
        }
    }

    public void setHaloRadiusResource(int i) {
        setHaloRadius(getResources().getDimensionPixelSize(i));
    }

    @Override // defpackage.xi0
    public void setHaloTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.v1)) {
            return;
        }
        this.v1 = colorStateList;
        Drawable background = getBackground();
        if (!(!(getBackground() instanceof RippleDrawable)) && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setColor(colorStateList);
            return;
        }
        Paint paint = this.o;
        paint.setColor(h(colorStateList));
        paint.setAlpha(63);
        invalidate();
    }

    @Override // defpackage.xi0
    public void setLabelBehavior(int i) {
        if (this.T0 != i) {
            this.T0 = i;
            requestLayout();
        }
    }

    public /* bridge */ /* synthetic */ void setLabelFormatter(z87 z87Var) {
    }

    public void setStepSize(float f) {
        if (f >= 0.0f) {
            if (this.n1 != f) {
                this.n1 = f;
                this.u1 = true;
                postInvalidate();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("The stepSize(" + f + ") must be 0, or a factor of the valueFrom(" + this.i1 + ")-valueTo(" + this.j1 + ") range");
    }

    @Override // defpackage.xi0
    public void setThumbElevation(float f) {
        this.D1.k(f);
    }

    public void setThumbElevationResource(int i) {
        setThumbElevation(getResources().getDimension(i));
    }

    @Override // defpackage.xi0
    public void setThumbHeight(int i) {
        if (i == this.X0) {
            return;
        }
        this.X0 = i;
        this.D1.setBounds(0, 0, this.W0, i);
        Drawable drawable = this.E1;
        if (drawable != null) {
            a(drawable);
        }
        Iterator it = this.F1.iterator();
        while (it.hasNext()) {
            a((Drawable) it.next());
        }
        y();
    }

    public void setThumbHeightResource(int i) {
        setThumbHeight(getResources().getDimensionPixelSize(i));
    }

    public void setThumbRadius(int i) {
        int i2 = i * 2;
        setThumbWidth(i2);
        setThumbHeight(i2);
    }

    public void setThumbRadiusResource(int i) {
        setThumbRadius(getResources().getDimensionPixelSize(i));
    }

    @Override // defpackage.xi0
    public void setThumbStrokeColor(ColorStateList colorStateList) {
        this.D1.n(colorStateList);
        postInvalidate();
    }

    public void setThumbStrokeColorResource(int i) {
        if (i != 0) {
            setThumbStrokeColor(d8.r(getContext(), i));
        }
    }

    @Override // defpackage.xi0
    public void setThumbStrokeWidth(float f) {
        lw7 lw7Var = this.D1;
        lw7Var.a.k = f;
        lw7Var.invalidateSelf();
        postInvalidate();
    }

    public void setThumbStrokeWidthResource(int i) {
        if (i != 0) {
            setThumbStrokeWidth(getResources().getDimension(i));
        }
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        lw7 lw7Var = this.D1;
        if (colorStateList.equals(lw7Var.a.c)) {
            return;
        }
        lw7Var.l(colorStateList);
        invalidate();
    }

    @Override // defpackage.xi0
    public void setThumbTrackGapSize(int i) {
        if (this.Z0 == i) {
            return;
        }
        this.Z0 = i;
        invalidate();
    }

    @Override // defpackage.xi0
    public void setThumbWidth(int i) {
        if (i == this.W0) {
            return;
        }
        this.W0 = i;
        lw7 lw7Var = this.D1;
        qr4 qr4Var = new qr4(0);
        qr4 qr4Var2 = new qr4(0);
        qr4 qr4Var3 = new qr4(0);
        qr4 qr4Var4 = new qr4(0);
        float f = this.W0 / 2.0f;
        udd uddVarT = ez3.t(0);
        buf.d(uddVarT);
        buf.d(uddVarT);
        buf.d(uddVarT);
        buf.d(uddVarT);
        a0 a0Var = new a0(f);
        a0 a0Var2 = new a0(f);
        a0 a0Var3 = new a0(f);
        a0 a0Var4 = new a0(f);
        ead eadVar = new ead();
        eadVar.a = uddVarT;
        eadVar.b = uddVarT;
        eadVar.c = uddVarT;
        eadVar.d = uddVarT;
        eadVar.e = a0Var;
        eadVar.f = a0Var2;
        eadVar.g = a0Var3;
        eadVar.h = a0Var4;
        eadVar.i = qr4Var;
        eadVar.j = qr4Var2;
        eadVar.k = qr4Var3;
        eadVar.l = qr4Var4;
        lw7Var.setShapeAppearanceModel(eadVar);
        lw7Var.setBounds(0, 0, this.W0, this.X0);
        Drawable drawable = this.E1;
        if (drawable != null) {
            a(drawable);
        }
        Iterator it = this.F1.iterator();
        while (it.hasNext()) {
            a((Drawable) it.next());
        }
        y();
    }

    public void setThumbWidthResource(int i) {
        setThumbWidth(getResources().getDimensionPixelSize(i));
    }

    @Override // defpackage.xi0
    public void setTickActiveRadius(int i) {
        if (this.q1 != i) {
            this.q1 = i;
            this.x0.setStrokeWidth(i * 2);
            y();
        }
    }

    @Override // defpackage.xi0
    public void setTickActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.w1)) {
            return;
        }
        this.w1 = colorStateList;
        this.x0.setColor(h(colorStateList));
        invalidate();
    }

    @Override // defpackage.xi0
    public void setTickInactiveRadius(int i) {
        if (this.r1 != i) {
            this.r1 = i;
            this.w0.setStrokeWidth(i * 2);
            y();
        }
    }

    @Override // defpackage.xi0
    public void setTickInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.x1)) {
            return;
        }
        this.x1 = colorStateList;
        this.w0.setColor(h(colorStateList));
        invalidate();
    }

    public void setTickTintList(ColorStateList colorStateList) {
        setTickInactiveTintList(colorStateList);
        setTickActiveTintList(colorStateList);
    }

    public void setTickVisible(boolean z) {
        if (this.p1 != z) {
            this.p1 = z;
            postInvalidate();
        }
    }

    @Override // defpackage.xi0
    public void setTrackActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.y1)) {
            return;
        }
        this.y1 = colorStateList;
        this.b.setColor(h(colorStateList));
        this.y0.setColor(h(this.y1));
        invalidate();
    }

    @Override // defpackage.xi0
    public void setTrackHeight(int i) {
        if (this.U0 != i) {
            this.U0 = i;
            this.a.setStrokeWidth(i);
            this.b.setStrokeWidth(this.U0);
            y();
        }
    }

    @Override // defpackage.xi0
    public void setTrackInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.z1)) {
            return;
        }
        this.z1 = colorStateList;
        this.a.setColor(h(colorStateList));
        invalidate();
    }

    @Override // defpackage.xi0
    public void setTrackInsideCornerSize(int i) {
        if (this.d1 == i) {
            return;
        }
        this.d1 = i;
        invalidate();
    }

    @Override // defpackage.xi0
    public void setTrackStopIndicatorSize(int i) {
        if (this.c1 == i) {
            return;
        }
        this.c1 = i;
        this.y0.setStrokeWidth(i);
        invalidate();
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        setTrackInactiveTintList(colorStateList);
        setTrackActiveTintList(colorStateList);
    }

    public void setValue(float f) {
        setValues(Float.valueOf(f));
    }

    public void setValueFrom(float f) {
        this.i1 = f;
        this.u1 = true;
        postInvalidate();
    }

    public void setValueTo(float f) {
        this.j1 = f;
        this.u1 = true;
        postInvalidate();
    }

    public void setCustomThumbDrawable(Drawable drawable) {
        Drawable drawableNewDrawable = drawable.mutate().getConstantState().newDrawable();
        a(drawableNewDrawable);
        this.E1 = drawableNewDrawable;
        this.F1.clear();
        postInvalidate();
    }
}
