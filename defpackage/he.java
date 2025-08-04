package defpackage;

import android.os.Process;

/* loaded from: classes2.dex */
public final class he implements eie {
    public static final he a = new he();
    public static final rb9 b;

    static {
        rb9 rb9Var = new rb9(10);
        rb9Var.e(1, 10);
        rb9Var.e(2, 16);
        rb9Var.e(3, 13);
        rb9Var.e(4, 16);
        rb9Var.e(5, 0);
        rb9Var.e(6, -2);
        rb9Var.e(7, -4);
        rb9Var.e(8, -6);
        rb9Var.e(9, -5);
        rb9Var.e(10, -8);
        b = rb9Var;
    }

    @Override // defpackage.eie
    public final void a(int i) {
        rb9 rb9Var = b;
        int iB = rb9Var.b(i);
        int i2 = iB >= 0 ? rb9Var.c[iB] : -1;
        if (i2 == -1) {
            return;
        }
        try {
            Process.setThreadPriority(i2);
        } catch (Throwable unused) {
        }
    }
}
