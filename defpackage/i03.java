package defpackage;

import android.content.Context;
import android.util.ArrayMap;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class i03 extends lqc {
    public final boolean l;
    public volatile Boolean m;

    public i03(Context context, cg4 cg4Var, we5 we5Var) {
        super(context, we5Var);
        this.m = null;
        this.l = false;
        this.j = cg4Var;
    }

    public final String B() {
        return f("server.host", this.l ? "api.oneme.ru" : null);
    }

    public final String C() {
        return f("server.port", this.l ? "443" : null);
    }

    public final long D() {
        return e("app.stats.session.id", 0L);
    }

    public final boolean E() {
        if (this.m == null) {
            this.m = Boolean.valueOf(this.g.getBoolean("ok_push_disabled", false));
        }
        try {
            return this.m.booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // defpackage.lqc, defpackage.f3
    public final void b() {
        String strB = B();
        String strC = C();
        boolean zC = c("server.useTls", true);
        x97 x97Var = this.g;
        String string = x97Var.getString("server.loginError", null);
        String string2 = x97Var.getString("device.id", null);
        String string3 = x97Var.getString("user.Phone.Code", null);
        String strF = f("user.Phone", null);
        String string4 = x97Var.getString("app.lastSuccessProxy", null);
        String string5 = x97Var.getString("app.currentProxyList", null);
        int i = x97Var.getInt("app.currentProxyListTtl", 299);
        boolean z = x97Var.getBoolean("app.debugHostRotation", false);
        boolean z2 = x97Var.getBoolean("app.debugUaDnsEmulation", false);
        String strQ = q();
        String string6 = x97Var.getString("user.systemLang", null);
        String string7 = x97Var.getString("app.tenor.anon.id", "");
        long j = x97Var.getLong("app.last.push.state.time", 0L);
        this.j.getClass();
        y0f y0fVar = y0f.a;
        y0fVar.b().getClass();
        long jD = D();
        ArrayMap arrayMap = new ArrayMap(1);
        ((HashMap) x97Var.getAll()).forEach(new g03(0, arrayMap));
        super.b();
        l("server.host", strB);
        l("server.port", strC);
        i("server.useTls", zC);
        l("server.loginError", string);
        l("device.id", string2);
        l("user.Phone.Code", string3);
        l("user.Phone", strF);
        l("app.lastSuccessProxy", string4);
        l("app.currentProxyList", string5);
        j(i, "app.currentProxyListTtl");
        i("app.debugHostRotation", z);
        i("app.debugUaDnsEmulation", z2);
        l("user.lang", strQ);
        l("user.systemLang", string6);
        l("app.tenor.anon.id", string7);
        k("app.last.push.state.time", Long.valueOf(j));
        this.j.getClass();
        y0fVar.b().getClass();
        k("app.stats.session.id", Long.valueOf(jD));
        arrayMap.forEach(new h03(0, this));
    }

    @Override // defpackage.f3
    public final boolean c(String str, boolean z) {
        return this.g.getBoolean(str, z);
    }
}
