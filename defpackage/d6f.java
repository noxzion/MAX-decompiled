package defpackage;

import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.Surface;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
public final class d6f implements SurfaceTexture.OnFrameAvailableListener {
    public final boolean a;
    public final /* synthetic */ h6f b;

    public d6f(h6f h6fVar, boolean z) {
        this.b = h6fVar;
        this.a = z;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        if (surfaceTexture == null) {
            udd.s(this.b.a, "onFrameAvailable, surface texture is null!", null);
            return;
        }
        h6f h6fVar = this.b;
        if (h6fVar.z0 || h6fVar.b.get()) {
            udd.s(this.b.a, "onFrameAvailable, called in released state", null);
            return;
        }
        h6f h6fVar2 = this.b;
        s6f s6fVar = h6fVar2.y0;
        if (s6fVar == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        boolean z = false;
        boolean z2 = false;
        for (Map.Entry entry : h6fVar2.Z.entrySet()) {
            q4e q4eVar = (q4e) entry.getKey();
            Surface surface = (Surface) entry.getValue();
            int i = q4eVar.c;
            if (i == 34) {
                if (!z2) {
                    surfaceTexture.updateTexImage();
                    surfaceTexture.getTransformMatrix(h6fVar2.w0);
                    z2 = true;
                }
                q4eVar.n(h6fVar2.x0, h6fVar2.w0);
                try {
                    s6fVar.w(surfaceTexture, surface, h6fVar2.x0, this.a);
                    z = true;
                } catch (RuntimeException e) {
                    udd.s(h6fVar2.a, "failed to render with GL renderer", e);
                }
            } else {
                udd.T(h6fVar2.a, "onFrameAvailable, unsupported format=" + i + " for surfaceOutput=" + q4eVar, new Object[0]);
            }
        }
        if (z) {
            h6f h6fVar3 = this.b;
            if (h6fVar3.B0) {
                return;
            }
            h6fVar3.B0 = true;
            String str = h6fVar3.a;
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                tn7 tn7Var = tn7.X;
                e6f e6fVar = h6fVar3.c;
                e6fVar.getClass();
                fn6Var.d(tn7Var, str, us8.j(SystemClock.elapsedRealtime() - e6fVar.c, "notifyFirstFrameRendered, in ", " ms after video message processor started"), null);
            }
            Iterator it = h6fVar3.Y.iterator();
            while (it.hasNext()) {
                ((i6f) it.next()).c();
            }
        }
    }
}
