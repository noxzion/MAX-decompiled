package defpackage;

import android.content.Context;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final class fp extends pbe {
    public final t97 k;
    public final t97 l;
    public final t97 m;
    public final t97 n;
    public final t97 o;

    public fp(Context context, t97 t97Var, t97 t97Var2, mtf mtfVar, o54 o54Var, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, t97 t97Var7, t97 t97Var8, t97 t97Var9) {
        super(context, o54Var, t97Var2, t97Var4, t97Var5, t97Var6, t97Var7);
        this.k = t97Var8;
        this.l = t97Var;
        this.m = ez3.O(2, new cp(context, this, o54Var, mtfVar, t97Var9));
        this.n = ez3.O(2, new dp(context, this, o54Var, 0));
        ez3.O(2, new dp(context, this, o54Var, 1));
        this.o = ez3.O(2, new dp(o54Var, this, context));
        ez3.O(2, new dp(context, this, o54Var, 3));
    }

    @Override // defpackage.pbe
    public final boolean b() {
        if (cp9.a(a().j(false).b)) {
            return false;
        }
        t97 t97Var = this.l;
        yzc yzcVar = ((j2b) t97Var.getValue()).b;
        yzcVar.getClass();
        int iO = (int) yzcVar.o(PmsKey.f94pushalerttimeout, 604800);
        if (iO <= 0) {
            return false;
        }
        return System.currentTimeMillis() - ((j2b) t97Var.getValue()).a.g.getLong("app.last.push.alert.time", 0L) > ((long) (iO * 1000));
    }
}
