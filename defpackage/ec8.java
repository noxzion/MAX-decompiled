package defpackage;

import android.media.MediaRouter;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.Display;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ec8 extends MediaRouter.Callback {
    public final ac8 a;

    public ec8(ac8 ac8Var) {
        this.a = ac8Var;
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        t8e t8eVar = (t8e) this.a;
        if (t8eVar.i(routeInfo)) {
            t8eVar.s();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int iJ;
        t8e t8eVar = (t8e) this.a;
        t8eVar.getClass();
        if (t8e.n(routeInfo) != null || (iJ = t8eVar.j(routeInfo)) < 0) {
            return;
        }
        r8e r8eVar = (r8e) t8eVar.F0.get(iJ);
        String str = r8eVar.b;
        CharSequence name = ((MediaRouter.RouteInfo) r8eVar.a).getName(t8eVar.a);
        ul7 ul7Var = new ul7(str, name != null ? name.toString() : "");
        t8eVar.o(r8eVar, ul7Var);
        r8eVar.c = ul7Var.o();
        t8eVar.s();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        Display presentationDisplay;
        p8e p8eVar = (p8e) ((dc8) this.a);
        int iJ = p8eVar.j(routeInfo);
        if (iJ >= 0) {
            r8e r8eVar = (r8e) p8eVar.F0.get(iJ);
            try {
                presentationDisplay = routeInfo.getPresentationDisplay();
            } catch (NoSuchMethodError unused) {
                presentationDisplay = null;
            }
            int displayId = presentationDisplay != null ? presentationDisplay.getDisplayId() : -1;
            if (displayId != r8eVar.c.a.getInt("presentationDisplayId", -1)) {
                ta8 ta8Var = r8eVar.c;
                if (ta8Var == null) {
                    throw new IllegalArgumentException("descriptor must not be null");
                }
                Bundle bundle = new Bundle(ta8Var.a);
                ArrayList<String> arrayList = !ta8Var.b().isEmpty() ? new ArrayList<>(ta8Var.b()) : null;
                ta8Var.a();
                ArrayList<? extends Parcelable> arrayList2 = ta8Var.c.isEmpty() ? null : new ArrayList<>(ta8Var.c);
                bundle.putInt("presentationDisplayId", displayId);
                if (arrayList2 != null) {
                    bundle.putParcelableArrayList("controlFilters", arrayList2);
                }
                if (arrayList != null) {
                    bundle.putStringArrayList("groupMemberIds", arrayList);
                }
                r8eVar.c = new ta8(bundle);
                p8eVar.s();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int iJ;
        t8e t8eVar = (t8e) this.a;
        t8eVar.getClass();
        if (t8e.n(routeInfo) != null || (iJ = t8eVar.j(routeInfo)) < 0) {
            return;
        }
        t8eVar.F0.remove(iJ);
        t8eVar.s();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        xb8 xb8VarA;
        t8e t8eVar = (t8e) this.a;
        if (routeInfo != ((MediaRouter) t8eVar.y0).getSelectedRoute(8388611)) {
            return;
        }
        s8e s8eVarN = t8e.n(routeInfo);
        if (s8eVarN != null) {
            s8eVarN.a.l();
            return;
        }
        int iJ = t8eVar.j(routeInfo);
        if (iJ >= 0) {
            String str = ((r8e) t8eVar.F0.get(iJ)).b;
            ub8 ub8Var = (ub8) t8eVar.x0;
            ub8Var.m.removeMessages(262);
            wb8 wb8VarD = ub8Var.d(ub8Var.c);
            if (wb8VarD == null || (xb8VarA = wb8VarD.a(str)) == null) {
                return;
            }
            xb8VarA.l();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteUngrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteUnselected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteVolumeChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int iJ;
        t8e t8eVar = (t8e) this.a;
        t8eVar.getClass();
        if (t8e.n(routeInfo) != null || (iJ = t8eVar.j(routeInfo)) < 0) {
            return;
        }
        r8e r8eVar = (r8e) t8eVar.F0.get(iJ);
        int volume = routeInfo.getVolume();
        if (volume != r8eVar.c.a.getInt("volume")) {
            ta8 ta8Var = r8eVar.c;
            if (ta8Var == null) {
                throw new IllegalArgumentException("descriptor must not be null");
            }
            Bundle bundle = new Bundle(ta8Var.a);
            ArrayList<String> arrayList = !ta8Var.b().isEmpty() ? new ArrayList<>(ta8Var.b()) : null;
            ta8Var.a();
            ArrayList<? extends Parcelable> arrayList2 = ta8Var.c.isEmpty() ? null : new ArrayList<>(ta8Var.c);
            bundle.putInt("volume", volume);
            if (arrayList2 != null) {
                bundle.putParcelableArrayList("controlFilters", arrayList2);
            }
            if (arrayList != null) {
                bundle.putStringArrayList("groupMemberIds", arrayList);
            }
            r8eVar.c = new ta8(bundle);
            t8eVar.s();
        }
    }
}
