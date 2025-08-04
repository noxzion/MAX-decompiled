package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class b84 implements cj6 {
    public final /* synthetic */ f84 a;

    public b84(f84 f84Var) {
        this.a = f84Var;
    }

    @Override // defpackage.cj6
    public final void a() {
        this.a.c.remove(this);
    }

    @Override // defpackage.cj6
    public final boolean e(Uri uri, wi7 wi7Var, boolean z) {
        HashMap map;
        d84 d84Var;
        f84 f84Var = this.a;
        if (((mi6) f84Var.D0) == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ui6 ui6Var = (ui6) f84Var.C0;
            int i = mze.a;
            List list = ui6Var.e;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                int size = list.size();
                map = f84Var.b;
                if (i2 >= size) {
                    break;
                }
                d84 d84Var2 = (d84) map.get(((si6) list.get(i2)).a);
                if (d84Var2 != null && jElapsedRealtime < d84Var2.w0) {
                    i3++;
                }
                i2++;
            }
            nv4 nv4Var = new nv4(1, 0, ((ui6) f84Var.C0).e.size(), i3, 1);
            ((lk9) f84Var.y0).getClass();
            sz0 sz0VarF = lk9.f(nv4Var, wi7Var);
            if (sz0VarF != null && sz0VarF.b == 2 && (d84Var = (d84) map.get(uri)) != null) {
                d84.a(d84Var, sz0VarF.c);
            }
        }
        return false;
    }
}
