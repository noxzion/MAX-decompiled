package ru.ok.messages.views.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import defpackage.c00;
import defpackage.njd;
import defpackage.ojd;
import defpackage.u0f;
import defpackage.xy6;
import defpackage.zg4;
import defpackage.zvb;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
public class SlideOutLayout extends FrameLayout {
    public static final /* synthetic */ int G0 = 0;
    public boolean A0;
    public boolean B0;
    public ojd C0;
    public final ArrayList D0;
    public final int[] E0;
    public VelocityTracker F0;
    public final zg4 a;
    public int b;
    public int c;
    public float o;
    public float w0;
    public float x0;
    public float y0;
    public final float z0;

    public SlideOutLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 0;
        this.c = 0;
        this.o = -1.0f;
        this.w0 = -1.0f;
        this.x0 = 0.0f;
        this.y0 = 0.0f;
        this.A0 = false;
        this.B0 = false;
        this.D0 = new ArrayList();
        this.E0 = new int[2];
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, zvb.SlideOutLayout);
        this.b = typedArrayObtainStyledAttributes.getInt(zvb.SlideOutLayout_chistyakov_orientation, 0);
        this.c = typedArrayObtainStyledAttributes.getInt(zvb.SlideOutLayout_type, 0);
        xy6.c(this);
        if (xy6.w(this)) {
            if (this.c == 1 && xy6.w(this)) {
                this.c = 2;
            } else if (this.c == 2) {
                this.c = 1;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        getContext();
        this.a = zg4.b();
        if (getBackground() != null) {
            getBackground().mutate();
            getBackground().setAlpha(255);
        }
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        float fMax = Math.max(viewConfiguration.getScaledTouchSlop(), viewConfiguration.getScaledPagingTouchSlop()) * 2;
        this.z0 = fMax;
        if (fMax <= 0.0f) {
            this.z0 = this.a.u;
        }
    }

    public final boolean a(View view) {
        float fB = b(view);
        if (this.b != 0 || Math.abs(fB / getMeasuredHeight()) <= 0.2f) {
            return this.b == 1 && Math.abs(fB / ((float) getMeasuredWidth())) > 0.2f;
        }
        return true;
    }

    public final float b(View view) {
        return this.b == 0 ? view.getTranslationY() : view.getTranslationX();
    }

    public final void c(MotionEvent motionEvent) {
        float f;
        float x;
        float f2;
        float y;
        int i;
        int i2;
        if (this.w0 <= 0.0f || this.o <= 0.0f) {
            this.x0 = motionEvent.getY();
            this.y0 = motionEvent.getX();
        } else {
            if (this.b == 0) {
                f = this.x0;
                x = motionEvent.getY();
            } else {
                f = this.y0;
                x = motionEvent.getX();
            }
            float f3 = f - x;
            if (this.b == 0) {
                f2 = this.y0;
                y = motionEvent.getX();
            } else {
                f2 = this.x0;
                y = motionEvent.getY();
            }
            float fAbs = Math.abs(f2 - y);
            if (f3 > 0.0f && ((i2 = this.c) == 1 || i2 == 3)) {
                return;
            }
            if (f3 < 0.0f && ((i = this.c) == 2 || i == 4)) {
                return;
            }
            float fAbs2 = Math.abs(f3);
            if (fAbs2 > this.z0 && fAbs2 > fAbs * 2.0f) {
                this.A0 = true;
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                ojd ojdVar = this.C0;
                if (ojdVar != null) {
                    ojdVar.Q();
                }
            }
        }
        this.o = motionEvent.getY();
        this.w0 = motionEvent.getX();
    }

    public final void d(float f) {
        View childAt = getChildAt(0);
        long jAbs = f != 0.0f ? Math.abs((long) (b(childAt) / f)) : 150L;
        long j = jAbs <= 150 ? jAbs : 150L;
        if (this.b == 0) {
            childAt.animate().translationY(0.0f).setDuration(j).start();
        } else {
            childAt.animate().translationX(0.0f).setDuration(j).start();
        }
    }

    public final void e() {
        float translationX;
        int measuredWidth;
        if (getBackground() == null || getChildCount() <= 0) {
            return;
        }
        if (this.b == 0) {
            translationX = getChildAt(0).getTranslationY();
            measuredWidth = getMeasuredHeight();
        } else {
            translationX = getChildAt(0).getTranslationX();
            measuredWidth = getMeasuredWidth();
        }
        int iAbs = (int) ((1.0f - Math.abs(translationX / measuredWidth)) * 255.0f);
        if (iAbs > 255) {
            iAbs = 255;
        }
        getBackground().setAlpha(iAbs >= 0 ? iAbs : 0);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() > 1) {
            this.A0 = false;
            d(0.0f);
            return false;
        }
        Iterator it = this.D0.iterator();
        while (it.hasNext()) {
            View view = (View) ((WeakReference) it.next()).get();
            if (view != null && view.getVisibility() == 0) {
                view.getLocationInWindow(this.E0);
                if (motionEvent.getRawX() > r4[0]) {
                    if (motionEvent.getRawX() < view.getWidth() + r4[0] && motionEvent.getRawY() > r4[1]) {
                        if (motionEvent.getRawY() < view.getHeight() + r4[1]) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            }
        }
        if (motionEvent.getAction() == 2 || motionEvent.getActionMasked() == 5 || motionEvent.getActionMasked() == 6) {
            c(motionEvent);
        } else {
            this.o = -1.0f;
            this.w0 = -1.0f;
        }
        return this.A0;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float f;
        int measuredWidth;
        int measuredWidth2;
        float xVelocity;
        if (motionEvent.getPointerCount() > 1) {
            this.A0 = false;
            d(0.0f);
            return false;
        }
        int i = 3;
        if (motionEvent.getAction() == 2 || motionEvent.getAction() == 0 || motionEvent.getActionMasked() == 5 || motionEvent.getActionMasked() == 6) {
            if (this.A0) {
                int i2 = this.b;
                float f2 = i2 == 0 ? this.o : this.w0;
                if (f2 > 0.0f) {
                    float y = f2 - (i2 == 0 ? motionEvent.getY() : motionEvent.getX());
                    if (getChildCount() > 0) {
                        View childAt = getChildAt(0);
                        if (this.b == 0) {
                            float translationY = childAt.getTranslationY() - y;
                            int i3 = this.c;
                            if (i3 == 3 && translationY < 0.0f) {
                                translationY = 0.0f;
                            }
                            childAt.setTranslationY((i3 != 4 || translationY <= 0.0f) ? translationY : 0.0f);
                        } else {
                            float translationX = childAt.getTranslationX() - y;
                            int i4 = this.c;
                            if (i4 == 1 && translationX < 0.0f) {
                                translationX = 0.0f;
                            }
                            childAt.setTranslationX((i4 != 2 || translationX <= 0.0f) ? translationX : 0.0f);
                        }
                        boolean zA = a(childAt);
                        if (this.B0 != zA) {
                            if (this.C0 != null) {
                                b(childAt);
                            }
                            this.B0 = zA;
                        }
                        e();
                    }
                }
                this.o = motionEvent.getY();
                this.w0 = motionEvent.getX();
            } else {
                c(motionEvent);
            }
            if (this.F0 == null) {
                this.F0 = VelocityTracker.obtain();
            }
            this.F0.addMovement(motionEvent);
        } else {
            if (this.A0 && getChildCount() > 0) {
                View childAt2 = getChildAt(0);
                VelocityTracker velocityTracker = this.F0;
                if (velocityTracker != null) {
                    velocityTracker.computeCurrentVelocity(1);
                    if (this.b == 0) {
                        VelocityTracker velocityTracker2 = this.F0;
                        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                        Map map = u0f.a;
                        xVelocity = velocityTracker2.getYVelocity(pointerId);
                    } else {
                        VelocityTracker velocityTracker3 = this.F0;
                        int pointerId2 = motionEvent.getPointerId(motionEvent.getActionIndex());
                        Map map2 = u0f.a;
                        xVelocity = velocityTracker3.getXVelocity(pointerId2);
                    }
                    f = (int) xVelocity;
                    this.F0.recycle();
                    this.F0 = null;
                } else {
                    f = 0.0f;
                }
                float fB = b(childAt2);
                boolean zA2 = a(childAt2);
                if ((f == 0.0f || Math.signum(fB) == Math.signum(f)) && (Math.abs(f) >= 2.0f || zA2)) {
                    if (this.b != 0) {
                        i = fB > 0.0f ? 2 : 1;
                    } else if (fB > 0.0f) {
                        i = 4;
                    }
                    ojd ojdVar = this.C0;
                    if (ojdVar == null || ojdVar.D()) {
                        View childAt3 = getChildAt(0);
                        if (this.b == 0) {
                            measuredWidth = childAt3.getMeasuredHeight();
                            measuredWidth2 = (getMeasuredHeight() - childAt3.getMeasuredHeight()) / 2;
                        } else {
                            measuredWidth = childAt3.getMeasuredWidth();
                            measuredWidth2 = (getMeasuredWidth() - childAt3.getMeasuredWidth()) / 2;
                        }
                        int i5 = measuredWidth2 + measuredWidth;
                        if (b(childAt3) < 0.0f) {
                            i5 = -i5;
                        }
                        long jAbs = f != 0.0f ? Math.abs((long) (i5 / f)) : 150L;
                        ViewPropertyAnimator listener = childAt3.animate().setDuration(jAbs <= 150 ? jAbs : 150L).setListener(new njd(this, i));
                        listener.setUpdateListener(new c00(18, this));
                        if (this.b == 0) {
                            listener.translationY(i5);
                        } else {
                            listener.translationX(i5);
                        }
                        listener.start();
                    } else {
                        this.C0.N(i);
                    }
                } else {
                    if (getBackground() != null) {
                        getBackground().setAlpha(255);
                    }
                    d(f);
                    ojd ojdVar2 = this.C0;
                    if (ojdVar2 != null) {
                        ojdVar2.p();
                    }
                }
                boolean zA3 = a(childAt2);
                if (this.B0 != zA3) {
                    if (this.C0 != null) {
                        b(childAt2);
                    }
                    this.B0 = zA3;
                }
            }
            this.o = -1.0f;
            this.w0 = -1.0f;
            this.A0 = false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.w0 = -1.0f;
        this.o = -1.0f;
        this.A0 = false;
    }

    public void setOrientation(int i) {
        this.b = i;
    }

    public void setSlideOutListener(ojd ojdVar) {
        this.C0 = ojdVar;
    }

    public void setType(int i) {
        this.c = i;
    }
}
