package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import defpackage.ad7;
import defpackage.bob;
import defpackage.cq0;
import defpackage.dme;
import defpackage.eaf;
import defpackage.im8;
import defpackage.iu5;
import defpackage.lob;
import defpackage.obc;
import defpackage.ubc;
import defpackage.ul8;
import defpackage.um4;
import defpackage.vmb;
import defpackage.wrb;
import defpackage.ylb;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class NavigationMenuItemView extends iu5 implements im8 {
    public static final int[] J0 = {R.attr.state_checked};
    public boolean A0;
    public final boolean B0;
    public final CheckedTextView C0;
    public FrameLayout D0;
    public ul8 E0;
    public ColorStateList F0;
    public boolean G0;
    public Drawable H0;
    public final cq0 I0;
    public int y0;
    public boolean z0;

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.B0 = true;
        cq0 cq0Var = new cq0(4, this);
        this.I0 = cq0Var;
        setOrientation(0);
        LayoutInflater.from(context).inflate(wrb.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(vmb.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(lob.design_menu_item_text);
        this.C0 = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        eaf.j(checkedTextView, cq0Var);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.D0 == null) {
                this.D0 = (FrameLayout) ((ViewStub) findViewById(lob.design_menu_item_action_area_stub)).inflate();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.D0.removeAllViews();
            this.D0.addView(view);
        }
    }

    @Override // defpackage.im8
    public final void d(ul8 ul8Var) {
        StateListDrawable stateListDrawable;
        this.E0 = ul8Var;
        int i = ul8Var.a;
        if (i > 0) {
            setId(i);
        }
        setVisibility(ul8Var.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            TypedValue typedValue = new TypedValue();
            if (getContext().getTheme().resolveAttribute(ylb.colorControlHighlight, typedValue, true)) {
                stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(J0, new ColorDrawable(typedValue.data));
                stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            } else {
                stateListDrawable = null;
            }
            WeakHashMap weakHashMap = eaf.a;
            setBackground(stateListDrawable);
        }
        setCheckable(ul8Var.isCheckable());
        setChecked(ul8Var.isChecked());
        setEnabled(ul8Var.isEnabled());
        setTitle(ul8Var.X);
        setIcon(ul8Var.getIcon());
        setActionView(ul8Var.getActionView());
        setContentDescription(ul8Var.F0);
        dme.a(this, ul8Var.G0);
        ul8 ul8Var2 = this.E0;
        CharSequence charSequence = ul8Var2.X;
        CheckedTextView checkedTextView = this.C0;
        if (charSequence == null && ul8Var2.getIcon() == null && this.E0.getActionView() != null) {
            checkedTextView.setVisibility(8);
            FrameLayout frameLayout = this.D0;
            if (frameLayout != null) {
                ad7 ad7Var = (ad7) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) ad7Var).width = -1;
                this.D0.setLayoutParams(ad7Var);
                return;
            }
            return;
        }
        checkedTextView.setVisibility(0);
        FrameLayout frameLayout2 = this.D0;
        if (frameLayout2 != null) {
            ad7 ad7Var2 = (ad7) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) ad7Var2).width = -2;
            this.D0.setLayoutParams(ad7Var2);
        }
    }

    @Override // defpackage.im8
    public ul8 getItemData() {
        return this.E0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        ul8 ul8Var = this.E0;
        if (ul8Var != null && ul8Var.isCheckable() && this.E0.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, J0);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
        if (this.A0 != z) {
            this.A0 = z;
            this.I0.h(this.C0, 2048);
        }
    }

    public void setChecked(boolean z) {
        refreshDrawableState();
        CheckedTextView checkedTextView = this.C0;
        checkedTextView.setChecked(z);
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z && this.B0) ? 1 : 0);
    }

    public void setHorizontalPadding(int i) {
        setPadding(i, getPaddingTop(), i, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.G0) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = drawable.mutate();
                um4.h(drawable, this.F0);
            }
            int i = this.y0;
            drawable.setBounds(0, 0, i, i);
        } else if (this.z0) {
            if (this.H0 == null) {
                Resources resources = getResources();
                int i2 = bob.navigation_empty_icon;
                Resources.Theme theme = getContext().getTheme();
                ThreadLocal threadLocal = ubc.a;
                Drawable drawableA = obc.a(resources, i2, theme);
                this.H0 = drawableA;
                if (drawableA != null) {
                    int i3 = this.y0;
                    drawableA.setBounds(0, 0, i3, i3);
                }
            }
            drawable = this.H0;
        }
        this.C0.setCompoundDrawablesRelative(drawable, null, null, null);
    }

    public void setIconPadding(int i) {
        this.C0.setCompoundDrawablePadding(i);
    }

    public void setIconSize(int i) {
        this.y0 = i;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.F0 = colorStateList;
        this.G0 = colorStateList != null;
        ul8 ul8Var = this.E0;
        if (ul8Var != null) {
            setIcon(ul8Var.getIcon());
        }
    }

    public void setMaxLines(int i) {
        this.C0.setMaxLines(i);
    }

    public void setNeedsEmptyIcon(boolean z) {
        this.z0 = z;
    }

    public void setTextAppearance(int i) {
        this.C0.setTextAppearance(i);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.C0.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.C0.setText(charSequence);
    }
}
