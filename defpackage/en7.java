package defpackage;

import android.os.SystemClock;

/* loaded from: classes2.dex */
public final class en7 implements zp {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ en7(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    private final void b() {
    }

    @Override // defpackage.zp
    public final void a() {
        switch (this.a) {
            case 0:
                in7.g((in7) this.b, false, 3);
                break;
            default:
                ((xg9) this.b).i = SystemClock.elapsedRealtime();
                xg9.g((xg9) this.b, mnc.APPLICATION_BACKGROUND);
                break;
        }
    }

    @Override // defpackage.zp
    public final void c() {
        switch (this.a) {
            case 0:
                break;
            default:
                xg9 xg9Var = (xg9) this.b;
                if (xg9Var.i != 0) {
                    gsd gsdVar = (gsd) xg9Var.l.get();
                    String str = xg9Var.f;
                    fn6 fn6Var = udd.e;
                    if (fn6Var != null && fn6Var.c()) {
                        fn6Var.d(tn7.X, str, "Navigation stats. Try update session id on warmStart, lastTime:" + xg9Var.i + "|lastCondition:" + gsdVar, null);
                    }
                    if (!xg9Var.e()) {
                        gsdVar.getClass();
                        if (gsdVar != gsd.b && gsdVar != gsd.c) {
                            xs7.E(xg9Var.e, null, null, new ug9(xg9Var, null), 3);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
