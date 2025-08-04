package defpackage;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class tod extends zl8 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public static final int K0 = asb.abc_popup_menu_item_layout;
    public PopupWindow.OnDismissListener A0;
    public View B0;
    public View C0;
    public gm8 D0;
    public ViewTreeObserver E0;
    public boolean F0;
    public boolean G0;
    public int H0;
    public boolean J0;
    public final boolean X;
    public final int Y;
    public final int Z;
    public final Context b;
    public final pl8 c;
    public final ml8 o;
    public final int w0;
    public final fm8 x0;
    public final tn y0 = new tn(4, this);
    public final ck z0 = new ck(8, this);
    public int I0 = 0;

    public tod(int i, int i2, pl8 pl8Var, Context context, View view, boolean z) {
        this.b = context;
        this.c = pl8Var;
        this.X = z;
        this.o = new ml8(pl8Var, LayoutInflater.from(context), z, K0);
        this.Z = i;
        this.w0 = i2;
        Resources resources = context.getResources();
        this.Y = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(anb.abc_config_prefDialogWidth));
        this.B0 = view;
        this.x0 = new fm8(context, null, i, i2);
        pl8Var.b(this, context);
    }

    @Override // defpackage.ped
    public final boolean a() {
        return !this.F0 && this.x0.O0.isShowing();
    }

    @Override // defpackage.hm8
    public final boolean b(w0e w0eVar) {
        if (w0eVar.hasVisibleItems()) {
            View view = this.C0;
            bm8 bm8Var = new bm8(this.Z, this.w0, w0eVar, this.b, view, this.X);
            gm8 gm8Var = this.D0;
            bm8Var.i = gm8Var;
            zl8 zl8Var = bm8Var.j;
            if (zl8Var != null) {
                zl8Var.e(gm8Var);
            }
            boolean zU = zl8.u(w0eVar);
            bm8Var.h = zU;
            zl8 zl8Var2 = bm8Var.j;
            if (zl8Var2 != null) {
                zl8Var2.o(zU);
            }
            bm8Var.k = this.A0;
            this.A0 = null;
            this.c.c(false);
            fm8 fm8Var = this.x0;
            int width = fm8Var.Y;
            int iN = fm8Var.n();
            if ((Gravity.getAbsoluteGravity(this.I0, this.B0.getLayoutDirection()) & 7) == 5) {
                width += this.B0.getWidth();
            }
            if (!bm8Var.b()) {
                if (bm8Var.f != null) {
                    bm8Var.d(width, iN, true, true);
                }
            }
            gm8 gm8Var2 = this.D0;
            if (gm8Var2 != null) {
                gm8Var2.x(w0eVar);
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.hm8
    public final boolean c() {
        return false;
    }

    @Override // defpackage.ped
    public final void dismiss() {
        if (a()) {
            this.x0.dismiss();
        }
    }

    @Override // defpackage.hm8
    public final void e(gm8 gm8Var) {
        this.D0 = gm8Var;
    }

    @Override // defpackage.hm8
    public final void f(pl8 pl8Var, boolean z) {
        if (pl8Var != this.c) {
            return;
        }
        dismiss();
        gm8 gm8Var = this.D0;
        if (gm8Var != null) {
            gm8Var.f(pl8Var, z);
        }
    }

    @Override // defpackage.ped
    public final void g() {
        View view;
        if (a()) {
            return;
        }
        if (this.F0 || (view = this.B0) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.C0 = view;
        fm8 fm8Var = this.x0;
        fm8Var.O0.setOnDismissListener(this);
        fm8Var.E0 = this;
        fm8Var.N0 = true;
        fm8Var.O0.setFocusable(true);
        View view2 = this.C0;
        boolean z = this.E0 == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.E0 = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.y0);
        }
        view2.addOnAttachStateChangeListener(this.z0);
        fm8Var.D0 = view2;
        fm8Var.A0 = this.I0;
        boolean z2 = this.G0;
        Context context = this.b;
        ml8 ml8Var = this.o;
        if (!z2) {
            this.H0 = zl8.m(ml8Var, context, this.Y);
            this.G0 = true;
        }
        fm8Var.q(this.H0);
        fm8Var.O0.setInputMethodMode(2);
        Rect rect = this.a;
        fm8Var.M0 = rect != null ? new Rect(rect) : null;
        fm8Var.g();
        yo4 yo4Var = fm8Var.c;
        yo4Var.setOnKeyListener(this);
        if (this.J0) {
            pl8 pl8Var = this.c;
            if (pl8Var.B0 != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(asb.abc_popup_menu_header_item_layout, (ViewGroup) yo4Var, false);
                TextView textView = (TextView) frameLayout.findViewById(R.id.title);
                if (textView != null) {
                    textView.setText(pl8Var.B0);
                }
                frameLayout.setEnabled(false);
                yo4Var.addHeaderView(frameLayout, null, false);
            }
        }
        fm8Var.o(ml8Var);
        fm8Var.g();
    }

    @Override // defpackage.hm8
    public final void i() {
        this.G0 = false;
        ml8 ml8Var = this.o;
        if (ml8Var != null) {
            ml8Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.ped
    public final yo4 j() {
        return this.x0.c;
    }

    @Override // defpackage.zl8
    public final void l(pl8 pl8Var) {
    }

    @Override // defpackage.zl8
    public final void n(View view) {
        this.B0 = view;
    }

    @Override // defpackage.zl8
    public final void o(boolean z) {
        this.o.c = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.F0 = true;
        this.c.c(true);
        ViewTreeObserver viewTreeObserver = this.E0;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.E0 = this.C0.getViewTreeObserver();
            }
            this.E0.removeGlobalOnLayoutListener(this.y0);
            this.E0 = null;
        }
        this.C0.removeOnAttachStateChangeListener(this.z0);
        PopupWindow.OnDismissListener onDismissListener = this.A0;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.zl8
    public final void p(int i) {
        this.I0 = i;
    }

    @Override // defpackage.zl8
    public final void q(int i) {
        this.x0.Y = i;
    }

    @Override // defpackage.zl8
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.A0 = onDismissListener;
    }

    @Override // defpackage.zl8
    public final void s(boolean z) {
        this.J0 = z;
    }

    @Override // defpackage.zl8
    public final void t(int i) {
        this.x0.k(i);
    }
}
