package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import defpackage.eaf;
import defpackage.ez3;
import defpackage.gu6;
import defpackage.js;
import defpackage.kvb;
import defpackage.lw7;
import defpackage.pl8;
import defpackage.she;
import defpackage.t9f;
import defpackage.tw7;
import defpackage.um4;
import defpackage.wlb;
import defpackage.xvb;
import defpackage.xy6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class MaterialToolbar extends Toolbar {
    public static final int r1 = kvb.Widget_MaterialComponents_Toolbar;
    public static final ImageView.ScaleType[] s1 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};
    public Integer m1;
    public boolean n1;
    public boolean o1;
    public ImageView.ScaleType p1;
    public Boolean q1;

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        int i = wlb.toolbarStyle;
        int i2 = r1;
        super(tw7.a(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        TypedArray typedArrayD = she.d(context2, attributeSet, xvb.MaterialToolbar, i, i2, new int[0]);
        if (typedArrayD.hasValue(xvb.MaterialToolbar_navigationIconTint)) {
            setNavigationIconTint(typedArrayD.getColor(xvb.MaterialToolbar_navigationIconTint, -1));
        }
        this.n1 = typedArrayD.getBoolean(xvb.MaterialToolbar_titleCentered, false);
        this.o1 = typedArrayD.getBoolean(xvb.MaterialToolbar_subtitleCentered, false);
        int i3 = typedArrayD.getInt(xvb.MaterialToolbar_logoScaleType, -1);
        if (i3 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = s1;
            if (i3 < scaleTypeArr.length) {
                this.p1 = scaleTypeArr[i3];
            }
        }
        if (typedArrayD.hasValue(xvb.MaterialToolbar_logoAdjustViewBounds)) {
            this.q1 = Boolean.valueOf(typedArrayD.getBoolean(xvb.MaterialToolbar_logoAdjustViewBounds, false));
        }
        typedArrayD.recycle();
        Drawable background = getBackground();
        ColorStateList colorStateListValueOf = background == null ? ColorStateList.valueOf(0) : js.n(background);
        if (colorStateListValueOf != null) {
            lw7 lw7Var = new lw7();
            lw7Var.l(colorStateListValueOf);
            lw7Var.j(context2);
            WeakHashMap weakHashMap = eaf.a;
            lw7Var.k(t9f.i(this));
            setBackground(lw7Var);
        }
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.p1;
    }

    public Integer getNavigationIconTint() {
        return this.m1;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public final void m(int i) {
        Menu menu = getMenu();
        boolean z = menu instanceof pl8;
        if (z) {
            ((pl8) menu).w();
        }
        super.m(i);
        if (z) {
            ((pl8) menu).v();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof lw7) {
            ez3.Z(this, (lw7) background);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ImageView imageView;
        Drawable drawable;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = 0;
        ImageView imageView2 = null;
        if (this.n1 || this.o1) {
            ArrayList arrayListT = xy6.t(this, getTitle());
            boolean zIsEmpty = arrayListT.isEmpty();
            gu6 gu6Var = xy6.e;
            TextView textView = zIsEmpty ? null : (TextView) Collections.min(arrayListT, gu6Var);
            ArrayList arrayListT2 = xy6.t(this, getSubtitle());
            TextView textView2 = arrayListT2.isEmpty() ? null : (TextView) Collections.max(arrayListT2, gu6Var);
            if (textView != null || textView2 != null) {
                int measuredWidth = getMeasuredWidth();
                int i6 = measuredWidth / 2;
                int paddingLeft = getPaddingLeft();
                int paddingRight = measuredWidth - getPaddingRight();
                for (int i7 = 0; i7 < getChildCount(); i7++) {
                    View childAt = getChildAt(i7);
                    if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                        if (childAt.getRight() < i6 && childAt.getRight() > paddingLeft) {
                            paddingLeft = childAt.getRight();
                        }
                        if (childAt.getLeft() > i6 && childAt.getLeft() < paddingRight) {
                            paddingRight = childAt.getLeft();
                        }
                    }
                }
                Pair pair = new Pair(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
                if (this.n1 && textView != null) {
                    y(textView, pair);
                }
                if (this.o1 && textView2 != null) {
                    y(textView2, pair);
                }
            }
        }
        Drawable logo = getLogo();
        if (logo != null) {
            while (true) {
                if (i5 >= getChildCount()) {
                    break;
                }
                View childAt2 = getChildAt(i5);
                if ((childAt2 instanceof ImageView) && (drawable = (imageView = (ImageView) childAt2).getDrawable()) != null && drawable.getConstantState() != null && drawable.getConstantState().equals(logo.getConstantState())) {
                    imageView2 = imageView;
                    break;
                }
                i5++;
            }
        }
        if (imageView2 != null) {
            Boolean bool = this.q1;
            if (bool != null) {
                imageView2.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.p1;
            if (scaleType != null) {
                imageView2.setScaleType(scaleType);
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        Drawable background = getBackground();
        if (background instanceof lw7) {
            ((lw7) background).k(f);
        }
    }

    public void setLogoAdjustViewBounds(boolean z) {
        Boolean bool = this.q1;
        if (bool == null || bool.booleanValue() != z) {
            this.q1 = Boolean.valueOf(z);
            requestLayout();
        }
    }

    public void setLogoScaleType(ImageView.ScaleType scaleType) {
        if (this.p1 != scaleType) {
            this.p1 = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null && this.m1 != null) {
            drawable = drawable.mutate();
            um4.g(drawable, this.m1.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(int i) {
        this.m1 = Integer.valueOf(i);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z) {
        if (this.o1 != z) {
            this.o1 = z;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z) {
        if (this.n1 != z) {
            this.n1 = z;
            requestLayout();
        }
    }

    public final void y(TextView textView, Pair pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = textView.getMeasuredWidth();
        int i = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i2 = measuredWidth2 + i;
        int iMax = Math.max(Math.max(((Integer) pair.first).intValue() - i, 0), Math.max(i2 - ((Integer) pair.second).intValue(), 0));
        if (iMax > 0) {
            i += iMax;
            i2 -= iMax;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i2 - i, 1073741824), textView.getMeasuredHeightAndState());
        }
        textView.layout(i, textView.getTop(), i2, textView.getBottom());
    }
}
