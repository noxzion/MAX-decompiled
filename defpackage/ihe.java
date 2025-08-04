package defpackage;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import java.util.Objects;

/* loaded from: classes.dex */
public final class ihe implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ jhe a;

    public ihe(jhe jheVar) {
        this.a = jheVar;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        jhe jheVar = this.a;
        jheVar.f = surfaceTexture;
        if (jheVar.g == null) {
            jheVar.p();
            return;
        }
        jheVar.h.getClass();
        Objects.toString(jheVar.h);
        jheVar.h.l.a();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        jhe jheVar = this.a;
        jheVar.f = null;
        vn1 vn1Var = jheVar.g;
        if (vn1Var == null) {
            return true;
        }
        ct0.a(vn1Var, new j1c(this, surfaceTexture, false, 8), kq3.a(jheVar.e.getContext()));
        jheVar.j = surfaceTexture;
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        sn1 sn1Var = (sn1) this.a.k.getAndSet(null);
        if (sn1Var != null) {
            sn1Var.b(null);
        }
    }
}
