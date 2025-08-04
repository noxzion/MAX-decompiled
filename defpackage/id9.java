package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.GestureDetector;
import androidx.work.WorkRequest;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes2.dex */
public final class id9 extends u2 {
    public final GestureDetector X;
    public final Handler Y;
    public final Rect Z;
    public final yj4 c;
    public final yj4 o;
    public ne9 w0;
    public final bd x0;
    public se9 y0;

    public id9(oe9 oe9Var, ne9 ne9Var, Context context, bd bdVar) {
        super(0, oe9Var);
        this.w0 = ne9Var;
        this.x0 = bdVar;
        yj4 yj4Var = new yj4(context);
        this.c = yj4Var;
        yj4 yj4Var2 = new yj4(context);
        this.o = yj4Var2;
        this.X = new GestureDetector(context, new tz(14, this));
        this.Y = new Handler(Looper.getMainLooper());
        this.Z = new Rect();
        yj4Var.a = new c9(17, this);
        yj4Var2.a = new u5g(20, this);
        oe9Var.A(this.w0);
        oe9Var.t(this);
    }

    public static void Z1(final id9 id9Var, final boolean z, final int i) {
        p7f p7fVar;
        p7f p7fVar2;
        if (id9Var.y0 == null) {
            return;
        }
        Handler handler = id9Var.Y;
        handler.removeCallbacksAndMessages(null);
        ne9 ne9Var = id9Var.w0;
        me9 me9Var = new me9();
        int i2 = ne9Var.a;
        me9Var.a = i;
        me9Var.b = z;
        me9Var.c = true;
        ne9 ne9Var2 = new ne9(me9Var);
        id9Var.w0 = ne9Var2;
        ((oe9) ((ge9) id9Var.b)).A(ne9Var2);
        se9 se9Var = id9Var.y0;
        long j = 0;
        long j2 = (se9Var == null || (p7fVar = se9Var.I0) == null) ? 0L : p7fVar.k;
        long j3 = z ? j2 + WorkRequest.MIN_BACKOFF_MILLIS : j2 - WorkRequest.MIN_BACKOFF_MILLIS;
        long j4 = (se9Var == null || (p7fVar2 = se9Var.I0) == null) ? 0L : p7fVar2.j;
        if (j3 > j4) {
            id9Var.b2(i, z);
            id9Var.a2();
            j3 = j4;
        }
        if (j3 < 0) {
            id9Var.b2(i, z);
            id9Var.a2();
        } else {
            j = j3;
        }
        se9 se9Var2 = id9Var.y0;
        if (se9Var2 != null) {
            Iterator it = ((Set) se9Var2.a).iterator();
            while (it.hasNext()) {
                ((kf9) it.next()).Y0(j);
            }
        }
        handler.postDelayed(new Runnable() { // from class: hd9
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b2(i, z);
            }
        }, 600L);
        handler.postDelayed(new eq6(18, id9Var), 600L);
    }

    public final void a2() {
        ne9 ne9Var = this.w0;
        me9 me9Var = new me9();
        me9Var.a = ne9Var.a;
        me9Var.b = ne9Var.b;
        me9Var.c = ne9Var.c;
        me9Var.a = 0;
        me9Var.c = false;
        ne9 ne9Var2 = new ne9(me9Var);
        this.w0 = ne9Var2;
        ((oe9) ((ge9) this.b)).A(ne9Var2);
        this.c.c = 0;
        this.o.c = 0;
    }

    public final void b2(int i, boolean z) {
        HashMap map = new HashMap();
        map.put("forward", Boolean.valueOf(z));
        map.put("seconds", Integer.valueOf(i));
        this.x0.h("SEEK_BY_DOUBLE_TAP", map);
    }
}
