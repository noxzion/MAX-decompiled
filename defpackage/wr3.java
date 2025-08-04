package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class wr3 {
    public static final HashMap c = new HashMap();
    public boolean a;
    public boolean b;

    public wr3() {
        getClass().getConstructor(null);
    }

    public static final void c(tr3 tr3Var) {
        View view;
        ViewGroup viewGroup = tr3Var.d;
        if (viewGroup == null) {
            return;
        }
        wr3 wr3VarB = tr3Var.e;
        if (wr3VarB == null) {
            wr3VarB = new bhd(true);
        } else if (wr3VarB.b && !wr3VarB.e()) {
            wr3VarB = wr3VarB.b();
        }
        wr3 wr3Var = wr3VarB;
        wr3Var.b = true;
        HashMap map = c;
        rr3 rr3Var = tr3Var.a;
        rr3 rr3Var2 = tr3Var.b;
        boolean z = tr3Var.c;
        if (rr3Var2 != null) {
            if (z) {
                swb.j(rr3Var2.getInstanceId());
            } else {
                sr3 sr3Var = (sr3) map.get(rr3Var2.getInstanceId());
                if (sr3Var != null) {
                    boolean z2 = sr3Var.b;
                    wr3 wr3Var2 = sr3Var.a;
                    if (z2) {
                        wr3Var2.f(wr3Var, rr3Var);
                    } else {
                        wr3Var2.a();
                    }
                }
            }
        }
        if (rr3Var != null) {
            map.put(rr3Var.getInstanceId(), new sr3(wr3Var, z));
        }
        List list = tr3Var.f;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((vr3) it.next()).a(rr3Var, rr3Var2, z);
        }
        xr3 xr3Var = z ? xr3.PUSH_ENTER : xr3.POP_ENTER;
        xr3 xr3Var2 = z ? xr3.PUSH_EXIT : xr3.POP_EXIT;
        View view2 = null;
        if (rr3Var != null) {
            View viewInflate = rr3Var.inflate(viewGroup);
            rr3Var.changeStarted(wr3Var, xr3Var);
            view = viewInflate;
        } else {
            view = null;
        }
        if (rr3Var2 != null) {
            view2 = rr3Var2.getView();
            rr3Var2.changeStarted(wr3Var, xr3Var2);
        }
        wr3Var.g(viewGroup, view2, view, z, new ur3(rr3Var2, wr3Var, xr3Var2, rr3Var, list, view2, xr3Var, z, viewGroup));
    }

    public void a() {
    }

    public wr3 b() {
        return swb.s(j());
    }

    public boolean d() {
        return true;
    }

    public boolean e() {
        return false;
    }

    public void f(wr3 wr3Var, rr3 rr3Var) {
    }

    public abstract void g(ViewGroup viewGroup, View view, View view2, boolean z, ur3 ur3Var);

    public void h(Bundle bundle) {
    }

    public void i(Bundle bundle) {
    }

    public final Bundle j() {
        Bundle bundle = new Bundle();
        bundle.putString("ControllerChangeHandler.className", getClass().getName());
        Bundle bundle2 = new Bundle();
        i(bundle2);
        bundle.putBundle("ControllerChangeHandler.savedState", bundle2);
        return bundle;
    }
}
