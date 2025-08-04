package defpackage;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class ga2 implements ComponentCallbacks {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ga2(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    private final void a() {
    }

    private final void b() {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Set set;
        switch (this.a) {
            case 0:
                ma2 ma2Var = (ma2) this.b;
                ma2Var.t.i(-1);
                ma2Var.v.i(-1);
                break;
            case 1:
                ua3 ua3Var = (ua3) this.b;
                int iDiff = configuration.diff(ua3Var.b);
                ua3Var.b = new Configuration(configuration);
                ConcurrentHashMap concurrentHashMap = ua3Var.a;
                for (Integer num : concurrentHashMap.keySet()) {
                    if ((num.intValue() & iDiff) != 0 && (set = (Set) concurrentHashMap.get(num)) != null) {
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            ((ta3) it.next()).a();
                        }
                    }
                }
                break;
            default:
                ((v4b) this.b).getClass();
                int i = configuration.uiMode & 48;
                c33 c33Var = i != 16 ? i != 32 ? c33.c : c33.b : c33.a;
                fn6 fn6Var = udd.e;
                if (fn6Var != null && fn6Var.c()) {
                    fn6Var.d(tn7.X, "SystemThemeObserver", "onConfigurationChanged scheme=" + c33Var + ", uiMode=0x" + Integer.toHexString(configuration.uiMode & 48), null);
                }
                ((grd) ((v4b) this.b).b).m(null, c33Var);
                break;
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        switch (this.a) {
            case 0:
                ma2 ma2Var = (ma2) this.b;
                ma2Var.t.i(-1);
                ma2Var.v.i(-1);
                break;
        }
    }

    public ga2(ua3 ua3Var, Context context) {
        this.a = 1;
        this.b = ua3Var;
    }
}
