package defpackage;

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;

/* loaded from: classes.dex */
public final class p8e extends t8e implements dc8 {
    @Override // defpackage.t8e
    public final MediaRouter.RouteInfo m() {
        return ((MediaRouter) this.y0).getDefaultRoute();
    }

    @Override // defpackage.t8e
    public final void o(r8e r8eVar, ul7 ul7Var) {
        z(r8eVar, ul7Var);
        ((Bundle) ul7Var.a).putInt("deviceType", ((MediaRouter.RouteInfo) r8eVar.a).getDeviceType());
    }

    @Override // defpackage.t8e
    public final void t(Object obj) {
        ((MediaRouter) this.y0).selectRoute(8388611, (MediaRouter.RouteInfo) obj);
    }

    @Override // defpackage.t8e
    public final void u() {
        boolean z = this.E0;
        Object obj = this.z0;
        Object obj2 = this.y0;
        if (z) {
            ((MediaRouter) obj2).removeCallback((MediaRouter.Callback) obj);
        }
        this.E0 = true;
        ((MediaRouter) obj2).addCallback(this.C0, (MediaRouter.Callback) obj, (this.D0 ? 1 : 0) | 2);
    }

    @Override // defpackage.t8e
    public final void w(s8e s8eVar) {
        super.w(s8eVar);
        ((MediaRouter.UserRouteInfo) s8eVar.b).setDescription(s8eVar.a.e);
    }

    public final boolean x(r8e r8eVar) {
        return ((MediaRouter.RouteInfo) r8eVar.a).isConnecting();
    }

    public final void y(r8e r8eVar, ul7 ul7Var) {
        Display presentationDisplay;
        super.o(r8eVar, ul7Var);
        Object obj = r8eVar.a;
        boolean zIsEnabled = ((MediaRouter.RouteInfo) obj).isEnabled();
        Bundle bundle = (Bundle) ul7Var.a;
        if (!zIsEnabled) {
            bundle.putBoolean("enabled", false);
        }
        if (x(r8eVar)) {
            bundle.putInt("connectionState", 1);
        }
        try {
            presentationDisplay = ((MediaRouter.RouteInfo) obj).getPresentationDisplay();
        } catch (NoSuchMethodError unused) {
            presentationDisplay = null;
        }
        if (presentationDisplay != null) {
            bundle.putInt("presentationDisplayId", presentationDisplay.getDisplayId());
        }
    }

    public final void z(r8e r8eVar, ul7 ul7Var) {
        y(r8eVar, ul7Var);
        CharSequence description = ((MediaRouter.RouteInfo) r8eVar.a).getDescription();
        if (description != null) {
            ((Bundle) ul7Var.a).putString("status", description.toString());
        }
    }
}
