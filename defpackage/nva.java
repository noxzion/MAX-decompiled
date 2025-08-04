package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.apache.http.HttpStatus;

/* loaded from: classes.dex */
public final class nva extends FrameLayout implements ScaleGestureDetector.OnScaleGestureListener {
    public final Rect A0;
    public float B0;
    public float C0;
    public float D0;
    public float E0;
    public float F0;
    public float G0;
    public ValueAnimator H0;
    public AnimatorSet I0;
    public ine J0;
    public final ScaleGestureDetector a;
    public mva b;
    public float c;
    public float o;
    public float w0;
    public float x0;
    public boolean y0;
    public final Paint z0;

    public nva(Context context) {
        super(context);
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(getContext(), this);
        this.a = scaleGestureDetector;
        this.b = mva.b;
        this.o = 1.0f;
        Paint paint = new Paint();
        this.z0 = paint;
        this.A0 = new Rect();
        paint.setColor(-1);
        paint.setStrokeWidth(40.0f);
        paint.setStyle(Paint.Style.STROKE);
        scaleGestureDetector.setQuickScaleEnabled(false);
    }

    private final mva getStateByScale() {
        mva mvaVar = this.b;
        mva mvaVar2 = mva.b;
        mva mvaVar3 = mva.a;
        if (mvaVar == mvaVar2) {
            float f = 1;
            if (this.o <= us8.g(this.x0, f, 0.25f, f)) {
                return mvaVar2;
            }
        } else {
            float f2 = this.o;
            float f3 = this.x0;
            if (f2 < f3 - ((f3 - 1) * 0.25f)) {
                return mvaVar2;
            }
        }
        return mvaVar3;
    }

    private final View getVideoView() {
        Object next;
        u1 u1Var = new u1(4, this);
        while (true) {
            if (!u1Var.hasNext()) {
                next = null;
                break;
            }
            next = u1Var.next();
            if (((View) next) instanceof f9f) {
                break;
            }
        }
        return (View) next;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(this.F0, this.G0);
        float f = this.o;
        canvas.scale(f, f, this.B0, this.C0);
        super.dispatchDraw(canvas);
        canvas.restore();
        if (this.y0) {
            canvas.drawRect(this.A0, this.z0);
        }
    }

