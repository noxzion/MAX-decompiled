package defpackage;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class xha implements nc7, zkc {
    public pc7 a;
    public ud b;
    public boolean c;
    public Bundle o;

    public static final void a(xha xhaVar, rr3 rr3Var, rr3 rr3Var2, wr3 wr3Var, xr3 xr3Var) {
        if (rr3Var != rr3Var2 || xr3Var.b || !wr3Var.d() || rr3Var2.getView() == null) {
            return;
        }
        pc7 pc7Var = xhaVar.a;
        if ((pc7Var == null ? null : pc7Var).d == ob7.X) {
            if (pc7Var == null) {
                pc7Var = null;
            }
            pc7Var.d(nb7.ON_PAUSE);
            Bundle bundle = new Bundle();
            xhaVar.o = bundle;
            ud udVar = xhaVar.b;
            (udVar != null ? udVar : null).u(bundle);
            xhaVar.c = true;
        }
    }

    @Override // defpackage.nc7
    public final pc7 R() {
        pc7 pc7Var = this.a;
        if (pc7Var == null) {
            return null;
        }
        return pc7Var;
    }

    @Override // defpackage.zkc
    public final mm y() {
        ud udVar = this.b;
        if (udVar == null) {
            udVar = null;
        }
        return (mm) udVar.o;
    }
}
