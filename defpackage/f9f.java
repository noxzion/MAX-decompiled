package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RecordingCanvas;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class f9f extends FrameLayout implements TextureView.SurfaceTextureListener {
    public static final /* synthetic */ k77[] E0 = {new hc9(f9f.class, "corners", "getCorners()[F"), c3d.g(m7c.a, f9f.class, "videoContentMode", "getVideoContentMode()Lone/me/sdk/media/player/view/VideoView$VideoContentMode;")};
    public final int[] A0;
    public final e9f B0;
    public final e9f C0;
    public final Path D0;
    public final String a;
    public d9f b;
    public Surface c;
    public SurfaceTexture o;
    public b9f w0;
    public int x0;
    public int y0;
    public int z0;

    public f9f(Context context) {
        super(context);
        this.a = f9f.class.getName();
        this.A0 = new int[2];
        this.B0 = new e9f(this, 0);
        this.C0 = new e9f(this, 1);
        this.D0 = new Path();
    }

    public final void a(b9f b9fVar) {
        String str = this.a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, us8.k("Video view. Bind listener and create surface, has listener:", b9fVar != null), null);
        }
        this.w0 = b9fVar;
        this.z0 = b9fVar != null ? b9fVar.j() : 0;
        d();
        if (this.b == null) {
            d9f d9fVar = new d9f(this, getContext());
            d9fVar.setSurfaceTextureListener(this);
            addView(d9fVar, 0);
            this.b = d9fVar;
            return;
        }
        String str2 = this.a;
        fn6 fn6Var2 = udd.e;
        if (fn6Var2 != null && fn6Var2.c()) {
            fn6Var2.d(tn7.X, str2, us8.k("Video view. Already has texture, has surface:", this.c != null), null);
        }
        Surface surface = this.c;
        if (surface == null || b9fVar == null) {
            return;
        }
        b9fVar.G(surface);
    }

    public final void b() {
        this.w0 = null;
        this.z0 = 0;
        this.x0 = 0;
        this.y0 = 0;
        d9f d9fVar = this.b;
        if (d9fVar != null) {
            d9fVar.setSurfaceTextureListener(null);
            removeView(d9fVar);
            this.b = null;
        }
        Surface surface = this.c;
        if (surface != null) {
            surface.release();
        }
        this.c = null;
        SurfaceTexture surfaceTexture = this.o;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        this.o = null;
    }

    public final void c(int i, int i2, boolean z) {
        if (z) {
            int i3 = this.z0;
            boolean z2 = i > 0 && i2 > 0;
            boolean z3 = getMeasuredWidth() > 0 && getMeasuredHeight() > 0;
            if (z2 && z3 && i3 != 0) {
                ms msVar = new ms(getMeasuredWidth(), getMeasuredHeight(), 8);
                ms msVar2 = new ms(i, i2, 8);
                Matrix matrix = new Matrix();
                matrix.postConcat(pfa.s(msVar2, msVar, i3));
                d9f d9fVar = this.b;
                if (d9fVar != null) {
                    d9fVar.setTransform(matrix);
                }
                this.x0 = i;
                this.y0 = i2;
            }
        } else {
            this.x0 = i;
            this.y0 = i2;
            requestLayout();
        }
        d9f d9fVar2 = this.b;
        if (d9fVar2 != null) {
            d9fVar2.setVisibility((this.x0 <= 0 || this.y0 <= 0) ? 4 : 0);
        }
    }

    public final void d() {
        b9f b9fVar = this.w0;
        int iR = b9fVar != null ? b9fVar.R() : 0;
        b9f b9fVar2 = this.w0;
        c(iR, b9fVar2 != null ? b9fVar2.M0() : 0, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Path path = this.D0;
        if (path.isEmpty()) {
            super.dispatchDraw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipPath(path);
        try {
            super.dispatchDraw(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return ((canvas instanceof RecordingCanvas) || canvas.getClass().equals(Canvas.class)) && super.drawChild(canvas, view, j);
    }

    public final float[] getCorners() {
        k77 k77Var = E0[0];
        return (float[]) this.B0.b;
    }

    public final c9f getVideoContentMode() {
        k77 k77Var = E0[1];
        return (c9f) this.C0.b;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.x0 <= 0 || this.y0 <= 0) {
            super.onMeasure(i, i2);
        } else {
            int size = View.MeasureSpec.getSize(i);
            int size2 = View.MeasureSpec.getSize(i2);
            int iOrdinal = getVideoContentMode().ordinal();
            int[] iArr = this.A0;
            if (iOrdinal == 0) {
                oyb.B(size, size2, this.x0, this.y0, iArr);
            } else {
                if (iOrdinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                iArr[0] = size;
                iArr[1] = size2;
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iArr[0], 1073741824), View.MeasureSpec.makeMeasureSpec(iArr[1], 1073741824));
            c(this.x0, this.y0, true);
        }
        float[] corners = getCorners();
        if (corners == null || getMeasuredWidth() <= 0 || getMeasuredHeight() <= 0) {
            return;
        }
        Path path = this.D0;
        path.reset();
        path.addRoundRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), corners, Path.Direction.CW);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        String str = this.a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "Video view. Surface available " + surfaceTexture + ", has listener:" + (this.w0 != null), null);
        }
        Surface surface = this.c;
        if (surface != null) {
            surface.release();
        }
        this.c = null;
        SurfaceTexture surfaceTexture2 = this.o;
        if (surfaceTexture2 != null) {
            surfaceTexture2.release();
        }
        this.o = surfaceTexture;
        this.c = new Surface(surfaceTexture);
        d();
        b9f b9fVar = this.w0;
        if (b9fVar != null) {
            b9fVar.G(this.c);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        d();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public final void setCorners(float[] fArr) {
        this.B0.o1(this, E0[0], fArr);
    }

    public final void setVideoContentMode(c9f c9fVar) {
        this.C0.o1(this, E0[1], c9fVar);
    }
}
