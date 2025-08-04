package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;

/* loaded from: classes.dex */
public class kc8 {
    public static final Object b = new Object();
    public static final HashMap c = new HashMap();
    public final cd8 a;

    public kc8(Context context, n45 n45Var, e8c e8cVar, hk9 hk9Var, Bundle bundle, Bundle bundle2, mn mnVar) {
        synchronized (b) {
            HashMap map = c;
            if (map.containsKey("")) {
                throw new IllegalStateException("Session ID must be unique. ID=");
            }
            map.put("", this);
        }
        this.a = new cd8(this, context, n45Var, e8cVar, hk9Var, bundle, bundle2, mnVar);
    }

    public final wm0 a() {
        return this.a.m;
    }

    public final cd8 b() {
        return this.a;
    }

    public final kya c() {
        return this.a.s.a;
    }

    public final PendingIntent d() {
        return this.a.t;
    }

    public final boolean e() {
        return this.a.p;
    }
}
