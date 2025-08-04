package ru.ok.messages.video.widgets;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.widget.FrameLayout;
import defpackage.bd;
import defpackage.kva;
import defpackage.o2a;
import defpackage.us8;
import defpackage.vl;
import defpackage.zg4;
import java.util.HashMap;
import org.apache.http.HttpStatus;
import ru.ok.messages.video.widgets.PinchToZoomVideoViewWrapper;

/* loaded from: classes2.dex */
public class PinchToZoomVideoViewWrapper extends FrameLayout implements ScaleGestureDetector.OnScaleGestureListener {
    public static final /* synthetic */ int O0 = 0;
    public final Paint A0;
    public final Rect B0;
    public float C0;
    public float D0;
    public float E0;
    public float F0;
    public float G0;
    public float H0;
    public ValueAnimator I0;
    public ValueAnimator J0;
    public ValueAnimator K0;
    public ValueAnimator L0;
    public ValueAnimator M0;
    public ValueAnimator N0;
    public final ScaleGestureDetector a;
    public final bd b;
    public kva c;
    public float o;
    public float w0;
    public float x0;
    public float y0;
    public boolean z0;

    public PinchToZoomVideoViewWrapper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(getContext(), this);
        this.a = scaleGestureDetector;
        this.b = ((o2a) vl.b()).b();
        this.c = kva.b;
        this.w0 = 1.0f;
        this.z0 = false;
        Paint paint = new Paint();
        this.A0 = paint;
        this.B0 = new Rect();
        paint.setColor(-1);
        getContext();
        paint.setStrokeWidth(zg4.b().u);
        paint.setStyle(Paint.Style.STROKE);
        scaleGestureDetector.setQuickScaleEnabled(false);
    }

    private kva getStateByScale() {
        kva kvaVar = this.c;
        kva kvaVar2 = kva.b;
        kva kvaVar3 = kva.a;
        if (kvaVar == kvaVar2) {
            return this.w0 > us8.g(this.y0, 1.0f, 0.25f, 1.0f) ? kvaVar3 : kvaVar2;
        }
        float f = this.w0;
        float f2 = this.y0;
        return f < f2 - ((f2 - 1.0f) * 0.25f) ? kvaVar2 : kvaVar3;
    }

    private View getVideoView() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof VideoView) {
                return childAt;
            }
        }
        throw new IllegalStateException("Wrapper should contains VideoView");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(this.G0, this.H0);
        float f = this.w0;
        canvas.scale(f, f, this.C0, this.D0);
        super.dispatchDraw(canvas);
        canvas.restore();
        if (this.z0) {
            canvas.drawRect(this.B0, this.A0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.J0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.I0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimator3 = this.K0;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        ValueAnimator valueAnimator4 = this.L0;
        if (valueAnimator4 != null) {
            valueAnimator4.cancel();
        }
        ValueAnimator valueAnimator5 = this.M0;
        if (valueAnimator5 != null) {
            valueAnimator5.cancel();
        }
        ValueAnimator valueAnimator6 = this.N0;
        if (valueAnimator6 != null) {
            valueAnimator6.cancel();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return isEnabled();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredHeight = getVideoView().getMeasuredHeight();
        int measuredWidth = getVideoView().getMeasuredWidth();
        int measuredWidth2 = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        if (measuredWidth == 0 || measuredHeight == 0 || measuredWidth2 == 0 || measuredHeight2 == 0) {
            return;
        }
        float f = measuredWidth2;
        float f2 = measuredHeight2;
        float f3 = measuredWidth;
        float f4 = measuredHeight;
        if (f3 / f4 > f / f2) {
            this.y0 = f2 / f4;
        } else {
            this.y0 = f / f3;
        }
        this.x0 = this.y0 * 4.0f;
        this.B0.set(0, 0, measuredWidth2, measuredHeight2);
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        float scaleFactor = scaleGestureDetector.getScaleFactor() * this.o;
        this.w0 = scaleFactor;
        this.w0 = Math.min(this.x0, Math.max(0.9f, scaleFactor));
        if (getStateByScale() == kva.a && this.c == kva.b) {
            this.A0.setAlpha(HttpStatus.SC_PROCESSING);
            this.z0 = true;
        } else {
            this.z0 = false;
        }
        invalidate();
        this.G0 = scaleGestureDetector.getFocusX() - this.E0;
        this.H0 = scaleGestureDetector.getFocusY() - this.F0;
        return false;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        this.o = this.w0;
        if (this.c == kva.b) {
            this.C0 = scaleGestureDetector.getFocusX();
            this.D0 = scaleGestureDetector.getFocusY();
        }
        this.E0 = scaleGestureDetector.getFocusX();
        this.F0 = scaleGestureDetector.getFocusY();
        ValueAnimator valueAnimator = this.I0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.I0 = null;
        }
        ValueAnimator valueAnimator2 = this.J0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.J0 = null;
            this.z0 = false;
        }
        ValueAnimator valueAnimator3 = this.K0;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        ValueAnimator valueAnimator4 = this.L0;
        if (valueAnimator4 != null) {
            valueAnimator4.cancel();
        }
        ValueAnimator valueAnimator5 = this.M0;
        if (valueAnimator5 != null) {
            valueAnimator5.cancel();
        }
        ValueAnimator valueAnimator6 = this.N0;
        if (valueAnimator6 != null) {
            valueAnimator6.cancel();
        }
        invalidate();
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        final int i = 3;
        final int i2 = 1;
        final int i3 = 0;
        final int i4 = 2;
        kva stateByScale = getStateByScale();
        kva kvaVar = kva.a;
        kva kvaVar2 = kva.b;
        if (stateByScale == kvaVar && this.c == kvaVar2) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.4f, 1.0f, 0.0f).setDuration(600L);
            this.J0 = duration;
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: jva
                public final /* synthetic */ PinchToZoomVideoViewWrapper b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    PinchToZoomVideoViewWrapper pinchToZoomVideoViewWrapper = this.b;
                    switch (i3) {
                        case 0:
                            int i5 = PinchToZoomVideoViewWrapper.O0;
                            pinchToZoomVideoViewWrapper.getClass();
                            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            pinchToZoomVideoViewWrapper.A0.setAlpha((int) (255.0f * fFloatValue));
                            if (fFloatValue == 0.0d) {
                                pinchToZoomVideoViewWrapper.z0 = false;
                            }
                            pinchToZoomVideoViewWrapper.invalidate();
                            break;
                        case 1:
                            int i6 = PinchToZoomVideoViewWrapper.O0;
                            pinchToZoomVideoViewWrapper.getClass();
                            pinchToZoomVideoViewWrapper.w0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            pinchToZoomVideoViewWrapper.invalidate();
                            break;
                        case 2:
                            int i7 = PinchToZoomVideoViewWrapper.O0;
                            pinchToZoomVideoViewWrapper.getClass();
                            pinchToZoomVideoViewWrapper.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            pinchToZoomVideoViewWrapper.invalidate();
                            break;
                        case 3:
                            int i8 = PinchToZoomVideoViewWrapper.O0;
                            pinchToZoomVideoViewWrapper.getClass();
                            pinchToZoomVideoViewWrapper.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            pinchToZoomVideoViewWrapper.invalidate();
                            break;
                        case 4:
                            int i9 = PinchToZoomVideoViewWrapper.O0;
                            pinchToZoomVideoViewWrapper.getClass();
                            pinchToZoomVideoViewWrapper.G0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            pinchToZoomVideoViewWrapper.invalidate();
                            break;
                        default:
                            int i10 = PinchToZoomVideoViewWrapper.O0;
                            pinchToZoomVideoViewWrapper.getClass();
                            pinchToZoomVideoViewWrapper.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            pinchToZoomVideoViewWrapper.invalidate();
                            break;
                    }
                }
            });
            this.J0.start();
        }
        if (getStateByScale() == kvaVar) {
            this.c = kvaVar;
            this.I0 = ValueAnimator.ofFloat(this.w0, this.y0);
        } else {
            this.c = kvaVar2;
            this.I0 = ValueAnimator.ofFloat(this.w0, 1.0f);
        }
        HashMap map = new HashMap();
        map.put("scaleType", this.c.toString());
        map.put("orientation", Integer.valueOf(getContext().getResources().getConfiguration().orientation));
        this.b.h("PINCH_TO_ZOOM", map);
        this.I0.setDuration(300L).addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: jva
            public final /* synthetic */ PinchToZoomVideoViewWrapper b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                PinchToZoomVideoViewWrapper pinchToZoomVideoViewWrapper = this.b;
                switch (i2) {
                    case 0:
                        int i5 = PinchToZoomVideoViewWrapper.O0;
                        pinchToZoomVideoViewWrapper.getClass();
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        pinchToZoomVideoViewWrapper.A0.setAlpha((int) (255.0f * fFloatValue));
                        if (fFloatValue == 0.0d) {
                            pinchToZoomVideoViewWrapper.z0 = false;
                        }
                        pinchToZoomVideoViewWrapper.invalidate();
                        break;
                    case 1:
                        int i6 = PinchToZoomVideoViewWrapper.O0;
                        pinchToZoomVideoViewWrapper.getClass();
                        pinchToZoomVideoViewWrapper.w0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        pinchToZoomVideoViewWrapper.invalidate();
                        break;
                    case 2:
                        int i7 = PinchToZoomVideoViewWrapper.O0;
                        pinchToZoomVideoViewWrapper.getClass();
                        pinchToZoomVideoViewWrapper.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        pinchToZoomVideoViewWrapper.invalidate();
                        break;
                    case 3:
                        int i8 = PinchToZoomVideoViewWrapper.O0;
                        pinchToZoomVideoViewWrapper.getClass();
                        pinchToZoomVideoViewWrapper.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        pinchToZoomVideoViewWrapper.invalidate();
                        break;
                    case 4:
                        int i9 = PinchToZoomVideoViewWrapper.O0;
                        pinchToZoomVideoViewWrapper.getClass();
                        pinchToZoomVideoViewWrapper.G0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        pinchToZoomVideoViewWrapper.invalidate();
                        break;
                    default:
                        int i10 = PinchToZoomVideoViewWrapper.O0;
                        pinchToZoomVideoViewWrapper.getClass();
                        pinchToZoomVideoViewWrapper.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        pinchToZoomVideoViewWrapper.invalidate();
                        break;
                }
            }
        });
        this.I0.start();
        ValueAnimator duration2 = ValueAnimator.ofFloat(this.C0, getWidth() / 2).setDuration(300L);
        this.K0 = duration2;
        duration2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: jva
            public final /* synthetic */ PinchToZoomVideoViewWrapper b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                PinchToZoomVideoViewWrapper pinchToZoomVideoViewWrapper = this.b;
                switch (i4) {
                    case 0:
                        int i5 = PinchToZoomVideoViewWrapper.O0;
                        pinchToZoomVideoViewWrapper.getClass();
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        pinchToZoomVideoViewWrapper.A0.setAlpha((int) (255.0f * fFloatValue));
                        if (fFloatValue == 0.0d) {
                            pinchToZoomVideoViewWrapper.z0 = false;
                        }
                        pinchToZoomVideoViewWrapper.invalidate();
                        break;
                    case 1:
                        int i6 = PinchToZoomVideoViewWrapper.O0;
                        pinchToZoomVideoViewWrapper.getClass();
                        pinchToZoomVideoViewWrapper.w0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        pinchToZoomVideoViewWrapper.invalidate();
                        break;
                    case 2:
                        int i7 = PinchToZoomVideoViewWrapper.O0;
                        pinchToZoomVideoViewWrapper.getClass();
                        pinchToZoomVideoViewWrapper.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        pinchToZoomVideoViewWrapper.invalidate();
                        break;
                    case 3:
                        int i8 = PinchToZoomVideoViewWrapper.O0;
                        pinchToZoomVideoViewWrapper.getClass();
                        pinchToZoomVideoViewWrapper.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        pinchToZoomVideoViewWrapper.invalidate();
                        break;
                    case 4:
                        int i9 = PinchToZoomVideoViewWrapper.O0;
                        pinchToZoomVideoViewWrapper.getClass();
                        pinchToZoomVideoViewWrapper.G0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        pinchToZoomVideoViewWrapper.invalidate();
                        break;
                    default:
                        int i10 = PinchToZoomVideoViewWrapper.O0;
                        pinchToZoomVideoViewWrapper.getClass();
                        pinchToZoomVideoViewWrapper.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        pinchToZoomVideoViewWrapper.invalidate();
                        break;
                }
            }
        });
        this.K0.start();
        ValueAnimator duration3 = ValueAnimator.ofFloat(this.D0, getHeight() / 2).setDuration(300L);
        this.L0 = duration3;
        duration3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: jva
            public final /* synthetic */ PinchToZoomVideoViewWrapper b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                PinchToZoomVideoViewWrapper pinchToZoomVideoViewWrapper = this.b;
                switch (i) {
                    case 0:
                        int i5 = PinchToZoomVideoViewWrapper.O0;
                        pinchToZoomVideoViewWrapper.getClass();
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        pinchToZoomVideoViewWrapper.A0.setAlpha((int) (255.0f * fFloatValue));
                        if (fFloatValue == 0.0d) {
                            pinchToZoomVideoViewWrapper.z0 = false;
                        }
                        pinchToZoomVideoViewWrapper.invalidate();
                        break;
                    case 1:
                        int i6 = PinchToZoomVideoViewWrapper.O0;
                        pinchToZoomVideoViewWrapper.getClass();
                        pinchToZoomVideoViewWrapper.w0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        pinchToZoomVideoViewWrapper.invalidate();
                        break;
                    case 2:
                        int i7 = PinchToZoomVideoViewWrapper.O0;
                        pinchToZoomVideoViewWrapper.getClass();
                        pinchToZoomVideoViewWrapper.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        pinchToZoomVideoViewWrapper.invalidate();
                        break;
                    case 3:
                        int i8 = PinchToZoomVideoViewWrapper.O0;
                        pinchToZoomVideoViewWrapper.getClass();
                        pinchToZoomVideoViewWrapper.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        pinchToZoomVideoViewWrapper.invalidate();
                        break;
                    case 4:
                        int i9 = PinchToZoomVideoViewWrapper.O0;
                        pinchToZoomVideoViewWrapper.getClass();
                        pinchToZoomVideoViewWrapper.G0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        pinchToZoomVideoViewWrapper.invalidate();
                        break;
                    default:
                        int i10 = PinchToZoomVideoViewWrapper.O0;
                        pinchToZoomVideoViewWrapper.getClass();
                        pinchToZoomVideoViewWrapper.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        pinchToZoomVideoViewWrapper.invalidate();
                        break;
                }
            }
        });
        this.L0.start();
        ValueAnimator duration4 = ValueAnimator.ofFloat(this.G0, 0.0f).setDuration(300L);
        this.M0 = duration4;
        final int i5 = 4;
        duration4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: jva
            public final /* synthetic */ PinchToZoomVideoViewWrapper b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                PinchToZoomVideoViewWrapper pinchToZoomVideoViewWrapper = this.b;
                switch (i5) {
                    case 0:
                        int i52 = PinchToZoomVideoViewWrapper.O0;
                        pinchToZoomVideoViewWrapper.getClass();
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        pinchToZoomVideoViewWrapper.A0.setAlpha((int) (255.0f * fFloatValue));
                        if (fFloatValue == 0.0d) {
                            pinchToZoomVideoViewWrapper.z0 = false;
                        }
                        pinchToZoomVideoViewWrapper.invalidate();
                        break;
                    case 1:
                        int i6 = PinchToZoomVideoViewWrapper.O0;
                        pinchToZoomVideoViewWrapper.getClass();
                        pinchToZoomVideoViewWrapper.w0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        pinchToZoomVideoViewWrapper.invalidate();
                        break;
                    case 2:
                        int i7 = PinchToZoomVideoViewWrapper.O0;
                        pinchToZoomVideoViewWrapper.getClass();
                        pinchToZoomVideoViewWrapper.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        pinchToZoomVideoViewWrapper.invalidate();
                        break;
                    case 3:
                        int i8 = PinchToZoomVideoViewWrapper.O0;
                        pinchToZoomVideoViewWrapper.getClass();
                        pinchToZoomVideoViewWrapper.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        pinchToZoomVideoViewWrapper.invalidate();
                        break;
                    case 4:
                        int i9 = PinchToZoomVideoViewWrapper.O0;
                        pinchToZoomVideoViewWrapper.getClass();
                        pinchToZoomVideoViewWrapper.G0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        pinchToZoomVideoViewWrapper.invalidate();
                        break;
                    default:
                        int i10 = PinchToZoomVideoViewWrapper.O0;
                        pinchToZoomVideoViewWrapper.getClass();
                        pinchToZoomVideoViewWrapper.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        pinchToZoomVideoViewWrapper.invalidate();
                        break;
                }
            }
        });
        this.M0.start();
        ValueAnimator duration5 = ValueAnimator.ofFloat(this.H0, 0.0f).setDuration(300L);
        this.N0 = duration5;
        final int i6 = 5;
        duration5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: jva
            public final /* synthetic */ PinchToZoomVideoViewWrapper b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                PinchToZoomVideoViewWrapper pinchToZoomVideoViewWrapper = this.b;
                switch (i6) {
                    case 0:
                        int i52 = PinchToZoomVideoViewWrapper.O0;
                        pinchToZoomVideoViewWrapper.getClass();
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        pinchToZoomVideoViewWrapper.A0.setAlpha((int) (255.0f * fFloatValue));
                        if (fFloatValue == 0.0d) {
                            pinchToZoomVideoViewWrapper.z0 = false;
                        }
                        pinchToZoomVideoViewWrapper.invalidate();
                        break;
                    case 1:
                        int i62 = PinchToZoomVideoViewWrapper.O0;
                        pinchToZoomVideoViewWrapper.getClass();
                        pinchToZoomVideoViewWrapper.w0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        pinchToZoomVideoViewWrapper.invalidate();
                        break;
                    case 2:
                        int i7 = PinchToZoomVideoViewWrapper.O0;
                        pinchToZoomVideoViewWrapper.getClass();
                        pinchToZoomVideoViewWrapper.C0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        pinchToZoomVideoViewWrapper.invalidate();
                        break;
                    case 3:
                        int i8 = PinchToZoomVideoViewWrapper.O0;
                        pinchToZoomVideoViewWrapper.getClass();
                        pinchToZoomVideoViewWrapper.D0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        pinchToZoomVideoViewWrapper.invalidate();
                        break;
                    case 4:
                        int i9 = PinchToZoomVideoViewWrapper.O0;
                        pinchToZoomVideoViewWrapper.getClass();
                        pinchToZoomVideoViewWrapper.G0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        pinchToZoomVideoViewWrapper.invalidate();
                        break;
                    default:
                        int i10 = PinchToZoomVideoViewWrapper.O0;
                        pinchToZoomVideoViewWrapper.getClass();
                        pinchToZoomVideoViewWrapper.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        pinchToZoomVideoViewWrapper.invalidate();
                        break;
                }
            }
        });
        this.N0.start();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        super.onTouchEvent(motionEvent);
        ScaleGestureDetector scaleGestureDetector = this.a;
        scaleGestureDetector.onTouchEvent(motionEvent);
        if (scaleGestureDetector.isInProgress()) {
            getParent().requestDisallowInterceptTouchEvent(true);
        } else {
            getVideoView().dispatchTouchEvent(motionEvent);
        }
        return true;
    }
}
