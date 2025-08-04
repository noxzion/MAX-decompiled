package defpackage;

/* loaded from: classes2.dex */
public final class ad3 {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;

    public ad3(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        this.d = t97Var4;
    }

    public final ed3 a() {
        return (ed3) this.c.getValue();
    }

    public final rf4 b() {
        return (rf4) this.b.getValue();
    }

    public final boolean c() {
        boolean z = !a().a() && !(e() && b().d() && b().c()) && d();
        udd.p("ad3", "isBackgroundDataDisabledAndOnMobileNetwork: %b, isOnline=%b, appIsVisible=%b, hasForegroundServicesAlive=%b, isOnMobileNetwork=%b", Boolean.valueOf(z), Boolean.valueOf(e()), Boolean.valueOf(b().d()), Boolean.valueOf(b().c()), Boolean.valueOf(d()));
        return z;
    }

    public final boolean d() {
        return (a().b() == wd3.c || a().b() == wd3.b) ? false : true;
    }

    public final boolean e() {
        return ((h3d) ((f3d) this.d.getValue())).h == 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean f() {
        /*
            Method dump skipped, instructions count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ad3.f():boolean");
    }
}
