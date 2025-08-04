package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class e83 extends Activity implements cbf, le6, zkc, fx9, m8, ix9, wx9, nx9, ox9, rl8, nc7, p77 {
    public static final /* synthetic */ int H0 = 0;
    public final CopyOnWriteArrayList A0;
    public final CopyOnWriteArrayList B0;
    public final CopyOnWriteArrayList C0;
    public boolean D0;
    public boolean E0;
    public final r7e F0;
    public final r7e G0;
    public bbf X;
    public final b83 Y;
    public final r7e Z;
    public final pc7 a = new pc7(this);
    public final fq3 b = new fq3(0);
    public final jg8 c;
    public final ud o;
    public final c83 w0;
    public final CopyOnWriteArrayList x0;
    public final CopyOnWriteArrayList y0;
    public final CopyOnWriteArrayList z0;

    public e83() {
        b bVar = (b) this;
        this.c = new jg8(new u73(bVar, 0));
        ud udVar = new ud((zkc) this);
        this.o = udVar;
        this.Y = new b83(bVar);
        this.Z = new r7e(new d83(bVar, 2));
        new AtomicInteger();
        this.w0 = new c83(bVar);
        this.x0 = new CopyOnWriteArrayList();
        this.y0 = new CopyOnWriteArrayList();
        this.z0 = new CopyOnWriteArrayList();
        this.A0 = new CopyOnWriteArrayList();
        this.B0 = new CopyOnWriteArrayList();
        this.C0 = new CopyOnWriteArrayList();
        pc7 pc7Var = this.a;
        if (pc7Var == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.".toString());
        }
        pc7Var.a(new v73(0, bVar));
        this.a.a(new v73(1, bVar));
        this.a.a(new d6c(1, bVar));
        udVar.s();
        gp0.h(this);
        ((mm) udVar.o).f("android:support:activity-result", new w73(0, bVar));
        int i = 0;
        z(new x73(bVar, i));
        this.F0 = new r7e(new d83(bVar, i));
        this.G0 = new r7e(new d83(bVar, 3));
    }

    public final void A(lx5 lx5Var) {
        this.A0.add(lx5Var);
    }

    public final void B(lx5 lx5Var) {
        this.B0.add(lx5Var);
    }

    public final void C(lx5 lx5Var) {
        this.y0.add(lx5Var);
    }

    public final ex9 E() {
        return (ex9) this.G0.getValue();
    }

    public final void F() {
        xie.G(getWindow().getDecorView(), this);
        getWindow().getDecorView().setTag(frb.view_tree_view_model_store_owner, this);
        ete.X(getWindow().getDecorView(), this);
        getWindow().getDecorView().setTag(hrb.view_tree_on_back_pressed_dispatcher_owner, this);
        getWindow().getDecorView().setTag(hrb.report_drawn, this);
    }

    public final void G(Bundle bundle) {
        super.onCreate(bundle);
        int i = aac.a;
        pa2.t(this);
    }

    public Object H() {
        return null;
    }

    public final void I(Bundle bundle) {
        ob7 ob7Var = ob7.c;
        pc7 pc7Var = this.a;
        pc7Var.c("setCurrentState");
        pc7Var.e(ob7Var);
        super.onSaveInstanceState(bundle);
    }

    public final void J(mx5 mx5Var) {
        jg8 jg8Var = this.c;
        ((CopyOnWriteArrayList) jg8Var.b).remove(mx5Var);
        hr1.r(((HashMap) jg8Var.o).remove(mx5Var));
        ((Runnable) jg8Var.c).run();
    }

    public final void K(lx5 lx5Var) {
        this.x0.remove(lx5Var);
    }

    public final void L(lx5 lx5Var) {
        this.A0.remove(lx5Var);
    }

    public final void M(lx5 lx5Var) {
        this.B0.remove(lx5Var);
    }

    public final void O(lx5 lx5Var) {
        this.y0.remove(lx5Var);
    }

    @Override // defpackage.nc7
    public final pc7 R() {
        return this.a;
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        F();
        this.Y.a(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        getWindow().getDecorView();
        WeakHashMap weakHashMap = eaf.a;
        return l(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        getWindow().getDecorView();
        WeakHashMap weakHashMap = eaf.a;
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // defpackage.p77
    public final boolean l(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // defpackage.le6
    public final zaf n() {
        return (zaf) this.F0.getValue();
    }

    @Override // defpackage.le6
    public final pb9 o() {
        pb9 pb9Var = new pb9(0);
        if (getApplication() != null) {
            pb9Var.a(yaf.d, getApplication());
        }
        pb9Var.a(gp0.h, this);
        pb9Var.a(gp0.i, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            pb9Var.a(gp0.j, extras);
        }
        return pb9Var;
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.w0.a(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        E().d();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator it = this.x0.iterator();
        while (it.hasNext()) {
            ((rf3) it.next()).accept(configuration);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        this.o.t(bundle);
        fq3 fq3Var = this.b;
        fq3Var.b = this;
        Iterator it = ((CopyOnWriteArraySet) fq3Var.a).iterator();
        while (it.hasNext()) {
            ((jx9) it.next()).a();
        }
        G(bundle);
        int i = aac.a;
        pa2.t(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        MenuInflater menuInflater = getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.c.b).iterator();
        while (it.hasNext()) {
            ((mx5) it.next()).a.k(menu, menuInflater);
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        boolean z = true;
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i != 0) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) this.c.b).iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (((mx5) it.next()).a.p(menuItem)) {
                break;
            }
        }
        return z;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        if (this.D0) {
            return;
        }
        Iterator it = this.A0.iterator();
        while (it.hasNext()) {
            ((rf3) it.next()).accept(new ea9(z));
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator it = this.z0.iterator();
        while (it.hasNext()) {
            ((rf3) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.c.b).iterator();
        while (it.hasNext()) {
            ((mx5) it.next()).a.q();
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.E0) {
            return;
        }
        Iterator it = this.B0.iterator();
        while (it.hasNext()) {
            ((rf3) it.next()).accept(new pua(z));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.c.b).iterator();
        while (it.hasNext()) {
            ((mx5) it.next()).a.t(menu);
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (this.w0.a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        a83 a83Var;
        Object objH = H();
        bbf bbfVar = this.X;
        if (bbfVar == null && (a83Var = (a83) getLastNonConfigurationInstance()) != null) {
            bbfVar = a83Var.b;
        }
        if (bbfVar == null && objH == null) {
            return null;
        }
        a83 a83Var2 = new a83();
        a83Var2.a = objH;
        a83Var2.b = bbfVar;
        return a83Var2;
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        pc7 pc7Var = this.a;
        if (pc7Var instanceof pc7) {
            ob7 ob7Var = ob7.c;
            pc7Var.c("setCurrentState");
            pc7Var.e(ob7Var);
        }
        I(bundle);
        this.o.u(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.y0.iterator();
        while (it.hasNext()) {
            ((rf3) it.next()).accept(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.C0.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (kne.a()) {
                Trace.beginSection(am7.C("reportFullyDrawn() for ComponentActivity"));
            }
            super.reportFullyDrawn();
            r16 r16Var = (r16) this.Z.getValue();
            synchronized (r16Var.b) {
                try {
                    r16Var.c = true;
                    Iterator it = r16Var.d.iterator();
                    while (it.hasNext()) {
                        ((s16) it.next()).invoke();
                    }
                    r16Var.d.clear();
                } finally {
                }
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final void s(mx5 mx5Var) {
        jg8 jg8Var = this.c;
        ((CopyOnWriteArrayList) jg8Var.b).add(mx5Var);
        ((Runnable) jg8Var.c).run();
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        F();
        this.Y.a(getWindow().getDecorView());
        super.setContentView(i);
    }

    @Override // defpackage.cbf
    public final bbf v() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.".toString());
        }
        if (this.X == null) {
            a83 a83Var = (a83) getLastNonConfigurationInstance();
            if (a83Var != null) {
                this.X = a83Var.b;
            }
            if (this.X == null) {
                this.X = new bbf();
            }
        }
        return this.X;
    }

    public final void w(rf3 rf3Var) {
        this.x0.add(rf3Var);
    }

    @Override // defpackage.zkc
    public final mm y() {
        return (mm) this.o.o;
    }

    public final void z(jx9 jx9Var) {
        fq3 fq3Var = this.b;
        if (((Context) fq3Var.b) != null) {
            jx9Var.a();
        }
        ((CopyOnWriteArraySet) fq3Var.a).add(jx9Var);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        this.D0 = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.D0 = false;
            Iterator it = this.A0.iterator();
            while (it.hasNext()) {
                ((rf3) it.next()).accept(new ea9(z));
            }
        } catch (Throwable th) {
            this.D0 = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        this.E0 = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.E0 = false;
            Iterator it = this.B0.iterator();
            while (it.hasNext()) {
                ((rf3) it.next()).accept(new pua(z));
            }
        } catch (Throwable th) {
            this.E0 = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        F();
        this.Y.a(getWindow().getDecorView());
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        F();
        this.Y.a(getWindow().getDecorView());
        super.setContentView(view, layoutParams);
    }
}
