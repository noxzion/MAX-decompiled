package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import one.me.sdk.arch.Widget;

/* loaded from: classes.dex */
public final class vha extends pr3 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public vha(as3 as3Var, ArrayList arrayList) {
        this.c = as3Var;
        this.b = arrayList;
    }

    @Override // defpackage.pr3
    public final void a(rr3 rr3Var, wr3 wr3Var, xr3 xr3Var) {
        switch (this.a) {
            case 0:
                if (((rr3) this.c) == rr3Var && xr3Var.b && wr3Var.d()) {
                    View view = rr3Var.getView();
                    if ((view != null ? view.getWindowToken() : null) != null) {
                        pc7 pc7Var = ((xha) this.b).a;
                        if ((pc7Var == null ? null : pc7Var).d == ob7.o) {
                            (pc7Var != null ? pc7Var : null).d(nb7.ON_RESUME);
                            break;
                        }
                    }
                }
                break;
            default:
                if (xr3Var == xr3.POP_EXIT) {
                    List list = (List) this.b;
                    for (int size = list.size() - 1; size > 0; size--) {
                        ((sgc) this.c).z(null, (vgc) list.get(size), true, new bhd());
                    }
                    break;
                }
                break;
        }
    }

    @Override // defpackage.pr3
    public void b(rr3 rr3Var, wr3 wr3Var, xr3 xr3Var) {
        switch (this.a) {
            case 0:
                xha.a((xha) this.b, (rr3) this.c, rr3Var, wr3Var, xr3Var);
                for (u96 u96Var : v96.a.values()) {
                    if (u96Var.a.contains(rr3Var.getInstanceId())) {
                        u96Var.b.invoke(rr3Var, wr3Var, xr3Var);
                    }
                }
                break;
        }
    }

    @Override // defpackage.pr3
    public void c(rr3 rr3Var, Bundle bundle) {
        switch (this.a) {
            case 0:
                ((xha) this.b).o = bundle.getBundle("Registry.savedState");
                break;
        }
    }

    @Override // defpackage.pr3
    public void e(rr3 rr3Var, Bundle bundle) {
        switch (this.a) {
            case 0:
                bundle.putBundle("Registry.savedState", ((xha) this.b).o);
                break;
        }
    }

    @Override // defpackage.pr3
    public void f(rr3 rr3Var) {
        switch (this.a) {
            case 0:
                xha xhaVar = (xha) this.b;
                if (!xhaVar.c) {
                    Bundle bundle = new Bundle();
                    xhaVar.o = bundle;
                    ud udVar = xhaVar.b;
                    if (udVar == null) {
                        udVar = null;
                    }
                    udVar.u(bundle);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.pr3
    public void g(rr3 rr3Var) {
        switch (this.a) {
            case 0:
                pc7 pc7Var = ((xha) this.b).a;
                if (pc7Var == null) {
                    pc7Var = null;
                }
                pc7Var.d(nb7.ON_RESUME);
                break;
        }
    }

    @Override // defpackage.pr3
    public void h(rr3 rr3Var) {
        switch (this.a) {
            case 0:
                xha xhaVar = (xha) this.b;
                xhaVar.getClass();
                LinkedHashMap linkedHashMap = v96.a;
                lg7 lg7VarC = hwf.c();
                for (rr3 parentController = rr3Var.getParentController(); parentController != null; parentController = parentController.getParentController()) {
                    lg7VarC.add(parentController.getInstanceId());
                }
                v96.a.put(rr3Var.getInstanceId(), new u96(hwf.a(lg7VarC), new wha(xhaVar)));
                break;
        }
    }

    @Override // defpackage.pr3
    public void j(rr3 rr3Var, View view) {
        switch (this.a) {
            case 0:
                Object tag = view.getTag(kob.view_tree_lifecycle_owner);
                xha xhaVar = (xha) this.b;
                if (tag == null && view.getTag(kob.view_tree_saved_state_registry_owner) == null) {
                    xie.G(view, xhaVar);
                    ete.X(view, xhaVar);
                }
                pc7 pc7Var = xhaVar.a;
                if (pc7Var == null) {
                    pc7Var = null;
                }
                pc7Var.d(nb7.ON_START);
                break;
        }
    }

    @Override // defpackage.pr3
    public void p(rr3 rr3Var) {
        switch (this.a) {
            case 0:
                ((xha) this.b).getClass();
                v96.a.remove(rr3Var.getInstanceId());
                break;
        }
    }

    @Override // defpackage.pr3
    public void q(rr3 rr3Var) {
        switch (this.a) {
            case 0:
                xha xhaVar = (xha) this.b;
                xhaVar.c = false;
                xhaVar.a = new pc7(xhaVar);
                ud udVar = new ud(xhaVar);
                xhaVar.b = udVar;
                udVar.t(xhaVar.o);
                pc7 pc7Var = xhaVar.a;
                if (pc7Var == null) {
                    pc7Var = null;
                }
                pc7Var.d(nb7.ON_CREATE);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.pr3
    public void s(rr3 rr3Var, View view) {
        switch (this.a) {
            case 0:
                boolean zIsBeingDestroyed = rr3Var.isBeingDestroyed();
                xha xhaVar = (xha) this.b;
                if (!zIsBeingDestroyed || rr3Var.getRouter().a.a.size() != 0) {
                    pc7 pc7Var = xhaVar.a;
                    (pc7Var != null ? pc7Var : null).d(nb7.ON_DESTROY);
                    break;
                } else {
                    ViewParent parent = view.getParent();
                    View view2 = parent instanceof View ? (View) parent : null;
                    if (view2 != null) {
                        view2.addOnAttachStateChangeListener(new q40(view2, 7, xhaVar));
                        break;
                    }
                }
                break;
        }
    }

    @Override // defpackage.pr3
    public void t(rr3 rr3Var) {
        switch (this.a) {
            case 0:
                xha xhaVar = (xha) this.b;
                pc7 pc7Var = xhaVar.a;
                if ((pc7Var == null ? null : pc7Var).d == ob7.X) {
                    if (pc7Var == null) {
                        pc7Var = null;
                    }
                    pc7Var.d(nb7.ON_PAUSE);
                }
                pc7 pc7Var2 = xhaVar.a;
                (pc7Var2 != null ? pc7Var2 : null).d(nb7.ON_STOP);
                break;
        }
    }

    public vha(xha xhaVar, Widget widget) {
        this.b = xhaVar;
        this.c = widget;
    }
}
