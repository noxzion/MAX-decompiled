package defpackage;

import android.util.Log;

/* loaded from: classes.dex */
public final class n75 implements eo7 {
    public static final n75 b;
    public int a;

    static {
        n75 n75Var = new n75();
        n75Var.a = 5;
        b = n75Var;
    }

    @Override // defpackage.eo7
    public final void b(String str) {
    }

    @Override // defpackage.eo7
    public final void c(String str, String str2, Throwable th) {
        Log.getStackTraceString(th);
    }

    @Override // defpackage.eo7
    public final void d(String str, String str2) {
    }

    @Override // defpackage.eo7
    public final void e(String str, String str2) {
    }

    @Override // defpackage.eo7
    public final void f(String str, String str2) {
    }

    @Override // defpackage.eo7
    public final boolean i(int i) {
        return this.a <= i;
    }

    @Override // defpackage.eo7
    public final void j(int i) {
        this.a = i;
    }

    @Override // defpackage.eo7
    public final void w(String str, String str2) {
    }

    @Override // defpackage.eo7
    public final void d(String str, String str2, Throwable th) {
        Log.getStackTraceString(th);
    }

    @Override // defpackage.eo7
    public final void e(String str, String str2, Throwable th) {
        Log.getStackTraceString(th);
    }

    @Override // defpackage.eo7
    public final void w(String str, String str2, Throwable th) {
        if (th == null) {
            return;
        }
        Log.getStackTraceString(th);
    }
}
