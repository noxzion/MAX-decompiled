package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.am7;
import defpackage.asb;
import defpackage.eaf;
import defpackage.f7;
import defpackage.i7;
import defpackage.jm8;
import defpackage.jsc;
import defpackage.n7;
import defpackage.nwb;
import defpackage.pl8;
import defpackage.pob;
import defpackage.w;
import defpackage.ylb;
import defpackage.zbf;

/* loaded from: classes.dex */
public class ActionBarContextView extends ViewGroup {
    public CharSequence A0;
    public CharSequence B0;
    public View C0;
    public View D0;
    public View E0;
    public LinearLayout F0;
    public TextView G0;
    public TextView H0;
    public final int I0;
    public final int J0;
    public boolean K0;
    public final int L0;
    public final w a;
    public final Context b;
    public ActionMenuView c;
    public i7 o;
    public int w0;
    public zbf x0;
    public boolean y0;
    public boolean z0;

    /* JADX WARN: Illegal instructions before constructor call */
    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        int resourceId;
        int i = ylb.actionModeStyle;
        super(context, attributeSet, i);
        w wVar = new w();
        wVar.c = this;
        wVar.b = false;
        this.a = wVar;
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(ylb.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.b = context;
        } else {
            this.b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, nwb.ActionMode, i, 0);
        int i2 = nwb.ActionMode_background;
        setBackground((!typedArrayObtainStyledAttributes.hasValue(i2) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(i2, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(i2) : am7.n(context, resourceId));
        this.I0 = typedArrayObtainStyledAttributes.getResourceId(nwb.ActionMode_titleTextStyle, 0);
        this.J0 = typedArrayObtainStyledAttributes.getResourceId(nwb.ActionMode_subtitleTextStyle, 0);
        this.w0 = typedArrayObtainStyledAttributes.getLayoutDimension(nwb.ActionMode_height, 0);
        this.L0 = typedArrayObtainStyledAttributes.getResourceId(nwb.ActionMode_closeItemLayout, asb.abc_action_mode_close_item_material);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static int f(View view, int i, int i2) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, i - view.getMeasuredWidth());
    }

