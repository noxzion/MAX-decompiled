package androidx.biometric;

import android.os.Looper;
import defpackage.a06;
import defpackage.b2b;
import defpackage.cm0;
import defpackage.ex;
import defpackage.mn;
import defpackage.ol0;
import defpackage.stf;
import defpackage.uaf;
import defpackage.vb9;

/* loaded from: classes.dex */
public class BiometricViewModel extends uaf {
    public a06 b;
    public ex c;
    public stf d;
    public b2b e;
    public mn f;
    public cm0 g;
    public CharSequence h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public vb9 n;
    public vb9 o;
    public vb9 p;
    public vb9 q;
    public vb9 r;
    public vb9 s;
    public int t = 0;
    public vb9 u;
    public vb9 v;

    public static void j(vb9 vb9Var, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            vb9Var.k(obj);
        } else {
            vb9Var.i(obj);
        }
    }

    public final CharSequence e() {
        CharSequence charSequence = this.h;
        if (charSequence != null) {
            return charSequence;
        }
        ex exVar = this.c;
        if (exVar == null) {
            return null;
        }
        CharSequence charSequence2 = (CharSequence) exVar.Y;
        return charSequence2 != null ? charSequence2 : "";
    }

    public final void f(ol0 ol0Var) {
        if (this.o == null) {
            this.o = new vb9();
        }
        j(this.o, ol0Var);
    }

    public final void g(CharSequence charSequence) {
        if (this.v == null) {
            this.v = new vb9();
        }
        j(this.v, charSequence);
    }

    public final void h(int i) {
        if (this.u == null) {
            this.u = new vb9();
        }
        j(this.u, Integer.valueOf(i));
    }

    public final void i(boolean z) {
        if (this.r == null) {
            this.r = new vb9();
        }
        j(this.r, Boolean.valueOf(z));
    }
}
