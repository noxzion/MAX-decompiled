package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;

/* loaded from: classes2.dex */
public final class fi7 implements hi7 {
    public final Context b;
    public final o7a c;
    public final h7a d;
    public final o54 e;
    public final bbe f;

    public fi7(Context context, o7a o7aVar, h7a h7aVar, o54 o54Var, bbe bbeVar) {
        this.b = context;
        this.c = o7aVar;
        this.d = h7aVar;
        this.e = o54Var;
        this.f = bbeVar;
    }

    @Override // defpackage.hi7
    public final Notification a(long j, PendingIntent pendingIntent) {
        String string;
        this.c.c();
        o7a o7aVar = this.c;
        this.e.getClass();
        un9 un9VarH = o7aVar.h("ru.oneme.app.liveLocation", true, true);
        un9VarH.e = un9.c(this.b.getString(avb.tt_live_location));
        bbe bbeVar = this.f;
        t52 t52Var = (t52) bbeVar.b.getValue();
        if (t52Var == null) {
            string = "";
        } else {
            i22 i22VarB = t52Var.B(j);
            if (i22VarB.J()) {
                Context context = bbeVar.a;
                int i = whc.q;
                i22VarB.h0();
                string = context.getString(i, i22VarB.y0);
            } else {
                Context context2 = bbeVar.a;
                int i2 = whc.p;
                i22VarB.h0();
                string = context2.getString(i2, i22VarB.y0);
            }
        }
        un9VarH.f = un9.c(string);
        un9VarH.k = 0;
        this.d.getClass();
        un9VarH.F.icon = zhc.l0;
        un9VarH.g(0);
        un9VarH.p(null);
        un9VarH.i(16, false);
        un9VarH.b.add(new gn9(0, this.b.getString(avb.tt_worker_cancel), pendingIntent));
        this.c.getClass();
        un9VarH.g = d8.p(this.b, 10, null);
        un9VarH.v = "service";
        return un9VarH.b();
    }
}
