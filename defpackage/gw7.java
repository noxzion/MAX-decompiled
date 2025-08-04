package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final class gw7 extends AppCompatCheckBox {
    public static final int Q0 = kvb.Widget_MaterialComponents_CompoundButton_CheckBox;
    public static final int[] R0 = {wlb.state_indeterminate};
    public static final int[] S0;
    public static final int[][] T0;
    public static final int U0;
    public boolean A0;
    public boolean B0;
    public CharSequence C0;
    public Drawable D0;
    public Drawable E0;
    public boolean F0;
    public ColorStateList G0;
    public ColorStateList H0;
    public PorterDuff.Mode I0;
    public int J0;
    public int[] K0;
    public boolean L0;
    public CharSequence M0;
    public CompoundButton.OnCheckedChangeListener N0;
    public final sf O0;
    public final mi0 P0;
    public final LinkedHashSet w0;
    public final LinkedHashSet x0;
    public ColorStateList y0;
    public boolean z0;

    static {
        int i = wlb.state_error;
        S0 = new int[]{i};
        T0 = new int[][]{new int[]{R.attr.state_enabled, i}, new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
        U0 = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public gw7(Context context, AttributeSet attributeSet) {
        int i = wlb.checkboxStyle;
        int i2 = Q0;
        super(tw7.a(context, attributeSet, i, i2), attributeSet, i);
        this.w0 = new LinkedHashSet();
        this.x0 = new LinkedHashSet();
        Context context2 = getContext();
        int i3 = bob.mtrl_checkbox_button_checked_unchecked;
        sf sfVar = new sf(context2);
        Resources resources = context2.getResources();
        Resources.Theme theme = context2.getTheme();
        ThreadLocal threadLocal = ubc.a;
        Drawable drawableA = obc.a(resources, i3, theme);
        sfVar.a = drawableA;
        drawableA.setCallback(sfVar.Y);
        new rf(sfVar.a.getConstantState());
        this.O0 = sfVar;
        this.P0 = new mi0(this, 2);
        Context context3 = getContext();
        this.D0 = m93.a(this);
        this.G0 = getSuperButtonTintList();
        setSupportButtonTintList(null);
        int[] iArr = xvb.MaterialCheckBox;
        she.a(context3, attributeSet, i, i2);
        she.b(context3, attributeSet, iArr, i, i2, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context3.obtainStyledAttributes(attributeSet, iArr, i, i2);
        ydc ydcVar = new ydc(context3, typedArrayObtainStyledAttributes);
        this.E0 = ydcVar.y(xvb.MaterialCheckBox_buttonIcon);
        if (this.D0 != null && bm3.E(wlb.isMaterial3Theme, context3, false)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(xvb.MaterialCheckBox_android_button, 0);
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(xvb.MaterialCheckBox_buttonCompat, 0);
            if (resourceId == U0 && resourceId2 == 0) {
                super.setButtonDrawable((Drawable) null);
                this.D0 = am7.n(context3, bob.mtrl_checkbox_button);
                this.F0 = true;
                if (this.E0 == null) {
                    this.E0 = am7.n(context3, bob.mtrl_checkbox_button_icon);
                }
            }
        }
        this.H0 = wx3.h(context3, ydcVar, xvb.MaterialCheckBox_buttonIconTint);
        this.I0 = gwf.F(typedArrayObtainStyledAttributes.getInt(xvb.MaterialCheckBox_buttonIconTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.z0 = typedArrayObtainStyledAttributes.getBoolean(xvb.MaterialCheckBox_useMaterialThemeColors, false);
        this.A0 = typedArrayObtainStyledAttributes.getBoolean(xvb.MaterialCheckBox_centerIfNoTextEnabled, true);
        this.B0 = typedArrayObtainStyledAttributes.getBoolean(xvb.MaterialCheckBox_errorShown, false);
        this.C0 = typedArrayObtainStyledAttributes.getText(xvb.MaterialCheckBox_errorAccessibilityLabel);
        if (typedArrayObtainStyledAttributes.hasValue(xvb.MaterialCheckBox_checkedState)) {
            setCheckedState(typedArrayObtainStyledAttributes.getInt(xvb.MaterialCheckBox_checkedState, 0));
        }
        ydcVar.E();
        b();
    }

    private String getButtonStateDescription() {
        int i = this.J0;
        return i == 1 ? getResources().getString(wsb.mtrl_checkbox_state_description_checked) : i == 0 ? getResources().getString(wsb.mtrl_checkbox_state_description_unchecked) : getResources().getString(wsb.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.y0 == null) {
            int iR = vx3.r(this, wlb.colorControlActivated);
            int iR2 = vx3.r(this, wlb.colorError);
            int iR3 = vx3.r(this, wlb.colorSurface);
            int iR4 = vx3.r(this, wlb.colorOnSurface);
            this.y0 = new ColorStateList(T0, new int[]{vx3.C(iR3, 1.0f, iR2), vx3.C(iR3, 1.0f, iR), vx3.C(iR3, 0.54f, iR4), vx3.C(iR3, 0.38f, iR4), vx3.C(iR3, 0.38f, iR4)});
        }
        return this.y0;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.G0;
        return colorStateList != null ? colorStateList : super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    public final void b() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        l6 l6Var;
        Drawable drawableMutate = this.D0;
        ColorStateList colorStateList3 = this.G0;
        PorterDuff.Mode modeB = l93.b(this);
        if (drawableMutate == null) {
            drawableMutate = null;
        } else if (colorStateList3 != null) {
            drawableMutate = drawableMutate.mutate();
            if (modeB != null) {
                um4.i(drawableMutate, modeB);
            }
        }
        this.D0 = drawableMutate;
        Drawable drawableMutate2 = this.E0;
        ColorStateList colorStateList4 = this.H0;
        PorterDuff.Mode mode = this.I0;
        if (drawableMutate2 == null) {
            drawableMutate2 = null;
        } else if (colorStateList4 != null) {
            drawableMutate2 = drawableMutate2.mutate();
            if (mode != null) {
                um4.i(drawableMutate2, mode);
            }
        }
        this.E0 = drawableMutate2;
        if (this.F0) {
            sf sfVar = this.O0;
            if (sfVar != null) {
                Drawable drawable = sfVar.a;
                mi0 mi0Var = this.P0;
                if (drawable != null) {
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
                    if (mi0Var.a == null) {
                        mi0Var.a = new me(mi0Var);
                    }
                    animatedVectorDrawable.unregisterAnimationCallback(mi0Var.a);
                }
                ArrayList arrayList = sfVar.X;
                qf qfVar = sfVar.b;
                if (arrayList != null && mi0Var != null) {
                    arrayList.remove(mi0Var);
                    if (sfVar.X.size() == 0 && (l6Var = sfVar.o) != null) {
                        qfVar.b.removeListener(l6Var);
                        sfVar.o = null;
                    }
                }
                Drawable drawable2 = sfVar.a;
                if (drawable2 != null) {
                    AnimatedVectorDrawable animatedVectorDrawable2 = (AnimatedVectorDrawable) drawable2;
                    if (mi0Var.a == null) {
                        mi0Var.a = new me(mi0Var);
                    }
                    animatedVectorDrawable2.registerAnimationCallback(mi0Var.a);
                } else if (mi0Var != null) {
                    if (sfVar.X == null) {
                        sfVar.X = new ArrayList();
                    }
                    if (!sfVar.X.contains(mi0Var)) {
                        sfVar.X.add(mi0Var);
                        if (sfVar.o == null) {
                            sfVar.o = new l6(1, sfVar);
                        }
                        qfVar.b.addListener(sfVar.o);
                    }
                }
            }
            Drawable drawable3 = this.D0;
            if ((drawable3 instanceof AnimatedStateListDrawable) && sfVar != null) {
                ((AnimatedStateListDrawable) drawable3).addTransition(lob.checked, lob.unchecked, sfVar, false);
                ((AnimatedStateListDrawable) this.D0).addTransition(lob.indeterminate, lob.unchecked, sfVar, false);
            }
        }
        Drawable drawable4 = this.D0;
        if (drawable4 != null && (colorStateList2 = this.G0) != null) {
            um4.h(drawable4, colorStateList2);
        }
        Drawable drawable5 = this.E0;
        if (drawable5 != null && (colorStateList = this.H0) != null) {
            um4.h(drawable5, colorStateList);
        }
        Drawable drawable6 = this.D0;
        Drawable drawable7 = this.E0;
        if (drawable6 == null) {
            drawable6 = drawable7;
        } else if (drawable7 != null) {
            int intrinsicWidth = drawable7.getIntrinsicWidth();
            if (intrinsicWidth == -1) {
                intrinsicWidth = drawable6.getIntrinsicWidth();
            }
            int intrinsicHeight = drawable7.getIntrinsicHeight();
            if (intrinsicHeight == -1) {
                intrinsicHeight = drawable6.getIntrinsicHeight();
            }
            if (intrinsicWidth > drawable6.getIntrinsicWidth() || intrinsicHeight > drawable6.getIntrinsicHeight()) {
                float f = intrinsicWidth / intrinsicHeight;
                if (f >= drawable6.getIntrinsicWidth() / drawable6.getIntrinsicHeight()) {
                    int intrinsicWidth2 = drawable6.getIntrinsicWidth();
                    intrinsicHeight = (int) (intrinsicWidth2 / f);
                    intrinsicWidth = intrinsicWidth2;
                } else {
                    intrinsicHeight = drawable6.getIntrinsicHeight();
                    intrinsicWidth = (int) (f * intrinsicHeight);
                }
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable6, drawable7});
            layerDrawable.setLayerSize(1, intrinsicWidth, intrinsicHeight);
            layerDrawable.setLayerGravity(1, 17);
            drawable6 = layerDrawable;
        }
        super.setButtonDrawable(drawable6);
        refreshDrawableState();
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.D0;
    }

    public Drawable getButtonIconDrawable() {
        return this.E0;
    }

    public ColorStateList getButtonIconTintList() {
        return this.H0;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.I0;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.G0;
    }

    public int getCheckedState() {
        return this.J0;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.C0;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
        return this.J0 == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.z0 && this.G0 == null && this.H0 == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrCopyOf;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, R0);
        }
        if (this.B0) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, S0);
        }
        int i2 = 0;
        while (true) {
            if (i2 >= iArrOnCreateDrawableState.length) {
                iArrCopyOf = Arrays.copyOf(iArrOnCreateDrawableState, iArrOnCreateDrawableState.length + 1);
                iArrCopyOf[iArrOnCreateDrawableState.length] = 16842912;
                break;
            }
            int i3 = iArrOnCreateDrawableState[i2];
            if (i3 == 16842912) {
                iArrCopyOf = iArrOnCreateDrawableState;
                break;
            }
            if (i3 == 0) {
                iArrCopyOf = (int[]) iArrOnCreateDrawableState.clone();
                iArrCopyOf[i2] = 16842912;
                break;
            }
            i2++;
        }
        this.K0 = iArrCopyOf;
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable drawableA;
        if (!this.A0 || !TextUtils.isEmpty(getText()) || (drawableA = m93.a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - drawableA.getIntrinsicWidth()) / 2) * (gwf.z(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = drawableA.getBounds();
            um4.f(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && this.B0) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.C0));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof fw7)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        fw7 fw7Var = (fw7) parcelable;
        super.onRestoreInstanceState(fw7Var.getSuperState());
        setCheckedState(fw7Var.a);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        fw7 fw7Var = new fw7(super.onSaveInstanceState());
        fw7Var.a = getCheckedState();
        return fw7Var;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(am7.n(getContext(), i));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.E0 = drawable;
        b();
    }

    public void setButtonIconDrawableResource(int i) {
        setButtonIconDrawable(am7.n(getContext(), i));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.H0 == colorStateList) {
            return;
        }
        this.H0 = colorStateList;
        b();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.I0 == mode) {
            return;
        }
        this.I0 = mode;
        b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.G0 == colorStateList) {
            return;
        }
        this.G0 = colorStateList;
        b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        b();
    }

    public void setCenterIfNoTextEnabled(boolean z) {
        this.A0 = z;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        setCheckedState(z ? 1 : 0);
    }

    public void setCheckedState(int i) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.J0 != i) {
            this.J0 = i;
            super.setChecked(i == 1);
            refreshDrawableState();
            if (Build.VERSION.SDK_INT >= 30 && this.M0 == null) {
                super.setStateDescription(getButtonStateDescription());
            }
            if (this.L0) {
                return;
            }
            this.L0 = true;
            LinkedHashSet linkedHashSet = this.x0;
            if (linkedHashSet != null) {
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    hr1.r(it.next());
                    throw null;
                }
            }
            if (this.J0 != 2 && (onCheckedChangeListener = this.N0) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            AutofillManager autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class);
            if (autofillManager != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.L0 = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.C0 = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i) {
        setErrorAccessibilityLabel(i != 0 ? getResources().getText(i) : null);
    }

    public void setErrorShown(boolean z) {
        if (this.B0 == z) {
            return;
        }
        this.B0 = z;
        refreshDrawableState();
        Iterator it = this.w0.iterator();
        if (it.hasNext()) {
            hr1.r(it.next());
            throw null;
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.N0 = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.M0 = charSequence;
        if (charSequence != null) {
            super.setStateDescription(charSequence);
        } else {
            if (Build.VERSION.SDK_INT < 30 || charSequence != null) {
                return;
            }
            super.setStateDescription(getButtonStateDescription());
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.z0 = z;
        if (z) {
            l93.c(this, getMaterialThemeColorsTintList());
        } else {
            l93.c(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.D0 = drawable;
        this.F0 = false;
        b();
    }
}
