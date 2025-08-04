package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class l0g extends la6 implements see {
    public static int C0 = 1;
    public static final qe4 z0 = new qe4("ClientTelemetry.API", new wyf(2), new s59());
    public static final qe4 A0 = new qe4("LocationServices.API", new wyf(4), new s59());
    public static final qe4 B0 = new qe4("SmsRetriever.API", new wyf(3), new s59());

    public n6g d(ree reeVar) {
        bq0 bq0Var = new bq0();
        bq0Var.b = 0;
        bq0Var.e = new ib5[]{kjd.p};
        bq0Var.c = false;
        bq0Var.d = new qqe(reeVar);
        return c(2, bq0Var.a());
    }

    public synchronized int e() {
        try {
            if (C0 == 1) {
                Context context = this.a;
                ma6 ma6Var = ma6.d;
                int iB = ma6Var.b(context, 12451000);
                if (iB == 0) {
                    C0 = 4;
                } else if (ma6Var.a(iB, context, null) != null || gr4.a(context, "com.google.android.gms.auth.api.fallback") == 0) {
                    C0 = 2;
                } else {
                    C0 = 3;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return C0;
    }
}
