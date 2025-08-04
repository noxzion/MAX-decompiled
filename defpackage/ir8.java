package defpackage;

import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes2.dex */
public final class ir8 {
    public final nj4 a;

    public ir8(nj4 nj4Var) {
        this.a = nj4Var;
    }

    public static boolean a(i22 i22Var, jb5 jb5Var, boolean z) {
        if (i22Var == null || !i22Var.b0()) {
            return false;
        }
        return !i22Var.G() || i22Var.v() || (((kb5) jb5Var).s() && ((i22Var.w() && z) || i22Var.a0() || d8.v(i22Var.d(i22Var.Y), LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY) || z));
    }

    public static boolean c(i22 i22Var, vo8 vo8Var) {
        jj7 jj7Var;
        if (vo8Var.t()) {
            return false;
        }
        return (vo8Var.m() || !r1g.p(vo8Var.w0) || (((jj7Var = vo8Var.D0) == null || ((vw6) jj7Var.b) == null) && (jj7Var == null || ((v9c) jj7Var.c) == null))) && i22Var != null && i22Var.b.g() && vo8Var.c != 0 && vo8Var.Q0 == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(defpackage.i22 r12, defpackage.xm8 r13) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ir8.b(i22, xm8):boolean");
    }

    public final boolean d(i22 i22Var, xm8 xm8Var) {
        if (i22Var.R(((j2b) ((g2b) this.a.get())).e) && i22Var.b.g()) {
            vo8 vo8Var = xm8Var.a;
            if (vo8Var.c != 0 && vo8Var.Q0 == 0) {
                return true;
            }
        }
        return false;
    }
}
