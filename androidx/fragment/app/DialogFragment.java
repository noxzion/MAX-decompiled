package androidx.fragment.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import defpackage.dx5;
import defpackage.ek8;
import defpackage.ete;
import defpackage.frb;
import defpackage.g83;
import defpackage.hd0;
import defpackage.hg4;
import defpackage.ig4;
import defpackage.jg4;
import defpackage.re;
import defpackage.tx5;
import defpackage.wg5;
import defpackage.wn6;
import defpackage.xie;

/* loaded from: classes.dex */
public class DialogFragment extends a implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public Dialog A1;
    public boolean B1;
    public boolean C1;
    public boolean D1;
    public Handler p1;
    public boolean y1;
    public final re q1 = new re(15, this);
    public final hg4 r1 = new hg4(this);
    public final ig4 s1 = new ig4(this);
    public int t1 = 0;
    public int u1 = 0;
    public boolean v1 = true;
    public boolean w1 = true;
    public int x1 = -1;
    public final wg5 z1 = new wg5(this, 2);
    public boolean E1 = false;

    @Override // androidx.fragment.app.a
    public final void A0() {
        this.W0 = true;
        Dialog dialog = this.A1;
        if (dialog != null) {
            this.B1 = true;
            dialog.setOnDismissListener(null);
            this.A1.dismiss();
            if (!this.C1) {
                onDismiss(this.A1);
            }
            this.A1 = null;
            this.E1 = false;
        }
    }

    @Override // androidx.fragment.app.a
    public final void C0() {
        this.W0 = true;
        if (!this.D1 && !this.C1) {
            this.C1 = true;
        }
        this.j1.j(this.z1);
    }

    @Override // androidx.fragment.app.a
    public final LayoutInflater D0(Bundle bundle) {
        LayoutInflater layoutInflaterD0 = super.D0(bundle);
        boolean z = this.w1;
        if (!z || this.y1) {
            if (Log.isLoggable("FragmentManager", 2)) {
                toString();
            }
            return layoutInflaterD0;
        }
        if (z && !this.E1) {
            try {
                this.y1 = true;
                Dialog dialogI1 = i1();
                this.A1 = dialogI1;
                if (this.w1) {
                    k1(dialogI1, this.t1);
                    Context contextE0 = e0();
                    if (contextE0 instanceof Activity) {
                        this.A1.setOwnerActivity((Activity) contextE0);
                    }
                    this.A1.setCancelable(this.v1);
                    this.A1.setOnCancelListener(this.r1);
                    this.A1.setOnDismissListener(this.s1);
                    this.E1 = true;
                } else {
                    this.A1 = null;
                }
                this.y1 = false;
            } catch (Throwable th) {
                this.y1 = false;
                throw th;
            }
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            toString();
        }
        Dialog dialog = this.A1;
        return dialog != null ? layoutInflaterD0.cloneInContext(dialog.getContext()) : layoutInflaterD0;
    }

    @Override // androidx.fragment.app.a
    public void M0(Bundle bundle) {
        Dialog dialog = this.A1;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i = this.t1;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.u1;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.v1;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.w1;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.x1;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // androidx.fragment.app.a
    public void N0() {
        this.W0 = true;
        Dialog dialog = this.A1;
        if (dialog != null) {
            this.B1 = false;
            dialog.show();
            View decorView = this.A1.getWindow().getDecorView();
            xie.G(decorView, this);
            decorView.setTag(frb.view_tree_view_model_store_owner, this);
            ete.X(decorView, this);
        }
    }

    @Override // androidx.fragment.app.a
    public void O0() {
        this.W0 = true;
        Dialog dialog = this.A1;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.a
    public final void Q0(Bundle bundle) {
        Bundle bundle2;
        this.W0 = true;
        if (this.A1 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.A1.onRestoreInstanceState(bundle2);
    }

    @Override // androidx.fragment.app.a
    public final void R0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.R0(layoutInflater, viewGroup, bundle);
        if (this.Y0 != null || this.A1 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.A1.onRestoreInstanceState(bundle2);
    }

    @Override // androidx.fragment.app.a
    public final ek8 Z() {
        return new jg4(this, new dx5(this));
    }

    public void f1() {
        g1(true, false);
    }

    public final void g1(boolean z, boolean z2) {
        if (this.C1) {
            return;
        }
        this.C1 = true;
        this.D1 = false;
        Dialog dialog = this.A1;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.A1.dismiss();
            if (!z2) {
                if (Looper.myLooper() == this.p1.getLooper()) {
                    onDismiss(this.A1);
                } else {
                    this.p1.post(this.q1);
                }
            }
        }
        this.B1 = true;
        if (this.x1 >= 0) {
            c cVarG0 = g0();
            int i = this.x1;
            if (i < 0) {
                throw new IllegalArgumentException(wn6.h(i, "Bad id: "));
            }
            cVarG0.y(new tx5(cVarG0, i, 1), z);
            this.x1 = -1;
            return;
        }
        hd0 hd0Var = new hd0(g0());
        hd0Var.o = true;
        hd0Var.h(this);
        if (z) {
            hd0Var.d(true);
        } else {
            hd0Var.d(false);
        }
    }

    public int h1() {
        return this.u1;
    }

    public Dialog i1() {
        if (Log.isLoggable("FragmentManager", 3)) {
            toString();
        }
        return new g83(V0(), h1());
    }

    public final Dialog j1() {
        Dialog dialog = this.A1;
        if (dialog != null) {
            return dialog;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    public void k1(Dialog dialog, int i) {
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    public void l1(c cVar, String str) {
        this.C1 = false;
        this.D1 = true;
        cVar.getClass();
        hd0 hd0Var = new hd0(cVar);
        hd0Var.o = true;
        hd0Var.f(0, this, str, 1);
        hd0Var.d(false);
    }

    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.B1) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            toString();
        }
        g1(true, true);
    }

    @Override // androidx.fragment.app.a
    public final void s0(Bundle bundle) {
        this.W0 = true;
    }

    @Override // androidx.fragment.app.a
    public final void v0(Context context) {
        super.v0(context);
        this.j1.f(this.z1);
        if (this.D1) {
            return;
        }
        this.C1 = false;
    }

    @Override // androidx.fragment.app.a
    public void w0(Bundle bundle) {
        super.w0(bundle);
        this.p1 = new Handler();
        this.w1 = this.O0 == 0;
        if (bundle != null) {
            this.t1 = bundle.getInt("android:style", 0);
            this.u1 = bundle.getInt("android:theme", 0);
            this.v1 = bundle.getBoolean("android:cancelable", true);
            this.w1 = bundle.getBoolean("android:showsDialog", this.w1);
            this.x1 = bundle.getInt("android:backStackId", -1);
        }
    }
}
