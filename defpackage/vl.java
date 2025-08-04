package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;

/* loaded from: classes2.dex */
public final class vl extends ContextWrapper implements ug, the {
    public static vl o;
    public final Application a;
    public final t97 b;
    public final t97 c;

    public vl(Application application, t97 t97Var, r7e r7eVar, q0a q0aVar) {
        super(application);
        at7.y0 = q0aVar;
        this.b = t97Var;
        this.a = application;
        this.c = r7eVar;
        o = this;
    }

    public static k93 b() {
        return (k93) o.c.getValue();
    }

    public final j2b a() {
        return (j2b) this.b.getValue();
    }

    @Override // android.content.ContextWrapper
    public final Context getBaseContext() {
        return this.a.getBaseContext();
    }

    @Override // defpackage.the
    public final wce t() {
        return ((xce) ((o2a) b()).getAccessor().c(xce.class)).c();
    }
}
