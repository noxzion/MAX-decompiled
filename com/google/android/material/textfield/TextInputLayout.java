package com.google.android.material.textfield;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.internal.CheckableImageButton;
import defpackage.a0;
import defpackage.am7;
import defpackage.bm3;
import defpackage.bn4;
import defpackage.buf;
import defpackage.ct0;
import defpackage.d8;
import defpackage.du3;
import defpackage.ead;
import defpackage.eaf;
import defpackage.ez3;
import defpackage.fy4;
import defpackage.gn;
import defpackage.gwf;
import defpackage.gy4;
import defpackage.hmb;
import defpackage.hpd;
import defpackage.hq3;
import defpackage.ire;
import defpackage.j23;
import defpackage.j33;
import defpackage.kce;
import defpackage.kgc;
import defpackage.kp4;
import defpackage.kvb;
import defpackage.kw7;
import defpackage.lde;
import defpackage.lob;
import defpackage.lw7;
import defpackage.n06;
import defpackage.og;
import defpackage.ok0;
import defpackage.p75;
import defpackage.pfe;
import defpackage.qfe;
import defpackage.qr4;
import defpackage.qv7;
import defpackage.rfe;
import defpackage.sfe;
import defpackage.she;
import defpackage.tfe;
import defpackage.ti0;
import defpackage.tw7;
import defpackage.tx3;
import defpackage.udd;
import defpackage.ue4;
import defpackage.um4;
import defpackage.ux3;
import defpackage.vmb;
import defpackage.vx3;
import defpackage.w9f;
import defpackage.wlb;
import defpackage.wn6;
import defpackage.wsb;
import defpackage.wv6;
import defpackage.wx3;
import defpackage.xv6;
import defpackage.xvb;
import defpackage.ydc;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {
    public static final int R1 = kvb.Widget_Design_TextInputLayout;
    public static final int[][] S1 = {new int[]{R.attr.state_pressed}, new int[0]};
    public int A0;
    public int A1;
    public final xv6 B0;
    public int B1;
    public boolean C0;
    public ColorStateList C1;
    public int D0;
    public int D1;
    public boolean E0;
    public int E1;
    public sfe F0;
    public int F1;
    public AppCompatTextView G0;
    public int G1;
    public int H0;
    public int H1;
    public int I0;
    public int I1;
    public CharSequence J0;
    public boolean J1;
    public boolean K0;
    public final j23 K1;
    public AppCompatTextView L0;
    public boolean L1;
    public ColorStateList M0;
    public boolean M1;
    public int N0;
    public ValueAnimator N1;
    public p75 O0;
    public boolean O1;
    public p75 P0;
    public boolean P1;
    public ColorStateList Q0;
    public boolean Q1;
    public ColorStateList R0;
    public ColorStateList S0;
    public ColorStateList T0;
    public boolean U0;
    public CharSequence V0;
    public boolean W0;
    public lw7 X0;
    public lw7 Y0;
    public StateListDrawable Z0;
    public final FrameLayout a;
    public boolean a1;
    public final hpd b;
    public lw7 b1;
    public final gy4 c;
    public lw7 c1;
    public ead d1;
    public boolean e1;
    public final int f1;
    public int g1;
    public int h1;
    public int i1;
    public int j1;
    public int k1;
    public int l1;
    public int m1;
    public final Rect n1;
    public EditText o;
    public final Rect o1;
    public final RectF p1;
    public Typeface q1;
    public ColorDrawable r1;
    public int s1;
    public final LinkedHashSet t1;
    public ColorDrawable u1;
    public int v1;
    public CharSequence w0;
    public Drawable w1;
    public int x0;
    public ColorStateList x1;
    public int y0;
    public ColorStateList y1;
    public int z0;
    public int z1;

    /* JADX WARN: Illegal instructions before constructor call */
    public TextInputLayout(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        int i = wlb.textInputStyle;
        int i2 = R1;
        super(tw7.a(context, attributeSet, i, i2), attributeSet, i);
        this.x0 = -1;
        this.y0 = -1;
        this.z0 = -1;
        this.A0 = -1;
        this.B0 = new xv6(this);
        this.F0 = new kce(9);
        this.n1 = new Rect();
        this.o1 = new Rect();
        this.p1 = new RectF();
        this.t1 = new LinkedHashSet();
        j23 j23Var = new j23(this);
        this.K1 = j23Var;
        this.Q1 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        LinearInterpolator linearInterpolator = og.a;
        j23Var.W = linearInterpolator;
        j23Var.i(false);
        j23Var.V = linearInterpolator;
        j23Var.i(false);
        j23Var.l(8388659);
        int[] iArr = xvb.TextInputLayout;
        int[] iArr2 = {xvb.TextInputLayout_counterTextAppearance, xvb.TextInputLayout_counterOverflowTextAppearance, xvb.TextInputLayout_errorTextAppearance, xvb.TextInputLayout_helperTextTextAppearance, xvb.TextInputLayout_hintTextAppearance};
        she.a(context2, attributeSet, i, i2);
        she.b(context2, attributeSet, iArr, i, i2, iArr2);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i, i2);
        ydc ydcVar = new ydc(context2, typedArrayObtainStyledAttributes);
        hpd hpdVar = new hpd(this, ydcVar);
        this.b = hpdVar;
        this.U0 = typedArrayObtainStyledAttributes.getBoolean(xvb.TextInputLayout_hintEnabled, true);
        setHint(typedArrayObtainStyledAttributes.getText(xvb.TextInputLayout_android_hint));
        this.M1 = typedArrayObtainStyledAttributes.getBoolean(xvb.TextInputLayout_hintAnimationEnabled, true);
        this.L1 = typedArrayObtainStyledAttributes.getBoolean(xvb.TextInputLayout_expandedHintEnabled, true);
        if (typedArrayObtainStyledAttributes.hasValue(xvb.TextInputLayout_android_minEms)) {
            setMinEms(typedArrayObtainStyledAttributes.getInt(xvb.TextInputLayout_android_minEms, -1));
        } else if (typedArrayObtainStyledAttributes.hasValue(xvb.TextInputLayout_android_minWidth)) {
            setMinWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.TextInputLayout_android_minWidth, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(xvb.TextInputLayout_android_maxEms)) {
            setMaxEms(typedArrayObtainStyledAttributes.getInt(xvb.TextInputLayout_android_maxEms, -1));
        } else if (typedArrayObtainStyledAttributes.hasValue(xvb.TextInputLayout_android_maxWidth)) {
            setMaxWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.TextInputLayout_android_maxWidth, -1));
        }
        this.d1 = ead.b(context2, attributeSet, i, i2).c();
        this.f1 = context2.getResources().getDimensionPixelOffset(vmb.mtrl_textinput_box_label_cutout_padding);
        this.h1 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(xvb.TextInputLayout_boxCollapsedPaddingTop, 0);
        this.j1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.TextInputLayout_boxStrokeWidth, context2.getResources().getDimensionPixelSize(vmb.mtrl_textinput_box_stroke_width_default));
        this.k1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.TextInputLayout_boxStrokeWidthFocused, context2.getResources().getDimensionPixelSize(vmb.mtrl_textinput_box_stroke_width_focused));
        this.i1 = this.j1;
        float dimension = typedArrayObtainStyledAttributes.getDimension(xvb.TextInputLayout_boxCornerRadiusTopStart, -1.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(xvb.TextInputLayout_boxCornerRadiusTopEnd, -1.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(xvb.TextInputLayout_boxCornerRadiusBottomEnd, -1.0f);
        float dimension4 = typedArrayObtainStyledAttributes.getDimension(xvb.TextInputLayout_boxCornerRadiusBottomStart, -1.0f);
        buf bufVarE = this.d1.e();
        if (dimension >= 0.0f) {
            bufVarE.e = new a0(dimension);
        }
        if (dimension2 >= 0.0f) {
            bufVarE.f = new a0(dimension2);
        }
        if (dimension3 >= 0.0f) {
            bufVarE.g = new a0(dimension3);
        }
        if (dimension4 >= 0.0f) {
            bufVarE.h = new a0(dimension4);
        }
        this.d1 = bufVarE.c();
        ColorStateList colorStateListH = wx3.h(context2, ydcVar, xvb.TextInputLayout_boxBackgroundColor);
        if (colorStateListH != null) {
            int defaultColor = colorStateListH.getDefaultColor();
            this.D1 = defaultColor;
            this.m1 = defaultColor;
            if (colorStateListH.isStateful()) {
                this.E1 = colorStateListH.getColorForState(new int[]{-16842910}, -1);
                this.F1 = colorStateListH.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.G1 = colorStateListH.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.F1 = this.D1;
                ColorStateList colorStateListR = d8.r(context2, hmb.mtrl_filled_background_color);
                this.E1 = colorStateListR.getColorForState(new int[]{-16842910}, -1);
                this.G1 = colorStateListR.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.m1 = 0;
            this.D1 = 0;
            this.E1 = 0;
            this.F1 = 0;
            this.G1 = 0;
        }
        if (typedArrayObtainStyledAttributes.hasValue(xvb.TextInputLayout_android_textColorHint)) {
            ColorStateList colorStateListW = ydcVar.w(xvb.TextInputLayout_android_textColorHint);
            this.y1 = colorStateListW;
            this.x1 = colorStateListW;
        }
        ColorStateList colorStateListH2 = wx3.h(context2, ydcVar, xvb.TextInputLayout_boxStrokeColor);
        this.B1 = typedArrayObtainStyledAttributes.getColor(xvb.TextInputLayout_boxStrokeColor, 0);
        this.z1 = hq3.a(context2, hmb.mtrl_textinput_default_box_stroke_color);
        this.H1 = hq3.a(context2, hmb.mtrl_textinput_disabled_color);
        this.A1 = hq3.a(context2, hmb.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListH2 != null) {
            setBoxStrokeColorStateList(colorStateListH2);
        }
        if (typedArrayObtainStyledAttributes.hasValue(xvb.TextInputLayout_boxStrokeErrorColor)) {
            setBoxStrokeErrorColor(wx3.h(context2, ydcVar, xvb.TextInputLayout_boxStrokeErrorColor));
        }
        if (typedArrayObtainStyledAttributes.getResourceId(xvb.TextInputLayout_hintTextAppearance, -1) != -1) {
            setHintTextAppearance(typedArrayObtainStyledAttributes.getResourceId(xvb.TextInputLayout_hintTextAppearance, 0));
        }
        this.S0 = ydcVar.w(xvb.TextInputLayout_cursorColor);
        this.T0 = ydcVar.w(xvb.TextInputLayout_cursorErrorColor);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(xvb.TextInputLayout_errorTextAppearance, 0);
        CharSequence text = typedArrayObtainStyledAttributes.getText(xvb.TextInputLayout_errorContentDescription);
        int i3 = typedArrayObtainStyledAttributes.getInt(xvb.TextInputLayout_errorAccessibilityLiveRegion, 1);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(xvb.TextInputLayout_errorEnabled, false);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(xvb.TextInputLayout_helperTextTextAppearance, 0);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(xvb.TextInputLayout_helperTextEnabled, false);
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(xvb.TextInputLayout_helperText);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(xvb.TextInputLayout_placeholderTextAppearance, 0);
        CharSequence text3 = typedArrayObtainStyledAttributes.getText(xvb.TextInputLayout_placeholderText);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(xvb.TextInputLayout_counterEnabled, false);
        setCounterMaxLength(typedArrayObtainStyledAttributes.getInt(xvb.TextInputLayout_counterMaxLength, -1));
        this.I0 = typedArrayObtainStyledAttributes.getResourceId(xvb.TextInputLayout_counterTextAppearance, 0);
        this.H0 = typedArrayObtainStyledAttributes.getResourceId(xvb.TextInputLayout_counterOverflowTextAppearance, 0);
        setBoxBackgroundMode(typedArrayObtainStyledAttributes.getInt(xvb.TextInputLayout_boxBackgroundMode, 0));
        setErrorContentDescription(text);
        setErrorAccessibilityLiveRegion(i3);
        setCounterOverflowTextAppearance(this.H0);
        setHelperTextTextAppearance(resourceId2);
        setErrorTextAppearance(resourceId);
        setCounterTextAppearance(this.I0);
        setPlaceholderText(text3);
        setPlaceholderTextAppearance(resourceId3);
        if (typedArrayObtainStyledAttributes.hasValue(xvb.TextInputLayout_errorTextColor)) {
            setErrorTextColor(ydcVar.w(xvb.TextInputLayout_errorTextColor));
        }
        if (typedArrayObtainStyledAttributes.hasValue(xvb.TextInputLayout_helperTextTextColor)) {
            setHelperTextColor(ydcVar.w(xvb.TextInputLayout_helperTextTextColor));
        }
        if (typedArrayObtainStyledAttributes.hasValue(xvb.TextInputLayout_hintTextColor)) {
            setHintTextColor(ydcVar.w(xvb.TextInputLayout_hintTextColor));
        }
        if (typedArrayObtainStyledAttributes.hasValue(xvb.TextInputLayout_counterTextColor)) {
            setCounterTextColor(ydcVar.w(xvb.TextInputLayout_counterTextColor));
        }
        if (typedArrayObtainStyledAttributes.hasValue(xvb.TextInputLayout_counterOverflowTextColor)) {
            setCounterOverflowTextColor(ydcVar.w(xvb.TextInputLayout_counterOverflowTextColor));
        }
        if (typedArrayObtainStyledAttributes.hasValue(xvb.TextInputLayout_placeholderTextColor)) {
            setPlaceholderTextColor(ydcVar.w(xvb.TextInputLayout_placeholderTextColor));
        }
        gy4 gy4Var = new gy4(this, ydcVar);
        this.c = gy4Var;
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(xvb.TextInputLayout_android_enabled, true);
        ydcVar.E();
        WeakHashMap weakHashMap = eaf.a;
        setImportantForAccessibility(2);
        w9f.m(this, 1);
        frameLayout.addView(hpdVar);
        frameLayout.addView(gy4Var);
        addView(frameLayout);
        setEnabled(z4);
        setHelperTextEnabled(z2);
        setErrorEnabled(z);
        setCounterEnabled(z3);
        setHelperText(text2);
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.o;
        if (!(editText instanceof AutoCompleteTextView) || bm3.t(editText)) {
            return this.X0;
        }
        int iR = vx3.r(this.o, wlb.colorControlHighlight);
        int i = this.g1;
        int[][] iArr = S1;
        if (i != 2) {
            if (i != 1) {
                return null;
            }
            lw7 lw7Var = this.X0;
            int i2 = this.m1;
            return new RippleDrawable(new ColorStateList(iArr, new int[]{vx3.C(iR, 0.1f, i2), i2}), lw7Var, lw7Var);
        }
        Context context = getContext();
        lw7 lw7Var2 = this.X0;
        int iQ = vx3.q(wlb.colorSurface, context, "TextInputLayout");
        lw7 lw7Var3 = new lw7(lw7Var2.a.a);
        int iC = vx3.C(iR, 0.1f, iQ);
        lw7Var3.l(new ColorStateList(iArr, new int[]{iC, 0}));
        lw7Var3.setTint(iQ);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iC, iQ});
        lw7 lw7Var4 = new lw7(lw7Var2.a.a);
        lw7Var4.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, lw7Var3, lw7Var4), lw7Var2});
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.Z0 == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.Z0 = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.Z0.addState(new int[0], f(false));
        }
        return this.Z0;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.Y0 == null) {
            this.Y0 = f(true);
        }
        return this.Y0;
    }

    public static void k(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                k((ViewGroup) childAt, z);
            }
        }
    }

    private void setEditText(EditText editText) throws Resources.NotFoundException {
        if (this.o != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3) {
            boolean z = editText instanceof TextInputEditText;
        }
        this.o = editText;
        int i = this.x0;
        if (i != -1) {
            setMinEms(i);
        } else {
            setMinWidth(this.z0);
        }
        int i2 = this.y0;
        if (i2 != -1) {
            setMaxEms(i2);
        } else {
            setMaxWidth(this.A0);
        }
        this.a1 = false;
        i();
        setTextInputAccessibilityDelegate(new rfe(this));
        Typeface typeface = this.o.getTypeface();
        j23 j23Var = this.K1;
        boolean zM = j23Var.m(typeface);
        boolean zO = j23Var.o(typeface);
        if (zM || zO) {
            j23Var.i(false);
        }
        float textSize = this.o.getTextSize();
        if (j23Var.l != textSize) {
            j23Var.l = textSize;
            j23Var.i(false);
        }
        float letterSpacing = this.o.getLetterSpacing();
        if (j23Var.g0 != letterSpacing) {
            j23Var.g0 = letterSpacing;
            j23Var.i(false);
        }
        int gravity = this.o.getGravity();
        j23Var.l((gravity & (-113)) | 48);
        if (j23Var.j != gravity) {
            j23Var.j = gravity;
            j23Var.i(false);
        }
        WeakHashMap weakHashMap = eaf.a;
        this.I1 = editText.getMinimumHeight();
        this.o.addTextChangedListener(new qfe(this, editText));
        if (this.x1 == null) {
            this.x1 = this.o.getHintTextColors();
        }
        if (this.U0) {
            if (TextUtils.isEmpty(this.V0)) {
                CharSequence hint = this.o.getHint();
                this.w0 = hint;
                setHint(hint);
                this.o.setHint((CharSequence) null);
            }
            this.W0 = true;
        }
        p();
        if (this.G0 != null) {
            n(this.o.getText());
        }
        r();
        this.B0.b();
        this.b.bringToFront();
        gy4 gy4Var = this.c;
        gy4Var.bringToFront();
        Iterator it = this.t1.iterator();
        while (it.hasNext()) {
            ((fy4) it.next()).a(this);
        }
        gy4Var.m();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        u(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.V0)) {
            return;
        }
        this.V0 = charSequence;
        j23 j23Var = this.K1;
        if (charSequence == null || !TextUtils.equals(j23Var.G, charSequence)) {
            j23Var.G = charSequence;
            j23Var.H = null;
            Bitmap bitmap = j23Var.K;
            if (bitmap != null) {
                bitmap.recycle();
                j23Var.K = null;
            }
            j23Var.i(false);
        }
        if (this.J1) {
            return;
        }
        j();
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.K0 == z) {
            return;
        }
        if (z) {
            AppCompatTextView appCompatTextView = this.L0;
            if (appCompatTextView != null) {
                this.a.addView(appCompatTextView);
                this.L0.setVisibility(0);
            }
        } else {
            AppCompatTextView appCompatTextView2 = this.L0;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setVisibility(8);
            }
            this.L0 = null;
        }
        this.K0 = z;
    }

    public final void a(float f) {
        j23 j23Var = this.K1;
        if (j23Var.b == f) {
            return;
        }
        if (this.N1 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.N1 = valueAnimator;
            valueAnimator.setInterpolator(ct0.I(getContext(), wlb.motionEasingEmphasizedInterpolator, og.b));
            this.N1.setDuration(ct0.H(wlb.motionDurationMedium4, 167, getContext()));
            this.N1.addUpdateListener(new ti0(8, this));
        }
        this.N1.setFloatValues(j23Var.b, f);
        this.N1.start();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) throws Resources.NotFoundException {
        if (!(view instanceof EditText)) {
            super.addView(view, i, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.a;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        t();
        setEditText((EditText) view);
    }

    public final void b() {
        int i;
        int i2;
        lw7 lw7Var = this.X0;
        if (lw7Var == null) {
            return;
        }
        ead eadVar = lw7Var.a.a;
        ead eadVar2 = this.d1;
        if (eadVar != eadVar2) {
            lw7Var.setShapeAppearanceModel(eadVar2);
        }
        if (this.g1 == 2 && (i = this.i1) > -1 && (i2 = this.l1) != 0) {
            lw7 lw7Var2 = this.X0;
            lw7Var2.a.k = i;
            lw7Var2.invalidateSelf();
            lw7Var2.n(ColorStateList.valueOf(i2));
        }
        int iF = this.m1;
        if (this.g1 == 1) {
            iF = j33.f(this.m1, vx3.p(wlb.colorSurface, 0, getContext()));
        }
        this.m1 = iF;
        this.X0.l(ColorStateList.valueOf(iF));
        lw7 lw7Var3 = this.b1;
        if (lw7Var3 != null && this.c1 != null) {
            if (this.i1 > -1 && this.l1 != 0) {
                lw7Var3.l(this.o.isFocused() ? ColorStateList.valueOf(this.z1) : ColorStateList.valueOf(this.l1));
                this.c1.l(ColorStateList.valueOf(this.l1));
            }
            invalidate();
        }
        s();
    }

    public final int c() {
        float fE;
        if (!this.U0) {
            return 0;
        }
        int i = this.g1;
        j23 j23Var = this.K1;
        if (i == 0) {
            fE = j23Var.e();
        } else {
            if (i != 2) {
                return 0;
            }
            fE = j23Var.e() / 2.0f;
        }
        return (int) fE;
    }

    public final p75 d() {
        p75 p75Var = new p75();
        p75Var.c = ct0.H(wlb.motionDurationShort2, 87, getContext());
        p75Var.o = ct0.I(getContext(), wlb.motionEasingLinearInterpolator, og.a);
        return p75Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText = this.o;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.w0 != null) {
            boolean z = this.W0;
            this.W0 = false;
            CharSequence hint = editText.getHint();
            this.o.setHint(this.w0);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
                return;
            } finally {
                this.o.setHint(hint);
                this.W0 = z;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i);
        onProvideAutofillVirtualStructure(viewStructure, i);
        FrameLayout frameLayout = this.a;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i2 = 0; i2 < frameLayout.getChildCount(); i2++) {
            View childAt = frameLayout.getChildAt(i2);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i2);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i);
            if (childAt == this.o) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.P1 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.P1 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        lw7 lw7Var;
        super.draw(canvas);
        boolean z = this.U0;
        j23 j23Var = this.K1;
        if (z) {
            j23Var.d(canvas);
        }
        if (this.c1 == null || (lw7Var = this.b1) == null) {
            return;
        }
        lw7Var.draw(canvas);
        if (this.o.isFocused()) {
            Rect bounds = this.c1.getBounds();
            Rect bounds2 = this.b1.getBounds();
            float f = j23Var.b;
            int iCenterX = bounds2.centerX();
            bounds.left = og.c(iCenterX, f, bounds2.left);
            bounds.right = og.c(iCenterX, f, bounds2.right);
            this.c1.draw(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void drawableStateChanged() throws android.content.res.Resources.NotFoundException {
        /*
            r4 = this;
            boolean r0 = r4.O1
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r4.O1 = r0
            super.drawableStateChanged()
            int[] r1 = r4.getDrawableState()
            r2 = 0
            j23 r3 = r4.K1
            if (r3 == 0) goto L2f
            r3.R = r1
            android.content.res.ColorStateList r1 = r3.o
            if (r1 == 0) goto L20
            boolean r1 = r1.isStateful()
            if (r1 != 0) goto L2a
        L20:
            android.content.res.ColorStateList r1 = r3.n
            if (r1 == 0) goto L2f
            boolean r1 = r1.isStateful()
            if (r1 == 0) goto L2f
        L2a:
            r3.i(r2)
            r1 = r0
            goto L30
        L2f:
            r1 = r2
        L30:
            android.widget.EditText r3 = r4.o
            if (r3 == 0) goto L47
            java.util.WeakHashMap r3 = defpackage.eaf.a
            boolean r3 = r4.isLaidOut()
            if (r3 == 0) goto L43
            boolean r3 = r4.isEnabled()
            if (r3 == 0) goto L43
            goto L44
        L43:
            r0 = r2
        L44:
            r4.u(r0, r2)
        L47:
            r4.r()
            r4.x()
            if (r1 == 0) goto L52
            r4.invalidate()
        L52:
            r4.O1 = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.drawableStateChanged():void");
    }

    public final boolean e() {
        return this.U0 && !TextUtils.isEmpty(this.V0) && (this.X0 instanceof ux3);
    }

    public final lw7 f(boolean z) throws Resources.NotFoundException {
        int i = 0;
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(vmb.mtrl_shape_corner_size_small_component);
        float f = z ? dimensionPixelOffset : 0.0f;
        EditText editText = this.o;
        float popupElevation = editText instanceof qv7 ? ((qv7) editText).getPopupElevation() : getResources().getDimensionPixelOffset(vmb.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(vmb.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        kgc kgcVar = new kgc();
        kgc kgcVar2 = new kgc();
        kgc kgcVar3 = new kgc();
        kgc kgcVar4 = new kgc();
        qr4 qr4Var = new qr4(i);
        qr4 qr4Var2 = new qr4(i);
        qr4 qr4Var3 = new qr4(i);
        qr4 qr4Var4 = new qr4(i);
        a0 a0Var = new a0(f);
        a0 a0Var2 = new a0(f);
        a0 a0Var3 = new a0(dimensionPixelOffset);
        a0 a0Var4 = new a0(dimensionPixelOffset);
        ead eadVar = new ead();
        eadVar.a = kgcVar;
        eadVar.b = kgcVar2;
        eadVar.c = kgcVar3;
        eadVar.d = kgcVar4;
        eadVar.e = a0Var;
        eadVar.f = a0Var2;
        eadVar.g = a0Var4;
        eadVar.h = a0Var3;
        eadVar.i = qr4Var;
        eadVar.j = qr4Var2;
        eadVar.k = qr4Var3;
        eadVar.l = qr4Var4;
        EditText editText2 = this.o;
        ColorStateList dropDownBackgroundTintList = editText2 instanceof qv7 ? ((qv7) editText2).getDropDownBackgroundTintList() : null;
        Context context = getContext();
        if (dropDownBackgroundTintList == null) {
            Paint paint = lw7.M0;
            dropDownBackgroundTintList = ColorStateList.valueOf(vx3.q(wlb.colorSurface, context, lw7.class.getSimpleName()));
        }
        lw7 lw7Var = new lw7();
        lw7Var.j(context);
        lw7Var.l(dropDownBackgroundTintList);
        lw7Var.k(popupElevation);
        lw7Var.setShapeAppearanceModel(eadVar);
        kw7 kw7Var = lw7Var.a;
        if (kw7Var.h == null) {
            kw7Var.h = new Rect();
        }
        lw7Var.a.h.set(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        lw7Var.invalidateSelf();
        return lw7Var;
    }

    public final int g(int i, boolean z) {
        return ((z || getPrefixText() == null) ? (!z || getSuffixText() == null) ? this.o.getCompoundPaddingLeft() : this.c.c() : this.b.a()) + i;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.o;
        if (editText == null) {
            return super.getBaseline();
        }
        return c() + getPaddingTop() + editText.getBaseline();
    }

    public lw7 getBoxBackground() {
        int i = this.g1;
        if (i == 1 || i == 2) {
            return this.X0;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.m1;
    }

    public int getBoxBackgroundMode() {
        return this.g1;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.h1;
    }

    public float getBoxCornerRadiusBottomEnd() {
        boolean z = gwf.z(this);
        RectF rectF = this.p1;
        return z ? this.d1.h.a(rectF) : this.d1.g.a(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        boolean z = gwf.z(this);
        RectF rectF = this.p1;
        return z ? this.d1.g.a(rectF) : this.d1.h.a(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        boolean z = gwf.z(this);
        RectF rectF = this.p1;
        return z ? this.d1.e.a(rectF) : this.d1.f.a(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        boolean z = gwf.z(this);
        RectF rectF = this.p1;
        return z ? this.d1.f.a(rectF) : this.d1.e.a(rectF);
    }

    public int getBoxStrokeColor() {
        return this.B1;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.C1;
    }

    public int getBoxStrokeWidth() {
        return this.j1;
    }

    public int getBoxStrokeWidthFocused() {
        return this.k1;
    }

    public int getCounterMaxLength() {
        return this.D0;
    }

    public CharSequence getCounterOverflowDescription() {
        AppCompatTextView appCompatTextView;
        if (this.C0 && this.E0 && (appCompatTextView = this.G0) != null) {
            return appCompatTextView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.R0;
    }

    public ColorStateList getCounterTextColor() {
        return this.Q0;
    }

    public ColorStateList getCursorColor() {
        return this.S0;
    }

    public ColorStateList getCursorErrorColor() {
        return this.T0;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.x1;
    }

    public EditText getEditText() {
        return this.o;
    }

    public CharSequence getEndIconContentDescription() {
        return this.c.y0.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.c.y0.getDrawable();
    }

    public int getEndIconMinSize() {
        return this.c.E0;
    }

    public int getEndIconMode() {
        return this.c.A0;
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.c.F0;
    }

    public CheckableImageButton getEndIconView() {
        return this.c.y0;
    }

    public CharSequence getError() {
        xv6 xv6Var = this.B0;
        if (xv6Var.q) {
            return xv6Var.p;
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.B0.t;
    }

    public CharSequence getErrorContentDescription() {
        return this.B0.s;
    }

    public int getErrorCurrentTextColors() {
        AppCompatTextView appCompatTextView = this.B0.r;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    public Drawable getErrorIconDrawable() {
        return this.c.c.getDrawable();
    }

    public CharSequence getHelperText() {
        xv6 xv6Var = this.B0;
        if (xv6Var.x) {
            return xv6Var.w;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        AppCompatTextView appCompatTextView = this.B0.y;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.U0) {
            return this.V0;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.K1.e();
    }

    public final int getHintCurrentCollapsedTextColor() {
        j23 j23Var = this.K1;
        return j23Var.f(j23Var.o);
    }

    public ColorStateList getHintTextColor() {
        return this.y1;
    }

    public sfe getLengthCounter() {
        return this.F0;
    }

    public int getMaxEms() {
        return this.y0;
    }

    public int getMaxWidth() {
        return this.A0;
    }

    public int getMinEms() {
        return this.x0;
    }

    public int getMinWidth() {
        return this.z0;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.c.y0.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.c.y0.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.K0) {
            return this.J0;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.N0;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.M0;
    }

    public CharSequence getPrefixText() {
        return this.b.c;
    }

    public ColorStateList getPrefixTextColor() {
        return this.b.b.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.b.b;
    }

    public ead getShapeAppearanceModel() {
        return this.d1;
    }

    public CharSequence getStartIconContentDescription() {
        return this.b.o.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.b.o.getDrawable();
    }

    public int getStartIconMinSize() {
        return this.b.y0;
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.b.z0;
    }

    public CharSequence getSuffixText() {
        return this.c.H0;
    }

    public ColorStateList getSuffixTextColor() {
        return this.c.I0.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.c.I0;
    }

    public Typeface getTypeface() {
        return this.q1;
    }

    public final int h(int i, boolean z) {
        return i - ((z || getSuffixText() == null) ? (!z || getPrefixText() == null) ? this.o.getCompoundPaddingRight() : this.b.a() : this.c.c());
    }

    public final void i() throws Resources.NotFoundException {
        int i = this.g1;
        if (i == 0) {
            this.X0 = null;
            this.b1 = null;
            this.c1 = null;
        } else if (i == 1) {
            this.X0 = new lw7(this.d1);
            this.b1 = new lw7();
            this.c1 = new lw7();
        } else {
            if (i != 2) {
                throw new IllegalArgumentException(wn6.j(new StringBuilder(), this.g1, " is illegal; only @BoxBackgroundMode constants are supported."));
            }
            if (!this.U0 || (this.X0 instanceof ux3)) {
                this.X0 = new lw7(this.d1);
            } else {
                ead eadVar = this.d1;
                int i2 = ux3.O0;
                if (eadVar == null) {
                    eadVar = new ead();
                }
                this.X0 = new ux3(new tx3(eadVar, new RectF()));
            }
            this.b1 = null;
            this.c1 = null;
        }
        s();
        x();
        if (this.g1 == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.h1 = getResources().getDimensionPixelSize(vmb.material_font_2_0_box_collapsed_padding_top);
            } else if (wx3.u(getContext())) {
                this.h1 = getResources().getDimensionPixelSize(vmb.material_font_1_3_box_collapsed_padding_top);
            }
        }
        if (this.o != null && this.g1 == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                EditText editText = this.o;
                WeakHashMap weakHashMap = eaf.a;
                editText.setPaddingRelative(editText.getPaddingStart(), getResources().getDimensionPixelSize(vmb.material_filled_edittext_font_2_0_padding_top), this.o.getPaddingEnd(), getResources().getDimensionPixelSize(vmb.material_filled_edittext_font_2_0_padding_bottom));
            } else if (wx3.u(getContext())) {
                EditText editText2 = this.o;
                WeakHashMap weakHashMap2 = eaf.a;
                editText2.setPaddingRelative(editText2.getPaddingStart(), getResources().getDimensionPixelSize(vmb.material_filled_edittext_font_1_3_padding_top), this.o.getPaddingEnd(), getResources().getDimensionPixelSize(vmb.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
        if (this.g1 != 0) {
            t();
        }
        EditText editText3 = this.o;
        if (editText3 instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText3;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i3 = this.g1;
                if (i3 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i3 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j() {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.j():void");
    }

    public final void l(TextView textView, int i) {
        try {
            textView.setTextAppearance(i);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        textView.setTextAppearance(kvb.TextAppearance_AppCompat_Caption);
        textView.setTextColor(hq3.a(getContext(), hmb.design_error));
    }

    public final boolean m() {
        xv6 xv6Var = this.B0;
        return (xv6Var.o != 1 || xv6Var.r == null || TextUtils.isEmpty(xv6Var.p)) ? false : true;
    }

    public final void n(Editable editable) throws Resources.NotFoundException {
        ((kce) this.F0).getClass();
        int length = editable != null ? editable.length() : 0;
        boolean z = this.E0;
        int i = this.D0;
        String string = null;
        if (i == -1) {
            this.G0.setText(String.valueOf(length));
            this.G0.setContentDescription(null);
            this.E0 = false;
        } else {
            this.E0 = length > i;
            Context context = getContext();
            this.G0.setContentDescription(context.getString(this.E0 ? wsb.character_counter_overflowed_content_description : wsb.character_counter_content_description, Integer.valueOf(length), Integer.valueOf(this.D0)));
            if (z != this.E0) {
                o();
            }
            ok0 ok0VarC = ok0.c();
            AppCompatTextView appCompatTextView = this.G0;
            String string2 = getContext().getString(wsb.character_counter_pattern, Integer.valueOf(length), Integer.valueOf(this.D0));
            if (string2 == null) {
                ok0VarC.getClass();
            } else {
                string = ok0VarC.d(string2, ok0VarC.c).toString();
            }
            appCompatTextView.setText(string);
        }
        if (this.o == null || z == this.E0) {
            return;
        }
        u(false, false);
        x();
        r();
    }

    public final void o() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        AppCompatTextView appCompatTextView = this.G0;
        if (appCompatTextView != null) {
            l(appCompatTextView, this.E0 ? this.H0 : this.I0);
            if (!this.E0 && (colorStateList2 = this.Q0) != null) {
                this.G0.setTextColor(colorStateList2);
            }
            if (!this.E0 || (colorStateList = this.R0) == null) {
                return;
            }
            this.G0.setTextColor(colorStateList);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.K1.h(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int iMax;
        gy4 gy4Var = this.c;
        gy4Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean z = false;
        this.Q1 = false;
        if (this.o != null && this.o.getMeasuredHeight() < (iMax = Math.max(gy4Var.getMeasuredHeight(), this.b.getMeasuredHeight()))) {
            this.o.setMinimumHeight(iMax);
            z = true;
        }
        boolean zQ = q();
        if (z || zQ) {
            this.o.post(new pfe(0, this));
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.o;
        if (editText != null) {
            ThreadLocal threadLocal = ue4.a;
            int width = editText.getWidth();
            int height = editText.getHeight();
            Rect rect = this.n1;
            rect.set(0, 0, width, height);
            ue4.b(this, editText, rect);
            lw7 lw7Var = this.b1;
            if (lw7Var != null) {
                int i5 = rect.bottom;
                lw7Var.setBounds(rect.left, i5 - this.j1, rect.right, i5);
            }
            lw7 lw7Var2 = this.c1;
            if (lw7Var2 != null) {
                int i6 = rect.bottom;
                lw7Var2.setBounds(rect.left, i6 - this.k1, rect.right, i6);
            }
            if (this.U0) {
                float textSize = this.o.getTextSize();
                j23 j23Var = this.K1;
                if (j23Var.l != textSize) {
                    j23Var.l = textSize;
                    j23Var.i(false);
                }
                int gravity = this.o.getGravity();
                j23Var.l((gravity & (-113)) | 48);
                if (j23Var.j != gravity) {
                    j23Var.j = gravity;
                    j23Var.i(false);
                }
                if (this.o == null) {
                    throw new IllegalStateException();
                }
                boolean z2 = gwf.z(this);
                int i7 = rect.bottom;
                Rect rect2 = this.o1;
                rect2.bottom = i7;
                int i8 = this.g1;
                if (i8 == 1) {
                    rect2.left = g(rect.left, z2);
                    rect2.top = rect.top + this.h1;
                    rect2.right = h(rect.right, z2);
                } else if (i8 != 2) {
                    rect2.left = g(rect.left, z2);
                    rect2.top = getPaddingTop();
                    rect2.right = h(rect.right, z2);
                } else {
                    rect2.left = this.o.getPaddingLeft() + rect.left;
                    rect2.top = rect.top - c();
                    rect2.right = rect.right - this.o.getPaddingRight();
                }
                int i9 = rect2.left;
                int i10 = rect2.top;
                int i11 = rect2.right;
                int i12 = rect2.bottom;
                Rect rect3 = j23Var.h;
                if (rect3.left != i9 || rect3.top != i10 || rect3.right != i11 || rect3.bottom != i12) {
                    rect3.set(i9, i10, i11, i12);
                    j23Var.S = true;
                }
                if (this.o == null) {
                    throw new IllegalStateException();
                }
                TextPaint textPaint = j23Var.U;
                textPaint.setTextSize(j23Var.l);
                textPaint.setTypeface(j23Var.z);
                textPaint.setLetterSpacing(j23Var.g0);
                float f = -textPaint.ascent();
                rect2.left = this.o.getCompoundPaddingLeft() + rect.left;
                rect2.top = (this.g1 != 1 || this.o.getMinLines() > 1) ? rect.top + this.o.getCompoundPaddingTop() : (int) (rect.centerY() - (f / 2.0f));
                rect2.right = rect.right - this.o.getCompoundPaddingRight();
                int compoundPaddingBottom = (this.g1 != 1 || this.o.getMinLines() > 1) ? rect.bottom - this.o.getCompoundPaddingBottom() : (int) (rect2.top + f);
                rect2.bottom = compoundPaddingBottom;
                int i13 = rect2.left;
                int i14 = rect2.top;
                int i15 = rect2.right;
                Rect rect4 = j23Var.g;
                if (rect4.left != i13 || rect4.top != i14 || rect4.right != i15 || rect4.bottom != compoundPaddingBottom) {
                    rect4.set(i13, i14, i15, compoundPaddingBottom);
                    j23Var.S = true;
                }
                j23Var.i(false);
                if (!e() || this.J1) {
                    return;
                }
                j();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        EditText editText;
        super.onMeasure(i, i2);
        boolean z = this.Q1;
        gy4 gy4Var = this.c;
        if (!z) {
            gy4Var.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.Q1 = true;
        }
        if (this.L0 != null && (editText = this.o) != null) {
            this.L0.setGravity(editText.getGravity());
            this.L0.setPadding(this.o.getCompoundPaddingLeft(), this.o.getCompoundPaddingTop(), this.o.getCompoundPaddingRight(), this.o.getCompoundPaddingBottom());
        }
        gy4Var.m();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) throws Resources.NotFoundException {
        if (!(parcelable instanceof tfe)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        tfe tfeVar = (tfe) parcelable;
        super.onRestoreInstanceState(tfeVar.a);
        setError(tfeVar.c);
        if (tfeVar.o) {
            post(new lde(2, this));
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        boolean z = i == 1;
        if (z != this.e1) {
            du3 du3Var = this.d1.e;
            RectF rectF = this.p1;
            float fA = du3Var.a(rectF);
            float fA2 = this.d1.f.a(rectF);
            float fA3 = this.d1.h.a(rectF);
            float fA4 = this.d1.g.a(rectF);
            ead eadVar = this.d1;
            udd uddVar = eadVar.a;
            udd uddVar2 = eadVar.b;
            udd uddVar3 = eadVar.d;
            udd uddVar4 = eadVar.c;
            qr4 qr4Var = new qr4(0);
            qr4 qr4Var2 = new qr4(0);
            qr4 qr4Var3 = new qr4(0);
            qr4 qr4Var4 = new qr4(0);
            buf.d(uddVar2);
            buf.d(uddVar);
            buf.d(uddVar4);
            buf.d(uddVar3);
            a0 a0Var = new a0(fA2);
            a0 a0Var2 = new a0(fA);
            a0 a0Var3 = new a0(fA4);
            a0 a0Var4 = new a0(fA3);
            ead eadVar2 = new ead();
            eadVar2.a = uddVar2;
            eadVar2.b = uddVar;
            eadVar2.c = uddVar3;
            eadVar2.d = uddVar4;
            eadVar2.e = a0Var;
            eadVar2.f = a0Var2;
            eadVar2.g = a0Var4;
            eadVar2.h = a0Var3;
            eadVar2.i = qr4Var;
            eadVar2.j = qr4Var2;
            eadVar2.k = qr4Var3;
            eadVar2.l = qr4Var4;
            this.e1 = z;
            setShapeAppearanceModel(eadVar2);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        tfe tfeVar = new tfe(super.onSaveInstanceState());
        if (m()) {
            tfeVar.c = getError();
        }
        gy4 gy4Var = this.c;
        tfeVar.o = gy4Var.A0 != 0 && gy4Var.y0.o;
        return tfeVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p() throws android.content.res.Resources.NotFoundException {
        /*
            r4 = this;
            android.content.res.ColorStateList r0 = r4.S0
            if (r0 == 0) goto L5
            goto L25
        L5:
            android.content.Context r0 = r4.getContext()
            int r1 = defpackage.wlb.colorControlActivated
            android.util.TypedValue r1 = defpackage.bm3.D(r0, r1)
            r2 = 0
            if (r1 != 0) goto L14
        L12:
            r0 = r2
            goto L25
        L14:
            int r3 = r1.resourceId
            if (r3 == 0) goto L1d
            android.content.res.ColorStateList r0 = defpackage.d8.r(r0, r3)
            goto L25
        L1d:
            int r0 = r1.data
            if (r0 == 0) goto L12
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
        L25:
            android.widget.EditText r1 = r4.o
            if (r1 == 0) goto L50
            android.graphics.drawable.Drawable r1 = r1.getTextCursorDrawable()
            if (r1 != 0) goto L30
            goto L50
        L30:
            android.widget.EditText r1 = r4.o
            android.graphics.drawable.Drawable r1 = r1.getTextCursorDrawable()
            android.graphics.drawable.Drawable r1 = r1.mutate()
            boolean r2 = r4.m()
            if (r2 != 0) goto L48
            androidx.appcompat.widget.AppCompatTextView r2 = r4.G0
            if (r2 == 0) goto L4d
            boolean r2 = r4.E0
            if (r2 == 0) goto L4d
        L48:
            android.content.res.ColorStateList r4 = r4.T0
            if (r4 == 0) goto L4d
            r0 = r4
        L4d:
            defpackage.um4.h(r1, r0)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.p():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean q() {
        /*
            Method dump skipped, instructions count: 307
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.q():boolean");
    }

    public final void r() {
        Drawable background;
        AppCompatTextView appCompatTextView;
        EditText editText = this.o;
        if (editText == null || this.g1 != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        int[] iArr = bn4.a;
        Drawable drawableMutate = background.mutate();
        if (m()) {
            drawableMutate.setColorFilter(gn.c(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.E0 && (appCompatTextView = this.G0) != null) {
            drawableMutate.setColorFilter(gn.c(appCompatTextView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            drawableMutate.clearColorFilter();
            this.o.refreshDrawableState();
        }
    }

    public final void s() {
        EditText editText = this.o;
        if (editText == null || this.X0 == null) {
            return;
        }
        if ((this.a1 || editText.getBackground() == null) && this.g1 != 0) {
            Drawable editTextBoxBackground = getEditTextBoxBackground();
            EditText editText2 = this.o;
            WeakHashMap weakHashMap = eaf.a;
            editText2.setBackground(editTextBoxBackground);
            this.a1 = true;
        }
    }

    public void setBoxBackgroundColor(int i) {
        if (this.m1 != i) {
            this.m1 = i;
            this.D1 = i;
            this.F1 = i;
            this.G1 = i;
            b();
        }
    }

    public void setBoxBackgroundColorResource(int i) {
        setBoxBackgroundColor(hq3.a(getContext(), i));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.D1 = defaultColor;
        this.m1 = defaultColor;
        this.E1 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.F1 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.G1 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        b();
    }

    public void setBoxBackgroundMode(int i) throws Resources.NotFoundException {
        if (i == this.g1) {
            return;
        }
        this.g1 = i;
        if (this.o != null) {
            i();
        }
    }

    public void setBoxCollapsedPaddingTop(int i) {
        this.h1 = i;
    }

    public void setBoxCornerFamily(int i) {
        buf bufVarE = this.d1.e();
        du3 du3Var = this.d1.e;
        udd uddVarT = ez3.t(i);
        bufVarE.a = uddVarT;
        buf.d(uddVarT);
        bufVarE.e = du3Var;
        du3 du3Var2 = this.d1.f;
        udd uddVarT2 = ez3.t(i);
        bufVarE.b = uddVarT2;
        buf.d(uddVarT2);
        bufVarE.f = du3Var2;
        du3 du3Var3 = this.d1.h;
        udd uddVarT3 = ez3.t(i);
        bufVarE.d = uddVarT3;
        buf.d(uddVarT3);
        bufVarE.h = du3Var3;
        du3 du3Var4 = this.d1.g;
        udd uddVarT4 = ez3.t(i);
        bufVarE.c = uddVarT4;
        buf.d(uddVarT4);
        bufVarE.g = du3Var4;
        this.d1 = bufVarE.c();
        b();
    }

    public void setBoxStrokeColor(int i) throws Resources.NotFoundException {
        if (this.B1 != i) {
            this.B1 = i;
            x();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) throws Resources.NotFoundException {
        if (colorStateList.isStateful()) {
            this.z1 = colorStateList.getDefaultColor();
            this.H1 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.A1 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.B1 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.B1 != colorStateList.getDefaultColor()) {
            this.B1 = colorStateList.getDefaultColor();
        }
        x();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) throws Resources.NotFoundException {
        if (this.C1 != colorStateList) {
            this.C1 = colorStateList;
            x();
        }
    }

    public void setBoxStrokeWidth(int i) throws Resources.NotFoundException {
        this.j1 = i;
        x();
    }

    public void setBoxStrokeWidthFocused(int i) throws Resources.NotFoundException {
        this.k1 = i;
        x();
    }

    public void setBoxStrokeWidthFocusedResource(int i) throws Resources.NotFoundException {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthResource(int i) throws Resources.NotFoundException {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setCounterEnabled(boolean z) throws Resources.NotFoundException {
        if (this.C0 != z) {
            xv6 xv6Var = this.B0;
            if (z) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null);
                this.G0 = appCompatTextView;
                appCompatTextView.setId(lob.textinput_counter);
                Typeface typeface = this.q1;
                if (typeface != null) {
                    this.G0.setTypeface(typeface);
                }
                this.G0.setMaxLines(1);
                xv6Var.a(this.G0, 2);
                ((ViewGroup.MarginLayoutParams) this.G0.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(vmb.mtrl_textinput_counter_margin_start));
                o();
                if (this.G0 != null) {
                    EditText editText = this.o;
                    n(editText != null ? editText.getText() : null);
                }
            } else {
                xv6Var.g(this.G0, 2);
                this.G0 = null;
            }
            this.C0 = z;
        }
    }

    public void setCounterMaxLength(int i) throws Resources.NotFoundException {
        if (this.D0 != i) {
            if (i > 0) {
                this.D0 = i;
            } else {
                this.D0 = -1;
            }
            if (!this.C0 || this.G0 == null) {
                return;
            }
            EditText editText = this.o;
            n(editText == null ? null : editText.getText());
        }
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.H0 != i) {
            this.H0 = i;
            o();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.R0 != colorStateList) {
            this.R0 = colorStateList;
            o();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.I0 != i) {
            this.I0 = i;
            o();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.Q0 != colorStateList) {
            this.Q0 = colorStateList;
            o();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) throws Resources.NotFoundException {
        if (this.S0 != colorStateList) {
            this.S0 = colorStateList;
            p();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) throws Resources.NotFoundException {
        if (this.T0 != colorStateList) {
            this.T0 = colorStateList;
            if (m() || (this.G0 != null && this.E0)) {
                p();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.x1 = colorStateList;
        this.y1 = colorStateList;
        if (this.o != null) {
            u(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        k(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.c.y0.setActivated(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.c.y0.setCheckable(z);
    }

    public void setEndIconContentDescription(int i) {
        gy4 gy4Var = this.c;
        CharSequence text = i != 0 ? gy4Var.getResources().getText(i) : null;
        CheckableImageButton checkableImageButton = gy4Var.y0;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
    }

    public void setEndIconDrawable(int i) {
        gy4 gy4Var = this.c;
        Drawable drawableN = i != 0 ? am7.n(gy4Var.getContext(), i) : null;
        CheckableImageButton checkableImageButton = gy4Var.y0;
        checkableImageButton.setImageDrawable(drawableN);
        if (drawableN != null) {
            ColorStateList colorStateList = gy4Var.C0;
            PorterDuff.Mode mode = gy4Var.D0;
            TextInputLayout textInputLayout = gy4Var.a;
            n06.b(textInputLayout, checkableImageButton, colorStateList, mode);
            n06.B(textInputLayout, checkableImageButton, gy4Var.C0);
        }
    }

    public void setEndIconMinSize(int i) {
        gy4 gy4Var = this.c;
        if (i < 0) {
            gy4Var.getClass();
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i != gy4Var.E0) {
            gy4Var.E0 = i;
            CheckableImageButton checkableImageButton = gy4Var.y0;
            checkableImageButton.setMinimumWidth(i);
            checkableImageButton.setMinimumHeight(i);
            CheckableImageButton checkableImageButton2 = gy4Var.c;
            checkableImageButton2.setMinimumWidth(i);
            checkableImageButton2.setMinimumHeight(i);
        }
    }

    public void setEndIconMode(int i) {
        this.c.g(i);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        gy4 gy4Var = this.c;
        View.OnLongClickListener onLongClickListener = gy4Var.G0;
        CheckableImageButton checkableImageButton = gy4Var.y0;
        checkableImageButton.setOnClickListener(onClickListener);
        n06.C(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        gy4 gy4Var = this.c;
        gy4Var.G0 = onLongClickListener;
        CheckableImageButton checkableImageButton = gy4Var.y0;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        n06.C(checkableImageButton, onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        gy4 gy4Var = this.c;
        gy4Var.F0 = scaleType;
        gy4Var.y0.setScaleType(scaleType);
        gy4Var.c.setScaleType(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        gy4 gy4Var = this.c;
        if (gy4Var.C0 != colorStateList) {
            gy4Var.C0 = colorStateList;
            n06.b(gy4Var.a, gy4Var.y0, colorStateList, gy4Var.D0);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        gy4 gy4Var = this.c;
        if (gy4Var.D0 != mode) {
            gy4Var.D0 = mode;
            n06.b(gy4Var.a, gy4Var.y0, gy4Var.C0, mode);
        }
    }

    public void setEndIconVisible(boolean z) {
        this.c.h(z);
    }

    public void setError(CharSequence charSequence) throws Resources.NotFoundException {
        xv6 xv6Var = this.B0;
        if (!xv6Var.q) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            xv6Var.f();
            return;
        }
        xv6Var.c();
        xv6Var.p = charSequence;
        xv6Var.r.setText(charSequence);
        int i = xv6Var.n;
        if (i != 1) {
            xv6Var.o = 1;
        }
        xv6Var.i(i, xv6Var.o, xv6Var.h(xv6Var.r, charSequence));
    }

    public void setErrorAccessibilityLiveRegion(int i) {
        xv6 xv6Var = this.B0;
        xv6Var.t = i;
        AppCompatTextView appCompatTextView = xv6Var.r;
        if (appCompatTextView != null) {
            WeakHashMap weakHashMap = eaf.a;
            appCompatTextView.setAccessibilityLiveRegion(i);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        xv6 xv6Var = this.B0;
        xv6Var.s = charSequence;
        AppCompatTextView appCompatTextView = xv6Var.r;
        if (appCompatTextView != null) {
            appCompatTextView.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z) throws Resources.NotFoundException {
        xv6 xv6Var = this.B0;
        if (xv6Var.q == z) {
            return;
        }
        xv6Var.c();
        TextInputLayout textInputLayout = xv6Var.h;
        if (z) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(xv6Var.g, null);
            xv6Var.r = appCompatTextView;
            appCompatTextView.setId(lob.textinput_error);
            xv6Var.r.setTextAlignment(5);
            Typeface typeface = xv6Var.B;
            if (typeface != null) {
                xv6Var.r.setTypeface(typeface);
            }
            int i = xv6Var.u;
            xv6Var.u = i;
            AppCompatTextView appCompatTextView2 = xv6Var.r;
            if (appCompatTextView2 != null) {
                textInputLayout.l(appCompatTextView2, i);
            }
            ColorStateList colorStateList = xv6Var.v;
            xv6Var.v = colorStateList;
            AppCompatTextView appCompatTextView3 = xv6Var.r;
            if (appCompatTextView3 != null && colorStateList != null) {
                appCompatTextView3.setTextColor(colorStateList);
            }
            CharSequence charSequence = xv6Var.s;
            xv6Var.s = charSequence;
            AppCompatTextView appCompatTextView4 = xv6Var.r;
            if (appCompatTextView4 != null) {
                appCompatTextView4.setContentDescription(charSequence);
            }
            int i2 = xv6Var.t;
            xv6Var.t = i2;
            AppCompatTextView appCompatTextView5 = xv6Var.r;
            if (appCompatTextView5 != null) {
                WeakHashMap weakHashMap = eaf.a;
                appCompatTextView5.setAccessibilityLiveRegion(i2);
            }
            xv6Var.r.setVisibility(4);
            xv6Var.a(xv6Var.r, 0);
        } else {
            xv6Var.f();
            xv6Var.g(xv6Var.r, 0);
            xv6Var.r = null;
            textInputLayout.r();
            textInputLayout.x();
        }
        xv6Var.q = z;
    }

    public void setErrorIconDrawable(int i) {
        gy4 gy4Var = this.c;
        gy4Var.i(i != 0 ? am7.n(gy4Var.getContext(), i) : null);
        n06.B(gy4Var.a, gy4Var.c, gy4Var.o);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        gy4 gy4Var = this.c;
        CheckableImageButton checkableImageButton = gy4Var.c;
        View.OnLongClickListener onLongClickListener = gy4Var.x0;
        checkableImageButton.setOnClickListener(onClickListener);
        n06.C(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        gy4 gy4Var = this.c;
        gy4Var.x0 = onLongClickListener;
        CheckableImageButton checkableImageButton = gy4Var.c;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        n06.C(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        gy4 gy4Var = this.c;
        if (gy4Var.o != colorStateList) {
            gy4Var.o = colorStateList;
            n06.b(gy4Var.a, gy4Var.c, colorStateList, gy4Var.w0);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        gy4 gy4Var = this.c;
        if (gy4Var.w0 != mode) {
            gy4Var.w0 = mode;
            n06.b(gy4Var.a, gy4Var.c, gy4Var.o, mode);
        }
    }

    public void setErrorTextAppearance(int i) {
        xv6 xv6Var = this.B0;
        xv6Var.u = i;
        AppCompatTextView appCompatTextView = xv6Var.r;
        if (appCompatTextView != null) {
            xv6Var.h.l(appCompatTextView, i);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        xv6 xv6Var = this.B0;
        xv6Var.v = colorStateList;
        AppCompatTextView appCompatTextView = xv6Var.r;
        if (appCompatTextView == null || colorStateList == null) {
            return;
        }
        appCompatTextView.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.L1 != z) {
            this.L1 = z;
            u(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) throws Resources.NotFoundException {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        xv6 xv6Var = this.B0;
        if (zIsEmpty) {
            if (xv6Var.x) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!xv6Var.x) {
            setHelperTextEnabled(true);
        }
        xv6Var.c();
        xv6Var.w = charSequence;
        xv6Var.y.setText(charSequence);
        int i = xv6Var.n;
        if (i != 2) {
            xv6Var.o = 2;
        }
        xv6Var.i(i, xv6Var.o, xv6Var.h(xv6Var.y, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        xv6 xv6Var = this.B0;
        xv6Var.A = colorStateList;
        AppCompatTextView appCompatTextView = xv6Var.y;
        if (appCompatTextView == null || colorStateList == null) {
            return;
        }
        appCompatTextView.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) throws Resources.NotFoundException {
        int i = 0;
        xv6 xv6Var = this.B0;
        if (xv6Var.x == z) {
            return;
        }
        xv6Var.c();
        if (z) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(xv6Var.g, null);
            xv6Var.y = appCompatTextView;
            appCompatTextView.setId(lob.textinput_helper_text);
            xv6Var.y.setTextAlignment(5);
            Typeface typeface = xv6Var.B;
            if (typeface != null) {
                xv6Var.y.setTypeface(typeface);
            }
            xv6Var.y.setVisibility(4);
            AppCompatTextView appCompatTextView2 = xv6Var.y;
            WeakHashMap weakHashMap = eaf.a;
            appCompatTextView2.setAccessibilityLiveRegion(1);
            int i2 = xv6Var.z;
            xv6Var.z = i2;
            AppCompatTextView appCompatTextView3 = xv6Var.y;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTextAppearance(i2);
            }
            ColorStateList colorStateList = xv6Var.A;
            xv6Var.A = colorStateList;
            AppCompatTextView appCompatTextView4 = xv6Var.y;
            if (appCompatTextView4 != null && colorStateList != null) {
                appCompatTextView4.setTextColor(colorStateList);
            }
            xv6Var.a(xv6Var.y, 1);
            xv6Var.y.setAccessibilityDelegate(new wv6(i, xv6Var));
        } else {
            xv6Var.c();
            int i3 = xv6Var.n;
            if (i3 == 2) {
                xv6Var.o = 0;
            }
            xv6Var.i(i3, xv6Var.o, xv6Var.h(xv6Var.y, ""));
            xv6Var.g(xv6Var.y, 1);
            xv6Var.y = null;
            TextInputLayout textInputLayout = xv6Var.h;
            textInputLayout.r();
            textInputLayout.x();
        }
        xv6Var.x = z;
    }

    public void setHelperTextTextAppearance(int i) {
        xv6 xv6Var = this.B0;
        xv6Var.z = i;
        AppCompatTextView appCompatTextView = xv6Var.y;
        if (appCompatTextView != null) {
            appCompatTextView.setTextAppearance(i);
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.U0) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z) {
        this.M1 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.U0) {
            this.U0 = z;
            if (z) {
                CharSequence hint = this.o.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.V0)) {
                        setHint(hint);
                    }
                    this.o.setHint((CharSequence) null);
                }
                this.W0 = true;
            } else {
                this.W0 = false;
                if (!TextUtils.isEmpty(this.V0) && TextUtils.isEmpty(this.o.getHint())) {
                    this.o.setHint(this.V0);
                }
                setHintInternal(null);
            }
            if (this.o != null) {
                t();
            }
        }
    }

    public void setHintTextAppearance(int i) {
        j23 j23Var = this.K1;
        j23Var.k(i);
        this.y1 = j23Var.o;
        if (this.o != null) {
            u(false, false);
            t();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.y1 != colorStateList) {
            if (this.x1 == null) {
                j23 j23Var = this.K1;
                if (j23Var.o != colorStateList) {
                    j23Var.o = colorStateList;
                    j23Var.i(false);
                }
            }
            this.y1 = colorStateList;
            if (this.o != null) {
                u(false, false);
            }
        }
    }

    public void setLengthCounter(sfe sfeVar) {
        this.F0 = sfeVar;
    }

    public void setMaxEms(int i) {
        this.y0 = i;
        EditText editText = this.o;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxEms(i);
    }

    public void setMaxWidth(int i) {
        this.A0 = i;
        EditText editText = this.o;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxWidth(i);
    }

    public void setMaxWidthResource(int i) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    public void setMinEms(int i) {
        this.x0 = i;
        EditText editText = this.o;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinEms(i);
    }

    public void setMinWidth(int i) {
        this.z0 = i;
        EditText editText = this.o;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinWidth(i);
    }

    public void setMinWidthResource(int i) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i) {
        gy4 gy4Var = this.c;
        gy4Var.y0.setContentDescription(i != 0 ? gy4Var.getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i) {
        gy4 gy4Var = this.c;
        gy4Var.y0.setImageDrawable(i != 0 ? am7.n(gy4Var.getContext(), i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        gy4 gy4Var = this.c;
        if (z && gy4Var.A0 != 1) {
            gy4Var.g(1);
        } else if (z) {
            gy4Var.getClass();
        } else {
            gy4Var.g(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        gy4 gy4Var = this.c;
        gy4Var.C0 = colorStateList;
        n06.b(gy4Var.a, gy4Var.y0, colorStateList, gy4Var.D0);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        gy4 gy4Var = this.c;
        gy4Var.D0 = mode;
        n06.b(gy4Var.a, gy4Var.y0, gy4Var.C0, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.L0 == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null);
            this.L0 = appCompatTextView;
            appCompatTextView.setId(lob.textinput_placeholder);
            AppCompatTextView appCompatTextView2 = this.L0;
            WeakHashMap weakHashMap = eaf.a;
            appCompatTextView2.setImportantForAccessibility(2);
            p75 p75VarD = d();
            this.O0 = p75VarD;
            p75VarD.b = 67L;
            this.P0 = d();
            setPlaceholderTextAppearance(this.N0);
            setPlaceholderTextColor(this.M0);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.K0) {
                setPlaceholderTextEnabled(true);
            }
            this.J0 = charSequence;
        }
        EditText editText = this.o;
        v(editText != null ? editText.getText() : null);
    }

    public void setPlaceholderTextAppearance(int i) {
        this.N0 = i;
        AppCompatTextView appCompatTextView = this.L0;
        if (appCompatTextView != null) {
            appCompatTextView.setTextAppearance(i);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.M0 != colorStateList) {
            this.M0 = colorStateList;
            AppCompatTextView appCompatTextView = this.L0;
            if (appCompatTextView == null || colorStateList == null) {
                return;
            }
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        hpd hpdVar = this.b;
        hpdVar.getClass();
        hpdVar.c = TextUtils.isEmpty(charSequence) ? null : charSequence;
        hpdVar.b.setText(charSequence);
        hpdVar.e();
    }

    public void setPrefixTextAppearance(int i) {
        this.b.b.setTextAppearance(i);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.b.b.setTextColor(colorStateList);
    }

    public void setShapeAppearanceModel(ead eadVar) {
        lw7 lw7Var = this.X0;
        if (lw7Var == null || lw7Var.a.a == eadVar) {
            return;
        }
        this.d1 = eadVar;
        b();
    }

    public void setStartIconCheckable(boolean z) {
        this.b.o.setCheckable(z);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.b.o;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i) {
        setStartIconDrawable(i != 0 ? am7.n(getContext(), i) : null);
    }

    public void setStartIconMinSize(int i) {
        hpd hpdVar = this.b;
        if (i < 0) {
            hpdVar.getClass();
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i != hpdVar.y0) {
            hpdVar.y0 = i;
            CheckableImageButton checkableImageButton = hpdVar.o;
            checkableImageButton.setMinimumWidth(i);
            checkableImageButton.setMinimumHeight(i);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        hpd hpdVar = this.b;
        View.OnLongClickListener onLongClickListener = hpdVar.A0;
        CheckableImageButton checkableImageButton = hpdVar.o;
        checkableImageButton.setOnClickListener(onClickListener);
        n06.C(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        hpd hpdVar = this.b;
        hpdVar.A0 = onLongClickListener;
        CheckableImageButton checkableImageButton = hpdVar.o;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        n06.C(checkableImageButton, onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        hpd hpdVar = this.b;
        hpdVar.z0 = scaleType;
        hpdVar.o.setScaleType(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        hpd hpdVar = this.b;
        if (hpdVar.w0 != colorStateList) {
            hpdVar.w0 = colorStateList;
            n06.b(hpdVar.a, hpdVar.o, colorStateList, hpdVar.x0);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        hpd hpdVar = this.b;
        if (hpdVar.x0 != mode) {
            hpdVar.x0 = mode;
            n06.b(hpdVar.a, hpdVar.o, hpdVar.w0, mode);
        }
    }

    public void setStartIconVisible(boolean z) {
        this.b.c(z);
    }

    public void setSuffixText(CharSequence charSequence) {
        gy4 gy4Var = this.c;
        gy4Var.getClass();
        gy4Var.H0 = TextUtils.isEmpty(charSequence) ? null : charSequence;
        gy4Var.I0.setText(charSequence);
        gy4Var.n();
    }

    public void setSuffixTextAppearance(int i) {
        this.c.I0.setTextAppearance(i);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.c.I0.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(rfe rfeVar) {
        EditText editText = this.o;
        if (editText != null) {
            eaf.j(editText, rfeVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.q1) {
            this.q1 = typeface;
            j23 j23Var = this.K1;
            boolean zM = j23Var.m(typeface);
            boolean zO = j23Var.o(typeface);
            if (zM || zO) {
                j23Var.i(false);
            }
            xv6 xv6Var = this.B0;
            if (typeface != xv6Var.B) {
                xv6Var.B = typeface;
                AppCompatTextView appCompatTextView = xv6Var.r;
                if (appCompatTextView != null) {
                    appCompatTextView.setTypeface(typeface);
                }
                AppCompatTextView appCompatTextView2 = xv6Var.y;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setTypeface(typeface);
                }
            }
            AppCompatTextView appCompatTextView3 = this.G0;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTypeface(typeface);
            }
        }
    }

    public final void t() {
        if (this.g1 != 1) {
            FrameLayout frameLayout = this.a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int iC = c();
            if (iC != layoutParams.topMargin) {
                layoutParams.topMargin = iC;
                frameLayout.requestLayout();
            }
        }
    }

    public final void u(boolean z, boolean z2) {
        ColorStateList colorStateList;
        AppCompatTextView appCompatTextView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.o;
        boolean z3 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.o;
        boolean z4 = editText2 != null && editText2.hasFocus();
        ColorStateList colorStateList2 = this.x1;
        j23 j23Var = this.K1;
        if (colorStateList2 != null) {
            j23Var.j(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.x1;
            j23Var.j(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.H1) : this.H1));
        } else if (m()) {
            AppCompatTextView appCompatTextView2 = this.B0.r;
            j23Var.j(appCompatTextView2 != null ? appCompatTextView2.getTextColors() : null);
        } else if (this.E0 && (appCompatTextView = this.G0) != null) {
            j23Var.j(appCompatTextView.getTextColors());
        } else if (z4 && (colorStateList = this.y1) != null && j23Var.o != colorStateList) {
            j23Var.o = colorStateList;
            j23Var.i(false);
        }
        gy4 gy4Var = this.c;
        hpd hpdVar = this.b;
        if (z3 || !this.L1 || (isEnabled() && z4)) {
            if (z2 || this.J1) {
                ValueAnimator valueAnimator = this.N1;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.N1.cancel();
                }
                if (z && this.M1) {
                    a(1.0f);
                } else {
                    j23Var.p(1.0f);
                }
                this.J1 = false;
                if (e()) {
                    j();
                }
                EditText editText3 = this.o;
                v(editText3 != null ? editText3.getText() : null);
                hpdVar.B0 = false;
                hpdVar.e();
                gy4Var.J0 = false;
                gy4Var.n();
                return;
            }
            return;
        }
        if (z2 || !this.J1) {
            ValueAnimator valueAnimator2 = this.N1;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.N1.cancel();
            }
            if (z && this.M1) {
                a(0.0f);
            } else {
                j23Var.p(0.0f);
            }
            if (e() && (!((ux3) this.X0).N0.v.isEmpty()) && e()) {
                ((ux3) this.X0).r(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.J1 = true;
            AppCompatTextView appCompatTextView3 = this.L0;
            if (appCompatTextView3 != null && this.K0) {
                appCompatTextView3.setText((CharSequence) null);
                ire.a(this.a, this.P0);
                this.L0.setVisibility(4);
            }
            hpdVar.B0 = true;
            hpdVar.e();
            gy4Var.J0 = true;
            gy4Var.n();
        }
    }

    public final void v(Editable editable) {
        ((kce) this.F0).getClass();
        int length = editable != null ? editable.length() : 0;
        FrameLayout frameLayout = this.a;
        if (length != 0 || this.J1) {
            AppCompatTextView appCompatTextView = this.L0;
            if (appCompatTextView == null || !this.K0) {
                return;
            }
            appCompatTextView.setText((CharSequence) null);
            ire.a(frameLayout, this.P0);
            this.L0.setVisibility(4);
            return;
        }
        if (this.L0 == null || !this.K0 || TextUtils.isEmpty(this.J0)) {
            return;
        }
        this.L0.setText(this.J0);
        ire.a(frameLayout, this.O0);
        this.L0.setVisibility(0);
        this.L0.bringToFront();
        announceForAccessibility(this.J0);
    }

    public final void w(boolean z, boolean z2) {
        int defaultColor = this.C1.getDefaultColor();
        int colorForState = this.C1.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.C1.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z) {
            this.l1 = colorForState2;
        } else if (z2) {
            this.l1 = colorForState;
        } else {
            this.l1 = defaultColor;
        }
    }

    public final void x() throws Resources.NotFoundException {
        AppCompatTextView appCompatTextView;
        EditText editText;
        EditText editText2;
        if (this.X0 == null || this.g1 == 0) {
            return;
        }
        boolean z = false;
        boolean z2 = isFocused() || ((editText2 = this.o) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.o) != null && editText.isHovered())) {
            z = true;
        }
        if (!isEnabled()) {
            this.l1 = this.H1;
        } else if (m()) {
            if (this.C1 != null) {
                w(z2, z);
            } else {
                this.l1 = getErrorCurrentTextColors();
            }
        } else if (!this.E0 || (appCompatTextView = this.G0) == null) {
            if (z2) {
                this.l1 = this.B1;
            } else if (z) {
                this.l1 = this.A1;
            } else {
                this.l1 = this.z1;
            }
        } else if (this.C1 != null) {
            w(z2, z);
        } else {
            this.l1 = appCompatTextView.getCurrentTextColor();
        }
        p();
        gy4 gy4Var = this.c;
        gy4Var.l();
        CheckableImageButton checkableImageButton = gy4Var.c;
        ColorStateList colorStateList = gy4Var.o;
        TextInputLayout textInputLayout = gy4Var.a;
        n06.B(textInputLayout, checkableImageButton, colorStateList);
        ColorStateList colorStateList2 = gy4Var.C0;
        CheckableImageButton checkableImageButton2 = gy4Var.y0;
        n06.B(textInputLayout, checkableImageButton2, colorStateList2);
        if (gy4Var.b() instanceof kp4) {
            if (!textInputLayout.m() || checkableImageButton2.getDrawable() == null) {
                n06.b(textInputLayout, checkableImageButton2, gy4Var.C0, gy4Var.D0);
            } else {
                Drawable drawableMutate = checkableImageButton2.getDrawable().mutate();
                um4.g(drawableMutate, textInputLayout.getErrorCurrentTextColors());
                checkableImageButton2.setImageDrawable(drawableMutate);
            }
        }
        hpd hpdVar = this.b;
        n06.B(hpdVar.a, hpdVar.o, hpdVar.w0);
        if (this.g1 == 2) {
            int i = this.i1;
            if (z2 && isEnabled()) {
                this.i1 = this.k1;
            } else {
                this.i1 = this.j1;
            }
            if (this.i1 != i && e() && !this.J1) {
                if (e()) {
                    ((ux3) this.X0).r(0.0f, 0.0f, 0.0f, 0.0f);
                }
                j();
            }
        }
        if (this.g1 == 1) {
            if (!isEnabled()) {
                this.m1 = this.E1;
            } else if (z && !z2) {
                this.m1 = this.G1;
            } else if (z2) {
                this.m1 = this.F1;
            } else {
                this.m1 = this.D1;
            }
        }
        b();
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.b.b(drawable);
    }

    public void setHint(int i) {
        setHint(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconContentDescription(int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.c.y0.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.c.y0.setImageDrawable(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.c.i(drawable);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.c.y0;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        gy4 gy4Var = this.c;
        CheckableImageButton checkableImageButton = gy4Var.y0;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = gy4Var.C0;
            PorterDuff.Mode mode = gy4Var.D0;
            TextInputLayout textInputLayout = gy4Var.a;
            n06.b(textInputLayout, checkableImageButton, colorStateList, mode);
            n06.B(textInputLayout, checkableImageButton, gy4Var.C0);
        }
    }
}
