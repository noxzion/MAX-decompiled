package defpackage;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.Filterable;
import android.widget.ListAdapter;
import com.google.android.material.textfield.TextInputLayout;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class qv7 extends jm {
    public final float A0;
    public ColorStateList B0;
    public int C0;
    public ColorStateList D0;
    public final xg7 w0;
    public final AccessibilityManager x0;
    public final Rect y0;
    public final int z0;

    /* JADX WARN: Illegal instructions before constructor call */
    public qv7(Context context, AttributeSet attributeSet) {
        int i = wlb.autoCompleteTextViewStyle;
        super(tw7.a(context, attributeSet, i, 0), attributeSet, i);
        this.y0 = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayD = she.d(context2, attributeSet, xvb.MaterialAutoCompleteTextView, i, kvb.Widget_AppCompat_AutoCompleteTextView, new int[0]);
        if (typedArrayD.hasValue(xvb.MaterialAutoCompleteTextView_android_inputType) && typedArrayD.getInt(xvb.MaterialAutoCompleteTextView_android_inputType, 0) == 0) {
            setKeyListener(null);
        }
        this.z0 = typedArrayD.getResourceId(xvb.MaterialAutoCompleteTextView_simpleItemLayout, wrb.mtrl_auto_complete_simple_item);
        this.A0 = typedArrayD.getDimensionPixelOffset(xvb.MaterialAutoCompleteTextView_android_popupElevation, vmb.mtrl_exposed_dropdown_menu_popup_elevation);
        if (typedArrayD.hasValue(xvb.MaterialAutoCompleteTextView_dropDownBackgroundTint)) {
            this.B0 = ColorStateList.valueOf(typedArrayD.getColor(xvb.MaterialAutoCompleteTextView_dropDownBackgroundTint, 0));
        }
        this.C0 = typedArrayD.getColor(xvb.MaterialAutoCompleteTextView_simpleItemSelectedColor, 0);
        this.D0 = wx3.i(context2, typedArrayD, xvb.MaterialAutoCompleteTextView_simpleItemSelectedRippleColor);
        this.x0 = (AccessibilityManager) context2.getSystemService("accessibility");
        xg7 xg7Var = new xg7(context2, null, ylb.listPopupWindowStyle, 0);
        this.w0 = xg7Var;
        xg7Var.N0 = true;
        xg7Var.O0.setFocusable(true);
        xg7Var.D0 = this;
        xg7Var.O0.setInputMethodMode(2);
        xg7Var.o(getAdapter());
        xg7Var.E0 = new xn(1, this);
        if (typedArrayD.hasValue(xvb.MaterialAutoCompleteTextView_simpleItems)) {
            setSimpleItems(typedArrayD.getResourceId(xvb.MaterialAutoCompleteTextView_simpleItems, 0));
        }
        typedArrayD.recycle();
    }

    public static void b(qv7 qv7Var, Object obj) {
        qv7Var.setText(qv7Var.convertSelectionToString(obj), false);
    }

    public final TextInputLayout c() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    public final boolean d() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        AccessibilityManager accessibilityManager = this.x0;
        if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
            if (accessibilityManager != null && accessibilityManager.isEnabled() && (enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(16)) != null) {
                for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
                    if (accessibilityServiceInfo.getSettingsActivityName() == null || !accessibilityServiceInfo.getSettingsActivityName().contains("SwitchAccess")) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.widget.AutoCompleteTextView
    public final void dismissDropDown() {
        if (d()) {
            this.w0.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    public ColorStateList getDropDownBackgroundTintList() {
        return this.B0;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout textInputLayoutC = c();
        return (textInputLayoutC == null || !textInputLayoutC.W0) ? super.getHint() : textInputLayoutC.getHint();
    }

    public float getPopupElevation() {
        return this.A0;
    }

    public int getSimpleItemSelectedColor() {
        return this.C0;
    }

    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.D0;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayoutC = c();
        if (textInputLayoutC != null && textInputLayoutC.W0 && super.getHint() == null) {
            String str = Build.MANUFACTURER;
            if ((str != null ? str.toLowerCase(Locale.ENGLISH) : "").equals("meizu")) {
                setHint("");
            }
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.w0.dismiss();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            int measuredWidth = getMeasuredWidth();
            ListAdapter adapter = getAdapter();
            TextInputLayout textInputLayoutC = c();
            int measuredWidth2 = 0;
            if (adapter != null && textInputLayoutC != null) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
                xg7 xg7Var = this.w0;
                int iMin = Math.min(adapter.getCount(), Math.max(0, !xg7Var.O0.isShowing() ? -1 : xg7Var.c.getSelectedItemPosition()) + 15);
                View view = null;
                int iMax = 0;
                for (int iMax2 = Math.max(0, iMin - 15); iMax2 < iMin; iMax2++) {
                    int itemViewType = adapter.getItemViewType(iMax2);
                    if (itemViewType != measuredWidth2) {
                        view = null;
                        measuredWidth2 = itemViewType;
                    }
                    view = adapter.getView(iMax2, view, textInputLayoutC);
                    if (view.getLayoutParams() == null) {
                        view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    iMax = Math.max(iMax, view.getMeasuredWidth());
                }
                Drawable background = xg7Var.O0.getBackground();
                if (background != null) {
                    Rect rect = this.y0;
                    background.getPadding(rect);
                    iMax += rect.left + rect.right;
                }
                measuredWidth2 = textInputLayoutC.getEndIconView().getMeasuredWidth() + iMax;
            }
            setMeasuredDimension(Math.min(Math.max(measuredWidth, measuredWidth2), View.MeasureSpec.getSize(i)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean z) {
        if (d()) {
            return;
        }
        super.onWindowFocusChanged(z);
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t) {
        super.setAdapter(t);
        this.w0.o(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        xg7 xg7Var = this.w0;
        if (xg7Var != null) {
            xg7Var.i(drawable);
        }
    }

    public void setDropDownBackgroundTint(int i) {
        setDropDownBackgroundTintList(ColorStateList.valueOf(i));
    }

    public void setDropDownBackgroundTintList(ColorStateList colorStateList) {
        this.B0 = colorStateList;
        Drawable dropDownBackground = getDropDownBackground();
        if (dropDownBackground instanceof lw7) {
            ((lw7) dropDownBackground).l(this.B0);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.w0.F0 = getOnItemSelectedListener();
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i) {
        super.setRawInputType(i);
        TextInputLayout textInputLayoutC = c();
        if (textInputLayoutC != null) {
            textInputLayoutC.s();
        }
    }

    public void setSimpleItemSelectedColor(int i) {
        this.C0 = i;
        if (getAdapter() instanceof pv7) {
            ((pv7) getAdapter()).a();
        }
    }

    public void setSimpleItemSelectedRippleColor(ColorStateList colorStateList) {
        this.D0 = colorStateList;
        if (getAdapter() instanceof pv7) {
            ((pv7) getAdapter()).a();
        }
    }

    public void setSimpleItems(int i) {
        setSimpleItems(getResources().getStringArray(i));
    }

    @Override // android.widget.AutoCompleteTextView
    public final void showDropDown() {
        if (d()) {
            this.w0.g();
        } else {
            super.showDropDown();
        }
    }

    public void setSimpleItems(String[] strArr) {
        setAdapter(new pv7(this, getContext(), this.z0, strArr));
    }
}
