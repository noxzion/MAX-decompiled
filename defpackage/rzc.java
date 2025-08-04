package defpackage;

import java.util.Collections;
import java.util.List;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes.dex */
public final class rzc implements pf4 {
    public final PmsKey a;
    public final int b = 0;
    public final String[] c;
    public final lge d;
    public final t97 e;
    public final t97 f;
    public final long g;
    public final grd h;
    public final t0c i;

    public rzc(PmsKey pmsKey, String[] strArr) {
        this.a = pmsKey;
        this.c = strArr;
        this.d = new lge(pmsKey.name());
        ag4 ag4Var = ag4.a;
        this.e = ag4Var.getAccessor().d(sqc.class);
        this.f = ag4Var.getAccessor().d(vqc.class);
        this.g = du0.a.incrementAndGet();
        grd grdVarA = hrd.a(e());
        this.h = grdVarA;
        this.i = new t0c(grdVarA);
    }

    @Override // defpackage.pf4
    public final void a(z14 z14Var, Long l) {
        if (z14Var.a == this.g) {
            ((sqc) this.e.getValue()).k(this.a.name(), l);
            this.h.m(null, e());
        }
    }

    @Override // defpackage.pf4
    public final zqd c() {
        return this.i;
    }

    public final List e() {
        x14 x14Var = x14.f;
        vqc vqcVar = (vqc) this.f.getValue();
        lge lgeVar = new lge(us8.i(vqcVar.g.getLong(this.a.name(), 0L), "Server="));
        return Collections.singletonList(new z14(this.g, this.d, this.b, lgeVar, x14Var));
    }
}
