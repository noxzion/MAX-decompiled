package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import org.apache.http.client.methods.HttpGet;

/* loaded from: classes2.dex */
public final class gbe extends bm3 {
    public final t97 x0;
    public qw9 y0;
    public ExecutorService z0;

    public gbe(t97 t97Var) {
        this.x0 = t97Var;
    }

    public final void L(sw9 sw9Var, afc afcVar, lac lacVar) {
        qw9 qw9Var = this.y0;
        t97 t97Var = this.x0;
        if (qw9Var == null) {
            this.y0 = (qw9) t97Var.getValue();
        }
        qw9 qw9Var2 = this.y0;
        if (this.z0 == null) {
            this.z0 = ((qw9) t97Var.getValue()).a.m();
        }
        y0c y0cVarB = qw9Var2.b(lacVar);
        ((ji0) sw9Var.b).a(new um6(this, y0cVarB, false, 3));
        y0cVarB.e(new b0d(15, this, sw9Var, afcVar, lacVar, false));
    }

    @Override // defpackage.bm3
    public final zb5 g(ah0 ah0Var, z4b z4bVar) {
        return new sw9(ah0Var, z4bVar);
    }

    @Override // defpackage.bm3
    public final void i(zb5 zb5Var, afc afcVar) {
        sw9 sw9Var = (sw9) zb5Var;
        sw9Var.d = SystemClock.elapsedRealtime();
        Uri uri = ((ji0) sw9Var.b).a.b;
        try {
            s86 s86Var = new s86();
            String string = new dv0(false, true, -1, -1, false, false, false, -1, -1, false, false, false, null).toString();
            if (string.length() == 0) {
                ((xe6) s86Var.c).m("Cache-Control");
            } else {
                ((xe6) s86Var.c).n("Cache-Control", string);
            }
            s86Var.q(uri.toString());
            ((xe6) s86Var.c).f("Accept", "image/webp,/;q=0.8");
            s86Var.m(HttpGet.METHOD_NAME, null);
            s86Var.p(UUID.randomUUID().toString());
            L(sw9Var, afcVar, s86Var.j());
        } catch (Exception e) {
            afcVar.B(e);
        }
    }

    @Override // defpackage.bm3
    public final HashMap k(zb5 zb5Var, int i) {
        sw9 sw9Var = (sw9) zb5Var;
        HashMap map = new HashMap(4);
        map.put("queue_time", Long.toString(sw9Var.e - sw9Var.d));
        map.put("fetch_time", Long.toString(sw9Var.f - sw9Var.e));
        map.put("total_time", Long.toString(sw9Var.f - sw9Var.d));
        map.put("image_size", Integer.toString(i));
        return map;
    }

    @Override // defpackage.bm3
    public final void y(zb5 zb5Var) {
        ((sw9) zb5Var).f = SystemClock.elapsedRealtime();
    }
}
