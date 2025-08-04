package defpackage;

import android.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import ru.ok.messages.settings.view.SliderWithCustomTicks;

/* loaded from: classes.dex */
public abstract class xi0 extends View {
    public static final int J1 = kvb.Widget_MaterialComponents_Slider;
    public static final int K1 = wlb.motionDurationMedium4;
    public static final int L1 = wlb.motionDurationShort3;
    public static final int M1 = wlb.motionEasingEmphasizedInterpolator;
    public static final int N1 = wlb.motionEasingEmphasizedAccelerateInterpolator;
    public final AccessibilityManager A0;
    public final Path A1;
    public ui0 B0;
    public final RectF B1;
    public final int C0;
    public final RectF C1;
    public final ArrayList D0;
    public final lw7 D1;
    public final ArrayList E0;
    public Drawable E1;
    public final ArrayList F0;
    public List F1;
    public boolean G0;
    public float G1;
    public ValueAnimator H0;
    public int H1;
    public ValueAnimator I0;
    public final si0 I1;
    public final int J0;
    public final int K0;
    public final int L0;
    public final int M0;
    public final int N0;
    public final int O0;
    public final int P0;
    public final int Q0;
    public final int R0;
    public int S0;
    public int T0;
    public int U0;
    public int V0;
    public int W0;
    public int X0;
    public int Y0;
    public int Z0;
    public final Paint a;
    public int a1;
    public final Paint b;
    public int b1;
    public final Paint c;
    public int c1;
    public int d1;
    public final int e1;
    public float f1;
    public MotionEvent g1;
    public boolean h1;
    public float i1;
    public float j1;
    public ArrayList k1;
    public int l1;
    public int m1;
    public float n1;
    public final Paint o;
    public float[] o1;
    public boolean p1;
    public int q1;
    public int r1;
    public int s1;
    public boolean t1;
    public boolean u1;
    public ColorStateList v1;
    public final Paint w0;
    public ColorStateList w1;
    public final Paint x0;
    public ColorStateList x1;
    public final Paint y0;
    public ColorStateList y1;
    public final vi0 z0;
    public ColorStateList z1;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r1v10, types: [si0] */
    public xi0(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        int i2 = J1;
        super(tw7.a(context, attributeSet, i, i2), attributeSet, i);
        this.D0 = new ArrayList();
        this.E0 = new ArrayList();
        this.F0 = new ArrayList();
        this.G0 = false;
        this.a1 = -1;
        this.b1 = -1;
        this.h1 = false;
        this.k1 = new ArrayList();
        this.l1 = -1;
        this.m1 = -1;
        this.n1 = 0.0f;
        this.p1 = true;
        this.t1 = false;
        this.A1 = new Path();
        this.B1 = new RectF();
        this.C1 = new RectF();
        lw7 lw7Var = new lw7();
        this.D1 = lw7Var;
        this.F1 = Collections.emptyList();
        this.H1 = 0;
        final pjd pjdVar = (pjd) this;
        this.I1 = new ViewTreeObserver.OnScrollChangedListener() { // from class: si0
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                pjdVar.w();
            }
        };
        Context context2 = getContext();
        this.a = new Paint();
        this.b = new Paint();
        Paint paint = new Paint(1);
        this.c = paint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint2 = new Paint(1);
        this.o = paint2;
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.w0 = paint3;
        Paint.Style style2 = Paint.Style.STROKE;
        paint3.setStyle(style2);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint3.setStrokeCap(cap);
        Paint paint4 = new Paint();
        this.x0 = paint4;
        paint4.setStyle(style2);
        paint4.setStrokeCap(cap);
        Paint paint5 = new Paint();
        this.y0 = paint5;
        paint5.setStyle(style);
        paint5.setStrokeCap(cap);
        Resources resources = context2.getResources();
        this.R0 = resources.getDimensionPixelSize(vmb.mtrl_slider_widget_height);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(vmb.mtrl_slider_track_side_padding);
        this.K0 = dimensionPixelOffset;
        this.V0 = dimensionPixelOffset;
        this.L0 = resources.getDimensionPixelSize(vmb.mtrl_slider_thumb_radius);
        this.M0 = resources.getDimensionPixelSize(vmb.mtrl_slider_track_height);
        this.N0 = resources.getDimensionPixelSize(vmb.mtrl_slider_tick_radius);
        this.O0 = resources.getDimensionPixelSize(vmb.mtrl_slider_tick_radius);
        this.P0 = resources.getDimensionPixelSize(vmb.mtrl_slider_tick_min_spacing);
        this.e1 = resources.getDimensionPixelSize(vmb.mtrl_slider_label_padding);
        int[] iArr = xvb.Slider;
        she.a(context2, attributeSet, i, i2);
        she.b(context2, attributeSet, iArr, i, i2, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i, i2);
        this.C0 = typedArrayObtainStyledAttributes.getResourceId(xvb.Slider_labelStyle, kvb.Widget_MaterialComponents_Tooltip);
        this.i1 = typedArrayObtainStyledAttributes.getFloat(xvb.Slider_android_valueFrom, 0.0f);
        this.j1 = typedArrayObtainStyledAttributes.getFloat(xvb.Slider_android_valueTo, 1.0f);
        setValues(Float.valueOf(this.i1));
        this.n1 = typedArrayObtainStyledAttributes.getFloat(xvb.Slider_android_stepSize, 0.0f);
        this.Q0 = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(xvb.Slider_minTouchTargetSize, (float) Math.ceil(gwf.m(getContext(), 48))));
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(xvb.Slider_trackColor);
        int i3 = zHasValue ? xvb.Slider_trackColor : xvb.Slider_trackColorInactive;
        int i4 = zHasValue ? xvb.Slider_trackColor : xvb.Slider_trackColorActive;
        ColorStateList colorStateListI = wx3.i(context2, typedArrayObtainStyledAttributes, i3);
        setTrackInactiveTintList(colorStateListI == null ? d8.r(context2, hmb.material_slider_inactive_track_color) : colorStateListI);
        ColorStateList colorStateListI2 = wx3.i(context2, typedArrayObtainStyledAttributes, i4);
        setTrackActiveTintList(colorStateListI2 == null ? d8.r(context2, hmb.material_slider_active_track_color) : colorStateListI2);
        lw7Var.l(wx3.i(context2, typedArrayObtainStyledAttributes, xvb.Slider_thumbColor));
        if (typedArrayObtainStyledAttributes.hasValue(xvb.Slider_thumbStrokeColor)) {
            setThumbStrokeColor(wx3.i(context2, typedArrayObtainStyledAttributes, xvb.Slider_thumbStrokeColor));
        }
        setThumbStrokeWidth(typedArrayObtainStyledAttributes.getDimension(xvb.Slider_thumbStrokeWidth, 0.0f));
        ColorStateList colorStateListI3 = wx3.i(context2, typedArrayObtainStyledAttributes, xvb.Slider_haloColor);
        setHaloTintList(colorStateListI3 == null ? d8.r(context2, hmb.material_slider_halo_color) : colorStateListI3);
        this.p1 = typedArrayObtainStyledAttributes.getBoolean(xvb.Slider_tickVisible, true);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(xvb.Slider_tickColor);
        int i5 = zHasValue2 ? xvb.Slider_tickColor : xvb.Slider_tickColorInactive;
        int i6 = zHasValue2 ? xvb.Slider_tickColor : xvb.Slider_tickColorActive;
        ColorStateList colorStateListI4 = wx3.i(context2, typedArrayObtainStyledAttributes, i5);
        setTickInactiveTintList(colorStateListI4 == null ? d8.r(context2, hmb.material_slider_inactive_tick_marks_color) : colorStateListI4);
        ColorStateList colorStateListI5 = wx3.i(context2, typedArrayObtainStyledAttributes, i6);
        setTickActiveTintList(colorStateListI5 == null ? d8.r(context2, hmb.material_slider_active_tick_marks_color) : colorStateListI5);
        setThumbTrackGapSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.Slider_thumbTrackGapSize, 0));
        setTrackStopIndicatorSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.Slider_trackStopIndicatorSize, 0));
        setTrackInsideCornerSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.Slider_trackInsideCornerSize, 0));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.Slider_thumbRadius, 0) * 2;
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.Slider_thumbWidth, dimensionPixelSize);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.Slider_thumbHeight, dimensionPixelSize);
        setThumbWidth(dimensionPixelSize2);
        setThumbHeight(dimensionPixelSize3);
        setHaloRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.Slider_haloRadius, 0));
        setThumbElevation(typedArrayObtainStyledAttributes.getDimension(xvb.Slider_thumbElevation, 0.0f));
        setTrackHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.Slider_trackHeight, 0));
        setTickActiveRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.Slider_tickRadiusActive, this.c1 / 2));
        setTickInactiveRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.Slider_tickRadiusInactive, this.c1 / 2));
        setLabelBehavior(typedArrayObtainStyledAttributes.getInt(xvb.Slider_labelBehavior, 0));
        if (!typedArrayObtainStyledAttributes.getBoolean(xvb.Slider_android_enabled, true)) {
            setEnabled(false);
        }
        typedArrayObtainStyledAttributes.recycle();
        setFocusable(true);
        setClickable(true);
        lw7Var.m();
        this.J0 = ViewConfiguration.get(context2).getScaledTouchSlop();
        vi0 vi0Var = new vi0(pjdVar);
        this.z0 = vi0Var;
        eaf.j(this, vi0Var);
        this.A0 = (AccessibilityManager) getContext().getSystemService("accessibility");
    }

    public final boolean A(float f) {
        return i(new BigDecimal(Float.toString(f)).subtract(new BigDecimal(Float.toString(this.i1)), MathContext.DECIMAL64).doubleValue());
    }

    public final float B(float f) {
        return (o(f) * this.s1) + this.V0;
    }

    public final void a(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth == -1 && intrinsicHeight == -1) {
            drawable.setBounds(0, 0, this.W0, this.X0);
        } else {
            float fMax = Math.max(this.W0, this.X0) / Math.max(intrinsicWidth, intrinsicHeight);
            drawable.setBounds(0, 0, (int) (intrinsicWidth * fMax), (int) (intrinsicHeight * fMax));
        }
    }

    public final int b() {
        int i = this.S0 / 2;
        int i2 = this.T0;
        return i + ((i2 == 1 || i2 == 3) ? ((fme) this.D0.get(0)).getIntrinsicHeight() : 0);
    }

    public final ValueAnimator c(boolean z) {
        int iH;
        TimeInterpolator timeInterpolatorI;
        int i = 0;
        float fFloatValue = z ? 0.0f : 1.0f;
        ValueAnimator valueAnimator = z ? this.I0 : this.H0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, z ? 1.0f : 0.0f);
        if (z) {
            iH = ct0.H(K1, 83, getContext());
            timeInterpolatorI = ct0.I(getContext(), M1, og.e);
        } else {
            iH = ct0.H(L1, 117, getContext());
            timeInterpolatorI = ct0.I(getContext(), N1, og.c);
        }
        valueAnimatorOfFloat.setDuration(iH);
        valueAnimatorOfFloat.setInterpolator(timeInterpolatorI);
        valueAnimatorOfFloat.addUpdateListener(new ti0(i, this));
        return valueAnimatorOfFloat;
    }

    public final void d(Canvas canvas, int i, int i2, float f, Drawable drawable) {
        canvas.save();
        canvas.translate((this.V0 + ((int) (o(f) * i))) - (drawable.getBounds().width() / 2.0f), i2 - (drawable.getBounds().height() / 2.0f));
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.z0.m(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.a.setColor(h(this.z1));
        this.b.setColor(h(this.y1));
        this.w0.setColor(h(this.x1));
        this.x0.setColor(h(this.w1));
        this.y0.setColor(h(this.y1));
        Iterator it = this.D0.iterator();
        while (it.hasNext()) {
            fme fmeVar = (fme) it.next();
            if (fmeVar.isStateful()) {
                fmeVar.setState(getDrawableState());
            }
        }
        lw7 lw7Var = this.D1;
        if (lw7Var.isStateful()) {
            lw7Var.setState(getDrawableState());
        }
        Paint paint = this.o;
        paint.setColor(h(this.v1));
        paint.setAlpha(63);
    }

    public final void e() {
        if (!this.G0) {
            this.G0 = true;
            ValueAnimator valueAnimatorC = c(true);
            this.H0 = valueAnimatorC;
            this.I0 = null;
            valueAnimatorC.start();
        }
        ArrayList arrayList = this.D0;
        Iterator it = arrayList.iterator();
        for (int i = 0; i < this.k1.size() && it.hasNext(); i++) {
            if (i != this.m1) {
                q((fme) it.next(), ((Float) this.k1.get(i)).floatValue());
            }
        }
        if (!it.hasNext()) {
            throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(arrayList.size()), Integer.valueOf(this.k1.size())));
        }
        q((fme) it.next(), ((Float) this.k1.get(this.m1)).floatValue());
    }

    public final void f() {
        if (this.G0) {
            this.G0 = false;
            ValueAnimator valueAnimatorC = c(false);
            this.I0 = valueAnimatorC;
            this.H0 = null;
            valueAnimatorC.addListener(new l6(2, this));
            this.I0.start();
        }
    }

    public final float[] g() {
        float fFloatValue = ((Float) this.k1.get(0)).floatValue();
        float fFloatValue2 = ((Float) rf0.e(this.k1, 1)).floatValue();
        if (this.k1.size() == 1) {
            fFloatValue = this.i1;
        }
        float fO = o(fFloatValue);
        float fO2 = o(fFloatValue2);
        return k() ? new float[]{fO2, fO} : new float[]{fO, fO2};
    }

    public final int getAccessibilityFocusedVirtualViewId() {
        return this.z0.k;
    }

    public float getMinSeparation() {
        return 0.0f;
    }

    public abstract int getThumbRadius();

    public abstract float getValueFrom();

    public abstract float getValueTo();

    public List<Float> getValues() {
        return new ArrayList(this.k1);
    }

    public final int h(ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    public final boolean i(double d) {
        double dDoubleValue = new BigDecimal(Double.toString(d)).divide(new BigDecimal(Float.toString(this.n1)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(dDoubleValue)) - dDoubleValue) < 1.0E-4d;
    }

    public final boolean j(MotionEvent motionEvent) {
        if (motionEvent.getToolType(0) == 3) {
            return false;
        }
        for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if ((viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
        }
        return false;
    }

    public final boolean k() {
        WeakHashMap weakHashMap = eaf.a;
        return getLayoutDirection() == 1;
    }

    public final void l() {
        if (this.n1 <= 0.0f) {
            return;
        }
        z();
        int iMin = Math.min((int) (((this.j1 - this.i1) / this.n1) + 1.0f), (this.s1 / this.P0) + 1);
        float[] fArr = this.o1;
        if (fArr == null || fArr.length != iMin * 2) {
            this.o1 = new float[iMin * 2];
        }
        float f = this.s1 / (iMin - 1);
        for (int i = 0; i < iMin * 2; i += 2) {
            float[] fArr2 = this.o1;
            fArr2[i] = ((i / 2.0f) * f) + this.V0;
            fArr2[i + 1] = b();
        }
    }

    public final boolean m(int i) {
        int i2 = this.m1;
        long j = i2 + i;
        long size = this.k1.size() - 1;
        if (j < 0) {
            j = 0;
        } else if (j > size) {
            j = size;
        }
        int i3 = (int) j;
        this.m1 = i3;
        if (i3 == i2) {
            return false;
        }
        if (this.l1 != -1) {
            this.l1 = i3;
        }
        v();
        postInvalidate();
        return true;
    }

    public final void n(int i) {
        if (k()) {
            i = i == Integer.MIN_VALUE ? Integer.MAX_VALUE : -i;
        }
        m(i);
    }

    public final float o(float f) {
        float f2 = this.i1;
        float f3 = (f - f2) / (this.j1 - f2);
        return k() ? 1.0f - f3 : f3;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this.I1);
        Iterator it = this.D0.iterator();
        while (it.hasNext()) {
            fme fmeVar = (fme) it.next();
            ViewGroup viewGroupP = gwf.p(this);
            if (viewGroupP == null) {
                fmeVar.getClass();
            } else {
                fmeVar.getClass();
                int[] iArr = new int[2];
                viewGroupP.getLocationOnScreen(iArr);
                fmeVar.Z0 = iArr[0];
                viewGroupP.getWindowVisibleDisplayFrame(fmeVar.S0);
                viewGroupP.addOnLayoutChangeListener(fmeVar.R0);
            }
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ui0 ui0Var = this.B0;
        if (ui0Var != null) {
            removeCallbacks(ui0Var);
        }
        this.G0 = false;
        Iterator it = this.D0.iterator();
        while (it.hasNext()) {
            fme fmeVar = (fme) it.next();
            vbe vbeVarR = gwf.r(this);
            if (vbeVarR != null) {
                ((ViewOverlay) vbeVarR.a).remove(fmeVar);
                ViewGroup viewGroupP = gwf.p(this);
                if (viewGroupP == null) {
                    fmeVar.getClass();
                } else {
                    viewGroupP.removeOnLayoutChangeListener(fmeVar.R0);
                }
            }
        }
        getViewTreeObserver().removeOnScrollChangedListener(this.I1);
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0172  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDraw(android.graphics.Canvas r19) {
        /*
            Method dump skipped, instructions count: 744
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xi0.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        vi0 vi0Var = this.z0;
        if (!z) {
            this.l1 = -1;
            vi0Var.j(this.m1);
            return;
        }
        if (i == 1) {
            m(Integer.MAX_VALUE);
        } else if (i == 2) {
            m(Integer.MIN_VALUE);
        } else if (i == 17) {
            n(Integer.MAX_VALUE);
        } else if (i == 66) {
            n(Integer.MIN_VALUE);
        }
        vi0Var.w(this.m1);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onKeyDown(int r14, android.view.KeyEvent r15) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xi0.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        this.t1 = false;
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.S0;
        int i4 = this.T0;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3 + ((i4 == 1 || i4 == 3) ? ((fme) this.D0.get(0)).getIntrinsicHeight() : 0), 1073741824));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        wi0 wi0Var = (wi0) parcelable;
        super.onRestoreInstanceState(wi0Var.getSuperState());
        this.i1 = wi0Var.a;
        this.j1 = wi0Var.b;
        r(wi0Var.c);
        this.n1 = wi0Var.o;
        if (wi0Var.X) {
            requestFocus();
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        wi0 wi0Var = new wi0(super.onSaveInstanceState());
        wi0Var.a = this.i1;
        wi0Var.b = this.j1;
        wi0Var.c = new ArrayList(this.k1);
        wi0Var.o = this.n1;
        wi0Var.X = hasFocus();
        return wi0Var;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        this.s1 = Math.max(i - (this.V0 * 2), 0);
        l();
        v();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0075  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xi0.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        vbe vbeVarR;
        super.onVisibilityChanged(view, i);
        if (i == 0 || (vbeVarR = gwf.r(this)) == null) {
            return;
        }
        Iterator it = this.D0.iterator();
        while (it.hasNext()) {
            ((ViewOverlay) vbeVarR.a).remove((fme) it.next());
        }
    }

    public final void p() {
        Iterator it = this.F0.iterator();
        if (it.hasNext()) {
            hr1.r(it.next());
            throw null;
        }
    }

    public final void q(fme fmeVar, float f) {
        String str = String.format(((float) ((int) f)) == f ? "%.0f" : "%.2f", Float.valueOf(f));
        if (!TextUtils.equals(fmeVar.N0, str)) {
            fmeVar.N0 = str;
            fmeVar.Q0.e = true;
            fmeVar.invalidateSelf();
        }
        int iO = (this.V0 + ((int) (o(f) * this.s1))) - (fmeVar.getIntrinsicWidth() / 2);
        int iB = b() - ((this.X0 / 2) + this.e1);
        fmeVar.setBounds(iO, iB - fmeVar.getIntrinsicHeight(), fmeVar.getIntrinsicWidth() + iO, iB);
        Rect rect = new Rect(fmeVar.getBounds());
        ue4.b(gwf.p(this), this, rect);
        fmeVar.setBounds(rect);
        ((ViewOverlay) gwf.r(this).a).add(fmeVar);
    }

    public final void r(ArrayList arrayList) {
        ViewGroup viewGroupP;
        int resourceId;
        vbe vbeVarR;
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("At least one value must be set");
        }
        Collections.sort(arrayList);
        if (this.k1.size() == arrayList.size() && this.k1.equals(arrayList)) {
            return;
        }
        this.k1 = arrayList;
        this.u1 = true;
        this.m1 = 0;
        v();
        ArrayList arrayList2 = this.D0;
        if (arrayList2.size() > this.k1.size()) {
            List<fme> listSubList = arrayList2.subList(this.k1.size(), arrayList2.size());
            for (fme fmeVar : listSubList) {
                WeakHashMap weakHashMap = eaf.a;
                if (isAttachedToWindow() && (vbeVarR = gwf.r(this)) != null) {
                    ((ViewOverlay) vbeVarR.a).remove(fmeVar);
                    ViewGroup viewGroupP2 = gwf.p(this);
                    if (viewGroupP2 == null) {
                        fmeVar.getClass();
                    } else {
                        viewGroupP2.removeOnLayoutChangeListener(fmeVar.R0);
                    }
                }
            }
            listSubList.clear();
        }
        while (arrayList2.size() < this.k1.size()) {
            Context context = getContext();
            int i = this.C0;
            fme fmeVar2 = new fme(context, i);
            TypedArray typedArrayD = she.d(fmeVar2.O0, null, xvb.Tooltip, 0, i, new int[0]);
            Context context2 = fmeVar2.O0;
            fmeVar2.Y0 = context2.getResources().getDimensionPixelSize(vmb.mtrl_tooltip_arrowSize);
            boolean z = typedArrayD.getBoolean(xvb.Tooltip_showMarker, true);
            fmeVar2.X0 = z;
            if (z) {
                buf bufVarE = fmeVar2.a.a.e();
                bufVarE.k = fmeVar2.s();
                fmeVar2.setShapeAppearanceModel(bufVarE.c());
            } else {
                fmeVar2.Y0 = 0;
            }
            CharSequence text = typedArrayD.getText(xvb.Tooltip_android_text);
            boolean zEquals = TextUtils.equals(fmeVar2.N0, text);
            ife ifeVar = fmeVar2.Q0;
            if (!zEquals) {
                fmeVar2.N0 = text;
                ifeVar.e = true;
                fmeVar2.invalidateSelf();
            }
            int i2 = xvb.Tooltip_android_textAppearance;
            afe afeVar = (!typedArrayD.hasValue(i2) || (resourceId = typedArrayD.getResourceId(i2, 0)) == 0) ? null : new afe(context2, resourceId);
            if (afeVar != null && typedArrayD.hasValue(xvb.Tooltip_android_textColor)) {
                afeVar.j = wx3.i(context2, typedArrayD, xvb.Tooltip_android_textColor);
            }
            ifeVar.c(afeVar, context2);
            fmeVar2.l(ColorStateList.valueOf(typedArrayD.getColor(xvb.Tooltip_backgroundTint, j33.f(j33.h(vx3.q(wlb.colorOnBackground, context2, fme.class.getCanonicalName()), 153), j33.h(vx3.q(R.attr.colorBackground, context2, fme.class.getCanonicalName()), 229)))));
            fmeVar2.n(ColorStateList.valueOf(vx3.q(wlb.colorSurface, context2, fme.class.getCanonicalName())));
            fmeVar2.T0 = typedArrayD.getDimensionPixelSize(xvb.Tooltip_android_padding, 0);
            fmeVar2.U0 = typedArrayD.getDimensionPixelSize(xvb.Tooltip_android_minWidth, 0);
            fmeVar2.V0 = typedArrayD.getDimensionPixelSize(xvb.Tooltip_android_minHeight, 0);
            fmeVar2.W0 = typedArrayD.getDimensionPixelSize(xvb.Tooltip_android_layout_margin, 0);
            typedArrayD.recycle();
            arrayList2.add(fmeVar2);
            WeakHashMap weakHashMap2 = eaf.a;
            if (isAttachedToWindow() && (viewGroupP = gwf.p(this)) != null) {
                int[] iArr = new int[2];
                viewGroupP.getLocationOnScreen(iArr);
                fmeVar2.Z0 = iArr[0];
                viewGroupP.getWindowVisibleDisplayFrame(fmeVar2.S0);
                viewGroupP.addOnLayoutChangeListener(fmeVar2.R0);
            }
        }
        int i3 = arrayList2.size() == 1 ? 0 : 1;
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            fme fmeVar3 = (fme) it.next();
            fmeVar3.a.k = i3;
            fmeVar3.invalidateSelf();
        }
        Iterator it2 = this.E0.iterator();
        while (it2.hasNext()) {
            fi0 fi0Var = (fi0) it2.next();
            Iterator it3 = this.k1.iterator();
            while (it3.hasNext()) {
                ((Float) it3.next()).getClass();
                ((SliderWithCustomTicks) fi0Var).getClass();
            }
        }
        postInvalidate();
    }

    public final boolean s(int i, float f) {
        this.m1 = i;
        if (Math.abs(f - ((Float) this.k1.get(i)).floatValue()) < 1.0E-4d) {
            return false;
        }
        float minSeparation = getMinSeparation();
        if (this.H1 == 0) {
            if (minSeparation == 0.0f) {
                minSeparation = 0.0f;
            } else {
                float f2 = this.i1;
                minSeparation = us8.g(f2, this.j1, (minSeparation - this.V0) / this.s1, f2);
            }
        }
        if (k()) {
            minSeparation = -minSeparation;
        }
        int i2 = i + 1;
        int i3 = i - 1;
        this.k1.set(i, Float.valueOf(xy6.i(f, i3 < 0 ? this.i1 : minSeparation + ((Float) this.k1.get(i3)).floatValue(), i2 >= this.k1.size() ? this.j1 : ((Float) this.k1.get(i2)).floatValue() - minSeparation)));
        Iterator it = this.E0.iterator();
        while (it.hasNext()) {
            fi0 fi0Var = (fi0) it.next();
            ((Float) this.k1.get(i)).getClass();
            SliderWithCustomTicks sliderWithCustomTicks = (SliderWithCustomTicks) fi0Var;
            sliderWithCustomTicks.getClass();
            lp.K(sliderWithCustomTicks, ie6.VIRTUAL_KEY);
        }
        AccessibilityManager accessibilityManager = this.A0;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            return true;
        }
        Runnable runnable = this.B0;
        if (runnable == null) {
            this.B0 = new ui0(this);
        } else {
            removeCallbacks(runnable);
        }
        ui0 ui0Var = this.B0;
        ui0Var.b = i;
        postDelayed(ui0Var, 200L);
        return true;
    }

    public void setActiveThumbIndex(int i) {
        this.l1 = i;
    }

    public void setCustomThumbDrawablesForValues(int... iArr) {
        Drawable[] drawableArr = new Drawable[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            drawableArr[i] = getResources().getDrawable(iArr[i]);
        }
        setCustomThumbDrawablesForValues(drawableArr);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        setLayerType(z ? 0 : 2, null);
    }

    public abstract void setHaloRadius(int i);

    public abstract void setHaloTintList(ColorStateList colorStateList);

    public abstract void setLabelBehavior(int i);

    public void setSeparationUnit(int i) {
        this.H1 = i;
        this.u1 = true;
        postInvalidate();
    }

    public abstract void setThumbElevation(float f);

    public abstract void setThumbHeight(int i);

    public abstract void setThumbStrokeColor(ColorStateList colorStateList);

    public abstract void setThumbStrokeWidth(float f);

    public abstract void setThumbTrackGapSize(int i);

    public abstract void setThumbWidth(int i);

    public abstract void setTickActiveRadius(int i);

    public abstract void setTickActiveTintList(ColorStateList colorStateList);

    public abstract void setTickInactiveRadius(int i);

    public abstract void setTickInactiveTintList(ColorStateList colorStateList);

    public abstract void setTrackActiveTintList(ColorStateList colorStateList);

    public abstract void setTrackHeight(int i);

    public abstract void setTrackInactiveTintList(ColorStateList colorStateList);

    public abstract void setTrackInsideCornerSize(int i);

    public abstract void setTrackStopIndicatorSize(int i);

    public void setValues(Float... fArr) {
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, fArr);
        r(arrayList);
    }

    public final void t() {
        double dRound;
        float f = this.G1;
        float f2 = this.n1;
        if (f2 > 0.0f) {
            dRound = Math.round(f * r1) / ((int) ((this.j1 - this.i1) / f2));
        } else {
            dRound = f;
        }
        if (k()) {
            dRound = 1.0d - dRound;
        }
        float f3 = this.j1;
        s(this.l1, (float) ((dRound * (f3 - r1)) + this.i1));
    }

    public final void u(int i, Rect rect) {
        int iO = this.V0 + ((int) (o(getValues().get(i).floatValue()) * this.s1));
        int iB = b();
        int iMax = Math.max(this.W0 / 2, this.Q0 / 2);
        int iMax2 = Math.max(this.X0 / 2, this.Q0 / 2);
        rect.set(iO - iMax, iB - iMax2, iO + iMax, iB + iMax2);
    }

    public final void v() {
        if ((!(getBackground() instanceof RippleDrawable)) || getMeasuredWidth() <= 0) {
            return;
        }
        Drawable background = getBackground();
        if (background instanceof RippleDrawable) {
            int iO = (int) ((o(((Float) this.k1.get(this.m1)).floatValue()) * this.s1) + this.V0);
            int iB = b();
            int i = this.Y0;
            um4.f(background, iO - i, iB - i, iO + i, iB + i);
        }
    }

    public final void w() {
        int i = this.T0;
        if (i == 0 || i == 1) {
            if (this.l1 == -1 || !isEnabled()) {
                f();
                return;
            } else {
                e();
                return;
            }
        }
        if (i == 2) {
            f();
            return;
        }
        if (i != 3) {
            throw new IllegalArgumentException("Unexpected labelBehavior: " + this.T0);
        }
        if (isEnabled()) {
            Rect rect = new Rect();
            gwf.p(this).getHitRect(rect);
            if (getLocalVisibleRect(rect)) {
                e();
                return;
            }
        }
        f();
    }

    public final void x(Canvas canvas, Paint paint, RectF rectF, int i) {
        float f;
        float f2 = this.U0 / 2.0f;
        int iT = hr1.t(i);
        if (iT == 1) {
            f = this.d1;
        } else if (iT != 2) {
            if (iT == 3) {
                f2 = this.d1;
            }
            f = f2;
        } else {
            f = f2;
            f2 = this.d1;
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        Path path = this.A1;
        path.reset();
        if (rectF.width() >= f2 + f) {
            path.addRoundRect(rectF, new float[]{f2, f2, f, f, f, f, f2, f2}, Path.Direction.CW);
            canvas.drawPath(path, paint);
            return;
        }
        float fMin = Math.min(f2, f);
        float fMax = Math.max(f2, f);
        canvas.save();
        path.addRoundRect(rectF, fMin, fMin, Path.Direction.CW);
        canvas.clipPath(path);
        int iT2 = hr1.t(i);
        RectF rectF2 = this.C1;
        if (iT2 == 1) {
            float f3 = rectF.left;
            rectF2.set(f3, rectF.top, (2.0f * fMax) + f3, rectF.bottom);
        } else if (iT2 != 2) {
            rectF2.set(rectF.centerX() - fMax, rectF.top, rectF.centerX() + fMax, rectF.bottom);
        } else {
            float f4 = rectF.right;
            rectF2.set(f4 - (2.0f * fMax), rectF.top, f4, rectF.bottom);
        }
        canvas.drawRoundRect(rectF2, fMax, fMax, paint);
        canvas.restore();
    }

    public final void y() {
        boolean z;
        int iMax = Math.max(this.R0, Math.max(this.U0 + getPaddingBottom() + getPaddingTop(), getPaddingBottom() + getPaddingTop() + this.X0));
        boolean z2 = false;
        if (iMax == this.S0) {
            z = false;
        } else {
            this.S0 = iMax;
            z = true;
        }
        int iMax2 = Math.max(Math.max(Math.max((this.W0 / 2) - this.L0, 0), Math.max((this.U0 - this.M0) / 2, 0)), Math.max(Math.max(this.q1 - this.N0, 0), Math.max(this.r1 - this.O0, 0))) + this.K0;
        if (this.V0 != iMax2) {
            this.V0 = iMax2;
            WeakHashMap weakHashMap = eaf.a;
            if (isLaidOut()) {
                this.s1 = Math.max(getWidth() - (this.V0 * 2), 0);
                l();
            }
            z2 = true;
        }
        if (z) {
            requestLayout();
        } else if (z2) {
            postInvalidate();
        }
    }

    public final void z() {
        if (this.u1) {
            float f = this.i1;
            float f2 = this.j1;
            if (f >= f2) {
                throw new IllegalStateException("valueFrom(" + this.i1 + ") must be smaller than valueTo(" + this.j1 + ")");
            }
            if (f2 <= f) {
                throw new IllegalStateException("valueTo(" + this.j1 + ") must be greater than valueFrom(" + this.i1 + ")");
            }
            if (this.n1 > 0.0f && !A(f2)) {
                throw new IllegalStateException("The stepSize(" + this.n1 + ") must be 0, or a factor of the valueFrom(" + this.i1 + ")-valueTo(" + this.j1 + ") range");
            }
            Iterator it = this.k1.iterator();
            while (it.hasNext()) {
                Float f3 = (Float) it.next();
                if (f3.floatValue() < this.i1 || f3.floatValue() > this.j1) {
                    throw new IllegalStateException("Slider value(" + f3 + ") must be greater or equal to valueFrom(" + this.i1 + "), and lower or equal to valueTo(" + this.j1 + ")");
                }
                if (this.n1 > 0.0f && !A(f3.floatValue())) {
                    float f4 = this.i1;
                    float f5 = this.n1;
                    throw new IllegalStateException("Value(" + f3 + ") must be equal to valueFrom(" + f4 + ") plus a multiple of stepSize(" + f5 + ") when using stepSize(" + f5 + ")");
                }
            }
            float minSeparation = getMinSeparation();
            if (minSeparation < 0.0f) {
                throw new IllegalStateException("minSeparation(" + minSeparation + ") must be greater or equal to 0");
            }
            float f6 = this.n1;
            if (f6 > 0.0f && minSeparation > 0.0f) {
                if (this.H1 != 1) {
                    throw new IllegalStateException("minSeparation(" + minSeparation + ") cannot be set as a dimension when using stepSize(" + this.n1 + ")");
                }
                if (minSeparation < f6 || !i(minSeparation)) {
                    float f7 = this.n1;
                    throw new IllegalStateException("minSeparation(" + minSeparation + ") must be greater or equal and a multiple of stepSize(" + f7 + ") when using stepSize(" + f7 + ")");
                }
            }
            this.u1 = false;
        }
    }

    public void setValues(List<Float> list) {
        r(new ArrayList(list));
    }

    public void setCustomThumbDrawablesForValues(Drawable... drawableArr) {
        this.E1 = null;
        this.F1 = new ArrayList();
        for (Drawable drawable : drawableArr) {
            List list = this.F1;
            Drawable drawableNewDrawable = drawable.mutate().getConstantState().newDrawable();
            a(drawableNewDrawable);
            list.add(drawableNewDrawable);
        }
        postInvalidate();
    }
}
