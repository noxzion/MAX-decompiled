package defpackage;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatTextView;

/* loaded from: classes2.dex */
public final class e50 extends AppCompatTextView implements xhe {
    public final Path A0;
    public final float B0;
    public Animator C0;
    public boolean D0;
    public boolean E0;
    public final Paint y0;
    public final float z0;

    public e50(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setDither(true);
        this.y0 = paint;
        float f = 4;
        this.z0 = getContext().getResources().getDisplayMetrics().density * f;
        this.A0 = new Path();
        float f2 = ((float) 6.8d) * getContext().getResources().getDisplayMetrics().density;
        this.B0 = f2;
        setClickable(false);
        setOutlineProvider(ViewOutlineProvider.BOUNDS);
        setMinWidth(a24.X(64 * getContext().getResources().getDisplayMetrics().density));
        float f3 = 12;
        setElevation(getContext().getResources().getDisplayMetrics().density * f3);
        setPadding(a24.X(f3 * getContext().getResources().getDisplayMetrics().density), a24.X(getContext().getResources().getDisplayMetrics().density * f), a24.X(getContext().getResources().getDisplayMetrics().density * f3), a24.X(f * getContext().getResources().getDisplayMetrics().density) + ((int) f2));
        setTextSize(16.0f);
        setGravity(17);
        setTextAlignment(4);
        setLineHeight(19);
        c();
    }

    @Override // defpackage.xhe
    public final void c() {
        wce wceVarE;
        if (isInEditMode()) {
            wceVarE = db4.e0;
        } else {
            Context context = getContext();
            r7e r7eVar = wce.a0;
            wceVarE = fja.E(context);
        }
        this.y0.setColor(wceVarE.D);
        setTextColor(wceVarE.F);
    }

    @Override // android.view.View
    public final boolean isClickable() {
        return false;
    }

    public final ObjectAnimator j(float f, float f2) {
        return ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofFloat((Property<?, Float>) View.ALPHA, f, f2), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, f, f2), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, f, f2));
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public final void onDetachedFromWindow() {
        Animator animator = this.C0;
        if (animator != null) {
            animator.cancel();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawPath(this.A0, this.y0);
        super.onDraw(canvas);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(a24.X(getContext().getResources().getDisplayMetrics().density * 33.8f), 1073741824));
        setPivotX(getMeasuredWidth() * 0.5f);
        setPivotY(getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        Path path = this.A0;
        path.reset();
        float f = i;
        float f2 = this.z0;
        float f3 = 2 * f2;
        float f4 = i2;
        float f5 = f4 - f3;
        path.moveTo(f, f2 + 0.0f);
        float f6 = f - f3;
        float f7 = f3 + 0.0f;
        path.arcTo(f6, 0.0f, f, f7, 0.0f, -90.0f, false);
        path.rLineTo(-f6, 0.0f);
        path.arcTo(0.0f, 0.0f, f7, f7, 270.0f, -90.0f, false);
        path.rLineTo(0.0f, f5);
        path.arcTo(0.0f, f5, f7, f4, 180.0f, -90.0f, false);
        float f8 = this.B0;
        path.lineTo((0.5f * f) - f8, f4);
        path.rLineTo(f8, f8);
        path.rLineTo(f8, -f8);
        path.lineTo(f - f2, f4);
        path.arcTo(f6, f5, f, f4, 90.0f, -90.0f, false);
        path.rLineTo(0.0f, -f5);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
    }

    public final void setCurrentAudioPosition(long j) {
        setText(d8.a(j));
    }

    public final void setLayoutPosition(float f) {
        setX(f - (getMeasuredWidth() * 0.5f));
    }
}
