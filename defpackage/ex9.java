package defpackage;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final class ex9 {
    public final Runnable a;
    public final lr b = new lr();
    public ww9 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public ex9(Runnable runnable) {
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            this.d = i >= 34 ? bx9.a.a(new xw9(this, 0), new xw9(this, 1), new yw9(this, 0), new yw9(this, 1)) : zw9.a.a(new yw9(this, 2));
        }
    }

    public final void a(nc7 nc7Var, ww9 ww9Var) {
        pc7 pc7VarR = nc7Var.R();
        if (pc7VarR.d == ob7.a) {
            return;
        }
        ww9Var.b.add(new cx9(this, pc7VarR, ww9Var));
        f();
        ww9Var.c = new e78(0, this, ex9.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 5);
    }

    public final dx9 b(ww9 ww9Var) {
        this.b.b(ww9Var);
        dx9 dx9Var = new dx9(this, ww9Var);
        ww9Var.b.add(dx9Var);
        f();
        ww9Var.c = new e78(0, this, ex9.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 6);
        return dx9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    public final void c() {
        ww9 ww9VarPrevious;
        ww9 ww9Var = this.c;
        if (ww9Var == null) {
            lr lrVar = this.b;
            ListIterator listIterator = lrVar.listIterator(lrVar.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    ww9VarPrevious = 0;
                    break;
                } else {
                    ww9VarPrevious = listIterator.previous();
                    if (((ww9) ww9VarPrevious).a) {
                        break;
                    }
                }
            }
            ww9Var = ww9VarPrevious;
        }
        this.c = null;
        if (ww9Var != null) {
            ww9Var.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    public final void d() {
        ww9 ww9VarPrevious;
        ww9 ww9Var = this.c;
        if (ww9Var == null) {
            lr lrVar = this.b;
            ListIterator listIterator = lrVar.listIterator(lrVar.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    ww9VarPrevious = 0;
                    break;
                } else {
                    ww9VarPrevious = listIterator.previous();
                    if (((ww9) ww9VarPrevious).a) {
                        break;
                    }
                }
            }
            ww9Var = ww9VarPrevious;
        }
        this.c = null;
        if (ww9Var != null) {
            ww9Var.b();
            return;
        }
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void e(boolean z) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.e;
        OnBackInvokedCallback onBackInvokedCallback = this.d;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        zw9 zw9Var = zw9.a;
        if (z && !this.f) {
            zw9Var.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f = true;
        } else {
            if (z || !this.f) {
                return;
            }
            zw9Var.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f = false;
        }
    }

    public final void f() {
        boolean z = this.g;
        lr lrVar = this.b;
        boolean z2 = false;
        if (!(lrVar instanceof Collection) || !lrVar.isEmpty()) {
            Iterator it = lrVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((ww9) it.next()).a) {
                    z2 = true;
                    break;
                }
            }
        }
        this.g = z2;
        if (z2 == z || Build.VERSION.SDK_INT < 33) {
            return;
        }
        e(z2);
    }
}
