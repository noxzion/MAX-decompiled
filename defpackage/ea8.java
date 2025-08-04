package defpackage;

import android.content.Context;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.RouteDiscoveryPreference;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.ArraySet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class ea8 extends ob8 {
    public final ca8 A0;
    public final da8 B0;
    public final z98 C0;
    public final y44 D0;
    public ArrayList E0;
    public final ArrayMap F0;
    public final MediaRouter2 x0;
    public final za6 y0;
    public final ArrayMap z0;

    public ea8(Context context, za6 za6Var) {
        super(context, null);
        this.z0 = new ArrayMap();
        this.A0 = new ca8(this);
        this.B0 = new da8(this);
        this.C0 = new z98(this);
        this.E0 = new ArrayList();
        this.F0 = new ArrayMap();
        this.x0 = MediaRouter2.getInstance(context);
        this.y0 = za6Var;
        this.D0 = new y44(new Handler(Looper.getMainLooper()), 0);
    }

    @Override // defpackage.ob8
    public final mb8 c(String str) {
        Iterator it = this.z0.entrySet().iterator();
        while (it.hasNext()) {
            aa8 aa8Var = (aa8) ((Map.Entry) it.next()).getValue();
            if (TextUtils.equals(str, aa8Var.f)) {
                return aa8Var;
            }
        }
        return null;
    }

    @Override // defpackage.ob8
    public final nb8 d(String str) {
        return new ba8((String) this.F0.get(str), null);
    }

    @Override // defpackage.ob8
    public final nb8 e(String str, String str2) {
        String str3 = (String) this.F0.get(str);
        for (aa8 aa8Var : this.z0.values()) {
            ta8 ta8Var = aa8Var.o;
            if (TextUtils.equals(str2, ta8Var != null ? ta8Var.c() : aa8Var.g.getId())) {
                return new ba8(str3, aa8Var);
            }
        }
        return new ba8(str3, null);
    }

    @Override // defpackage.ob8
    public final void f(va8 va8Var) {
        ArrayList<String> arrayList;
        qb8 qb8Var;
        RouteDiscoveryPreference routeDiscoveryPreferenceBuild;
        String str;
        int i = yb8.d == null ? 0 : yb8.c().y;
        z98 z98Var = this.C0;
        da8 da8Var = this.B0;
        ca8 ca8Var = this.A0;
        if (i <= 0) {
            this.x0.unregisterRouteCallback(ca8Var);
            this.x0.unregisterTransferCallback(da8Var);
            this.x0.unregisterControllerCallback(z98Var);
            return;
        }
        yb8.c();
        if (va8Var == null) {
            va8Var = new va8(qb8.c, false);
        }
        va8Var.a();
        ArrayList arrayListB = va8Var.b.b();
        arrayListB.remove("android.media.intent.category.LIVE_AUDIO");
        if (arrayListB.isEmpty()) {
            arrayList = null;
        } else {
            Iterator it = arrayListB.iterator();
            arrayList = null;
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (str2 == null) {
                    throw new IllegalArgumentException("category must not be null");
                }
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                if (!arrayList.contains(str2)) {
                    arrayList.add(str2);
                }
            }
        }
        if (arrayList == null) {
            qb8Var = qb8.c;
        } else {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("controlCategories", arrayList);
            qb8Var = new qb8(arrayList, bundle);
        }
        boolean zB = va8Var.b();
        if (qb8Var == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBundle("selector", qb8Var.a);
        bundle2.putBoolean("activeScan", zB);
        MediaRouter2 mediaRouter2 = this.x0;
        qb8Var.a();
        if (!qb8Var.b.contains(null)) {
            boolean z = bundle2.getBoolean("activeScan");
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = qb8Var.b().iterator();
            while (it2.hasNext()) {
                str = (String) it2.next();
                str.getClass();
                switch (str) {
                    case "android.media.intent.category.REMOTE_PLAYBACK":
                        str = "android.media.route.feature.REMOTE_PLAYBACK";
                        break;
                    case "android.media.intent.category.LIVE_AUDIO":
                        str = "android.media.route.feature.LIVE_AUDIO";
                        break;
                    case "android.media.intent.category.LIVE_VIDEO":
                        str = "android.media.route.feature.LIVE_VIDEO";
                        break;
                }
                arrayList2.add(str);
            }
            routeDiscoveryPreferenceBuild = y98.g(arrayList2, z).build();
        } else {
            y98.n();
            routeDiscoveryPreferenceBuild = y98.f(new ArrayList()).build();
        }
        y44 y44Var = this.D0;
        mediaRouter2.registerRouteCallback(y44Var, ca8Var, routeDiscoveryPreferenceBuild);
        this.x0.registerTransferCallback(y44Var, da8Var);
        this.x0.registerControllerCallback(y44Var, z98Var);
    }

    public final MediaRoute2Info i(String str) {
        if (str == null) {
            return null;
        }
        Iterator it = this.E0.iterator();
        while (it.hasNext()) {
            MediaRoute2Info mediaRoute2InfoI = d4.i(it.next());
            if (TextUtils.equals(mediaRoute2InfoI.getId(), str)) {
                return mediaRoute2InfoI;
            }
        }
        return null;
    }

    public final void j() {
        ArrayList arrayList = new ArrayList();
        ArraySet arraySet = new ArraySet();
        Iterator it = this.x0.getRoutes().iterator();
        while (it.hasNext()) {
            MediaRoute2Info mediaRoute2InfoI = d4.i(it.next());
            if (mediaRoute2InfoI != null && !arraySet.contains(mediaRoute2InfoI) && !mediaRoute2InfoI.isSystemRoute()) {
                arraySet.add(mediaRoute2InfoI);
                arrayList.add(mediaRoute2InfoI);
            }
        }
        if (arrayList.equals(this.E0)) {
            return;
        }
        this.E0 = arrayList;
        ArrayMap arrayMap = this.F0;
        arrayMap.clear();
        Iterator it2 = this.E0.iterator();
        while (it2.hasNext()) {
            MediaRoute2Info mediaRoute2InfoI2 = d4.i(it2.next());
            Bundle extras = mediaRoute2InfoI2.getExtras();
            if (extras == null || extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID") == null) {
                mediaRoute2InfoI2.toString();
            } else {
                arrayMap.put(mediaRoute2InfoI2.getId(), extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID"));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = this.E0.iterator();
        while (it3.hasNext()) {
            MediaRoute2Info mediaRoute2InfoI3 = d4.i(it3.next());
            ta8 ta8VarR = swb.R(mediaRoute2InfoI3);
            if (mediaRoute2InfoI3 != null) {
                arrayList2.add(ta8VarR);
            }
        }
        ArrayList arrayList3 = null;
        if (!arrayList2.isEmpty()) {
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                ta8 ta8Var = (ta8) it4.next();
                if (ta8Var == null) {
                    throw new IllegalArgumentException("route must not be null");
                }
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                } else if (arrayList3.contains(ta8Var)) {
                    throw new IllegalArgumentException("route descriptor already added");
                }
                arrayList3.add(ta8Var);
            }
        }
        g(new pb8(arrayList3, true));
    }

    public final void k(MediaRouter2.RoutingController routingController) {
        aa8 aa8Var = (aa8) this.z0.get(routingController);
        if (aa8Var == null) {
            Objects.toString(routingController);
            return;
        }
        List selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            routingController.toString();
            return;
        }
        ArrayList arrayListZ = swb.z(selectedRoutes);
        ta8 ta8VarR = swb.R(d4.i(selectedRoutes.get(0)));
        Bundle controlHints = routingController.getControlHints();
        String string = this.a.getString(nub.mr_dialog_default_group_name);
        ta8 ta8Var = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    ta8Var = new ta8(bundle);
                }
            } catch (Exception unused) {
            }
        }
        if (ta8Var == null) {
            ul7 ul7Var = new ul7(routingController.getId(), string);
            Bundle bundle2 = (Bundle) ul7Var.a;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
            bundle2.putInt("volume", routingController.getVolume());
            bundle2.putInt("volumeMax", routingController.getVolumeMax());
            bundle2.putInt("volumeHandling", routingController.getVolumeHandling());
            ta8VarR.a();
            ul7Var.j(ta8VarR.c);
            if (!arrayListZ.isEmpty()) {
                Iterator it = arrayListZ.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (TextUtils.isEmpty(str)) {
                        throw new IllegalArgumentException("groupMemberId must not be empty");
                    }
                    if (((ArrayList) ul7Var.b) == null) {
                        ul7Var.b = new ArrayList();
                    }
                    if (!((ArrayList) ul7Var.b).contains(str)) {
                        ((ArrayList) ul7Var.b).add(str);
                    }
                }
            }
            ta8Var = ul7Var.o();
        }
        ArrayList arrayListZ2 = swb.z(routingController.getSelectableRoutes());
        ArrayList arrayListZ3 = swb.z(routingController.getDeselectableRoutes());
        pb8 pb8Var = this.Z;
        if (pb8Var == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<ta8> list = pb8Var.c;
        if (!list.isEmpty()) {
            for (ta8 ta8Var2 : list) {
                String strC = ta8Var2.c();
                arrayList.add(new lb8(ta8Var2, arrayListZ.contains(strC) ? 3 : 1, arrayListZ3.contains(strC), arrayListZ2.contains(strC), true));
            }
        }
        aa8Var.o = ta8Var;
        aa8Var.l(ta8Var, arrayList);
    }
}
