package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class zv6 implements pf4 {
    public final t97 a;
    public final grd b;

    public zv6(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4) {
        this.a = t97Var;
        long jNanoTime = System.nanoTime();
        long jNanoTime2 = System.nanoTime();
        long jNanoTime3 = System.nanoTime();
        ((q0a) t97Var4.getValue()).getClass();
        ((q0a) t97Var4.getValue()).getClass();
        z14 z14Var = new z14(jNanoTime2, new lge("25.7.2(6386)"), 0, new hge(mtb.oneme_settings_app_version), null, 20);
        z14 z14Var2 = new z14(jNanoTime, new lge(String.valueOf(((lqc) ((f03) t97Var2.getValue())).s())), 0, new hge(mtb.oneme_settings_user_id), null, 20);
        String str = (String) ((tf4) ((rf4) t97Var3.getValue())).l.get();
        this.b = hrd.a(p23.B(z14Var, z14Var2, new z14(jNanoTime3, new lge(str == null ? "NULL" : str), 0, new hge(mtb.oneme_settings_mytracker_id), null, 20)));
    }

    @Override // defpackage.pf4
    public final zqd c() {
        return this.b;
    }

    @Override // defpackage.pf4
    public final void d(z14 z14Var) {
        t97 t97Var = this.a;
        Context context = (Context) t97Var.getValue();
        CharSequence charSequenceA = z14Var.b.a((Context) t97Var.getValue());
        hhd.q(context, charSequenceA != null ? charSequenceA.toString() : null);
    }
}
