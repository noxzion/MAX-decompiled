package defpackage;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class gy4 extends LinearLayout {
    public int A0;
    public final LinkedHashSet B0;
    public ColorStateList C0;
    public PorterDuff.Mode D0;
    public int E0;
    public ImageView.ScaleType F0;
    public View.OnLongClickListener G0;
    public CharSequence H0;
    public final AppCompatTextView I0;
    public boolean J0;
    public EditText K0;
    public final AccessibilityManager L0;
    public r34 M0;
    public final ey4 N0;
    public final TextInputLayout a;
    public final FrameLayout b;
    public final CheckableImageButton c;
    public ColorStateList o;
    public PorterDuff.Mode w0;
    public View.OnLongClickListener x0;
    public final CheckableImageButton y0;
    public final wx z0;

    public gy4(TextInputLayout textInputLayout, ydc ydcVar) {
        CharSequence text;
        super(textInputLayout.getContext());
        this.A0 = 0;
        this.B0 = new LinkedHashSet();
        this.N0 = new ey4(this);
        fy4 fy4Var = new fy4(this);
        this.L0 = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonA = a(this, layoutInflaterFrom, lob.text_input_error_icon);
        this.c = checkableImageButtonA;
        CheckableImageButton checkableImageButtonA2 = a(frameLayout, layoutInflaterFrom, lob.text_input_end_icon);
        this.y0 = checkableImageButtonA2;
        wx wxVar = new wx();
        wxVar.c = new SparseArray();
        wxVar.o = this;
        int i = xvb.TextInputLayout_endIconDrawable;
        TypedArray typedArray = (TypedArray) ydcVar.c;
        wxVar.a = typedArray.getResourceId(i, 0);
        wxVar.b = typedArray.getResourceId(xvb.TextInputLayout_passwordToggleDrawable, 0);
        this.z0 = wxVar;
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null);
        this.I0 = appCompatTextView;
        int i2 = xvb.TextInputLayout_errorIconTint;
        TypedArray typedArray2 = (TypedArray) ydcVar.c;
        if (typedArray2.hasValue(i2)) {
            this.o = wx3.h(getContext(), ydcVar, xvb.TextInputLayout_errorIconTint);
        }
        if (typedArray2.hasValue(xvb.TextInputLayout_errorIconTintMode)) {
            this.w0 = gwf.F(typedArray2.getInt(xvb.TextInputLayout_errorIconTintMode, -1), null);
        }
        if (typedArray2.hasValue(xvb.TextInputLayout_errorIconDrawable)) {
            i(ydcVar.y(xvb.TextInputLayout_errorIconDrawable));
        }
        checkableImageButtonA.setContentDescription(getResources().getText(wsb.error_icon_content_description));
        WeakHashMap weakHashMap = eaf.a;
        checkableImageButtonA.setImportantForAccessibility(2);
        checkableImageButtonA.setClickable(false);
        checkableImageButtonA.setPressable(false);
        checkableImageButtonA.setFocusable(false);
        if (!typedArray2.hasValue(xvb.TextInputLayout_passwordToggleEnabled)) {
            if (typedArray2.hasValue(xvb.TextInputLayout_endIconTint)) {
                this.C0 = wx3.h(getContext(), ydcVar, xvb.TextInputLayout_endIconTint);
            }
            if (typedArray2.hasValue(xvb.TextInputLayout_endIconTintMode)) {
                this.D0 = gwf.F(typedArray2.getInt(xvb.TextInputLayout_endIconTintMode, -1), null);
            }
        }
        if (typedArray2.hasValue(xvb.TextInputLayout_endIconMode)) {
            g(typedArray2.getInt(xvb.TextInputLayout_endIconMode, 0));
            if (typedArray2.hasValue(xvb.TextInputLayout_endIconContentDescription) && checkableImageButtonA2.getContentDescription() != (text = typedArray2.getText(xvb.TextInputLayout_endIconContentDescription))) {
                checkableImageButtonA2.setContentDescription(text);
            }
            checkableImageButtonA2.setCheckable(typedArray2.getBoolean(xvb.TextInputLayout_endIconCheckable, true));
        } else if (typedArray2.hasValue(xvb.TextInputLayout_passwordToggleEnabled)) {
            if (typedArray2.hasValue(xvb.TextInputLayout_passwordToggleTint)) {
                this.C0 = wx3.h(getContext(), ydcVar, xvb.TextInputLayout_passwordToggleTint);
            }
            if (typedArray2.hasValue(xvb.TextInputLayout_passwordToggleTintMode)) {
                this.D0 = gwf.F(typedArray2.getInt(xvb.TextInputLayout_passwordToggleTintMode, -1), null);
            }
            g(typedArray2.getBoolean(xvb.TextInputLayout_passwordToggleEnabled, false) ? 1 : 0);
            CharSequence text2 = typedArray2.getText(xvb.TextInputLayout_passwordToggleContentDescription);
            if (checkableImageButtonA2.getContentDescription() != text2) {
                checkableImageButtonA2.setContentDescription(text2);
            }
        }
        int dimensionPixelSize = typedArray2.getDimensionPixelSize(xvb.TextInputLayout_endIconMinSize, getResources().getDimensionPixelSize(vmb.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.E0) {
            this.E0 = dimensionPixelSize;
            checkableImageButtonA2.setMinimumWidth(dimensionPixelSize);
            checkableImageButtonA2.setMinimumHeight(dimensionPixelSize);
            checkableImageButtonA.setMinimumWidth(dimensionPixelSize);
            checkableImageButtonA.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray2.hasValue(xvb.TextInputLayout_endIconScaleType)) {
            ImageView.ScaleType scaleTypeL = n06.l(typedArray2.getInt(xvb.TextInputLayout_endIconScaleType, -1));
            this.F0 = scaleTypeL;
            checkableImageButtonA2.setScaleType(scaleTypeL);
            checkableImageButtonA.setScaleType(scaleTypeL);
        }
        appCompatTextView.setVisibility(8);
        appCompatTextView.setId(lob.textinput_suffix_text);
        appCompatTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        appCompatTextView.setAccessibilityLiveRegion(1);
        appCompatTextView.setTextAppearance(typedArray2.getResourceId(xvb.TextInputLayout_suffixTextAppearance, 0));
        if (typedArray2.hasValue(xvb.TextInputLayout_suffixTextColor)) {
            appCompatTextView.setTextColor(ydcVar.w(xvb.TextInputLayout_suffixTextColor));
        }
        CharSequence text3 = typedArray2.getText(xvb.TextInputLayout_suffixText);
        this.H0 = TextUtils.isEmpty(text3) ? null : text3;
        appCompatTextView.setText(text3);
        n();
        frameLayout.addView(checkableImageButtonA2);
        addView(appCompatTextView);
        addView(frameLayout);
        addView(checkableImageButtonA);
        textInputLayout.t1.add(fy4Var);
        if (textInputLayout.o != null) {
            fy4Var.a(textInputLayout);
        }
        addOnAttachStateChangeListener(new ck(5, this));
    }

    public final CheckableImageButton a(ViewGroup viewGroup, LayoutInflater layoutInflater, int i) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(wrb.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i);
        if (wx3.u(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        return checkableImageButton;
    }

    public final hy4 b() {
        hy4 ix3Var;
        int i = this.A0;
        wx wxVar = this.z0;
        SparseArray sparseArray = (SparseArray) wxVar.c;
        hy4 skaVar = (hy4) sparseArray.get(i);
        if (skaVar == null) {
            gy4 gy4Var = (gy4) wxVar.o;
            if (i == -1) {
                ix3Var = new ix3(gy4Var, 0);
            } else if (i == 0) {
                ix3Var = new ix3(gy4Var, 1);
            } else if (i == 1) {
                skaVar = new ska(gy4Var, wxVar.b);
                sparseArray.append(i, skaVar);
            } else if (i == 2) {
                ix3Var = new wz2(gy4Var);
            } else {
                if (i != 3) {
                    throw new IllegalArgumentException(wn6.h(i, "Invalid end icon mode: "));
                }
                ix3Var = new kp4(gy4Var);
            }
            skaVar = ix3Var;
            sparseArray.append(i, skaVar);
        }
        return skaVar;
    }

    public final int c() {
        int marginStart;
        if (d() || e()) {
            CheckableImageButton checkableImageButton = this.y0;
            marginStart = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth();
        } else {
            marginStart = 0;
        }
        WeakHashMap weakHashMap = eaf.a;
        return this.I0.getPaddingEnd() + getPaddingEnd() + marginStart;
    }

    public final boolean d() {
        return this.b.getVisibility() == 0 && this.y0.getVisibility() == 0;
    }

    public final boolean e() {
        return this.c.getVisibility() == 0;
    }

    public final void f(boolean z) {
        boolean z2;
        boolean zIsActivated;
        boolean z3;
        hy4 hy4VarB = b();
        boolean zK = hy4VarB.k();
        CheckableImageButton checkableImageButton = this.y0;
        boolean z4 = true;
        if (!zK || (z3 = checkableImageButton.o) == hy4VarB.l()) {
            z2 = false;
        } else {
            checkableImageButton.setChecked(!z3);
            z2 = true;
        }
        if (!(hy4VarB instanceof kp4) || (zIsActivated = checkableImageButton.isActivated()) == hy4VarB.j()) {
            z4 = z2;
        } else {
            checkableImageButton.setActivated(!zIsActivated);
        }
        if (z || z4) {
            n06.B(this.a, checkableImageButton, this.C0);
        }
    }

    public final void g(int i) {
        if (this.A0 == i) {
            return;
        }
        hy4 hy4VarB = b();
        r34 r34Var = this.M0;
        AccessibilityManager accessibilityManager = this.L0;
        if (r34Var != null && accessibilityManager != null) {
            accessibilityManager.removeTouchExplorationStateChangeListener(new c4(r34Var));
        }
        this.M0 = null;
        hy4VarB.s();
        this.A0 = i;
        Iterator it = this.B0.iterator();
        if (it.hasNext()) {
            hr1.r(it.next());
            throw null;
        }
        h(i != 0);
        hy4 hy4VarB2 = b();
        int iD = this.z0.a;
        if (iD == 0) {
            iD = hy4VarB2.d();
        }
        Drawable drawableN = iD != 0 ? am7.n(getContext(), iD) : null;
        CheckableImageButton checkableImageButton = this.y0;
        checkableImageButton.setImageDrawable(drawableN);
        TextInputLayout textInputLayout = this.a;
        if (drawableN != null) {
            n06.b(textInputLayout, checkableImageButton, this.C0, this.D0);
            n06.B(textInputLayout, checkableImageButton, this.C0);
        }
        int iC = hy4VarB2.c();
        CharSequence text = iC != 0 ? getResources().getText(iC) : null;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
        checkableImageButton.setCheckable(hy4VarB2.k());
        if (!hy4VarB2.i(textInputLayout.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i);
        }
        hy4VarB2.r();
        r34 r34VarH = hy4VarB2.h();
        this.M0 = r34VarH;
        if (r34VarH != null && accessibilityManager != null) {
            WeakHashMap weakHashMap = eaf.a;
            if (isAttachedToWindow()) {
                accessibilityManager.addTouchExplorationStateChangeListener(new c4(this.M0));
            }
        }
        View.OnClickListener onClickListenerF = hy4VarB2.f();
        View.OnLongClickListener onLongClickListener = this.G0;
        checkableImageButton.setOnClickListener(onClickListenerF);
        n06.C(checkableImageButton, onLongClickListener);
        EditText editText = this.K0;
        if (editText != null) {
            hy4VarB2.m(editText);
            j(hy4VarB2);
        }
        n06.b(textInputLayout, checkableImageButton, this.C0, this.D0);
        f(true);
    }

    public final void h(boolean z) {
        if (d() != z) {
            this.y0.setVisibility(z ? 0 : 8);
            k();
            m();
            this.a.q();
        }
    }

    public final void i(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.c;
        checkableImageButton.setImageDrawable(drawable);
        l();
        n06.b(this.a, checkableImageButton, this.o, this.w0);
    }

    public final void j(hy4 hy4Var) {
        if (this.K0 == null) {
            return;
        }
        if (hy4Var.e() != null) {
            this.K0.setOnFocusChangeListener(hy4Var.e());
        }
        if (hy4Var.g() != null) {
            this.y0.setOnFocusChangeListener(hy4Var.g());
        }
    }

    public final void k() {
        this.b.setVisibility((this.y0.getVisibility() != 0 || e()) ? 8 : 0);
        setVisibility((d() || e() || !((this.H0 == null || this.J0) ? 8 : false)) ? 0 : 8);
    }

    public final void l() {
        CheckableImageButton checkableImageButton = this.c;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.a;
        checkableImageButton.setVisibility((drawable != null && textInputLayout.B0.q && textInputLayout.m()) ? 0 : 8);
        k();
        m();
        if (this.A0 != 0) {
            return;
        }
        textInputLayout.q();
    }

    public final void m() {
        int paddingEnd;
        TextInputLayout textInputLayout = this.a;
        if (textInputLayout.o == null) {
            return;
        }
        if (d() || e()) {
            paddingEnd = 0;
        } else {
            EditText editText = textInputLayout.o;
            WeakHashMap weakHashMap = eaf.a;
            paddingEnd = editText.getPaddingEnd();
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(vmb.material_input_text_to_prefix_suffix_padding);
        int paddingTop = textInputLayout.o.getPaddingTop();
        int paddingBottom = textInputLayout.o.getPaddingBottom();
        WeakHashMap weakHashMap2 = eaf.a;
        this.I0.setPaddingRelative(dimensionPixelSize, paddingTop, paddingEnd, paddingBottom);
    }

    public final void n() {
        AppCompatTextView appCompatTextView = this.I0;
        int visibility = appCompatTextView.getVisibility();
        int i = (this.H0 == null || this.J0) ? 8 : 0;
        if (visibility != i) {
            b().p(i == 0);
        }
        k();
        appCompatTextView.setVisibility(i);
        this.a.q();
    }
}
