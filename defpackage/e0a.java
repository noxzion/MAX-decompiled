package defpackage;

import android.content.Context;
import java.util.List;

/* loaded from: classes.dex */
public final class e0a implements pf4 {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final long e = System.nanoTime();
    public final long f = System.nanoTime();
    public final long g = System.nanoTime();
    public final long h = System.nanoTime();
    public final grd i = hrd.a(e());

    public e0a(w4 w4Var) {
        this.a = w4Var.d(Context.class);
        this.b = w4Var.d(b9e.class);
        this.c = w4Var.d(f03.class);
        this.d = w4Var.d(ezd.class);
    }

    @Override // defpackage.pf4
    public final zqd c() {
        return this.i;
    }

    @Override // defpackage.pf4
    public final void d(z14 z14Var) {
        long j = z14Var.a;
        if (j == this.e) {
            String strD = ((b9e) this.b.getValue()).d();
            hhd.q((Context) this.a.getValue(), strD);
            udd.q("PushToken", "Current pushToken: \"" + strD + "\"");
            return;
        }
        if (j == this.f) {
            try {
                xs7.E(ha6.a, null, null, new d0a(this, null), 3);
                return;
            } catch (Throwable th) {
                udd.S("PushToken", "Refresh current token failed", th);
                return;
            }
        }
        if (j == this.g) {
            i03 i03Var = (i03) f();
            i03Var.i("ok_push_disabled", !((i03) f()).E());
            i03Var.m = null;
            this.i.m(null, e());
            return;
        }
        if (j == this.h) {
            ((lqc) f()).i("server.useTls", !((i03) f()).c("server.useTls", true));
            this.i.m(null, e());
        }
    }

    public final List e() {
        String strConcat;
        lge lgeVar = new lge("Скопировать Push token");
        String strD = ((b9e) this.b.getValue()).d();
        if (strD == null || (strConcat = "...".concat(h0e.z0(10, strD))) == null) {
            strConcat = "null";
        }
        return p23.B(new z14(this.e, lgeVar, 0, new lge(strConcat), null, 20), new z14(this.f, new lge("Обновить Push token"), 0, new lge(((fb6) ((ezd) this.d.getValue())).f), null, 20), new z14(this.g, new lge("Показывать пуши из сокета"), 0, null, new y14(!((i03) f()).E()), 12), new z14(this.h, new lge("Использовать ssl"), 0, null, new y14(((i03) f()).c("server.useTls", true)), 12));
    }

    public final f03 f() {
        return (f03) this.c.getValue();
    }
}
