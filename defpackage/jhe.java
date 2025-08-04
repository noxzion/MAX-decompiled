package defpackage;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class jhe extends io9 {
    public TextureView e;
    public SurfaceTexture f;
    public vn1 g;
    public y4e h;
    public boolean i;
    public SurfaceTexture j;
    public AtomicReference k;
    public xz l;

    @Override // defpackage.io9
    public final View f() {
        return this.e;
    }

    @Override // defpackage.io9
    public final Bitmap g() {
        TextureView textureView = this.e;
        if (textureView == null || !textureView.isAvailable()) {
            return null;
        }
        return this.e.getBitmap();
    }

    @Override // defpackage.io9
    public final void j() {
        if (!this.i || this.j == null) {
            return;
        }
        SurfaceTexture surfaceTexture = this.e.getSurfaceTexture();
        SurfaceTexture surfaceTexture2 = this.j;
        if (surfaceTexture != surfaceTexture2) {
            this.e.setSurfaceTexture(surfaceTexture2);
            this.j = null;
            this.i = false;
        }
    }

    @Override // defpackage.io9
    public final void k() {
        this.i = true;
    }

    @Override // defpackage.io9
    public final void l(y4e y4eVar, xz xzVar) {
        this.b = y4eVar.b;
        this.l = xzVar;
        FrameLayout frameLayout = (FrameLayout) this.c;
        frameLayout.getClass();
        ((Size) this.b).getClass();
        TextureView textureView = new TextureView(frameLayout.getContext());
        this.e = textureView;
        textureView.setLayoutParams(new FrameLayout.LayoutParams(((Size) this.b).getWidth(), ((Size) this.b).getHeight()));
        this.e.setSurfaceTextureListener(new ihe(this));
        frameLayout.removeAllViews();
        frameLayout.addView(this.e);
        y4e y4eVar2 = this.h;
        if (y4eVar2 != null) {
            y4eVar2.d();
        }
        this.h = y4eVar;
        Executor executorA = kq3.a(this.e.getContext());
        y4eVar.k.a(new zbe(this, 2, y4eVar), executorA);
        p();
    }

    @Override // defpackage.io9
    public final ch7 o() {
        return hwf.f(new sic(28, this));
    }

    public final void p() {
        SurfaceTexture surfaceTexture;
        Size size = (Size) this.b;
        if (size == null || (surfaceTexture = this.f) == null || this.h == null) {
            return;
        }
        surfaceTexture.setDefaultBufferSize(size.getWidth(), ((Size) this.b).getHeight());
        Surface surface = new Surface(this.f);
        y4e y4eVar = this.h;
        vn1 vn1VarF = hwf.f(new joc(this, 8, surface));
        this.g = vn1VarF;
        vn1VarF.b.c(new wc3(this, surface, vn1VarF, y4eVar, 16), kq3.a(this.e.getContext()));
        this.a = true;
        m();
    }
}
