package com.google.android.material.chip;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import defpackage.b2b;
import defpackage.eaf;
import defpackage.fx2;
import defpackage.gx2;
import defpackage.hx2;
import defpackage.iw7;
import defpackage.ix2;
import defpackage.kvb;
import defpackage.lga;
import defpackage.mod;
import defpackage.she;
import defpackage.tw7;
import defpackage.um5;
import defpackage.wlb;
import defpackage.x3a;
import defpackage.xvb;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class ChipGroup extends um5 {
    public static final int C0 = kvb.Widget_MaterialComponents_ChipGroup;
    public final int A0;
    public final ix2 B0;
    public int w0;
    public int x0;
    public hx2 y0;
    public final lga z0;

    /* JADX WARN: Illegal instructions before constructor call */
    public ChipGroup(Context context, AttributeSet attributeSet) {
        int i = wlb.chipGroupStyle;
        int i2 = C0;
        Context contextA = tw7.a(context, attributeSet, i, i2);
        super(contextA, attributeSet, i);
        this.c = false;
        TypedArray typedArrayObtainStyledAttributes = contextA.getTheme().obtainStyledAttributes(attributeSet, xvb.FlowLayout, 0, 0);
        this.a = typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.FlowLayout_lineSpacing, 0);
        this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.FlowLayout_itemSpacing, 0);
        typedArrayObtainStyledAttributes.recycle();
        lga lgaVar = new lga();
        this.z0 = lgaVar;
        ix2 ix2Var = new ix2(this);
        this.B0 = ix2Var;
        TypedArray typedArrayD = she.d(getContext(), attributeSet, xvb.ChipGroup, i, i2, new int[0]);
        int dimensionPixelOffset = typedArrayD.getDimensionPixelOffset(xvb.ChipGroup_chipSpacing, 0);
        setChipSpacingHorizontal(typedArrayD.getDimensionPixelOffset(xvb.ChipGroup_chipSpacingHorizontal, dimensionPixelOffset));
        setChipSpacingVertical(typedArrayD.getDimensionPixelOffset(xvb.ChipGroup_chipSpacingVertical, dimensionPixelOffset));
        setSingleLine(typedArrayD.getBoolean(xvb.ChipGroup_singleLine, false));
        setSingleSelection(typedArrayD.getBoolean(xvb.ChipGroup_singleSelection, false));
        setSelectionRequired(typedArrayD.getBoolean(xvb.ChipGroup_selectionRequired, false));
        this.A0 = typedArrayD.getResourceId(xvb.ChipGroup_checkedChip, -1);
        typedArrayD.recycle();
        lgaVar.X = new mod(9, this);
        super.setOnHierarchyChangeListener(ix2Var);
        WeakHashMap weakHashMap = eaf.a;
        setImportantForAccessibility(1);
    }

    private int getVisibleChipCount() {
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if ((getChildAt(i2) instanceof Chip) && getChildAt(i2).getVisibility() == 0) {
                i++;
            }
        }
        return i;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof fx2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new fx2(-2, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new fx2(getContext(), attributeSet);
    }

    public int getCheckedChipId() {
        return this.z0.l();
    }

    public List<Integer> getCheckedChipIds() {
        return this.z0.j(this);
    }

    public int getChipSpacingHorizontal() {
        return this.w0;
    }

    public int getChipSpacingVertical() {
        return this.x0;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i = this.A0;
        if (i != -1) {
            lga lgaVar = this.z0;
            iw7 iw7Var = (iw7) ((HashMap) lgaVar.c).get(Integer.valueOf(i));
            if (iw7Var != null && lgaVar.f(iw7Var)) {
                lgaVar.m();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) x3a.D(getRowCount(), this.c ? getVisibleChipCount() : -1, this.z0.a ? 1 : 2).b);
    }

    public void setChipSpacing(int i) {
        setChipSpacingHorizontal(i);
        setChipSpacingVertical(i);
    }

    public void setChipSpacingHorizontal(int i) {
        if (this.w0 != i) {
            this.w0 = i;
            setItemSpacing(i);
            requestLayout();
        }
    }

    public void setChipSpacingHorizontalResource(int i) {
        setChipSpacingHorizontal(getResources().getDimensionPixelOffset(i));
    }

    public void setChipSpacingResource(int i) {
        setChipSpacing(getResources().getDimensionPixelOffset(i));
    }

    public void setChipSpacingVertical(int i) {
        if (this.x0 != i) {
            this.x0 = i;
            setLineSpacing(i);
            requestLayout();
        }
    }

    public void setChipSpacingVerticalResource(int i) {
        setChipSpacingVertical(getResources().getDimensionPixelOffset(i));
    }

    @Deprecated
    public void setDividerDrawableHorizontal(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setDividerDrawableVertical(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setFlexWrap(int i) {
        throw new UnsupportedOperationException("Changing flex wrap not allowed. ChipGroup exposes a singleLine attribute instead.");
    }

    @Deprecated
    public void setOnCheckedChangeListener(gx2 gx2Var) {
        if (gx2Var == null) {
            setOnCheckedStateChangeListener(null);
        } else {
            setOnCheckedStateChangeListener(new b2b(this, 11, gx2Var));
        }
    }

    public void setOnCheckedStateChangeListener(hx2 hx2Var) {
        this.y0 = hx2Var;
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.B0.a = onHierarchyChangeListener;
    }

    public void setSelectionRequired(boolean z) {
        this.z0.b = z;
    }

    @Deprecated
    public void setShowDividerHorizontal(int i) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setShowDividerVertical(int i) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Override // defpackage.um5
    public void setSingleLine(boolean z) {
        super.setSingleLine(z);
    }

    public void setSingleSelection(boolean z) {
        lga lgaVar = this.z0;
        if (lgaVar.a != z) {
            lgaVar.a = z;
            lgaVar.g();
        }
    }

    public void setSingleLine(int i) {
        setSingleLine(getResources().getBoolean(i));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new fx2(layoutParams);
    }

    public void setSingleSelection(int i) {
        setSingleSelection(getResources().getBoolean(i));
    }
}
