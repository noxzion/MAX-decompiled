package ru.ok.messages.settings.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import defpackage.c00;
import defpackage.fja;
import defpackage.n1g;
import defpackage.qn;
import defpackage.r7e;
import defpackage.swb;
import defpackage.wce;
import defpackage.zg4;

/* loaded from: classes2.dex */
public class BrightnessSeekBar extends qn {
    public static final /* synthetic */ int y0 = 0;
    public final zg4 b;
    public final int c;
    public final GradientDrawable o;
    public float w0;
    public ValueAnimator x0;

    public BrightnessSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.w0 = -1.0f;
        getContext();
        zg4 zg4VarB = zg4.b();
        this.b = zg4VarB;
        this.c = zg4VarB.e;
        Context context2 = getContext();
        r7e r7eVar = wce.a0;
        wce wceVarE = fja.E(context2);
        this.o = swb.H(Integer.valueOf(wceVarE.m), Integer.valueOf(n1g.c0(wceVarE.k, 0.5f)), Integer.valueOf(this.b.b));
    }

    @Override // defpackage.qn, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.w0 != -1.0f && this.o != null) {
            int measuredWidth = (int) (((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) * this.w0);
            Rect bounds = getThumb().getBounds();
            GradientDrawable gradientDrawable = this.o;
            int i = measuredWidth - this.c;
            int iCenterY = bounds.centerY();
            int i2 = this.c;
            gradientDrawable.setBounds(i, iCenterY - i2, measuredWidth + i2, bounds.centerY() + this.c);
            int iSave = canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            this.o.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    public void setBrightnessThumbProgress(float f) {
        ValueAnimator valueAnimator = this.x0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.x0.cancel();
        }
        float f2 = this.w0;
        if (f2 == -1.0f) {
            this.w0 = f;
            invalidate();
        } else {
            ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(500L);
            this.x0 = duration;
            duration.addUpdateListener(new c00(3, this));
            this.x0.start();
        }
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i) {
        super.setProgress(i);
    }
}