    public static int g(int i, int i2, int i3, View view, boolean z) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = ((i3 - measuredHeight) / 2) + i2;
        if (z) {
            view.layout(i - measuredWidth, i4, i, measuredHeight + i4);
        } else {
            view.layout(i, i4, i + measuredWidth, measuredHeight + i4);
        }
        return z ? -measuredWidth : measuredWidth;
    }

    public final void c(n7 n7Var) {
        View view = this.C0;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.L0, (ViewGroup) this, false);
            this.C0 = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.C0);
        }
        View viewFindViewById = this.C0.findViewById(pob.action_mode_close_button);
        this.D0 = viewFindViewById;
        viewFindViewById.setOnClickListener(new jsc(1, n7Var));
        pl8 pl8VarC = n7Var.c();
        i7 i7Var = this.o;
        if (i7Var != null) {
            i7Var.g();
            f7 f7Var = i7Var.I0;
            if (f7Var != null && f7Var.b()) {
                f7Var.j.dismiss();
            }
        }
        i7 i7Var2 = new i7(getContext());
        this.o = i7Var2;
        i7Var2.A0 = true;
        i7Var2.B0 = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        pl8VarC.b(this.o, this.b);
        i7 i7Var3 = this.o;
        jm8 jm8Var = i7Var3.w0;
        if (jm8Var == null) {
            jm8 jm8Var2 = (jm8) i7Var3.o.inflate(i7Var3.Y, (ViewGroup) this, false);
            i7Var3.w0 = jm8Var2;
            jm8Var2.b(i7Var3.c);
            i7Var3.i();
        }
        jm8 jm8Var3 = i7Var3.w0;
        if (jm8Var != jm8Var3) {
            ((ActionMenuView) jm8Var3).setPresenter(i7Var3);
        }
        ActionMenuView actionMenuView = (ActionMenuView) jm8Var3;
        this.c = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.c, layoutParams);
    }

    public final void d() {
        if (this.F0 == null) {
            LayoutInflater.from(getContext()).inflate(asb.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.F0 = linearLayout;
            this.G0 = (TextView) linearLayout.findViewById(pob.action_bar_title);
            this.H0 = (TextView) this.F0.findViewById(pob.action_bar_subtitle);
            int i = this.I0;
            if (i != 0) {
                this.G0.setTextAppearance(getContext(), i);
            }
            int i2 = this.J0;
            if (i2 != 0) {
                this.H0.setTextAppearance(getContext(), i2);
            }
        }
        this.G0.setText(this.A0);
        this.H0.setText(this.B0);
        boolean z = !TextUtils.isEmpty(this.A0);
        boolean z2 = !TextUtils.isEmpty(this.B0);
        this.H0.setVisibility(z2 ? 0 : 8);
        this.F0.setVisibility((z || z2) ? 0 : 8);
        if (this.F0.getParent() == null) {
            addView(this.F0);
        }
    }

    public final void e() {
        removeAllViews();
        this.E0 = null;
        this.c = null;
        this.o = null;
        View view = this.D0;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        return this.x0 != null ? this.a.a : getVisibility();
    }

    public int getContentHeight() {
        return this.w0;
    }

    public CharSequence getSubtitle() {
        return this.B0;
    }

    public CharSequence getTitle() {
        return this.A0;
    }

    @Override // android.view.View
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void setVisibility(int i) {
        if (i != getVisibility()) {
            zbf zbfVar = this.x0;
            if (zbfVar != null) {
                zbfVar.b();
            }
            super.setVisibility(i);
        }
    }

    public final zbf i(int i, long j) {
        zbf zbfVar = this.x0;
        if (zbfVar != null) {
            zbfVar.b();
        }
        w wVar = this.a;
        if (i != 0) {
            zbf zbfVarA = eaf.a(this);
            zbfVarA.a(0.0f);
            zbfVarA.c(j);
            ((ActionBarContextView) wVar.c).x0 = zbfVarA;
            wVar.a = i;
            zbfVarA.d(wVar);
            return zbfVarA;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        zbf zbfVarA2 = eaf.a(this);
        zbfVarA2.a(1.0f);
        zbfVarA2.c(j);
        ((ActionBarContextView) wVar.c).x0 = zbfVarA2;
        wVar.a = i;
        zbfVarA2.d(wVar);
        return zbfVarA2;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, nwb.ActionBar, ylb.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(nwb.ActionBar_height, 0));
        typedArrayObtainStyledAttributes.recycle();
        i7 i7Var = this.o;
        if (i7Var != null) {
            Configuration configuration2 = i7Var.b.getResources().getConfiguration();
            int i = configuration2.screenWidthDp;
            int i2 = configuration2.screenHeightDp;
            i7Var.E0 = (configuration2.smallestScreenWidthDp > 600 || i > 600 || (i > 960 && i2 > 720) || (i > 720 && i2 > 960)) ? 5 : (i >= 500 || (i > 640 && i2 > 480) || (i > 480 && i2 > 640)) ? 4 : i >= 360 ? 3 : 2;
            pl8 pl8Var = i7Var.c;
            if (pl8Var != null) {
                pl8Var.p(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i7 i7Var = this.o;
        if (i7Var != null) {
            i7Var.g();
            f7 f7Var = this.o.I0;
            if (f7Var == null || !f7Var.b()) {
                return;
            }
            f7Var.j.dismiss();
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.z0 = false;
        }
        if (!this.z0) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.z0 = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.z0 = false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2 = getLayoutDirection() == 1;
        int paddingRight = z2 ? (i3 - i) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
        View view = this.C0;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.C0.getLayoutParams();
            int i5 = z2 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i6 = z2 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i7 = z2 ? paddingRight - i5 : paddingRight + i5;
            int iG = g(i7, paddingTop, paddingTop2, this.C0, z2) + i7;
            paddingRight = z2 ? iG - i6 : iG + i6;
        }
        LinearLayout linearLayout = this.F0;
        if (linearLayout != null && this.E0 == null && linearLayout.getVisibility() != 8) {
            paddingRight += g(paddingRight, paddingTop, paddingTop2, this.F0, z2);
        }
        View view2 = this.E0;
        if (view2 != null) {
            g(paddingRight, paddingTop, paddingTop2, view2, z2);
        }
        int paddingLeft = z2 ? getPaddingLeft() : (i3 - i) - getPaddingRight();
        ActionMenuView actionMenuView = this.c;
        if (actionMenuView != null) {
            g(paddingLeft, paddingTop, paddingTop2, actionMenuView, !z2);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        }
        if (View.MeasureSpec.getMode(i2) == 0) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
        int size = View.MeasureSpec.getSize(i);
        int size2 = this.w0;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i2);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.C0;
        if (view != null) {
            int iF = f(view, paddingLeft, iMakeMeasureSpec);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.C0.getLayoutParams();
            paddingLeft = iF - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = f(this.c, paddingLeft, iMakeMeasureSpec);
        }
        LinearLayout linearLayout = this.F0;
        if (linearLayout != null && this.E0 == null) {
            if (this.K0) {
                this.F0.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.F0.getMeasuredWidth();
                boolean z = measuredWidth <= paddingLeft;
                if (z) {
                    paddingLeft -= measuredWidth;
                }
                this.F0.setVisibility(z ? 0 : 8);
            } else {
                paddingLeft = f(linearLayout, paddingLeft, iMakeMeasureSpec);
            }
        }
        View view2 = this.E0;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = i3 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i3 >= 0) {
                paddingLeft = Math.min(i3, paddingLeft);
            }
            int i5 = layoutParams.height;
            int i6 = i5 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i5 >= 0) {
                iMin = Math.min(i5, iMin);
            }
            this.E0.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i4), View.MeasureSpec.makeMeasureSpec(iMin, i6));
        }
        if (this.w0 > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            int measuredHeight = getChildAt(i8).getMeasuredHeight() + paddingBottom;
            if (measuredHeight > i7) {
                i7 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i7);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.y0 = false;
        }
        if (!this.y0) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.y0 = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.y0 = false;
        }
        return true;
    }

    public void setContentHeight(int i) {
        this.w0 = i;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.E0;
        if (view2 != null) {
            removeView(view2);
        }
        this.E0 = view;
        if (view != null && (linearLayout = this.F0) != null) {
            removeView(linearLayout);
            this.F0 = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.B0 = charSequence;
        d();
    }

    public void setTitle(CharSequence charSequence) {
        this.A0 = charSequence;
        d();
        eaf.k(this, charSequence);
    }

    public void setTitleOptional(boolean z) {
        if (z != this.K0) {
            requestLayout();
        }
        this.K0 = z;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
