package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatTextView;
import defpackage.d7;
import defpackage.dme;
import defpackage.e7;
import defpackage.im8;
import defpackage.j7;
import defpackage.nwb;
import defpackage.ol8;
import defpackage.pl8;
import defpackage.ul8;

/* loaded from: classes.dex */
public class ActionMenuItemView extends AppCompatTextView implements im8, View.OnClickListener, j7 {
    public Drawable A0;
    public ol8 B0;
    public d7 C0;
    public e7 D0;
    public boolean E0;
    public boolean F0;
    public final int G0;
    public int H0;
    public final int I0;
    public ul8 y0;
    public CharSequence z0;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.E0 = j();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, nwb.ActionMenuItemView, 0, 0);
        this.G0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(nwb.ActionMenuItemView_android_minWidth, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.I0 = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.H0 = -1;
        setSaveEnabled(false);
    }

    @Override // defpackage.j7
    public final boolean b() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // defpackage.im8
    public final void d(ul8 ul8Var) {
        this.y0 = ul8Var;
        setIcon(ul8Var.getIcon());
        setTitle(ul8Var.getTitleCondensed());
        setId(ul8Var.a);
        setVisibility(ul8Var.isVisible() ? 0 : 8);
        setEnabled(ul8Var.isEnabled());
        if (ul8Var.hasSubMenu() && this.C0 == null) {
            this.C0 = new d7(this);
        }
    }

    @Override // defpackage.j7
    public final boolean e() {
        return (TextUtils.isEmpty(getText()) ^ true) && this.y0.getIcon() == null;
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // defpackage.im8
    public ul8 getItemData() {
        return this.y0;
    }

    public final boolean j() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        return i >= 480 || (i >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    public final void k() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.z0);
        if (this.A0 != null && ((this.y0.N0 & 4) != 4 || (!this.E0 && !this.F0))) {
            z = false;
        }
        boolean z3 = z2 & z;
        setText(z3 ? this.z0 : null);
        CharSequence charSequence = this.y0.F0;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z3 ? null : this.y0.X);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.y0.G0;
        if (TextUtils.isEmpty(charSequence2)) {
            dme.a(this, z3 ? null : this.y0.X);
        } else {
            dme.a(this, charSequence2);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ol8 ol8Var = this.B0;
        if (ol8Var != null) {
            ol8Var.a(this.y0);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.E0 = j();
        k();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        boolean z = !TextUtils.isEmpty(getText());
        if (z && (i3 = this.H0) >= 0) {
            super.setPadding(i3, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        int i4 = this.G0;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i4) : i4;
        if (mode != 1073741824 && i4 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i2);
        }
        if (z || this.A0 == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.A0.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        d7 d7Var;
        if (this.y0.hasSubMenu() && (d7Var = this.C0) != null && d7Var.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    public void setExpandedFormat(boolean z) {
        if (this.F0 != z) {
            this.F0 = z;
            ul8 ul8Var = this.y0;
            if (ul8Var != null) {
                pl8 pl8Var = ul8Var.C0;
                pl8Var.z0 = true;
                pl8Var.p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.A0 = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.I0;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (intrinsicHeight * (i / intrinsicWidth));
                intrinsicWidth = i;
            }
            if (intrinsicHeight > i) {
                intrinsicWidth = (int) (intrinsicWidth * (i / intrinsicHeight));
            } else {
                i = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i);
        }
        setCompoundDrawables(drawable, null, null, null);
        k();
    }

    public void setItemInvoker(ol8 ol8Var) {
        this.B0 = ol8Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.H0 = i;
        super.setPadding(i, i2, i3, i4);
    }

    public void setPopupCallback(e7 e7Var) {
        this.D0 = e7Var;
    }

    public void setTitle(CharSequence charSequence) {
        this.z0 = charSequence;
        k();
    }
}
