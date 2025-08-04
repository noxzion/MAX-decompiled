package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatButton;
import defpackage.a0;
import defpackage.am7;
import defpackage.buf;
import defpackage.d8;
import defpackage.ead;
import defpackage.eaf;
import defpackage.ez3;
import defpackage.gwf;
import defpackage.hr1;
import defpackage.kvb;
import defpackage.pad;
import defpackage.she;
import defpackage.tw7;
import defpackage.u5g;
import defpackage.um4;
import defpackage.wlb;
import defpackage.wx3;
import defpackage.xv7;
import defpackage.xvb;
import defpackage.yv7;
import defpackage.zv7;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class MaterialButton extends AppCompatButton implements Checkable, pad {
    public static final int[] J0 = {R.attr.state_checkable};
    public static final int[] K0 = {R.attr.state_checked};
    public static final int L0 = kvb.Widget_MaterialComponents_Button;
    public Drawable A0;
    public String B0;
    public int C0;
    public int D0;
    public int E0;
    public int F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public final zv7 o;
    public final LinkedHashSet w0;
    public xv7 x0;
    public PorterDuff.Mode y0;
    public ColorStateList z0;

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButton(Context context, AttributeSet attributeSet) {
        int i = wlb.materialButtonStyle;
        int i2 = L0;
        super(tw7.a(context, attributeSet, i, i2), attributeSet, i);
        this.w0 = new LinkedHashSet();
        this.G0 = false;
        this.H0 = false;
        Context context2 = getContext();
        TypedArray typedArrayD = she.d(context2, attributeSet, xvb.MaterialButton, i, i2, new int[0]);
        this.F0 = typedArrayD.getDimensionPixelSize(xvb.MaterialButton_iconPadding, 0);
        int i3 = typedArrayD.getInt(xvb.MaterialButton_iconTintMode, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.y0 = gwf.F(i3, mode);
        this.z0 = wx3.i(getContext(), typedArrayD, xvb.MaterialButton_iconTint);
        this.A0 = wx3.k(getContext(), typedArrayD, xvb.MaterialButton_icon);
        this.I0 = typedArrayD.getInteger(xvb.MaterialButton_iconGravity, 1);
        this.C0 = typedArrayD.getDimensionPixelSize(xvb.MaterialButton_iconSize, 0);
        zv7 zv7Var = new zv7(this, ead.b(context2, attributeSet, i, i2).c());
        this.o = zv7Var;
        zv7Var.c = typedArrayD.getDimensionPixelOffset(xvb.MaterialButton_android_insetLeft, 0);
        zv7Var.d = typedArrayD.getDimensionPixelOffset(xvb.MaterialButton_android_insetRight, 0);
        zv7Var.e = typedArrayD.getDimensionPixelOffset(xvb.MaterialButton_android_insetTop, 0);
        zv7Var.f = typedArrayD.getDimensionPixelOffset(xvb.MaterialButton_android_insetBottom, 0);
        if (typedArrayD.hasValue(xvb.MaterialButton_cornerRadius)) {
            int dimensionPixelSize = typedArrayD.getDimensionPixelSize(xvb.MaterialButton_cornerRadius, -1);
            zv7Var.g = dimensionPixelSize;
            float f = dimensionPixelSize;
            buf bufVarE = zv7Var.b.e();
            bufVarE.e = new a0(f);
            bufVarE.f = new a0(f);
            bufVarE.g = new a0(f);
            bufVarE.h = new a0(f);
            zv7Var.c(bufVarE.c());
            zv7Var.p = true;
        }
        zv7Var.h = typedArrayD.getDimensionPixelSize(xvb.MaterialButton_strokeWidth, 0);
        zv7Var.i = gwf.F(typedArrayD.getInt(xvb.MaterialButton_backgroundTintMode, -1), mode);
        zv7Var.j = wx3.i(getContext(), typedArrayD, xvb.MaterialButton_backgroundTint);
        zv7Var.k = wx3.i(getContext(), typedArrayD, xvb.MaterialButton_strokeColor);
        zv7Var.l = wx3.i(getContext(), typedArrayD, xvb.MaterialButton_rippleColor);
        zv7Var.q = typedArrayD.getBoolean(xvb.MaterialButton_android_checkable, false);
        zv7Var.t = typedArrayD.getDimensionPixelSize(xvb.MaterialButton_elevation, 0);
        zv7Var.r = typedArrayD.getBoolean(xvb.MaterialButton_toggleCheckedStateOnClick, true);
        WeakHashMap weakHashMap = eaf.a;
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int paddingEnd = getPaddingEnd();
        int paddingBottom = getPaddingBottom();
        if (typedArrayD.hasValue(xvb.MaterialButton_android_background)) {
            zv7Var.o = true;
            setSupportBackgroundTintList(zv7Var.j);
            setSupportBackgroundTintMode(zv7Var.i);
        } else {
            zv7Var.e();
        }
        setPaddingRelative(paddingStart + zv7Var.c, paddingTop + zv7Var.e, paddingEnd + zv7Var.d, paddingBottom + zv7Var.f);
        typedArrayD.recycle();
        setCompoundDrawablePadding(this.F0);
        e(this.A0 != null);
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        return textAlignment != 1 ? (textAlignment == 6 || textAlignment == 3) ? Layout.Alignment.ALIGN_OPPOSITE : textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER : getGravityTextAlignment();
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        return gravity != 1 ? (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i = 0; i < lineCount; i++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i));
        }
        return (int) Math.ceil(fMax);
    }

    public final boolean b() {
        zv7 zv7Var = this.o;
        return zv7Var != null && zv7Var.q;
    }

    public final boolean c() {
        zv7 zv7Var = this.o;
        return (zv7Var == null || zv7Var.o) ? false : true;
    }

    public final void d() {
        int i = this.I0;
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z) {
            setCompoundDrawablesRelative(this.A0, null, null, null);
            return;
        }
        if (i == 3 || i == 4) {
            setCompoundDrawablesRelative(null, null, this.A0, null);
        } else if (i == 16 || i == 32) {
            setCompoundDrawablesRelative(null, this.A0, null, null);
        }
    }

    public final void e(boolean z) {
        Drawable drawable = this.A0;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.A0 = drawableMutate;
            um4.h(drawableMutate, this.z0);
            PorterDuff.Mode mode = this.y0;
            if (mode != null) {
                um4.i(this.A0, mode);
            }
            int intrinsicWidth = this.C0;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.A0.getIntrinsicWidth();
            }
            int intrinsicHeight = this.C0;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.A0.getIntrinsicHeight();
            }
            Drawable drawable2 = this.A0;
            int i = this.D0;
            int i2 = this.E0;
            drawable2.setBounds(i, i2, intrinsicWidth + i, intrinsicHeight + i2);
            this.A0.setVisible(true, z);
        }
        if (z) {
            d();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        int i3 = this.I0;
        if (((i3 == 1 || i3 == 2) && drawable3 != this.A0) || (((i3 == 3 || i3 == 4) && drawable5 != this.A0) || ((i3 == 16 || i3 == 32) && drawable4 != this.A0))) {
            d();
        }
    }

    public final void f(int i, int i2) {
        if (this.A0 == null || getLayout() == null) {
            return;
        }
        int i3 = this.I0;
        if (!(i3 == 1 || i3 == 2) && i3 != 3 && i3 != 4) {
            if (i3 == 16 || i3 == 32) {
                this.D0 = 0;
                if (i3 == 16) {
                    this.E0 = 0;
                    e(false);
                    return;
                }
                int intrinsicHeight = this.C0;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.A0.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i2 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.F0) - getPaddingBottom()) / 2);
                if (this.E0 != iMax) {
                    this.E0 = iMax;
                    e(false);
                    return;
                }
                return;
            }
            return;
        }
        this.E0 = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i4 = this.I0;
        if (i4 == 1 || i4 == 3 || ((i4 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i4 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.D0 = 0;
            e(false);
            return;
        }
        int intrinsicWidth = this.C0;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.A0.getIntrinsicWidth();
        }
        int textLayoutWidth = i - getTextLayoutWidth();
        WeakHashMap weakHashMap = eaf.a;
        int paddingEnd = (((textLayoutWidth - getPaddingEnd()) - intrinsicWidth) - this.F0) - getPaddingStart();
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            paddingEnd /= 2;
        }
        if ((getLayoutDirection() == 1) != (this.I0 == 4)) {
            paddingEnd = -paddingEnd;
        }
        if (this.D0 != paddingEnd) {
            this.D0 = paddingEnd;
            e(false);
        }
    }

    public String getA11yClassName() {
        if (TextUtils.isEmpty(this.B0)) {
            return (b() ? CompoundButton.class : Button.class).getName();
        }
        return this.B0;
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (c()) {
            return this.o.g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.A0;
    }

    public int getIconGravity() {
        return this.I0;
    }

    public int getIconPadding() {
        return this.F0;
    }

    public int getIconSize() {
        return this.C0;
    }

    public ColorStateList getIconTint() {
        return this.z0;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.y0;
    }

    public int getInsetBottom() {
        return this.o.f;
    }

    public int getInsetTop() {
        return this.o.e;
    }

    public ColorStateList getRippleColor() {
        if (c()) {
            return this.o.l;
        }
        return null;
    }

    public ead getShapeAppearanceModel() {
        if (c()) {
            return this.o.b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (c()) {
            return this.o.k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (c()) {
            return this.o.h;
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public ColorStateList getSupportBackgroundTintList() {
        return c() ? this.o.j : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return c() ? this.o.i : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.G0;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (c()) {
            ez3.Z(this, this.o.b(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (b()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, J0);
        }
        if (this.G0) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, K0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.G0);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(b());
        accessibilityNodeInfo.setChecked(this.G0);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        f(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof yv7)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        yv7 yv7Var = (yv7) parcelable;
        super.onRestoreInstanceState(yv7Var.a);
        setChecked(yv7Var.c);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        yv7 yv7Var = new yv7(super.onSaveInstanceState());
        yv7Var.c = this.G0;
        return yv7Var;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        f(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (this.o.r) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.A0 != null) {
            if (this.A0.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.B0 = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (!c()) {
            super.setBackgroundColor(i);
            return;
        }
        zv7 zv7Var = this.o;
        if (zv7Var.b(false) != null) {
            zv7Var.b(false).setTint(i);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!c()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        zv7 zv7Var = this.o;
        zv7Var.o = true;
        ColorStateList colorStateList = zv7Var.j;
        MaterialButton materialButton = zv7Var.a;
        materialButton.setSupportBackgroundTintList(colorStateList);
        materialButton.setSupportBackgroundTintMode(zv7Var.i);
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? am7.n(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z) {
        if (c()) {
            this.o.q = z;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (b() && isEnabled() && this.G0 != z) {
            this.G0 = z;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) getParent();
                boolean z2 = this.G0;
                if (!materialButtonToggleGroup.x0) {
                    materialButtonToggleGroup.b(getId(), z2);
                }
            }
            if (this.H0) {
                return;
            }
            this.H0 = true;
            Iterator it = this.w0.iterator();
            if (it.hasNext()) {
                hr1.r(it.next());
                throw null;
            }
            this.H0 = false;
        }
    }

    public void setCornerRadius(int i) {
        if (c()) {
            zv7 zv7Var = this.o;
            if (zv7Var.p && zv7Var.g == i) {
                return;
            }
            zv7Var.g = i;
            zv7Var.p = true;
            float f = i;
            buf bufVarE = zv7Var.b.e();
            bufVarE.e = new a0(f);
            bufVarE.f = new a0(f);
            bufVarE.g = new a0(f);
            bufVarE.h = new a0(f);
            zv7Var.c(bufVarE.c());
        }
    }

    public void setCornerRadiusResource(int i) {
        if (c()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        if (c()) {
            this.o.b(false).k(f);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.A0 != drawable) {
            this.A0 = drawable;
            e(true);
            f(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i) {
        if (this.I0 != i) {
            this.I0 = i;
            f(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i) {
        if (this.F0 != i) {
            this.F0 = i;
            setCompoundDrawablePadding(i);
        }
    }

    public void setIconResource(int i) {
        setIcon(i != 0 ? am7.n(getContext(), i) : null);
    }

    public void setIconSize(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.C0 != i) {
            this.C0 = i;
            e(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.z0 != colorStateList) {
            this.z0 = colorStateList;
            e(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.y0 != mode) {
            this.y0 = mode;
            e(false);
        }
    }

    public void setIconTintResource(int i) {
        setIconTint(d8.r(getContext(), i));
    }

    public void setInsetBottom(int i) {
        zv7 zv7Var = this.o;
        zv7Var.d(zv7Var.e, i);
    }

    public void setInsetTop(int i) {
        zv7 zv7Var = this.o;
        zv7Var.d(i, zv7Var.f);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(xv7 xv7Var) {
        this.x0 = xv7Var;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        xv7 xv7Var = this.x0;
        if (xv7Var != null) {
            ((MaterialButtonToggleGroup) ((u5g) xv7Var).b).invalidate();
        }
        super.setPressed(z);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (c()) {
            zv7 zv7Var = this.o;
            if (zv7Var.l != colorStateList) {
                zv7Var.l = colorStateList;
                MaterialButton materialButton = zv7Var.a;
                if (materialButton.getBackground() instanceof RippleDrawable) {
                    RippleDrawable rippleDrawable = (RippleDrawable) materialButton.getBackground();
                    if (colorStateList == null) {
                        colorStateList = ColorStateList.valueOf(0);
                    }
                    rippleDrawable.setColor(colorStateList);
                }
            }
        }
    }

    public void setRippleColorResource(int i) {
        if (c()) {
            setRippleColor(d8.r(getContext(), i));
        }
    }

    @Override // defpackage.pad
    public void setShapeAppearanceModel(ead eadVar) {
        if (!c()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.o.c(eadVar);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z) {
        if (c()) {
            zv7 zv7Var = this.o;
            zv7Var.n = z;
            zv7Var.f();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (c()) {
            zv7 zv7Var = this.o;
            if (zv7Var.k != colorStateList) {
                zv7Var.k = colorStateList;
                zv7Var.f();
            }
        }
    }

    public void setStrokeColorResource(int i) {
        if (c()) {
            setStrokeColor(d8.r(getContext(), i));
        }
    }

    public void setStrokeWidth(int i) {
        if (c()) {
            zv7 zv7Var = this.o;
            if (zv7Var.h != i) {
                zv7Var.h = i;
                zv7Var.f();
            }
        }
    }

    public void setStrokeWidthResource(int i) {
        if (c()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!c()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        zv7 zv7Var = this.o;
        if (zv7Var.j != colorStateList) {
            zv7Var.j = colorStateList;
            if (zv7Var.b(false) != null) {
                um4.h(zv7Var.b(false), zv7Var.j);
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!c()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        zv7 zv7Var = this.o;
        if (zv7Var.i != mode) {
            zv7Var.i = mode;
            if (zv7Var.b(false) == null || zv7Var.i == null) {
                return;
            }
            um4.i(zv7Var.b(false), zv7Var.i);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i) {
        super.setTextAlignment(i);
        f(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z) {
        this.o.r = z;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.G0);
    }
}
