package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import com.google.android.material.textfield.TextInputLayout;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class kp4 extends hy4 {
    public final int e;
    public final int f;
    public final TimeInterpolator g;
    public AutoCompleteTextView h;
    public final d5 i;
    public final tz2 j;
    public final r34 k;
    public boolean l;
    public boolean m;
    public boolean n;
    public long o;
    public AccessibilityManager p;
    public ValueAnimator q;
    public ValueAnimator r;

    public kp4(gy4 gy4Var) {
        super(gy4Var);
        this.i = new d5(26, this);
        this.j = new tz2(1, this);
        this.k = new r34(7, this);
        this.o = Long.MAX_VALUE;
        this.f = ct0.H(wlb.motionDurationShort3, 67, gy4Var.getContext());
        this.e = ct0.H(wlb.motionDurationShort3, 50, gy4Var.getContext());
        this.g = ct0.I(gy4Var.getContext(), wlb.motionEasingLinearInterpolator, og.a);
    }

    @Override // defpackage.hy4
    public final void a() {
        if (this.p.isTouchExplorationEnabled() && bm3.t(this.h) && !this.d.hasFocus()) {
            this.h.dismissDropDown();
        }
        this.h.post(new oc4(4, this));
    }

    @Override // defpackage.hy4
    public final int c() {
        return wsb.exposed_dropdown_menu_content_description;
    }

    @Override // defpackage.hy4
    public final int d() {
        return bob.mtrl_dropdown_arrow;
    }

    @Override // defpackage.hy4
    public final View.OnFocusChangeListener e() {
        return this.j;
    }

    @Override // defpackage.hy4
    public final View.OnClickListener f() {
        return this.i;
    }

    @Override // defpackage.hy4
    public final r34 h() {
        return this.k;
    }

    @Override // defpackage.hy4
    public final boolean i(int i) {
        return i != 0;
    }

    @Override // defpackage.hy4
    public final boolean j() {
        return this.l;
    }

    @Override // defpackage.hy4
    public final boolean l() {
        return this.n;
    }

    @Override // defpackage.hy4
    public final void m(EditText editText) {
        int i = 2;
        if (!(editText instanceof AutoCompleteTextView)) {
            throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
        }
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
        this.h = autoCompleteTextView;
        autoCompleteTextView.setOnTouchListener(new jg1(i, this));
        this.h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: jp4
            @Override // android.widget.AutoCompleteTextView.OnDismissListener
            public final void onDismiss() {
                kp4 kp4Var = this.a;
                kp4Var.m = true;
                kp4Var.o = System.currentTimeMillis();
                kp4Var.t(false);
            }
        });
        this.h.setThreshold(0);
        TextInputLayout textInputLayout = this.a;
        textInputLayout.setErrorIconDrawable((Drawable) null);
        if (!bm3.t(editText) && this.p.isTouchExplorationEnabled()) {
            WeakHashMap weakHashMap = eaf.a;
            this.d.setImportantForAccessibility(2);
        }
        textInputLayout.setEndIconVisible(true);
    }

    @Override // defpackage.hy4
    public final void n(l4 l4Var) {
        if (!bm3.t(this.h)) {
            l4Var.h(Spinner.class.getName());
        }
        AccessibilityNodeInfo accessibilityNodeInfo = l4Var.a;
        if (accessibilityNodeInfo.isShowingHintText()) {
            accessibilityNodeInfo.setHintText(null);
        }
    }

    @Override // defpackage.hy4
    public final void o(AccessibilityEvent accessibilityEvent) {
        if (!this.p.isEnabled() || bm3.t(this.h)) {
            return;
        }
        boolean z = (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.n && !this.h.isPopupShowing();
        if (accessibilityEvent.getEventType() == 1 || z) {
            u();
            this.m = true;
            this.o = System.currentTimeMillis();
        }
    }

    @Override // defpackage.hy4
    public final void r() {
        int i = 7;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.g;
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat.setDuration(this.f);
        valueAnimatorOfFloat.addUpdateListener(new c00(i, this));
        this.r = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat2.setDuration(this.e);
        valueAnimatorOfFloat2.addUpdateListener(new c00(i, this));
        this.q = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addListener(new l6(4, this));
        this.p = (AccessibilityManager) this.c.getSystemService("accessibility");
    }

    @Override // defpackage.hy4
    public final void s() {
        AutoCompleteTextView autoCompleteTextView = this.h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            this.h.setOnDismissListener(null);
        }
    }

    public final void t(boolean z) {
        if (this.n != z) {
            this.n = z;
            this.r.cancel();
            this.q.start();
        }
    }

    public final void u() {
        if (this.h == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.o;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
            this.m = false;
        }
        if (this.m) {
            this.m = false;
            return;
        }
        t(!this.n);
        if (!this.n) {
            this.h.dismissDropDown();
        } else {
            this.h.requestFocus();
            this.h.showDropDown();
        }
    }
}
