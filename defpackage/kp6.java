package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.internal.compat.quirk.OnePixelShiftQuirk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class kp6 extends mye {
    public static final ip6 u = new ip6();
    public final lp6 p;
    public final Object q;
    public y1d r;
    public cs6 s;
    public z1d t;

    public kp6(np6 np6Var) {
        super(np6Var);
        this.q = new Object();
        if (((Integer) ((np6) this.f).d(np6.b, 0)).intValue() == 1) {
            this.p = new mp6();
        } else {
            this.p = new qp6((Executor) np6Var.d(yhe.e0, pa2.s()));
        }
        this.p.b = G();
        this.p.c = ((Boolean) ((np6) this.f).d(np6.Z, Boolean.FALSE)).booleanValue();
    }

    @Override // defpackage.mye
    public final void A(Matrix matrix) {
        super.A(matrix);
        lp6 lp6Var = this.p;
        synchronized (lp6Var.A0) {
            lp6Var.Z = matrix;
            new Matrix(lp6Var.Z);
            lp6Var.getClass();
        }
    }

    @Override // defpackage.mye
    public final void C(Rect rect) {
        this.i = rect;
        lp6 lp6Var = this.p;
        synchronized (lp6Var.A0) {
            lp6Var.Y = rect;
            new Rect(lp6Var.Y);
            lp6Var.getClass();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.y1d F(defpackage.np6 r14, defpackage.va0 r15) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kp6.F(np6, va0):y1d");
    }

    public final int G() {
        return ((Integer) ((np6) this.f).d(np6.X, 1)).intValue();
    }

    @Override // defpackage.mye
    public final pye f(boolean z, sye syeVar) {
        u.getClass();
        np6 np6Var = ip6.a;
        ia3 ia3VarA = syeVar.a(np6Var.t(), 1);
        if (z) {
            ia3VarA = ia3.s(ia3VarA, np6Var);
        }
        if (ia3VarA == null) {
            return null;
        }
        return new np6(hga.a(((hp6) l(ia3VarA)).b));
    }

    @Override // defpackage.mye
    public final oye l(ia3 ia3Var) {
        return new hp6(fc9.e(ia3Var), 0);
    }

    @Override // defpackage.mye
    public final void s() {
        this.p.B0 = true;
    }

    public final String toString() {
        return "ImageAnalysis:".concat(g());
    }

    @Override // defpackage.mye
    public final pye u(fu1 fu1Var, oye oyeVar) {
        Boolean bool = (Boolean) ((np6) this.f).d(np6.Y, null);
        fu1Var.p().i(OnePixelShiftQuirk.class);
        lp6 lp6Var = this.p;
        if (bool != null) {
            bool.booleanValue();
        }
        lp6Var.getClass();
        synchronized (this.q) {
        }
        return oyeVar.r();
    }

    @Override // defpackage.mye
    public final va0 x(ia3 ia3Var) {
        this.r.a(ia3Var);
        Object[] objArr = {this.r.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        E(Collections.unmodifiableList(arrayList));
        uwb uwbVarA = this.g.a();
        uwbVarA.e = ia3Var;
        return uwbVarA.i();
    }

    @Override // defpackage.mye
    public final va0 y(va0 va0Var, va0 va0Var2) {
        np6 np6Var = (np6) this.f;
        e();
        y1d y1dVarF = F(np6Var, va0Var);
        this.r = y1dVarF;
        Object[] objArr = {y1dVarF.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        E(Collections.unmodifiableList(arrayList));
        return va0Var;
    }

    @Override // defpackage.mye
    public final void z() {
        gt0.i();
        z1d z1dVar = this.t;
        if (z1dVar != null) {
            z1dVar.b();
            this.t = null;
        }
        cs6 cs6Var = this.s;
        if (cs6Var != null) {
            cs6Var.a();
            this.s = null;
        }
        lp6 lp6Var = this.p;
        lp6Var.B0 = false;
        lp6Var.c();
    }
}
