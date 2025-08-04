package defpackage;

import android.media.MediaRouter;

/* loaded from: classes.dex */
public final class q8e extends nb8 {
    public final Object a;

    public q8e(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.nb8
    public final void f(int i) {
        ((MediaRouter.RouteInfo) this.a).requestSetVolume(i);
    }

    @Override // defpackage.nb8
    public final void i(int i) {
        ((MediaRouter.RouteInfo) this.a).requestUpdateVolume(i);
    }
}
