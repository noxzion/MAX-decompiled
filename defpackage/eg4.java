package defpackage;

import android.app.Application;
import android.content.Context;

/* loaded from: classes.dex */
public final class eg4 implements s16 {
    public final Application a;
    public final Context b;
    public final String c = "https";
    public final String o = "max.ru";

    public eg4(Application application, wy9 wy9Var) {
        this.a = application;
        this.b = wy9Var;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        try {
            if (!at7.x0) {
                swb.i = true;
                at7.x0 = true;
                oyb.h = new jk9();
            }
            gw2 gw2Var = new gw2(7, this);
            bve bveVar = new bve("app-scope");
            gw2Var.invoke(bveVar);
            at7.w0 = bveVar.a();
        } catch (Throwable unused) {
        }
        return jue.a;
    }
}
