package defpackage;

import one.me.sdk.zoom.ZoomableDraweeView;

/* loaded from: classes2.dex */
public final /* synthetic */ class cwf implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ZoomableDraweeView b;

    public /* synthetic */ cwf(ZoomableDraweeView zoomableDraweeView, int i) {
        this.a = i;
        this.b = zoomableDraweeView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ZoomableDraweeView zoomableDraweeView = this.b;
        switch (this.a) {
            case 0:
                int i = ZoomableDraweeView.J0;
                zoomableDraweeView.requestLayout();
                zoomableDraweeView.invalidate();
                break;
            default:
                int i2 = ZoomableDraweeView.J0;
                m75.d(ZoomableDraweeView.class, Integer.valueOf(zoomableDraweeView.hashCode()), "onRelease: view %x");
                uc4 uc4Var = (uc4) zoomableDraweeView.I0;
                uc4Var.c = false;
                uc4Var.reset();
                break;
        }
    }
}
