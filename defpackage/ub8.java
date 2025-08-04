package defpackage;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class ub8 implements u8e, y7c {
    public final Context a;
    public boolean b;
    public p8e c;
    public boolean d;
    public ea8 e;
    public final boolean n;
    public zb8 o;
    public xb8 p;
    public xb8 q;
    public xb8 r;
    public nb8 s;
    public xb8 t;
    public mb8 u;
    public va8 w;
    public va8 x;
    public int y;
    public vb8 z;
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();
    public final HashMap h = new HashMap();
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final g02 k = new g02(16);
    public final e3 l = new e3(this);
    public final sb8 m = new sb8(this);
    public final HashMap v = new HashMap();
    public final ea6 A = new ea6(20, this);

    public ub8(Context context) {
        this.a = context;
        this.n = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
    }

    public final void a(ob8 ob8Var) {
        if (d(ob8Var) == null) {
            wb8 wb8Var = new wb8(ob8Var);
            this.i.add(wb8Var);
            if (yb8.c) {
                wb8Var.toString();
            }
            this.m.b(513, wb8Var);
            l(wb8Var, ob8Var.Z);
            yb8.b();
            ob8Var.o = this.l;
            ob8Var.h(this.w);
        }
    }

    public final String b(wb8 wb8Var, String str) {
        String strFlattenToShortString = ((ComponentName) wb8Var.c.b).flattenToShortString();
        String strI = me4.i(strFlattenToShortString, ":", str);
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            if (((xb8) arrayList.get(i)).c.equals(strI)) {
                break;
            }
            i++;
        }
        HashMap map = this.h;
        if (i < 0) {
            map.put(new yia(strFlattenToShortString, str), strI);
            return strI;
        }
        int i2 = 2;
        while (true) {
            Locale locale = Locale.US;
            String str2 = strI + "_" + i2;
            int size2 = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    i3 = -1;
                    break;
                }
                if (((xb8) arrayList.get(i3)).c.equals(str2)) {
                    break;
                }
                i3++;
            }
            if (i3 < 0) {
                map.put(new yia(strFlattenToShortString, str), str2);
                return str2;
            }
            i2++;
        }
    }

    public final xb8 c() {
        Iterator it = this.g.iterator();
        while (it.hasNext()) {
            xb8 xb8Var = (xb8) it.next();
            if (xb8Var != this.p && xb8Var.c() == this.c && xb8Var.m("android.media.intent.category.LIVE_AUDIO") && !xb8Var.m("android.media.intent.category.LIVE_VIDEO") && xb8Var.f()) {
                return xb8Var;
            }
        }
        return this.p;
    }

    public final wb8 d(ob8 ob8Var) {
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((wb8) arrayList.get(i)).a == ob8Var) {
                return (wb8) arrayList.get(i);
            }
        }
        return null;
    }

    public final xb8 e() {
        xb8 xb8Var = this.p;
        if (xb8Var != null) {
            return xb8Var;
        }
        throw new IllegalStateException("There is no default route.  The media router has not yet been fully initialized.");
    }

    public final xb8 f() {
        xb8 xb8Var = this.r;
        if (xb8Var != null) {
            return xb8Var;
        }
        throw new IllegalStateException("There is no currently selected route.  The media router has not yet been fully initialized.");
    }

    public final void g() {
        if (this.r.e()) {
            List<xb8> listUnmodifiableList = Collections.unmodifiableList(this.r.u);
            HashSet hashSet = new HashSet();
            Iterator it = listUnmodifiableList.iterator();
            while (it.hasNext()) {
                hashSet.add(((xb8) it.next()).c);
            }
            HashMap map = this.v;
            Iterator it2 = map.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    nb8 nb8Var = (nb8) entry.getValue();
                    nb8Var.h(0);
                    nb8Var.d();
                    it2.remove();
                }
            }
            for (xb8 xb8Var : listUnmodifiableList) {
                if (!map.containsKey(xb8Var.c)) {
                    nb8 nb8VarE = xb8Var.c().e(xb8Var.b, this.r.b);
                    nb8VarE.e();
                    map.put(xb8Var.c, nb8VarE);
                }
            }
        }
    }

    public final void h(xb8 xb8Var, int i) {
        if (!this.g.contains(xb8Var)) {
            Objects.toString(xb8Var);
            return;
        }
        if (!xb8Var.g) {
            xb8Var.toString();
            return;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            ob8 ob8VarC = xb8Var.c();
            ea8 ea8Var = this.e;
            if (ob8VarC == ea8Var && this.r != xb8Var) {
                MediaRoute2Info mediaRoute2InfoI = ea8Var.i(xb8Var.b);
                if (mediaRoute2InfoI == null) {
                    return;
                }
                ea8Var.x0.transferTo(mediaRoute2InfoI);
                return;
            }
        }
        i(xb8Var, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i(defpackage.xb8 r11, int r12) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ub8.i(xb8, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x00a8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j() {
        /*
            Method dump skipped, instructions count: 397
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ub8.j():void");
    }

    public final void k() {
        MediaRouter2.RoutingController routingController;
        xb8 xb8Var = this.r;
        if (xb8Var != null) {
            int i = xb8Var.o;
            g02 g02Var = this.k;
            g02Var.getClass();
            int i2 = xb8Var.p;
            g02Var.getClass();
            if (!xb8Var.e()) {
                int i3 = xb8Var.n;
            } else if (yb8.d != null) {
                yb8.c().getClass();
                int i32 = xb8Var.n;
            }
            g02Var.getClass();
            xb8 xb8Var2 = this.r;
            int i4 = xb8Var2.l;
            g02Var.getClass();
            int i5 = xb8Var2.k;
            g02Var.getClass();
            if (this.d && xb8Var2.c() == this.e) {
                nb8 nb8Var = this.s;
                if ((nb8Var instanceof aa8) && (routingController = ((aa8) nb8Var).g) != null) {
                    routingController.getId();
                }
            }
            ArrayList arrayList = this.j;
            if (arrayList.size() <= 0) {
                return;
            }
            ((tb8) arrayList.get(0)).getClass();
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(defpackage.wb8 r18, defpackage.pb8 r19) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ub8.l(wb8, pb8):void");
    }

    public final int m(xb8 xb8Var, ta8 ta8Var) {
        int i = xb8Var.i(ta8Var);
        if (i != 0) {
            int i2 = i & 1;
            sb8 sb8Var = this.m;
            if (i2 != 0) {
                if (yb8.c) {
                    xb8Var.toString();
                }
                sb8Var.b(259, xb8Var);
            }
            if ((i & 2) != 0) {
                if (yb8.c) {
                    xb8Var.toString();
                }
                sb8Var.b(260, xb8Var);
            }
            if ((i & 4) != 0) {
                if (yb8.c) {
                    xb8Var.toString();
                }
                sb8Var.b(261, xb8Var);
            }
        }
        return i;
    }

    public final void n(boolean z) {
        xb8 xb8Var = this.p;
        if (xb8Var != null && !xb8Var.f()) {
            Objects.toString(this.p);
            this.p = null;
        }
        xb8 xb8Var2 = this.p;
        ArrayList arrayList = this.g;
        if (xb8Var2 == null && !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                xb8 xb8Var3 = (xb8) it.next();
                if (xb8Var3.c() == this.c && xb8Var3.b.equals("DEFAULT_ROUTE") && xb8Var3.f()) {
                    this.p = xb8Var3;
                    Objects.toString(xb8Var3);
                    break;
                }
            }
        }
        xb8 xb8Var4 = this.q;
        if (xb8Var4 != null && !xb8Var4.f()) {
            Objects.toString(this.q);
            this.q = null;
        }
        if (this.q == null && !arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                xb8 xb8Var5 = (xb8) it2.next();
                if (xb8Var5.c() == this.c && xb8Var5.m("android.media.intent.category.LIVE_AUDIO") && !xb8Var5.m("android.media.intent.category.LIVE_VIDEO") && xb8Var5.f()) {
                    this.q = xb8Var5;
                    Objects.toString(xb8Var5);
                    break;
                }
            }
        }
        xb8 xb8Var6 = this.r;
        if (xb8Var6 == null || !xb8Var6.g) {
            Objects.toString(xb8Var6);
            i(c(), 0);
        } else if (z) {
            g();
            k();
        }
    }
}
