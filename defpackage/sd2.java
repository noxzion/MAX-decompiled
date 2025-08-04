package defpackage;

import java.util.concurrent.ExecutorService;
import kotlin.NoWhenBranchMatchedException;
import one.me.chatmedia.viewer.photo.GifViewerWidget;
import one.me.chatmedia.viewer.photo.PhotoViewerWidget;
import one.me.chatmedia.viewer.video.VideoViewerWidget;

/* loaded from: classes.dex */
public final class sd2 extends lx3 {
    public final rr3 A0;
    public final String B0;
    public final mu C0;

    public sd2(rr3 rr3Var, ExecutorService executorService) {
        super(rr3Var, 0);
        this.A0 = rr3Var;
        this.B0 = "chatMediaViewer";
        this.C0 = new mu(new c9(0, this), new qe4(executorService, 4, new w04(4)));
    }

    @Override // defpackage.lx3
    public final void E(sgc sgcVar, int i) {
        rr3 videoViewerWidget;
        rr3 rr3Var;
        if (sgcVar.n()) {
            String name = sd2.class.getName();
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                tn7 tn7Var = tn7.X;
                vgc vgcVar = (vgc) o23.f0(sgcVar.e());
                fn6Var.d(tn7Var, name, "Media viewer. Configure router | root exist | target exist:" + ((vgcVar == null || (rr3Var = vgcVar.a) == null) ? null : rr3Var.getTargetController()), null);
                return;
            }
            return;
        }
        k68 k68Var = (k68) o23.Y(i, this.C0.f);
        if (k68Var == null) {
            return;
        }
        long j = k68Var.j();
        String strX = k68Var.x();
        if (k68Var instanceof b68) {
            videoViewerWidget = ((b68) k68Var).X ? new GifViewerWidget(j, strX, this.B0, null) : new PhotoViewerWidget(j, strX, this.B0, null);
        } else {
            if (!(k68Var instanceof i68)) {
                throw new NoWhenBranchMatchedException();
            }
            videoViewerWidget = new VideoViewerWidget(j, strX, this.B0, null);
        }
        rr3 rr3Var2 = videoViewerWidget;
        rr3Var2.setTargetController(this.A0);
        rr3Var2.setRetainViewMode(qr3.b);
        sgcVar.R(new vgc(rr3Var2, null, null, null, false, -1));
    }

    @Override // defpackage.f6c
    public final int j() {
        return this.C0.f.size();
    }

    @Override // defpackage.lx3, defpackage.f6c
    public final long k(int i) {
        k68 k68Var = (k68) o23.Y(i, this.C0.f);
        if (k68Var != null) {
            return k68Var.getItemId();
        }
        return 0L;
    }
}
