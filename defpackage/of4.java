package defpackage;

/* loaded from: classes.dex */
public final class of4 implements pf4 {
    public final long a;
    public final long b;
    public final t0c c;

    public of4() {
        long jNanoTime = System.nanoTime();
        this.a = jNanoTime;
        long jNanoTime2 = System.nanoTime();
        this.b = jNanoTime2;
        hge hgeVar = new hge(mtb.oneme_settings_old_dev_menu);
        int i = phc.T;
        x14 x14Var = x14.f;
        this.c = new t0c(hrd.a(p23.B(new z14(jNanoTime, hgeVar, i, null, x14Var, 8), new z14(jNanoTime2, new hge(mtb.oneme_settings_old_logs_menu), phc.e, null, x14Var, 8))));
    }

    @Override // defpackage.pf4
    public final zqd c() {
        return this.c;
    }

    @Override // defpackage.pf4
    public final void d(z14 z14Var) {
        long j = z14Var.a;
        if (j == this.b) {
            hf4.c.P1().b(":settings/dev/logsviewer", null);
        } else if (j == this.a) {
            hf4.c.P1().b(":settings/dev/showroom", null);
        }
    }
}
