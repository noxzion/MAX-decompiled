package ru.ok.messages.video.widgets;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import defpackage.a9f;
import defpackage.at7;
import defpackage.ms;
import defpackage.pfa;
import defpackage.uce;
import defpackage.xle;

/* loaded from: classes2.dex */
public class VideoView extends FrameLayout implements TextureView.SurfaceTextureListener {
    public uce a;
    public Surface b;
    public SurfaceTexture c;
    public a9f o;
    public int w0;
    public int x0;
    public int y0;
    public int z0;

    public VideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final void a(a9f a9fVar) {
        this.o = a9fVar;
        this.z0 = a9fVar.j();
        d();
        if (this.a != null) {
            return;
        }
        uce uceVar = new uce(getContext());
        this.a = uceVar;
        uceVar.setSurfaceTextureListener(this);
        addView(this.a, 0);
    }

    public final void b() {
        this.o = null;
        this.z0 = 0;
        this.w0 = 0;
        this.x0 = 0;
        this.y0 = 0;
        uce uceVar = this.a;
        if (uceVar != null) {
            uceVar.setListener(null);
            this.a.setSurfaceTextureListener(null);
            removeView(this.a);
            this.a = null;
        }
        Surface surface = this.b;
        if (surface != null) {
            surface.release();
            this.b = null;
        }
        SurfaceTexture surfaceTexture = this.c;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.c = null;
        }
    }

    public final void c(int i, int i2, int i3, boolean z) {
        if (!z) {
            this.w0 = i;
            this.x0 = i2;
            this.y0 = i3;
            requestLayout();
        } else if (i > 0 && i2 > 0 && getMeasuredWidth() > 0 && getMeasuredHeight() > 0 && this.z0 != 0) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            ms msVar = new ms(measuredWidth, measuredHeight, 8);
            ms msVar2 = new ms(i, i2, 8);
            Matrix matrix = new Matrix();
            matrix.postConcat(pfa.s(msVar2, msVar, this.z0));
            float f = measuredWidth / 2.0f;
            float f2 = measuredHeight / 2.0f;
            matrix.postRotate(i3, f, f2);
            if (i3 == 90 || i3 == 270) {
                float measuredHeight2 = getMeasuredHeight() / getMeasuredWidth();
                matrix.postScale(1.0f / measuredHeight2, measuredHeight2, f, f2);
            }
            uce uceVar = this.a;
            if (uceVar != null) {
                uceVar.setTransform(matrix);
            }
            this.w0 = i;
            this.x0 = i2;
            this.y0 = i3;
        }
        uce uceVar2 = this.a;
        if (uceVar2 != null) {
            uceVar2.setVisibility((this.w0 <= 0 || this.x0 <= 0) ? 4 : 0);
        }
    }

    public final void d() {
        a9f a9fVar = this.o;
        int iR = a9fVar == null ? 0 : a9fVar.R();
        a9f a9fVar2 = this.o;
        int iM0 = a9fVar2 == null ? 0 : a9fVar2.M0();
        a9f a9fVar3 = this.o;
        c(iR, iM0, a9fVar3 == null ? 0 : a9fVar3.i1(), false);
    }

    public BitmapDrawable getVideoScreenShot() {
        uce uceVar = this.a;
        if (uceVar == null || this.y0 != 0 || !uceVar.isAvailable() || !this.a.isShown() || this.w0 <= 0 || this.x0 <= 0) {
            return null;
        }
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        if (width <= 0 || height <= 0) {
            return null;
        }
        float f = width;
        float f2 = f > 640.0f ? 640.0f / f : 1.0f;
        float f3 = height;
        int iMin = (int) Math.min(f2, f3 > 480.0f ? 480.0f / f3 : 1.0f);
        Bitmap bitmap = this.a.getBitmap(width * iMin, height * iMin);
        if (bitmap == null) {
            return null;
        }
        return new BitmapDrawable(getResources(), bitmap);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.w0 <= 0 || this.x0 <= 0) {
            super.onMeasure(i, i2);
            return;
        }
        int[] iArrS = at7.s(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2), this.w0, this.x0);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(iArrS[0], 1073741824), View.MeasureSpec.makeMeasureSpec(iArrS[1], 1073741824));
        c(this.w0, this.x0, this.y0, true);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = this.b;
        if (surface != null) {
            surface.release();
            this.b = null;
        }
        SurfaceTexture surfaceTexture2 = this.c;
        if (surfaceTexture2 != null) {
            surfaceTexture2.release();
            this.c = null;
        }
        this.c = surfaceTexture;
        this.b = new Surface(surfaceTexture);
        d();
        a9f a9fVar = this.o;
        if (a9fVar == null) {
            return;
        }
        a9fVar.G(this.b);
        this.a.setListener(new xle(this, surfaceTexture));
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
}
