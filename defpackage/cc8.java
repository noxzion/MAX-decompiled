package defpackage;

import android.media.MediaRouter;

/* loaded from: classes.dex */
public final class cc8 extends MediaRouter.VolumeCallback {
    public final bc8 a;

    public cc8(bc8 bc8Var) {
        this.a = bc8Var;
    }

    @Override // android.media.MediaRouter.VolumeCallback
    public final void onVolumeSetRequest(MediaRouter.RouteInfo routeInfo, int i) {
        this.a.b(i, routeInfo);
    }

    @Override // android.media.MediaRouter.VolumeCallback
    public final void onVolumeUpdateRequest(MediaRouter.RouteInfo routeInfo, int i) {
        this.a.a(i, routeInfo);
    }
}