    public final ine getTouchEventDelegate() {
        return this.J0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AnimatorSet animatorSet = this.I0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ine ineVar = this.J0;
        if (ineVar != null) {
            ((vj4) ineVar).d();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (isEnabled()) {
            return true;
        }
        return this.J0 != null && motionEvent.getPointerCount() <= 1;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        View videoView = getVideoView();
        if (videoView == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        int measuredHeight = videoView.getMeasuredHeight();
        int measuredWidth = videoView.getMeasuredWidth();
        int measuredWidth2 = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        if (measuredWidth == 0 || measuredHeight == 0 || measuredWidth2 == 0 || measuredHeight2 == 0) {
            return;
        }
        float f = measuredWidth2;
        float f2 = measuredHeight2;
        float f3 = measuredWidth;
        float f4 = measuredHeight;
        float f5 = f3 / f4 > f / f2 ? f2 / f4 : f / f3;
        this.x0 = f5;
        this.w0 = f5 * 4.0f;
        this.A0.set(0, 0, measuredWidth2, measuredHeight2);
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        float scaleFactor = scaleGestureDetector.getScaleFactor() * this.c;
        this.o = scaleFactor;
        this.o = (float) Math.min(this.w0, Math.max(0.8999999761581421d, scaleFactor));
        if (getStateByScale() == mva.a && this.b == mva.b) {
            this.z0.setAlpha(HttpStatus.SC_PROCESSING);
            this.y0 = true;
        } else {
            this.y0 = false;
        }
        invalidate();
        this.F0 = scaleGestureDetector.getFocusX() - this.D0;
        this.G0 = scaleGestureDetector.getFocusY() - this.E0;
        return false;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        this.c = this.o;
        if (this.b == mva.b) {
            this.B0 = scaleGestureDetector.getFocusX();
            this.C0 = scaleGestureDetector.getFocusY();
        }
        this.D0 = scaleGestureDetector.getFocusX();
        this.E0 = scaleGestureDetector.getFocusY();
        if (this.H0 != null) {
            this.H0 = null;
            this.y0 = false;
        }
        AnimatorSet animatorSet = this.I0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.I0 = null;
        invalidate();
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        ValueAnimator valueAnimatorOfFloat;
        final int i = 3;
        final int i2 = 1;
        final int i3 = 2;
        final int i4 = 0;
        ArrayList arrayList = new ArrayList();
        mva stateByScale = getStateByScale();
        mva mvaVar = mva.a;
        mva mvaVar2 = mva.b;
        if (stateByScale == mvaVar && this.b == mvaVar2) {
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.4f, 1.0f, 0.0f);
            valueAnimatorOfFloat2.setDuration(600L);
            valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: lva
                public final /* synthetic */ nva b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    switch (i4) {
                        case 0:
                            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            nva nvaVar = this.b;
                            nvaVar.z0.setAlpha((int) (255 * fFloatValue));
                            if (fFloatValue == 0.0f) {
                                nvaVar.y0 = false;
                            }
                            nvaVar.invalidate();
                            break;
                        case 1:
                            float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            nva nvaVar2 = this.b;
                            nvaVar2.o = fFloatValue2;
                            nvaVar2.invalidate();
                            break;
                        case 2:
                            float fFloatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            nva nvaVar3 = this.b;
                            nvaVar3.B0 = fFloatValue3;
                            nvaVar3.invalidate();
                            break;
                        case 3:
                            float fFloatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            nva nvaVar4 = this.b;
                            nvaVar4.C0 = fFloatValue4;
                            nvaVar4.invalidate();
                            break;
                        case 4:
                            float fFloatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            nva nvaVar5 = this.b;
                            nvaVar5.F0 = fFloatValue5;
                            nvaVar5.invalidate();
                            break;
                        default:
                            float fFloatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            nva nvaVar6 = this.b;
                            nvaVar6.G0 = fFloatValue6;
                            nvaVar6.invalidate();
                            break;
                    }
                }
            });
            arrayList.add(valueAnimatorOfFloat2);
            this.H0 = valueAnimatorOfFloat2;
        }
        if (getStateByScale() == mvaVar) {
            this.b = mvaVar;
            valueAnimatorOfFloat = ValueAnimator.ofFloat(this.o, this.x0);
        } else {
            this.b = mvaVar2;
            valueAnimatorOfFloat = ValueAnimator.ofFloat(this.o, 1.0f);
        }
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: lva
            public final /* synthetic */ nva b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i2) {
                    case 0:
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        nva nvaVar = this.b;
                        nvaVar.z0.setAlpha((int) (255 * fFloatValue));
                        if (fFloatValue == 0.0f) {
                            nvaVar.y0 = false;
                        }
                        nvaVar.invalidate();
                        break;
                    case 1:
                        float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        nva nvaVar2 = this.b;
                        nvaVar2.o = fFloatValue2;
                        nvaVar2.invalidate();
                        break;
                    case 2:
                        float fFloatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        nva nvaVar3 = this.b;
                        nvaVar3.B0 = fFloatValue3;
                        nvaVar3.invalidate();
                        break;
                    case 3:
                        float fFloatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        nva nvaVar4 = this.b;
                        nvaVar4.C0 = fFloatValue4;
                        nvaVar4.invalidate();
                        break;
                    case 4:
                        float fFloatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        nva nvaVar5 = this.b;
                        nvaVar5.F0 = fFloatValue5;
                        nvaVar5.invalidate();
                        break;
                    default:
                        float fFloatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        nva nvaVar6 = this.b;
                        nvaVar6.G0 = fFloatValue6;
                        nvaVar6.invalidate();
                        break;
                }
            }
        });
        arrayList.add(valueAnimatorOfFloat);
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(this.B0, getWidth() / 2.0f);
        valueAnimatorOfFloat3.setDuration(300L);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: lva
            public final /* synthetic */ nva b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i3) {
                    case 0:
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        nva nvaVar = this.b;
                        nvaVar.z0.setAlpha((int) (255 * fFloatValue));
                        if (fFloatValue == 0.0f) {
                            nvaVar.y0 = false;
                        }
                        nvaVar.invalidate();
                        break;
                    case 1:
                        float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        nva nvaVar2 = this.b;
                        nvaVar2.o = fFloatValue2;
                        nvaVar2.invalidate();
                        break;
                    case 2:
                        float fFloatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        nva nvaVar3 = this.b;
                        nvaVar3.B0 = fFloatValue3;
                        nvaVar3.invalidate();
                        break;
                    case 3:
                        float fFloatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        nva nvaVar4 = this.b;
                        nvaVar4.C0 = fFloatValue4;
                        nvaVar4.invalidate();
                        break;
                    case 4:
                        float fFloatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        nva nvaVar5 = this.b;
                        nvaVar5.F0 = fFloatValue5;
                        nvaVar5.invalidate();
                        break;
                    default:
                        float fFloatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        nva nvaVar6 = this.b;
                        nvaVar6.G0 = fFloatValue6;
                        nvaVar6.invalidate();
                        break;
                }
            }
        });
        arrayList.add(valueAnimatorOfFloat3);
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(this.C0, getHeight() / 2.0f);
        valueAnimatorOfFloat4.setDuration(300L);
        valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: lva
            public final /* synthetic */ nva b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i) {
                    case 0:
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        nva nvaVar = this.b;
                        nvaVar.z0.setAlpha((int) (255 * fFloatValue));
                        if (fFloatValue == 0.0f) {
                            nvaVar.y0 = false;
                        }
                        nvaVar.invalidate();
                        break;
                    case 1:
                        float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        nva nvaVar2 = this.b;
                        nvaVar2.o = fFloatValue2;
                        nvaVar2.invalidate();
                        break;
                    case 2:
                        float fFloatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        nva nvaVar3 = this.b;
                        nvaVar3.B0 = fFloatValue3;
                        nvaVar3.invalidate();
                        break;
                    case 3:
                        float fFloatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        nva nvaVar4 = this.b;
                        nvaVar4.C0 = fFloatValue4;
                        nvaVar4.invalidate();
                        break;
                    case 4:
                        float fFloatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        nva nvaVar5 = this.b;
                        nvaVar5.F0 = fFloatValue5;
                        nvaVar5.invalidate();
                        break;
                    default:
                        float fFloatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        nva nvaVar6 = this.b;
                        nvaVar6.G0 = fFloatValue6;
                        nvaVar6.invalidate();
                        break;
                }
            }
        });
        arrayList.add(valueAnimatorOfFloat4);
        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(this.F0, 0.0f);
        valueAnimatorOfFloat5.setDuration(300L);
        final int i5 = 4;
        valueAnimatorOfFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: lva
            public final /* synthetic */ nva b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i5) {
                    case 0:
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        nva nvaVar = this.b;
                        nvaVar.z0.setAlpha((int) (255 * fFloatValue));
                        if (fFloatValue == 0.0f) {
                            nvaVar.y0 = false;
                        }
                        nvaVar.invalidate();
                        break;
                    case 1:
                        float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        nva nvaVar2 = this.b;
                        nvaVar2.o = fFloatValue2;
                        nvaVar2.invalidate();
                        break;
                    case 2:
                        float fFloatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        nva nvaVar3 = this.b;
                        nvaVar3.B0 = fFloatValue3;
                        nvaVar3.invalidate();
                        break;
                    case 3:
                        float fFloatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        nva nvaVar4 = this.b;
                        nvaVar4.C0 = fFloatValue4;
                        nvaVar4.invalidate();
                        break;
                    case 4:
                        float fFloatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        nva nvaVar5 = this.b;
                        nvaVar5.F0 = fFloatValue5;
                        nvaVar5.invalidate();
                        break;
                    default:
                        float fFloatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        nva nvaVar6 = this.b;
                        nvaVar6.G0 = fFloatValue6;
                        nvaVar6.invalidate();
                        break;
                }
            }
        });
        arrayList.add(valueAnimatorOfFloat5);
        ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(this.G0, 0.0f);
        valueAnimatorOfFloat6.setDuration(300L);
        final int i6 = 5;
        valueAnimatorOfFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: lva
            public final /* synthetic */ nva b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i6) {
                    case 0:
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        nva nvaVar = this.b;
                        nvaVar.z0.setAlpha((int) (255 * fFloatValue));
                        if (fFloatValue == 0.0f) {
                            nvaVar.y0 = false;
                        }
                        nvaVar.invalidate();
                        break;
                    case 1:
                        float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        nva nvaVar2 = this.b;
                        nvaVar2.o = fFloatValue2;
                        nvaVar2.invalidate();
                        break;
                    case 2:
                        float fFloatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        nva nvaVar3 = this.b;
                        nvaVar3.B0 = fFloatValue3;
                        nvaVar3.invalidate();
                        break;
                    case 3:
                        float fFloatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        nva nvaVar4 = this.b;
                        nvaVar4.C0 = fFloatValue4;
                        nvaVar4.invalidate();
                        break;
                    case 4:
                        float fFloatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        nva nvaVar5 = this.b;
                        nvaVar5.F0 = fFloatValue5;
                        nvaVar5.invalidate();
                        break;
                    default:
                        float fFloatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        nva nvaVar6 = this.b;
                        nvaVar6.G0 = fFloatValue6;
                        nvaVar6.invalidate();
                        break;
                }
            }
        });
        arrayList.add(valueAnimatorOfFloat6);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.start();
        this.I0 = animatorSet;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        super.onTouchEvent(motionEvent);
        ine ineVar = this.J0;
        if (ineVar != null) {
            vj4 vj4Var = (vj4) ineVar;
            FrameLayout frameLayout = (FrameLayout) vj4Var.c;
            Rect rect = (Rect) vj4Var.j;
            frameLayout.getHitRect(rect);
            int x = (int) motionEvent.getX();
            int i = rect.right;
            int i2 = rect.left;
            int i3 = (i - i2) / 6;
            if (x >= i2 && x <= rect.centerX() - i3) {
                ((GestureDetector) ((jn) vj4Var.g).o).onTouchEvent(motionEvent);
            } else if (x < rect.centerX() + i3 || x > rect.right) {
                ((GestureDetector) vj4Var.h).onTouchEvent(motionEvent);
            } else {
                ((GestureDetector) ((jn) vj4Var.f).o).onTouchEvent(motionEvent);
            }
        }
        ScaleGestureDetector scaleGestureDetector = this.a;
        scaleGestureDetector.onTouchEvent(motionEvent);
        if (scaleGestureDetector.isInProgress()) {
            getParent().requestDisallowInterceptTouchEvent(true);
        } else {
            View videoView = getVideoView();
            if (videoView != null) {
                videoView.dispatchTouchEvent(motionEvent);
            }
        }
        return true;
    }

    public final void setTouchEventDelegate(ine ineVar) {
        this.J0 = ineVar;
    }
}
