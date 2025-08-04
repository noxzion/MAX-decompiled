package defpackage;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class da8 extends MediaRouter2$TransferCallback {
    public final /* synthetic */ ea8 a;

    public da8(ea8 ea8Var) {
        this.a = ea8Var;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        nb8 nb8Var = (nb8) this.a.z0.remove(routingController);
        if (nb8Var == null) {
            Objects.toString(routingController);
            return;
        }
        ub8 ub8Var = (ub8) this.a.y0.a;
        if (nb8Var != ub8Var.s) {
            if (yb8.c) {
                Objects.toString(nb8Var);
            }
        } else {
            xb8 xb8VarC = ub8Var.c();
            if (ub8Var.f() != xb8VarC) {
                ub8Var.i(xb8VarC, 2);
            }
        }
    }

    public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
        xb8 xb8Var;
        this.a.z0.remove(routingController);
        if (routingController2 == this.a.x0.getSystemController()) {
            ub8 ub8Var = (ub8) this.a.y0.a;
            xb8 xb8VarC = ub8Var.c();
            if (ub8Var.f() != xb8VarC) {
                ub8Var.i(xb8VarC, 3);
                return;
            }
            return;
        }
        List selectedRoutes = routingController2.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            return;
        }
        String id = d4.i(selectedRoutes.get(0)).getId();
        this.a.z0.put(routingController2, new aa8(this.a, routingController2, id));
        ub8 ub8Var2 = (ub8) this.a.y0.a;
        Iterator it = ub8Var2.g.iterator();
        while (true) {
            if (!it.hasNext()) {
                xb8Var = null;
                break;
            }
            xb8Var = (xb8) it.next();
            if (xb8Var.c() == ub8Var2.e && TextUtils.equals(id, xb8Var.b)) {
                break;
            }
        }
        if (xb8Var != null) {
            ub8Var2.i(xb8Var, 3);
        }
        this.a.k(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        Objects.toString(mediaRoute2Info);
    }
}
