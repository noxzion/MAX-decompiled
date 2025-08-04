package defpackage;

import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class vb8 {
    public final nb8 a;
    public final int b;
    public final xb8 c;
    public final xb8 d;
    public final xb8 e;
    public final ArrayList f;
    public final WeakReference g;
    public final ch7 h = null;
    public boolean i = false;
    public boolean j = false;

    public vb8(ub8 ub8Var, xb8 xb8Var, nb8 nb8Var, int i, xb8 xb8Var2, ArrayList arrayList) {
        this.g = new WeakReference(ub8Var);
        this.d = xb8Var;
        this.a = nb8Var;
        this.b = i;
        this.c = ub8Var.r;
        this.e = xb8Var2;
        this.f = arrayList != null ? new ArrayList(arrayList) : null;
        ub8Var.m.postDelayed(new eq6(10, this), 15000L);
    }

    public final void a() {
        ch7 ch7Var;
        yb8.b();
        if (this.i || this.j) {
            return;
        }
        WeakReference weakReference = this.g;
        ub8 ub8Var = (ub8) weakReference.get();
        nb8 nb8Var = this.a;
        if (ub8Var == null || ub8Var.z != this || ((ch7Var = this.h) != null && ch7Var.isCancelled())) {
            if (this.i || this.j) {
                return;
            }
            this.j = true;
            if (nb8Var != null) {
                nb8Var.h(0);
                nb8Var.d();
                return;
            }
            return;
        }
        this.i = true;
        ub8Var.z = null;
        ub8 ub8Var2 = (ub8) weakReference.get();
        int i = this.b;
        xb8 xb8Var = this.c;
        if (ub8Var2 != null && ub8Var2.r == xb8Var) {
            Message messageObtainMessage = ub8Var2.m.obtainMessage(263, xb8Var);
            messageObtainMessage.arg1 = i;
            messageObtainMessage.sendToTarget();
            nb8 nb8Var2 = ub8Var2.s;
            if (nb8Var2 != null) {
                nb8Var2.h(i);
                ub8Var2.s.d();
            }
            HashMap map = ub8Var2.v;
            if (!map.isEmpty()) {
                for (nb8 nb8Var3 : map.values()) {
                    nb8Var3.h(i);
                    nb8Var3.d();
                }
                map.clear();
            }
            ub8Var2.s = null;
        }
        ub8 ub8Var3 = (ub8) weakReference.get();
        if (ub8Var3 == null) {
            return;
        }
        xb8 xb8Var2 = this.d;
        ub8Var3.r = xb8Var2;
        ub8Var3.s = nb8Var;
        sb8 sb8Var = ub8Var3.m;
        xb8 xb8Var3 = this.e;
        if (xb8Var3 == null) {
            Message messageObtainMessage2 = sb8Var.obtainMessage(262, new yia(xb8Var, xb8Var2));
            messageObtainMessage2.arg1 = i;
            messageObtainMessage2.sendToTarget();
        } else {
            Message messageObtainMessage3 = sb8Var.obtainMessage(264, new yia(xb8Var3, xb8Var2));
            messageObtainMessage3.arg1 = i;
            messageObtainMessage3.sendToTarget();
        }
        ub8Var3.v.clear();
        ub8Var3.g();
        ub8Var3.k();
        ArrayList arrayList = this.f;
        if (arrayList != null) {
            ub8Var3.r.n(arrayList);
        }
    }
}
