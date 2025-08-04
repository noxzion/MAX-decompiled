package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* loaded from: classes2.dex */
public final class g6f implements rf3 {
    public final y4e a;
    public final SurfaceTexture b;
    public final Surface c;
    public final /* synthetic */ h6f d;

    public g6f(h6f h6fVar, y4e y4eVar, SurfaceTexture surfaceTexture, Surface surface) {
        this.d = h6fVar;
        this.a = y4eVar;
        this.b = surfaceTexture;
        this.c = surface;
    }

    @Override // defpackage.rf3
    public final void accept(Object obj) {
        h6f h6fVar = this.d;
        String str = h6fVar.a;
        int i = ((bb0) obj).a;
        udd.q(str, "onSurfaceRequestResult event=" + (i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? wn6.h(i, "SerufaceRequest.Result_UNKNOWN_code_") : "WILL_NOT_PROVIDE_SURFACE" : "SURFACE_ALREADY_PROVIDED" : "INVALID_SURFACE" : "REQUEST_CANCELLED" : "SURFACE_USED_SUCCESSFULLY"));
        h6fVar.e();
        y4e y4eVar = this.a;
        synchronized (y4eVar.a) {
            y4eVar.n = null;
            y4eVar.o = null;
        }
        SurfaceTexture surfaceTexture = this.b;
        surfaceTexture.setOnFrameAvailableListener(null);
        surfaceTexture.release();
        this.c.release();
        h6fVar.A0--;
        h6fVar.f();
    }
}
