package defpackage;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class c5e extends io9 {
    public SurfaceView e;
    public final b5e f;

    public c5e(FrameLayout frameLayout, f3b f3bVar) {
        super(frameLayout, f3bVar);
        this.f = new b5e(this);
    }

    @Override // defpackage.io9
    public final View f() {
        return this.e;
    }

    @Override // defpackage.io9
    public final Bitmap g() {
        SurfaceView surfaceView = this.e;
        if (surfaceView == null || surfaceView.getHolder().getSurface() == null || !this.e.getHolder().getSurface().isValid()) {
            return null;
        }
        final Semaphore semaphore = new Semaphore(0);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.e.getWidth(), this.e.getHeight(), Bitmap.Config.ARGB_8888);
        HandlerThread handlerThread = new HandlerThread("pixelCopyRequest Thread");
        handlerThread.start();
        PixelCopy.request(this.e, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: a5e
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i) {
                semaphore.release();
            }
        }, new Handler(handlerThread.getLooper()));
        try {
            semaphore.tryAcquire(1, 100L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
        } catch (Throwable th) {
            handlerThread.quitSafely();
            throw th;
        }
        handlerThread.quitSafely();
        return bitmapCreateBitmap;
    }

    @Override // defpackage.io9
    public final void j() {
    }

    @Override // defpackage.io9
    public final void k() {
    }

    @Override // defpackage.io9
    public final void l(y4e y4eVar, xz xzVar) {
        SurfaceView surfaceView = this.e;
        boolean zEquals = Objects.equals((Size) this.b, y4eVar.b);
        if (surfaceView == null || !zEquals) {
            this.b = y4eVar.b;
            FrameLayout frameLayout = (FrameLayout) this.c;
            frameLayout.getClass();
            ((Size) this.b).getClass();
            SurfaceView surfaceView2 = new SurfaceView(frameLayout.getContext());
            this.e = surfaceView2;
            surfaceView2.setLayoutParams(new FrameLayout.LayoutParams(((Size) this.b).getWidth(), ((Size) this.b).getHeight()));
            frameLayout.removeAllViews();
            frameLayout.addView(this.e);
            this.e.getHolder().addCallback(this.f);
        }
        Executor executorA = kq3.a(this.e.getContext());
        y4eVar.k.a(new pzb(22, xzVar), executorA);
        this.e.post(new ncd(this, y4eVar, xzVar, 6));
    }

    @Override // defpackage.io9
    public final ch7 o() {
        return as6.c;
    }
}
