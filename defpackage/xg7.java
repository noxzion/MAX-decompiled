package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;

/* loaded from: classes.dex */
public class xg7 implements ped {
    public cx3 C0;
    public View D0;
    public AdapterView.OnItemClickListener E0;
    public AdapterView.OnItemSelectedListener F0;
    public final Handler K0;
    public Rect M0;
    public boolean N0;
    public final ln O0;
    public int Y;
    public int Z;
    public final Context a;
    public ListAdapter b;
    public yo4 c;
    public boolean x0;
    public boolean y0;
    public boolean z0;
    public final int o = -2;
    public int X = -2;
    public final int w0 = 1002;
    public int A0 = 0;
    public final int B0 = Integer.MAX_VALUE;
    public final vg7 G0 = new vg7(this, 1);
    public final r85 H0 = new r85(1, this);
    public final wg7 I0 = new wg7(this);
    public final vg7 J0 = new vg7(this, 0);
    public final Rect L0 = new Rect();

    public xg7(Context context, AttributeSet attributeSet, int i, int i2) {
        int resourceId;
        this.a = context;
        this.K0 = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, nwb.ListPopupWindow, i, i2);
        this.Y = typedArrayObtainStyledAttributes.getDimensionPixelOffset(nwb.ListPopupWindow_android_dropDownHorizontalOffset, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(nwb.ListPopupWindow_android_dropDownVerticalOffset, 0);
        this.Z = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.x0 = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        ln lnVar = new ln(context, attributeSet, i, i2);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, nwb.PopupWindow, i, i2);
        if (typedArrayObtainStyledAttributes2.hasValue(nwb.PopupWindow_overlapAnchor)) {
            c1b.c(lnVar, typedArrayObtainStyledAttributes2.getBoolean(nwb.PopupWindow_overlapAnchor, false));
        }
        int i3 = nwb.PopupWindow_android_popupBackground;
        lnVar.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(i3) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(i3, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(i3) : am7.n(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.O0 = lnVar;
        lnVar.setInputMethodMode(1);
    }

    @Override // defpackage.ped
    public final boolean a() {
        return this.O0.isShowing();
    }

    public final Drawable b() {
        return this.O0.getBackground();
    }

    public final int c() {
        return this.Y;
    }

    public final void d(int i) {
        this.Y = i;
    }

    @Override // defpackage.ped
    public final void dismiss() {
        ln lnVar = this.O0;
        lnVar.dismiss();
        lnVar.setContentView(null);
        this.c = null;
        this.K0.removeCallbacks(this.G0);
    }

    @Override // defpackage.ped
    public final void g() {
        int i;
        int paddingBottom;
        yo4 yo4Var;
        yo4 yo4Var2 = this.c;
        ln lnVar = this.O0;
        Context context = this.a;
        if (yo4Var2 == null) {
            yo4 yo4VarP = p(context, !this.N0);
            this.c = yo4VarP;
            yo4VarP.setAdapter(this.b);
            this.c.setOnItemClickListener(this.E0);
            this.c.setFocusable(true);
            this.c.setFocusableInTouchMode(true);
            this.c.setOnItemSelectedListener(new sg7(0, this));
            this.c.setOnScrollListener(this.I0);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.F0;
            if (onItemSelectedListener != null) {
                this.c.setOnItemSelectedListener(onItemSelectedListener);
            }
            lnVar.setContentView(this.c);
        }
        Drawable background = lnVar.getBackground();
        Rect rect = this.L0;
        if (background != null) {
            background.getPadding(rect);
            int i2 = rect.top;
            i = rect.bottom + i2;
            if (!this.x0) {
                this.Z = -i2;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        int iA = tg7.a(lnVar, this.D0, this.Z, lnVar.getInputMethodMode() == 2);
        int i3 = this.o;
        if (i3 == -1) {
            paddingBottom = iA + i;
        } else {
            int i4 = this.X;
            int iA2 = this.c.a(i4 != -2 ? i4 != -1 ? View.MeasureSpec.makeMeasureSpec(i4, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE), iA);
            paddingBottom = iA2 + (iA2 > 0 ? this.c.getPaddingBottom() + this.c.getPaddingTop() + i : 0);
        }
        boolean z = this.O0.getInputMethodMode() == 2;
        c1b.d(lnVar, this.w0);
        if (lnVar.isShowing()) {
            if (this.D0.isAttachedToWindow()) {
                int width = this.X;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.D0.getWidth();
                }
                if (i3 == -1) {
                    i3 = z ? paddingBottom : -1;
                    if (z) {
                        lnVar.setWidth(this.X == -1 ? -1 : 0);
                        lnVar.setHeight(0);
                    } else {
                        lnVar.setWidth(this.X == -1 ? -1 : 0);
                        lnVar.setHeight(-1);
                    }
                } else if (i3 == -2) {
                    i3 = paddingBottom;
                }
                lnVar.setOutsideTouchable(true);
                View view = this.D0;
                int i5 = this.Y;
                int i6 = this.Z;
                if (width < 0) {
                    width = -1;
                }
                lnVar.update(view, i5, i6, width, i3 < 0 ? -1 : i3);
                return;
            }
            return;
        }
        int width2 = this.X;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.D0.getWidth();
        }
        if (i3 == -1) {
            i3 = -1;
        } else if (i3 == -2) {
            i3 = paddingBottom;
        }
        lnVar.setWidth(width2);
        lnVar.setHeight(i3);
        ug7.b(lnVar, true);
        lnVar.setOutsideTouchable(true);
        lnVar.setTouchInterceptor(this.H0);
        if (this.z0) {
            c1b.c(lnVar, this.y0);
        }
        ug7.a(lnVar, this.M0);
        lnVar.showAsDropDown(this.D0, this.Y, this.Z, this.A0);
        this.c.setSelection(-1);
        if ((!this.N0 || this.c.isInTouchMode()) && (yo4Var = this.c) != null) {
            yo4Var.setListSelectionHidden(true);
            yo4Var.requestLayout();
        }
        if (this.N0) {
            return;
        }
        this.K0.post(this.J0);
    }

    public final void i(Drawable drawable) {
        this.O0.setBackgroundDrawable(drawable);
    }

    @Override // defpackage.ped
    public final yo4 j() {
        return this.c;
    }

    public final void k(int i) {
        this.Z = i;
        this.x0 = true;
    }

    public final int n() {
        if (this.x0) {
            return this.Z;
        }
        return 0;
    }

    public void o(ListAdapter listAdapter) {
        cx3 cx3Var = this.C0;
        if (cx3Var == null) {
            this.C0 = new cx3(1, this);
        } else {
            ListAdapter listAdapter2 = this.b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(cx3Var);
            }
        }
        this.b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.C0);
        }
        yo4 yo4Var = this.c;
        if (yo4Var != null) {
            yo4Var.setAdapter(this.b);
        }
    }

    public yo4 p(Context context, boolean z) {
        return new yo4(context, z);
    }

    public final void q(int i) {
        Drawable background = this.O0.getBackground();
        if (background == null) {
            this.X = i;
            return;
        }
        Rect rect = this.L0;
        background.getPadding(rect);
        this.X = rect.left + rect.right + i;
    }
}
