package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import defpackage.afe;
import defpackage.am7;
import defpackage.bx2;
import defpackage.cx2;
import defpackage.d8;
import defpackage.dx2;
import defpackage.ead;
import defpackage.eaf;
import defpackage.ex2;
import defpackage.ez3;
import defpackage.gwf;
import defpackage.hw7;
import defpackage.i32;
import defpackage.ife;
import defpackage.iw7;
import defpackage.k4;
import defpackage.kvb;
import defpackage.lob;
import defpackage.nw2;
import defpackage.ok0;
import defpackage.pad;
import defpackage.q69;
import defpackage.quf;
import defpackage.ruf;
import defpackage.she;
import defpackage.t9f;
import defpackage.tw7;
import defpackage.vm4;
import defpackage.wlb;
import defpackage.wx3;
import defpackage.xvb;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class Chip extends AppCompatCheckBox implements dx2, pad, iw7 {
    public static final int P0 = kvb.Widget_MaterialComponents_Chip_Action;
    public static final Rect Q0 = new Rect();
    public static final int[] R0 = {R.attr.state_selected};
    public static final int[] S0 = {R.attr.state_checkable};
    public CompoundButton.OnCheckedChangeListener A0;
    public hw7 B0;
    public boolean C0;
    public boolean D0;
    public boolean E0;
    public boolean F0;
    public boolean G0;
    public int H0;
    public int I0;
    public CharSequence J0;
    public final cx2 K0;
    public boolean L0;
    public final Rect M0;
    public final RectF N0;
    public final bx2 O0;
    public ex2 w0;
    public InsetDrawable x0;
    public RippleDrawable y0;
    public View.OnClickListener z0;

    /* JADX WARN: Illegal instructions before constructor call */
    public Chip(Context context, AttributeSet attributeSet) {
        int resourceId;
        int resourceId2;
        int resourceId3;
        int i = 1;
        int i2 = wlb.chipStyle;
        int i3 = P0;
        super(tw7.a(context, attributeSet, i2, i3), attributeSet, i2);
        this.M0 = new Rect();
        this.N0 = new RectF();
        this.O0 = new bx2(0, this);
        Context context2 = getContext();
        if (attributeSet != null) {
            attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background");
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                throw new UnsupportedOperationException("Chip does not support multi-line text");
            }
            attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627);
        }
        ex2 ex2Var = new ex2(context2, attributeSet, i2, i3);
        TypedArray typedArrayD = she.d(ex2Var.u1, attributeSet, xvb.Chip, i2, i3, new int[0]);
        ex2Var.V1 = typedArrayD.hasValue(xvb.Chip_shapeAppearance);
        int i4 = xvb.Chip_chipSurfaceColor;
        Context context3 = ex2Var.u1;
        ColorStateList colorStateListI = wx3.i(context3, typedArrayD, i4);
        if (ex2Var.N0 != colorStateListI) {
            ex2Var.N0 = colorStateListI;
            ex2Var.onStateChange(ex2Var.getState());
        }
        ColorStateList colorStateListI2 = wx3.i(context3, typedArrayD, xvb.Chip_chipBackgroundColor);
        if (ex2Var.O0 != colorStateListI2) {
            ex2Var.O0 = colorStateListI2;
            ex2Var.onStateChange(ex2Var.getState());
        }
        float dimension = typedArrayD.getDimension(xvb.Chip_chipMinHeight, 0.0f);
        if (ex2Var.P0 != dimension) {
            ex2Var.P0 = dimension;
            ex2Var.invalidateSelf();
            ex2Var.y();
        }
        if (typedArrayD.hasValue(xvb.Chip_chipCornerRadius)) {
            ex2Var.E(typedArrayD.getDimension(xvb.Chip_chipCornerRadius, 0.0f));
        }
        ex2Var.J(wx3.i(context3, typedArrayD, xvb.Chip_chipStrokeColor));
        ex2Var.K(typedArrayD.getDimension(xvb.Chip_chipStrokeWidth, 0.0f));
        ex2Var.T(wx3.i(context3, typedArrayD, xvb.Chip_rippleColor));
        String text = typedArrayD.getText(xvb.Chip_android_text);
        text = text == null ? "" : text;
        boolean zEquals = TextUtils.equals(ex2Var.U0, text);
        ife ifeVar = ex2Var.A1;
        if (!zEquals) {
            ex2Var.U0 = text;
            ifeVar.e = true;
            ex2Var.invalidateSelf();
            ex2Var.y();
        }
        int i5 = xvb.Chip_android_textAppearance;
        afe afeVar = (!typedArrayD.hasValue(i5) || (resourceId3 = typedArrayD.getResourceId(i5, 0)) == 0) ? null : new afe(context3, resourceId3);
        afeVar.k = typedArrayD.getDimension(xvb.Chip_android_textSize, afeVar.k);
        ifeVar.c(afeVar, context3);
        int i6 = typedArrayD.getInt(xvb.Chip_android_ellipsize, 0);
        if (i6 == 1) {
            ex2Var.S1 = TextUtils.TruncateAt.START;
        } else if (i6 == 2) {
            ex2Var.S1 = TextUtils.TruncateAt.MIDDLE;
        } else if (i6 == 3) {
            ex2Var.S1 = TextUtils.TruncateAt.END;
        }
        ex2Var.I(typedArrayD.getBoolean(xvb.Chip_chipIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            ex2Var.I(typedArrayD.getBoolean(xvb.Chip_chipIconEnabled, false));
        }
        ex2Var.F(wx3.k(context3, typedArrayD, xvb.Chip_chipIcon));
        if (typedArrayD.hasValue(xvb.Chip_chipIconTint)) {
            ex2Var.H(wx3.i(context3, typedArrayD, xvb.Chip_chipIconTint));
        }
        ex2Var.G(typedArrayD.getDimension(xvb.Chip_chipIconSize, -1.0f));
        ex2Var.Q(typedArrayD.getBoolean(xvb.Chip_closeIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            ex2Var.Q(typedArrayD.getBoolean(xvb.Chip_closeIconEnabled, false));
        }
        ex2Var.L(wx3.k(context3, typedArrayD, xvb.Chip_closeIcon));
        ex2Var.P(wx3.i(context3, typedArrayD, xvb.Chip_closeIconTint));
        ex2Var.N(typedArrayD.getDimension(xvb.Chip_closeIconSize, 0.0f));
        ex2Var.A(typedArrayD.getBoolean(xvb.Chip_android_checkable, false));
        ex2Var.D(typedArrayD.getBoolean(xvb.Chip_checkedIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            ex2Var.D(typedArrayD.getBoolean(xvb.Chip_checkedIconEnabled, false));
        }
        ex2Var.B(wx3.k(context3, typedArrayD, xvb.Chip_checkedIcon));
        if (typedArrayD.hasValue(xvb.Chip_checkedIconTint)) {
            ex2Var.C(wx3.i(context3, typedArrayD, xvb.Chip_checkedIconTint));
        }
        int i7 = xvb.Chip_showMotionSpec;
        ex2Var.k1 = (!typedArrayD.hasValue(i7) || (resourceId2 = typedArrayD.getResourceId(i7, 0)) == 0) ? null : q69.a(context3, resourceId2);
        int i8 = xvb.Chip_hideMotionSpec;
        ex2Var.l1 = (!typedArrayD.hasValue(i8) || (resourceId = typedArrayD.getResourceId(i8, 0)) == 0) ? null : q69.a(context3, resourceId);
        float dimension2 = typedArrayD.getDimension(xvb.Chip_chipStartPadding, 0.0f);
        if (ex2Var.m1 != dimension2) {
            ex2Var.m1 = dimension2;
            ex2Var.invalidateSelf();
            ex2Var.y();
        }
        ex2Var.S(typedArrayD.getDimension(xvb.Chip_iconStartPadding, 0.0f));
        ex2Var.R(typedArrayD.getDimension(xvb.Chip_iconEndPadding, 0.0f));
        float dimension3 = typedArrayD.getDimension(xvb.Chip_textStartPadding, 0.0f);
        if (ex2Var.p1 != dimension3) {
            ex2Var.p1 = dimension3;
            ex2Var.invalidateSelf();
            ex2Var.y();
        }
        float dimension4 = typedArrayD.getDimension(xvb.Chip_textEndPadding, 0.0f);
        if (ex2Var.q1 != dimension4) {
            ex2Var.q1 = dimension4;
            ex2Var.invalidateSelf();
            ex2Var.y();
        }
        ex2Var.O(typedArrayD.getDimension(xvb.Chip_closeIconStartPadding, 0.0f));
        ex2Var.M(typedArrayD.getDimension(xvb.Chip_closeIconEndPadding, 0.0f));
        float dimension5 = typedArrayD.getDimension(xvb.Chip_chipEndPadding, 0.0f);
        if (ex2Var.t1 != dimension5) {
            ex2Var.t1 = dimension5;
            ex2Var.invalidateSelf();
            ex2Var.y();
        }
        ex2Var.U1 = typedArrayD.getDimensionPixelSize(xvb.Chip_android_maxWidth, Integer.MAX_VALUE);
        typedArrayD.recycle();
        int[] iArr = xvb.Chip;
        she.a(context2, attributeSet, i2, i3);
        she.b(context2, attributeSet, iArr, i2, i3, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i2, i3);
        this.G0 = typedArrayObtainStyledAttributes.getBoolean(xvb.Chip_ensureMinTouchTargetSize, false);
        this.I0 = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(xvb.Chip_chipMinTouchTargetSize, (float) Math.ceil(gwf.m(getContext(), 48))));
        typedArrayObtainStyledAttributes.recycle();
        setChipDrawable(ex2Var);
        WeakHashMap weakHashMap = eaf.a;
        ex2Var.k(t9f.i(this));
        int[] iArr2 = xvb.Chip;
        she.a(context2, attributeSet, i2, i3);
        she.b(context2, attributeSet, iArr2, i2, i3, new int[0]);
        TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr2, i2, i3);
        boolean zHasValue = typedArrayObtainStyledAttributes2.hasValue(xvb.Chip_shapeAppearance);
        typedArrayObtainStyledAttributes2.recycle();
        this.K0 = new cx2(this, this);
        g();
        if (!zHasValue) {
            setOutlineProvider(new i32(this, i));
        }
        setChecked(this.C0);
        setText(ex2Var.U0);
        setEllipsize(ex2Var.S1);
        j();
        if (!this.w0.T1) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        i();
        if (this.G0) {
            setMinHeight(this.I0);
        }
        this.H0 = getLayoutDirection();
        super.setOnCheckedChangeListener(new nw2(i, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        RectF rectF = this.N0;
        rectF.setEmpty();
        if (e() && this.z0 != null) {
            ex2 ex2Var = this.w0;
            Rect bounds = ex2Var.getBounds();
            rectF.setEmpty();
            if (ex2Var.W()) {
                float f = ex2Var.t1 + ex2Var.s1 + ex2Var.e1 + ex2Var.r1 + ex2Var.q1;
                if (vm4.a(ex2Var) == 0) {
                    float f2 = bounds.right;
                    rectF.right = f2;
                    rectF.left = f2 - f;
                } else {
                    float f3 = bounds.left;
                    rectF.left = f3;
                    rectF.right = f3 + f;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i = (int) closeIconTouchBounds.left;
        int i2 = (int) closeIconTouchBounds.top;
        int i3 = (int) closeIconTouchBounds.right;
        int i4 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.M0;
        rect.set(i, i2, i3, i4);
        return rect;
    }

    private afe getTextAppearance() {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            return ex2Var.A1.g;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z) {
        if (this.E0 != z) {
            this.E0 = z;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z) {
        if (this.D0 != z) {
            this.D0 = z;
            refreshDrawableState();
        }
    }

    public final void d(int i) {
        this.I0 = i;
        if (!this.G0) {
            InsetDrawable insetDrawable = this.x0;
            if (insetDrawable == null) {
                h();
                return;
            } else {
                if (insetDrawable != null) {
                    this.x0 = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    h();
                    return;
                }
                return;
            }
        }
        int iMax = Math.max(0, i - ((int) this.w0.P0));
        int iMax2 = Math.max(0, i - this.w0.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            InsetDrawable insetDrawable2 = this.x0;
            if (insetDrawable2 == null) {
                h();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.x0 = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    h();
                    return;
                }
                return;
            }
        }
        int i2 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i3 = iMax > 0 ? iMax / 2 : 0;
        if (this.x0 != null) {
            Rect rect = new Rect();
            this.x0.getPadding(rect);
            if (rect.top == i3 && rect.bottom == i3 && rect.left == i2 && rect.right == i2) {
                h();
                return;
            }
        }
        if (getMinHeight() != i) {
            setMinHeight(i);
        }
        if (getMinWidth() != i) {
            setMinWidth(i);
        }
        this.x0 = new InsetDrawable((Drawable) this.w0, i2, i3, i2, i3);
        h();
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return !this.L0 ? super.dispatchHoverEvent(motionEvent) : this.K0.m(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r10) {
        /*
            r9 = this;
            boolean r0 = r9.L0
            if (r0 != 0) goto L9
            boolean r9 = super.dispatchKeyEvent(r10)
            return r9
        L9:
            cx2 r0 = r9.K0
            r0.getClass()
            int r1 = r10.getAction()
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 1
            r4 = 0
            if (r1 == r3) goto L85
            int r1 = r10.getKeyCode()
            r5 = 61
            r6 = 0
            if (r1 == r5) goto L6f
            r5 = 66
            if (r1 == r5) goto L57
            switch(r1) {
                case 19: goto L29;
                case 20: goto L29;
                case 21: goto L29;
                case 22: goto L29;
                case 23: goto L57;
                default: goto L28;
            }
        L28:
            goto L85
        L29:
            boolean r7 = r10.hasNoModifiers()
            if (r7 == 0) goto L85
            r7 = 19
            if (r1 == r7) goto L41
            r7 = 21
            if (r1 == r7) goto L3e
            r7 = 22
            if (r1 == r7) goto L43
            r5 = 130(0x82, float:1.82E-43)
            goto L43
        L3e:
            r5 = 17
            goto L43
        L41:
            r5 = 33
        L43:
            int r1 = r10.getRepeatCount()
            int r1 = r1 + r3
            r7 = r4
        L49:
            if (r4 >= r1) goto L55
            boolean r8 = r0.q(r5, r6)
            if (r8 == 0) goto L55
            int r4 = r4 + 1
            r7 = r3
            goto L49
        L55:
            r4 = r7
            goto L85
        L57:
            boolean r1 = r10.hasNoModifiers()
            if (r1 == 0) goto L85
            int r1 = r10.getRepeatCount()
            if (r1 != 0) goto L85
            int r1 = r0.l
            if (r1 == r2) goto L6d
            r4 = 16
            boolean r1 = r0.s(r1, r4, r6)
        L6d:
            r4 = r3
            goto L85
        L6f:
            boolean r1 = r10.hasNoModifiers()
            if (r1 == 0) goto L7b
            r1 = 2
            boolean r4 = r0.q(r1, r6)
            goto L85
        L7b:
            boolean r1 = r10.hasModifiers(r3)
            if (r1 == 0) goto L85
            boolean r4 = r0.q(r3, r6)
        L85:
            if (r4 == 0) goto L8c
            int r0 = r0.l
            if (r0 == r2) goto L8c
            return r3
        L8c:
            boolean r9 = super.dispatchKeyEvent(r10)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        int i;
        super.drawableStateChanged();
        ex2 ex2Var = this.w0;
        boolean z = false;
        if (ex2Var != null && ex2.x(ex2Var.b1)) {
            ex2 ex2Var2 = this.w0;
            ?? IsEnabled = isEnabled();
            int i2 = IsEnabled;
            if (this.F0) {
                i2 = IsEnabled + 1;
            }
            int i3 = i2;
            if (this.E0) {
                i3 = i2 + 1;
            }
            int i4 = i3;
            if (this.D0) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (isChecked()) {
                i5 = i4 + 1;
            }
            int[] iArr = new int[i5];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i = 1;
            } else {
                i = 0;
            }
            if (this.F0) {
                iArr[i] = 16842908;
                i++;
            }
            if (this.E0) {
                iArr[i] = 16843623;
                i++;
            }
            if (this.D0) {
                iArr[i] = 16842919;
                i++;
            }
            if (isChecked()) {
                iArr[i] = 16842913;
            }
            if (!Arrays.equals(ex2Var2.O1, iArr)) {
                ex2Var2.O1 = iArr;
                if (ex2Var2.W()) {
                    z = ex2Var2.z(ex2Var2.getState(), iArr);
                }
            }
        }
        if (z) {
            invalidate();
        }
    }

    public final boolean e() {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            Object obj = ex2Var.b1;
            if (obj == null) {
                obj = null;
            } else if (obj instanceof quf) {
                ((ruf) ((quf) obj)).getClass();
                obj = null;
            }
            if (obj != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean f() {
        ex2 ex2Var = this.w0;
        return ex2Var != null && ex2Var.g1;
    }

    public final void g() {
        ex2 ex2Var;
        if (!e() || (ex2Var = this.w0) == null || !ex2Var.a1 || this.z0 == null) {
            eaf.j(this, null);
            this.L0 = false;
        } else {
            eaf.j(this, this.K0);
            this.L0 = true;
        }
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.J0)) {
            return this.J0;
        }
        if (!f()) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        ViewParent parent = getParent();
        return ((parent instanceof ChipGroup) && ((ChipGroup) parent).z0.a) ? "android.widget.RadioButton" : "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.x0;
        return insetDrawable == null ? this.w0 : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            return ex2Var.i1;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            return ex2Var.j1;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            return ex2Var.O0;
        }
        return null;
    }

    public float getChipCornerRadius() {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            return Math.max(0.0f, ex2Var.v());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.w0;
    }

    public float getChipEndPadding() {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            return ex2Var.t1;
        }
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getChipIcon() {
        Drawable drawable;
        ex2 ex2Var = this.w0;
        if (ex2Var == null || (drawable = ex2Var.W0) == 0) {
            return null;
        }
        if (!(drawable instanceof quf)) {
            return drawable;
        }
        ((ruf) ((quf) drawable)).getClass();
        return null;
    }

    public float getChipIconSize() {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            return ex2Var.Y0;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            return ex2Var.X0;
        }
        return null;
    }

    public float getChipMinHeight() {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            return ex2Var.P0;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            return ex2Var.m1;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            return ex2Var.R0;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            return ex2Var.S0;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getCloseIcon() {
        Drawable drawable;
        ex2 ex2Var = this.w0;
        if (ex2Var == null || (drawable = ex2Var.b1) == 0) {
            return null;
        }
        if (!(drawable instanceof quf)) {
            return drawable;
        }
        ((ruf) ((quf) drawable)).getClass();
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            return ex2Var.f1;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            return ex2Var.s1;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            return ex2Var.e1;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            return ex2Var.r1;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            return ex2Var.d1;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            return ex2Var.S1;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        if (this.L0) {
            cx2 cx2Var = this.K0;
            if (cx2Var.l == 1 || cx2Var.k == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    public q69 getHideMotionSpec() {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            return ex2Var.l1;
        }
        return null;
    }

    public float getIconEndPadding() {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            return ex2Var.o1;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            return ex2Var.n1;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            return ex2Var.T0;
        }
        return null;
    }

    public ead getShapeAppearanceModel() {
        return this.w0.a.a;
    }

    public q69 getShowMotionSpec() {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            return ex2Var.k1;
        }
        return null;
    }

    public float getTextEndPadding() {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            return ex2Var.q1;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            return ex2Var.p1;
        }
        return 0.0f;
    }

    public final void h() {
        ColorStateList colorStateListValueOf = this.w0.T0;
        if (colorStateListValueOf == null) {
            colorStateListValueOf = ColorStateList.valueOf(0);
        }
        this.y0 = new RippleDrawable(colorStateListValueOf, getBackgroundDrawable(), null);
        ex2 ex2Var = this.w0;
        if (ex2Var.P1) {
            ex2Var.P1 = false;
            ex2Var.Q1 = null;
            ex2Var.onStateChange(ex2Var.getState());
        }
        RippleDrawable rippleDrawable = this.y0;
        WeakHashMap weakHashMap = eaf.a;
        setBackground(rippleDrawable);
        i();
    }

    public final void i() {
        ex2 ex2Var;
        if (TextUtils.isEmpty(getText()) || (ex2Var = this.w0) == null) {
            return;
        }
        int iU = (int) (ex2Var.u() + ex2Var.t1 + ex2Var.q1);
        ex2 ex2Var2 = this.w0;
        int iT = (int) (ex2Var2.t() + ex2Var2.m1 + ex2Var2.p1);
        if (this.x0 != null) {
            Rect rect = new Rect();
            this.x0.getPadding(rect);
            iT += rect.left;
            iU += rect.right;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        WeakHashMap weakHashMap = eaf.a;
        setPaddingRelative(iT, paddingTop, iU, paddingBottom);
    }

    public final void j() {
        TextPaint paint = getPaint();
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            paint.drawableState = ex2Var.getState();
        }
        afe textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.e(getContext(), paint, this.O0);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ez3.Z(this, this.w0);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, R0);
        }
        if (f()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, S0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (this.L0) {
            cx2 cx2Var = this.K0;
            int i2 = cx2Var.l;
            if (i2 != Integer.MIN_VALUE) {
                cx2Var.j(i2);
            }
            if (z) {
                cx2Var.q(i, rect);
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(f());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            if (chipGroup.c) {
                i = 0;
                for (int i2 = 0; i2 < chipGroup.getChildCount(); i2++) {
                    View childAt = chipGroup.getChildAt(i2);
                    if ((childAt instanceof Chip) && chipGroup.getChildAt(i2).getVisibility() == 0) {
                        if (((Chip) childAt) == this) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                i = -1;
            } else {
                i = -1;
            }
            Object tag = getTag(lob.row_index_key);
            accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) k4.a(isChecked(), tag instanceof Integer ? ((Integer) tag).intValue() : -1, 1, i, 1).a);
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), 1002) : super.onResolvePointerIcon(motionEvent, i);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        if (this.H0 != i) {
            this.H0 = i;
            i();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if (r0 != 3) goto L28;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getActionMasked()
            android.graphics.RectF r1 = r5.getCloseIconTouchBounds()
            float r2 = r6.getX()
            float r3 = r6.getY()
            boolean r1 = r1.contains(r2, r3)
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L4a
            if (r0 == r3) goto L2c
            r4 = 2
            if (r0 == r4) goto L21
            r1 = 3
            if (r0 == r1) goto L45
            goto L50
        L21:
            boolean r0 = r5.D0
            if (r0 == 0) goto L50
            if (r1 != 0) goto L2a
            r5.setCloseIconPressed(r2)
        L2a:
            r0 = r3
            goto L51
        L2c:
            boolean r0 = r5.D0
            if (r0 == 0) goto L45
            r5.playSoundEffect(r2)
            android.view.View$OnClickListener r0 = r5.z0
            if (r0 == 0) goto L3a
            r0.onClick(r5)
        L3a:
            boolean r0 = r5.L0
            if (r0 == 0) goto L43
            cx2 r0 = r5.K0
            r0.x(r3, r3)
        L43:
            r0 = r3
            goto L46
        L45:
            r0 = r2
        L46:
            r5.setCloseIconPressed(r2)
            goto L51
        L4a:
            if (r1 == 0) goto L50
            r5.setCloseIconPressed(r3)
            goto L2a
        L50:
            r0 = r2
        L51:
            if (r0 != 0) goto L59
            boolean r5 = super.onTouchEvent(r6)
            if (r5 == 0) goto L5a
        L59:
            r2 = r3
        L5a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.J0 = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.y0) {
            super.setBackground(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.y0) {
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i) {
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
    }

    public void setCheckable(boolean z) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.A(z);
        }
    }

    public void setCheckableResource(int i) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.A(ex2Var.u1.getResources().getBoolean(i));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        ex2 ex2Var = this.w0;
        if (ex2Var == null) {
            this.C0 = z;
        } else if (ex2Var.g1) {
            super.setChecked(z);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.B(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z) {
        setCheckedIconVisible(z);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i) {
        setCheckedIconVisible(i);
    }

    public void setCheckedIconResource(int i) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.B(am7.n(ex2Var.u1, i));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.C(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.C(d8.r(ex2Var.u1, i));
        }
    }

    public void setCheckedIconVisible(int i) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.D(ex2Var.u1.getResources().getBoolean(i));
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        ex2 ex2Var = this.w0;
        if (ex2Var == null || ex2Var.O0 == colorStateList) {
            return;
        }
        ex2Var.O0 = colorStateList;
        ex2Var.onStateChange(ex2Var.getState());
    }

    public void setChipBackgroundColorResource(int i) {
        ColorStateList colorStateListR;
        ex2 ex2Var = this.w0;
        if (ex2Var == null || ex2Var.O0 == (colorStateListR = d8.r(ex2Var.u1, i))) {
            return;
        }
        ex2Var.O0 = colorStateListR;
        ex2Var.onStateChange(ex2Var.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.E(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.E(ex2Var.u1.getResources().getDimension(i));
        }
    }

    public void setChipDrawable(ex2 ex2Var) {
        ex2 ex2Var2 = this.w0;
        if (ex2Var2 != ex2Var) {
            if (ex2Var2 != null) {
                ex2Var2.R1 = new WeakReference(null);
            }
            this.w0 = ex2Var;
            ex2Var.T1 = false;
            ex2Var.R1 = new WeakReference(this);
            d(this.I0);
        }
    }

    public void setChipEndPadding(float f) {
        ex2 ex2Var = this.w0;
        if (ex2Var == null || ex2Var.t1 == f) {
            return;
        }
        ex2Var.t1 = f;
        ex2Var.invalidateSelf();
        ex2Var.y();
    }

    public void setChipEndPaddingResource(int i) throws Resources.NotFoundException {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            float dimension = ex2Var.u1.getResources().getDimension(i);
            if (ex2Var.t1 != dimension) {
                ex2Var.t1 = dimension;
                ex2Var.invalidateSelf();
                ex2Var.y();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.F(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z) {
        setChipIconVisible(z);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i) {
        setChipIconVisible(i);
    }

    public void setChipIconResource(int i) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.F(am7.n(ex2Var.u1, i));
        }
    }

    public void setChipIconSize(float f) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.G(f);
        }
    }

    public void setChipIconSizeResource(int i) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.G(ex2Var.u1.getResources().getDimension(i));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.H(colorStateList);
        }
    }

    public void setChipIconTintResource(int i) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.H(d8.r(ex2Var.u1, i));
        }
    }

    public void setChipIconVisible(int i) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.I(ex2Var.u1.getResources().getBoolean(i));
        }
    }

    public void setChipMinHeight(float f) {
        ex2 ex2Var = this.w0;
        if (ex2Var == null || ex2Var.P0 == f) {
            return;
        }
        ex2Var.P0 = f;
        ex2Var.invalidateSelf();
        ex2Var.y();
    }

    public void setChipMinHeightResource(int i) throws Resources.NotFoundException {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            float dimension = ex2Var.u1.getResources().getDimension(i);
            if (ex2Var.P0 != dimension) {
                ex2Var.P0 = dimension;
                ex2Var.invalidateSelf();
                ex2Var.y();
            }
        }
    }

    public void setChipStartPadding(float f) {
        ex2 ex2Var = this.w0;
        if (ex2Var == null || ex2Var.m1 == f) {
            return;
        }
        ex2Var.m1 = f;
        ex2Var.invalidateSelf();
        ex2Var.y();
    }

    public void setChipStartPaddingResource(int i) throws Resources.NotFoundException {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            float dimension = ex2Var.u1.getResources().getDimension(i);
            if (ex2Var.m1 != dimension) {
                ex2Var.m1 = dimension;
                ex2Var.invalidateSelf();
                ex2Var.y();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.J(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.J(d8.r(ex2Var.u1, i));
        }
    }

    public void setChipStrokeWidth(float f) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.K(f);
        }
    }

    public void setChipStrokeWidthResource(int i) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.K(ex2Var.u1.getResources().getDimension(i));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i) {
        setText(getResources().getString(i));
    }

    public void setCloseIcon(Drawable drawable) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.L(drawable);
        }
        g();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        ex2 ex2Var = this.w0;
        if (ex2Var == null || ex2Var.f1 == charSequence) {
            return;
        }
        ok0 ok0VarC = ok0.c();
        ex2Var.f1 = ok0VarC.d(charSequence, ok0VarC.c);
        ex2Var.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z) {
        setCloseIconVisible(z);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i) {
        setCloseIconVisible(i);
    }

    public void setCloseIconEndPadding(float f) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.M(f);
        }
    }

    public void setCloseIconEndPaddingResource(int i) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.M(ex2Var.u1.getResources().getDimension(i));
        }
    }

    public void setCloseIconResource(int i) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.L(am7.n(ex2Var.u1, i));
        }
        g();
    }

    public void setCloseIconSize(float f) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.N(f);
        }
    }

    public void setCloseIconSizeResource(int i) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.N(ex2Var.u1.getResources().getDimension(i));
        }
    }

    public void setCloseIconStartPadding(float f) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.O(f);
        }
    }

    public void setCloseIconStartPaddingResource(int i) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.O(ex2Var.u1.getResources().getDimension(i));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.P(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.P(d8.r(ex2Var.u1, i));
        }
    }

    public void setCloseIconVisible(int i) {
        setCloseIconVisible(getResources().getBoolean(i));
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.k(f);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.w0 == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.S1 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        this.G0 = z;
        d(this.I0);
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (i != 8388627) {
            return;
        }
        super.setGravity(i);
    }

    public void setHideMotionSpec(q69 q69Var) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.l1 = q69Var;
        }
    }

    public void setHideMotionSpecResource(int i) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.l1 = q69.a(ex2Var.u1, i);
        }
    }

    public void setIconEndPadding(float f) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.R(f);
        }
    }

    public void setIconEndPaddingResource(int i) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.R(ex2Var.u1.getResources().getDimension(i));
        }
    }

    public void setIconStartPadding(float f) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.S(f);
        }
    }

    public void setIconStartPaddingResource(int i) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.S(ex2Var.u1.getResources().getDimension(i));
        }
    }

    @Override // defpackage.iw7
    public void setInternalOnCheckedChangeListener(hw7 hw7Var) {
        this.B0 = hw7Var;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        if (this.w0 == null) {
            return;
        }
        super.setLayoutDirection(i);
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i) {
        super.setMaxWidth(i);
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.U1 = i;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.A0 = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.z0 = onClickListener;
        g();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.T(colorStateList);
        }
        if (this.w0.P1) {
            return;
        }
        h();
    }

    public void setRippleColorResource(int i) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.T(d8.r(ex2Var.u1, i));
            if (this.w0.P1) {
                return;
            }
            h();
        }
    }

    @Override // defpackage.pad
    public void setShapeAppearanceModel(ead eadVar) {
        this.w0.setShapeAppearanceModel(eadVar);
    }

    public void setShowMotionSpec(q69 q69Var) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.k1 = q69Var;
        }
    }

    public void setShowMotionSpecResource(int i) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.k1 = q69.a(ex2Var.u1, i);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z) {
        if (!z) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        ex2 ex2Var = this.w0;
        if (ex2Var == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(ex2Var.T1 ? null : charSequence, bufferType);
        ex2 ex2Var2 = this.w0;
        if (ex2Var2 == null || TextUtils.equals(ex2Var2.U0, charSequence)) {
            return;
        }
        ex2Var2.U0 = charSequence;
        ex2Var2.A1.e = true;
        ex2Var2.invalidateSelf();
        ex2Var2.y();
    }

    public void setTextAppearance(afe afeVar) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.A1.c(afeVar, ex2Var.u1);
        }
        j();
    }

    public void setTextAppearanceResource(int i) {
        setTextAppearance(getContext(), i);
    }

    public void setTextEndPadding(float f) {
        ex2 ex2Var = this.w0;
        if (ex2Var == null || ex2Var.q1 == f) {
            return;
        }
        ex2Var.q1 = f;
        ex2Var.invalidateSelf();
        ex2Var.y();
    }

    public void setTextEndPaddingResource(int i) throws Resources.NotFoundException {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            float dimension = ex2Var.u1.getResources().getDimension(i);
            if (ex2Var.q1 != dimension) {
                ex2Var.q1 = dimension;
                ex2Var.invalidateSelf();
                ex2Var.y();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            float fApplyDimension = TypedValue.applyDimension(i, f, getResources().getDisplayMetrics());
            ife ifeVar = ex2Var.A1;
            afe afeVar = ifeVar.g;
            if (afeVar != null) {
                afeVar.k = fApplyDimension;
                ifeVar.a.setTextSize(fApplyDimension);
                ex2Var.a();
            }
        }
        j();
    }

    public void setTextStartPadding(float f) {
        ex2 ex2Var = this.w0;
        if (ex2Var == null || ex2Var.p1 == f) {
            return;
        }
        ex2Var.p1 = f;
        ex2Var.invalidateSelf();
        ex2Var.y();
    }

    public void setTextStartPaddingResource(int i) throws Resources.NotFoundException {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            float dimension = ex2Var.u1.getResources().getDimension(i);
            if (ex2Var.p1 != dimension) {
                ex2Var.p1 = dimension;
                ex2Var.invalidateSelf();
                ex2Var.y();
            }
        }
    }

    public void setCloseIconVisible(boolean z) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.Q(z);
        }
        g();
    }

    public void setCheckedIconVisible(boolean z) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.D(z);
        }
    }

    public void setChipIconVisible(boolean z) {
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            ex2Var.I(z);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            Context context2 = ex2Var.u1;
            ex2Var.A1.c(new afe(context2, i), context2);
        }
        j();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        ex2 ex2Var = this.w0;
        if (ex2Var != null) {
            Context context = ex2Var.u1;
            ex2Var.A1.c(new afe(context, i), context);
        }
        j();
    }
}
