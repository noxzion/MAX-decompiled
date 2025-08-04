package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class fq0 extends fn {
    public boolean A0;
    public boolean B0;
    public eq0 C0;
    public final boolean D0;
    public w4g E0;
    public final dq0 F0;
    public BottomSheetBehavior Y;
    public FrameLayout Z;
    public CoordinatorLayout w0;
    public FrameLayout x0;
    public boolean y0;
    public boolean z0;

    public fq0(Context context, int i) {
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            i = context.getTheme().resolveAttribute(wlb.bottomSheetDialogTheme, typedValue, true) ? typedValue.resourceId : kvb.Theme_Design_Light_BottomSheetDialog;
        }
        super(context, i);
        this.z0 = true;
        this.A0 = true;
        this.F0 = new dq0(0, this);
        d().g(1);
        this.D0 = getContext().getTheme().obtainStyledAttributes(new int[]{wlb.enableEdgeToEdge}).getBoolean(0, false);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        BottomSheetBehavior bottomSheetBehaviorH = h();
        if (!this.y0 || bottomSheetBehaviorH.L == 5) {
            super.cancel();
        } else {
            bottomSheetBehaviorH.K(5);
        }
    }

    public final void g() throws Resources.NotFoundException {
        if (this.Z == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), wrb.design_bottom_sheet_dialog, null);
            this.Z = frameLayout;
            this.w0 = (CoordinatorLayout) frameLayout.findViewById(lob.coordinator);
            FrameLayout frameLayout2 = (FrameLayout) this.Z.findViewById(lob.design_bottom_sheet);
            this.x0 = frameLayout2;
            BottomSheetBehavior bottomSheetBehaviorC = BottomSheetBehavior.C(frameLayout2);
            this.Y = bottomSheetBehaviorC;
            dq0 dq0Var = this.F0;
            ArrayList arrayList = bottomSheetBehaviorC.W;
            if (!arrayList.contains(dq0Var)) {
                arrayList.add(dq0Var);
            }
            this.Y.I(this.z0);
            this.E0 = new w4g(this.Y, this.x0);
        }
    }

    public final BottomSheetBehavior h() throws Resources.NotFoundException {
        if (this.Y == null) {
            g();
        }
        return this.Y;
    }

    public final FrameLayout i(View view, int i, ViewGroup.LayoutParams layoutParams) throws Resources.NotFoundException {
        int i2 = 2;
        int i3 = 0;
        g();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.Z.findViewById(lob.coordinator);
        if (i != 0 && view == null) {
            view = getLayoutInflater().inflate(i, (ViewGroup) coordinatorLayout, false);
        }
        if (this.D0) {
            FrameLayout frameLayout = this.x0;
            c9 c9Var = new c9(i2, this);
            WeakHashMap weakHashMap = eaf.a;
            t9f.u(frameLayout, c9Var);
        }
        this.x0.removeAllViews();
        if (layoutParams == null) {
            this.x0.addView(view);
        } else {
            this.x0.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(lob.touch_outside).setOnClickListener(new jsc(3, this));
        eaf.j(this.x0, new cq0(i3, this));
        this.x0.setOnTouchListener(new w6f(2));
        return this.Z;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z = this.D0 && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.Z;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z);
            }
            CoordinatorLayout coordinatorLayout = this.w0;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z);
            }
            gt0.J(window, !z);
            eq0 eq0Var = this.C0;
            if (eq0Var != null) {
                eq0Var.e(window);
            }
        }
        w4g w4gVar = this.E0;
        if (w4gVar == null) {
            return;
        }
        boolean z2 = this.z0;
        View view = (View) w4gVar.o;
        tv7 tv7Var = (tv7) w4gVar.b;
        if (z2) {
            if (tv7Var != null) {
                tv7Var.b((sv7) w4gVar.c, view, false);
            }
        } else if (tv7Var != null) {
            tv7Var.c(view);
        }
    }

    @Override // defpackage.fn, defpackage.g83, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        tv7 tv7Var;
        eq0 eq0Var = this.C0;
        if (eq0Var != null) {
            eq0Var.e(null);
        }
        w4g w4gVar = this.E0;
        if (w4gVar == null || (tv7Var = (tv7) w4gVar.b) == null) {
            return;
        }
        tv7Var.c((View) w4gVar.o);
    }

    @Override // defpackage.g83, android.app.Dialog
    public final void onStart() {
        super.onStart();
        BottomSheetBehavior bottomSheetBehavior = this.Y;
        if (bottomSheetBehavior == null || bottomSheetBehavior.L != 5) {
            return;
        }
        bottomSheetBehavior.K(4);
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z) throws Resources.NotFoundException {
        w4g w4gVar;
        super.setCancelable(z);
        if (this.z0 != z) {
            this.z0 = z;
            BottomSheetBehavior bottomSheetBehavior = this.Y;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.I(z);
            }
            if (getWindow() == null || (w4gVar = this.E0) == null) {
                return;
            }
            boolean z2 = this.z0;
            View view = (View) w4gVar.o;
            tv7 tv7Var = (tv7) w4gVar.b;
            if (z2) {
                if (tv7Var != null) {
                    tv7Var.b((sv7) w4gVar.c, view, false);
                }
            } else if (tv7Var != null) {
                tv7Var.c(view);
            }
        }
    }

    @Override // android.app.Dialog
    public final void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.z0) {
            this.z0 = true;
        }
        this.A0 = z;
        this.B0 = true;
    }

    @Override // defpackage.fn, defpackage.g83, android.app.Dialog
    public final void setContentView(int i) {
        super.setContentView(i(null, i, null));
    }

    @Override // defpackage.fn, defpackage.g83, android.app.Dialog
    public final void setContentView(View view) {
        super.setContentView(i(view, 0, null));
    }

    @Override // defpackage.fn, defpackage.g83, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(i(view, 0, layoutParams));
    }
}
