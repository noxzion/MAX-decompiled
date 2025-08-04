package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;

/* loaded from: classes.dex */
public class g83 extends Dialog implements nc7, fx9, zkc {
    public pc7 a;
    public final ud b;
    public final ex9 c;

    public g83(Context context, int i) {
        super(context, i);
        this.b = new ud(this);
        this.c = new ex9(new ds1(13, this));
    }

    public static void a(g83 g83Var) {
        super.onBackPressed();
    }

    @Override // defpackage.nc7
    public final pc7 R() {
        return b();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        c();
        super.addContentView(view, layoutParams);
    }

    public final pc7 b() {
        pc7 pc7Var = this.a;
        if (pc7Var != null) {
            return pc7Var;
        }
        pc7 pc7Var2 = new pc7(this);
        this.a = pc7Var2;
        return pc7Var2;
    }

    public final void c() {
        xie.G(getWindow().getDecorView(), this);
        getWindow().getDecorView().setTag(hrb.view_tree_on_back_pressed_dispatcher_owner, this);
        ete.X(getWindow().getDecorView(), this);
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.c.d();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            ex9 ex9Var = this.c;
            ex9Var.e = onBackInvokedDispatcher;
            ex9Var.e(ex9Var.g);
        }
        this.b.t(bundle);
        b().d(nb7.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        this.b.u(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        b().d(nb7.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        b().d(nb7.ON_DESTROY);
        this.a = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        c();
        super.setContentView(i);
    }

    @Override // defpackage.zkc
    public final mm y() {
        return (mm) this.b.o;
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        c();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        c();
        super.setContentView(view, layoutParams);
    }
}
