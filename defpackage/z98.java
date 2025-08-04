package defpackage;

import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;

/* loaded from: classes.dex */
public final class z98 extends MediaRouter2$ControllerCallback {
    public final /* synthetic */ ea8 a;

    public z98(ea8 ea8Var) {
        this.a = ea8Var;
    }

    public final void onControllerUpdated(MediaRouter2.RoutingController routingController) {
        this.a.k(routingController);
    }
}
