package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class c84 implements dj6 {
    public final /* synthetic */ f84 a;

    public c84(f84 f84Var) {
        this.a = f84Var;
    }

    @Override // defpackage.dj6
    public final void a() {
        this.a.c.remove(this);
    }

    @Override // defpackage.dj6
    public final boolean c(Uri uri, wi7 wi7Var, boolean z) {
        HashMap map;
        e84 e84Var;
        f84 f84Var = this.a;
        if (((ni6) f84Var.D0) == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            vi6 vi6Var = (vi6) f84Var.C0;
            int i = oze.a;
            List list = vi6Var.e;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                int size = list.size();
                map = f84Var.b;
                if (i2 >= size) {
                    break;
                }
                e84 e84Var2 = (e84) map.get(((ti6) list.get(i2)).a);
                if (e84Var2 != null && jElapsedRealtime < e84Var2.w0) {
                    i3++;
                }
                i2++;
            }
            nv4 nv4Var = new nv4(1, 0, ((vi6) f84Var.C0).e.size(), i3, 2);
            ((mk9) f84Var.y0).getClass();
            sz0 sz0VarI = mk9.i(nv4Var, wi7Var);
            if (sz0VarI != null && sz0VarI.b == 2 && (e84Var = (e84) map.get(uri)) != null) {
                e84.a(e84Var, sz0VarI.c);
            }
        }
        return false;
    }
}
