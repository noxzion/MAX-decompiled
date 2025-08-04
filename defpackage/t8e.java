package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.media.MediaRouter;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class t8e extends v8e implements ac8, bc8 {
    public static final ArrayList H0;
    public static final ArrayList I0;
    public final cc8 A0;
    public final MediaRouter.RouteCategory B0;
    public int C0;
    public boolean D0;
    public boolean E0;
    public final ArrayList F0;
    public final ArrayList G0;
    public final u8e x0;
    public final Object y0;
    public final Object z0;

    static {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addCategory("android.media.intent.category.LIVE_AUDIO");
        ArrayList arrayList = new ArrayList();
        H0 = arrayList;
        arrayList.add(intentFilter);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addCategory("android.media.intent.category.LIVE_VIDEO");
        ArrayList arrayList2 = new ArrayList();
        I0 = arrayList2;
        arrayList2.add(intentFilter2);
    }

    public t8e(Context context, u8e u8eVar) {
        super(context, new lv1(22, new ComponentName("android", v8e.class.getName())));
        this.F0 = new ArrayList();
        this.G0 = new ArrayList();
        this.x0 = u8eVar;
        Object systemService = context.getSystemService("media_router");
        this.y0 = systemService;
        this.z0 = new ec8((p8e) this);
        this.A0 = new cc8(this);
        this.B0 = ((MediaRouter) systemService).createRouteCategory((CharSequence) context.getResources().getString(nub.mr_user_route_category_name), false);
        v();
    }

    public static s8e n(Object obj) {
        Object tag = ((MediaRouter.RouteInfo) obj).getTag();
        if (tag instanceof s8e) {
            return (s8e) tag;
        }
        return null;
    }

    @Override // defpackage.bc8
    public final void a(int i, Object obj) {
        s8e s8eVarN = n(obj);
        if (s8eVarN != null) {
            s8eVarN.a.k(i);
        }
    }

    @Override // defpackage.bc8
    public final void b(int i, Object obj) {
        s8e s8eVarN = n(obj);
        if (s8eVarN != null) {
            s8eVarN.a.j(i);
        }
    }

    @Override // defpackage.ob8
    public final nb8 d(String str) {
        int iK = k(str);
        if (iK >= 0) {
            return new q8e(((r8e) this.F0.get(iK)).a);
        }
        return null;
    }

    @Override // defpackage.ob8
    public final void f(va8 va8Var) {
        boolean zB;
        int i = 0;
        if (va8Var != null) {
            va8Var.a();
            ArrayList arrayListB = va8Var.b.b();
            int size = arrayListB.size();
            int i2 = 0;
            while (i < size) {
                String str = (String) arrayListB.get(i);
                i2 = str.equals("android.media.intent.category.LIVE_AUDIO") ? i2 | 1 : str.equals("android.media.intent.category.LIVE_VIDEO") ? i2 | 2 : i2 | 8388608;
                i++;
            }
            zB = va8Var.b();
            i = i2;
        } else {
            zB = false;
        }
        if (this.C0 == i && this.D0 == zB) {
            return;
        }
        this.C0 = i;
        this.D0 = zB;
        v();
    }

    public final boolean i(Object obj) {
        String str;
        String str2;
        if (n(obj) != null || j(obj) >= 0) {
            return false;
        }
        MediaRouter.RouteInfo routeInfoM = m();
        Context context = this.a;
        if (routeInfoM == obj) {
            str = "DEFAULT_ROUTE";
        } else {
            Locale locale = Locale.US;
            CharSequence name = ((MediaRouter.RouteInfo) obj).getName(context);
            str = String.format(locale, "ROUTE_%08x", Integer.valueOf((name != null ? name.toString() : "").hashCode()));
        }
        if (k(str) >= 0) {
            int i = 2;
            while (true) {
                Locale locale2 = Locale.US;
                str2 = str + "_" + i;
                if (k(str2) < 0) {
                    break;
                }
                i++;
            }
            str = str2;
        }
        r8e r8eVar = new r8e(obj, str);
        CharSequence name2 = ((MediaRouter.RouteInfo) obj).getName(context);
        ul7 ul7Var = new ul7(str, name2 != null ? name2.toString() : "");
        o(r8eVar, ul7Var);
        r8eVar.c = ul7Var.o();
        this.F0.add(r8eVar);
        return true;
    }

    public final int j(Object obj) {
        ArrayList arrayList = this.F0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((r8e) arrayList.get(i)).a == obj) {
                return i;
            }
        }
        return -1;
    }

    public final int k(String str) {
        ArrayList arrayList = this.F0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((r8e) arrayList.get(i)).b.equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public final int l(xb8 xb8Var) {
        ArrayList arrayList = this.G0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((s8e) arrayList.get(i)).a == xb8Var) {
                return i;
            }
        }
        return -1;
    }

    public abstract MediaRouter.RouteInfo m();

    public void o(r8e r8eVar, ul7 ul7Var) {
        int supportedTypes = ((MediaRouter.RouteInfo) r8eVar.a).getSupportedTypes();
        if ((supportedTypes & 1) != 0) {
            ul7Var.j(H0);
        }
        if ((supportedTypes & 2) != 0) {
            ul7Var.j(I0);
        }
        MediaRouter.RouteInfo routeInfo = (MediaRouter.RouteInfo) r8eVar.a;
        int playbackType = routeInfo.getPlaybackType();
        Bundle bundle = (Bundle) ul7Var.a;
        bundle.putInt("playbackType", playbackType);
        bundle.putInt("playbackStream", routeInfo.getPlaybackStream());
        bundle.putInt("volume", routeInfo.getVolume());
        bundle.putInt("volumeMax", routeInfo.getVolumeMax());
        bundle.putInt("volumeHandling", routeInfo.getVolumeHandling());
    }

    public final void p(xb8 xb8Var) {
        ob8 ob8VarC = xb8Var.c();
        Object obj = this.y0;
        if (ob8VarC == this) {
            int iJ = j(((MediaRouter) obj).getSelectedRoute(8388611));
            if (iJ < 0 || !((r8e) this.F0.get(iJ)).b.equals(xb8Var.b)) {
                return;
            }
            xb8Var.l();
            return;
        }
        MediaRouter mediaRouter = (MediaRouter) obj;
        MediaRouter.UserRouteInfo userRouteInfoCreateUserRoute = mediaRouter.createUserRoute(this.B0);
        s8e s8eVar = new s8e(xb8Var, userRouteInfoCreateUserRoute);
        userRouteInfoCreateUserRoute.setTag(s8eVar);
        userRouteInfoCreateUserRoute.setVolumeCallback(this.A0);
        w(s8eVar);
        this.G0.add(s8eVar);
        mediaRouter.addUserRoute(userRouteInfoCreateUserRoute);
    }

    public final void q(xb8 xb8Var) {
        int iL;
        if (xb8Var.c() == this || (iL = l(xb8Var)) < 0) {
            return;
        }
        s8e s8eVar = (s8e) this.G0.remove(iL);
        ((MediaRouter.UserRouteInfo) s8eVar.b).setTag(null);
        Object obj = s8eVar.b;
        ((MediaRouter.UserRouteInfo) obj).setVolumeCallback(null);
        try {
            ((MediaRouter) this.y0).removeUserRoute((MediaRouter.UserRouteInfo) obj);
        } catch (IllegalArgumentException unused) {
        }
    }

    public final void r(xb8 xb8Var) {
        if (xb8Var.g()) {
            if (xb8Var.c() != this) {
                int iL = l(xb8Var);
                if (iL >= 0) {
                    t(((s8e) this.G0.get(iL)).b);
                    return;
                }
                return;
            }
            int iK = k(xb8Var.b);
            if (iK >= 0) {
                t(((r8e) this.F0.get(iK)).a);
            }
        }
    }

    public final void s() {
        ArrayList arrayList = this.F0;
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            ta8 ta8Var = ((r8e) arrayList.get(i)).c;
            if (ta8Var == null) {
                throw new IllegalArgumentException("route must not be null");
            }
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
            } else if (arrayList2.contains(ta8Var)) {
                throw new IllegalArgumentException("route descriptor already added");
            }
            arrayList2.add(ta8Var);
        }
        g(new pb8(arrayList2, false));
    }

    public abstract void t(Object obj);

    public abstract void u();

    public final void v() {
        u();
        MediaRouter mediaRouter = (MediaRouter) this.y0;
        int routeCount = mediaRouter.getRouteCount();
        ArrayList arrayList = new ArrayList(routeCount);
        boolean zI = false;
        for (int i = 0; i < routeCount; i++) {
            arrayList.add(mediaRouter.getRouteAt(i));
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            zI |= i(it.next());
        }
        if (zI) {
            s();
        }
    }

    public void w(s8e s8eVar) {
        int i;
        Object obj = s8eVar.b;
        xb8 xb8Var = s8eVar.a;
        ((MediaRouter.UserRouteInfo) obj).setName(xb8Var.d);
        int i2 = xb8Var.k;
        MediaRouter.UserRouteInfo userRouteInfo = (MediaRouter.UserRouteInfo) s8eVar.b;
        userRouteInfo.setPlaybackType(i2);
        userRouteInfo.setPlaybackStream(xb8Var.l);
        userRouteInfo.setVolume(xb8Var.o);
        userRouteInfo.setVolumeMax(xb8Var.p);
        if (!xb8Var.e()) {
            i = xb8Var.n;
        } else if (yb8.d == null) {
            i = 0;
        } else {
            yb8.c().getClass();
            i = xb8Var.n;
        }
        userRouteInfo.setVolumeHandling(i);
    }
}
