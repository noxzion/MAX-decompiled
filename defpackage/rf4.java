package defpackage;

import android.content.Context;
import android.os.PowerManager;
import android.provider.Settings;
import java.lang.ref.WeakReference;
import java.util.UUID;

/* loaded from: classes2.dex */
public abstract class rf4 {
    public static volatile vf4 f;
    public final Context a;
    public final g2b b;
    public final t97 c;
    public PowerManager d;
    public final dbc e = new dbc(new gz3(2, this));

    public rf4(Context context, g2b g2bVar, t97 t97Var) {
        this.a = context;
        this.b = g2bVar;
        WeakReference weakReference = new WeakReference(this);
        yzc yzcVar = ((j2b) g2bVar).b;
        yzcVar.m.add(new qf4(this, 0, weakReference));
        this.c = t97Var;
    }

    public final String a() {
        j2b j2bVar = (j2b) this.b;
        String strF = null;
        String string = j2bVar.a.g.getString("device.id", null);
        if (r1g.p(string)) {
            udd.q("rf4", "New device id generated");
            try {
                string = Settings.Secure.getString(this.a.getContentResolver(), "android_id");
            } catch (Exception e) {
                udd.s("rf4", "Can't get hardware device id", e);
                string = null;
            }
            if (r1g.p(string)) {
                b9e b9eVar = (b9e) ((tf4) this).i.getValue();
                b9eVar.getClass();
                try {
                    strF = b9eVar.f();
                } catch (Exception e2) {
                    udd.s(b9eVar.a, "error while get instance id", e2);
                }
                string = !r1g.p(strF) ? strF : UUID.randomUUID().toString();
            }
            j2bVar.a.l("device.id", string);
        }
        return string;
    }

    public final vf4 b() {
        if (f == null) {
            f = swb.D(this.a);
        }
        return f;
    }

    public abstract boolean c();

    public final boolean d() {
        return ((kdf) ((aq) this.c.getValue())).c();
    }

    public abstract void e();

    public abstract void f(String str);

    public abstract void g(String str);

    public abstract uye h();
}
