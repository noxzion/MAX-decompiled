package defpackage;

import android.graphics.drawable.Animatable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class j0 implements bs3 {
    public final ArrayList a = new ArrayList(2);

    @Override // defpackage.bs3
    public final synchronized void a(String str, oq6 oq6Var, Animatable animatable) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            try {
                bs3 bs3Var = (bs3) this.a.get(i);
                if (bs3Var != null) {
                    bs3Var.a(str, oq6Var, animatable);
                }
            } catch (Exception unused) {
                synchronized (this) {
                }
            }
        }
    }

    public final synchronized void b(bs3 bs3Var) {
        this.a.add(bs3Var);
    }

    @Override // defpackage.bs3
    public final synchronized void d(String str, Throwable th) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            try {
                bs3 bs3Var = (bs3) this.a.get(i);
                if (bs3Var != null) {
                    bs3Var.d(str, th);
                }
            } catch (Exception unused) {
                synchronized (this) {
                }
            }
        }
    }

    @Override // defpackage.bs3
    public final synchronized void e(Object obj, String str) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            try {
                bs3 bs3Var = (bs3) this.a.get(i);
                if (bs3Var != null) {
                    bs3Var.e(obj, str);
                }
            } catch (Exception unused) {
                synchronized (this) {
                }
            }
        }
    }

    @Override // defpackage.bs3
    public final synchronized void g(String str) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            try {
                bs3 bs3Var = (bs3) this.a.get(i);
                if (bs3Var != null) {
                    bs3Var.g(str);
                }
            } catch (Exception unused) {
                synchronized (this) {
                }
            }
        }
    }

    @Override // defpackage.bs3
    public final void h(String str, oq6 oq6Var) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            try {
                bs3 bs3Var = (bs3) this.a.get(i);
                if (bs3Var != null) {
                    bs3Var.h(str, oq6Var);
                }
            } catch (Exception unused) {
                synchronized (this) {
                }
            }
        }
    }

    @Override // defpackage.bs3
    public final void k(String str, Throwable th) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            try {
                bs3 bs3Var = (bs3) this.a.get(i);
                if (bs3Var != null) {
                    bs3Var.k(str, th);
                }
            } catch (Exception unused) {
                synchronized (this) {
                }
            }
        }
    }
}
