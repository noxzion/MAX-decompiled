package defpackage;

import android.os.Looper;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class yh7 {
    public static final Object k = new Object();
    public final Object a;
    public final ijc b;
    public int c;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final vp6 j;

    public yh7(Object obj) {
        this.a = new Object();
        this.b = new ijc();
        this.c = 0;
        this.f = k;
        this.j = new vp6(6, this);
        this.e = obj;
        this.g = 0;
    }

    public static void a(String str) {
        hr.U().j.getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(wn6.i("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(xh7 xh7Var) {
        if (xh7Var.b) {
            if (!xh7Var.d()) {
                xh7Var.a(false);
                return;
            }
            int i = xh7Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            xh7Var.c = i2;
            xh7Var.a.a(this.e);
        }
    }

    public final void c(xh7 xh7Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (xh7Var != null) {
                b(xh7Var);
                xh7Var = null;
            } else {
                ijc ijcVar = this.b;
                ijcVar.getClass();
                gjc gjcVar = new gjc(ijcVar);
                ijcVar.c.put(gjcVar, Boolean.FALSE);
                while (gjcVar.hasNext()) {
                    b((xh7) ((Map.Entry) gjcVar.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public Object d() {
        Object obj = this.e;
        if (obj != k) {
            return obj;
        }
        return null;
    }

    public final void e(nc7 nc7Var, cw9 cw9Var) {
        a("observe");
        if (nc7Var.R().d == ob7.a) {
            return;
        }
        wh7 wh7Var = new wh7(this, nc7Var, cw9Var);
        xh7 xh7Var = (xh7) this.b.b(cw9Var, wh7Var);
        if (xh7Var != null && !xh7Var.c(nc7Var)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (xh7Var != null) {
            return;
        }
        nc7Var.R().a(wh7Var);
    }

    public final void f(cw9 cw9Var) {
        a("observeForever");
        vh7 vh7Var = new vh7(this, cw9Var);
        xh7 xh7Var = (xh7) this.b.b(cw9Var, vh7Var);
        if (xh7Var instanceof wh7) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (xh7Var != null) {
            return;
        }
        vh7Var.a(true);
    }

    public void g() {
    }

    public void h() {
    }

    public void i(Object obj) {
        boolean z;
        synchronized (this.a) {
            z = this.f == k;
            this.f = obj;
        }
        if (z) {
            hr.U().W(this.j);
        }
    }

    public void j(cw9 cw9Var) {
        a("removeObserver");
        xh7 xh7Var = (xh7) this.b.c(cw9Var);
        if (xh7Var == null) {
            return;
        }
        xh7Var.b();
        xh7Var.a(false);
    }

    public void k(Object obj) {
        a("setValue");
        this.g++;
        this.e = obj;
        c(null);
    }

    public yh7() {
        this.a = new Object();
        this.b = new ijc();
        this.c = 0;
        Object obj = k;
        this.f = obj;
        this.j = new vp6(6, this);
        this.e = obj;
        this.g = -1;
    }
}
