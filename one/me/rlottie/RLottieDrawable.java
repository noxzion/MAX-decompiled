package one.me.rlottie;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.ArraySet;
import android.view.View;
import com.google.gson.Gson;
import defpackage.di9;
import defpackage.ez3;
import defpackage.gi4;
import defpackage.hg9;
import defpackage.hr1;
import defpackage.je;
import defpackage.jg9;
import defpackage.ji4;
import defpackage.k30;
import defpackage.ki4;
import defpackage.on0;
import defpackage.pn0;
import defpackage.pwb;
import defpackage.qwb;
import defpackage.r7e;
import defpackage.rn0;
import defpackage.rwb;
import defpackage.swb;
import defpackage.wwc;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledExecutorService;
import one.me.rlottie.RLottieDrawable;

/* loaded from: classes2.dex */
public class RLottieDrawable extends BitmapDrawable implements Animatable, pn0, jg9 {
    public static final Handler L1 = new Handler(Looper.getMainLooper());
    public static final ThreadLocal M1 = new ThreadLocal();
    public static final ThreadLocal N1 = new ThreadLocal();
    public static final ji4 O1 = new ji4();
    public static final Rect P1 = new Rect();
    public static Gson gson;
    public static gi4 lottieCacheGenerateQueue;
    public boolean A0;
    public final rwb A1;
    public boolean B0;
    public long B1;
    public WeakReference C0;
    public int C1;
    public View D0;
    public Bitmap D1;
    public final ArraySet E0;
    public String E1;
    public int F0;
    public volatile boolean F1;
    public int G0;
    public volatile Throwable G1;
    public int H0;
    public String H1;
    public long I0;
    public final Set I1;
    public volatile boolean J0;
    public final Set J1;
    public Runnable K0;
    public final Set K1;
    public Runnable L0;
    public volatile Bitmap M0;
    public volatile Bitmap N0;
    public volatile Bitmap O0;
    public boolean P0;
    public CountDownLatch Q0;
    public boolean R0;
    public boolean S0;
    public boolean T0;
    public boolean U0;
    public boolean V0;
    public int W0;
    public int X;
    public boolean X0;
    public boolean Y;
    public float Y0;
    public int[] Z;
    public float Z0;
    public final int a;
    public boolean a1;
    public final int b;
    public boolean b1;
    public final int[] c;
    public final RectF c1;
    public final RectF[] d1;
    public final Paint[] e1;
    public volatile boolean f1;
    public volatile boolean g1;
    public volatile long h1;
    public boolean i1;
    public boolean j1;
    public boolean k1;
    public File l1;
    public boolean m1;
    public Runnable n1;
    public int o;
    public Runnable o1;
    public View p1;
    public di9 q1;
    public final rwb r1;
    public final rwb s1;
    public boolean scaleByCanvas;
    public boolean skipFrameUpdate;
    public Rect srcRect;
    public boolean t1;
    public final rwb u1;
    public final rwb v1;
    public int[] w0;
    public rn0 w1;
    public Runnable whenCacheDone;
    public final HashMap x0;
    public int x1;
    public volatile HashMap y0;
    public boolean y1;
    public HashMap z0;
    public boolean z1;

    public interface DrawableLoadListener {
        default void onError(Throwable th) {
        }

        default void onLoaded(RLottieDrawable rLottieDrawable) {
        }
    }

    public interface OnAllFramesRenderedListener {
        void onAllFramesRendered(RLottieDrawable rLottieDrawable, boolean z);
    }

    public interface OnNextFrameRenderedListener {
        void onNextFrameRendered(RLottieDrawable rLottieDrawable, int i);
    }

    public RLottieDrawable(File file, int i, int i2, on0 on0Var, boolean z) {
        this(file, i, i2, on0Var, z, null, 0);
    }

    public static /* synthetic */ void a(long j, long j2) {
        if (j != 0) {
            destroy(j);
        }
        if (j2 != 0) {
            destroy(j2);
        }
    }

    public static /* synthetic */ void b(long j, long j2) {
        if (j != 0) {
            destroy(j);
        }
        if (j2 != 0) {
            destroy(j2);
        }
    }

    public static void c(RLottieDrawable rLottieDrawable) {
        Runnable runnable = rLottieDrawable.n1;
        if (runnable != null) {
            runnable.run();
            rLottieDrawable.n1 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native long create(String str, String str2, int i, int i2, int[] iArr, boolean z, int[] iArr2, boolean z2, int i3);

    public static void createCacheGenQueue() {
        lottieCacheGenerateQueue = new gi4("rlottie-generator-queue");
    }

    private static native long createWithJson(String str, String str2, int[] iArr, int[] iArr2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void destroy(long j);

    public static native int foo();

    public static native double getDuration(String str, String str2);

    public static native int getFrame(long j, int i, Bitmap bitmap, int i2, int i3, int i4, boolean z);

    public static native long getFramesCount(String str, String str2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void replaceColors(long j, int[] iArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void setLayerColor(long j, String str, int i);

    public void addDrawableLoadListener(DrawableLoadListener drawableLoadListener) {
        this.I1.add(drawableLoadListener);
        if (this.F1) {
            drawableLoadListener.onLoaded(this);
        } else if (this.G1 != null) {
            drawableLoadListener.onError(this.G1);
        }
    }

    public void addOnAllFramesRenderedListener(OnAllFramesRenderedListener onAllFramesRenderedListener) {
        this.K1.add(onAllFramesRenderedListener);
    }

    public void addOnNextFrameRenderedListener(OnNextFrameRenderedListener onNextFrameRenderedListener) {
        this.J1.add(onNextFrameRenderedListener);
    }

    public void addParentView(ImageReceiver imageReceiver) {
        if (imageReceiver == null) {
            return;
        }
        this.E0.add(imageReceiver);
    }

    public void beginApplyLayerColors() {
        this.V0 = true;
    }

    public void cacheFrame(int i) {
        if (this.C1 != i || this.D1 == null) {
            if (this.D1 == null) {
                this.D1 = Bitmap.createBitmap(this.a, this.b, Bitmap.Config.ARGB_8888);
            }
            long j = this.h1;
            this.C1 = i;
            Bitmap bitmap = this.D1;
            getFrame(j, i, bitmap, this.a, this.b, bitmap.getRowBytes(), true);
        }
    }

    public boolean canLoadFrames() {
        return this.m1 ? this.w1 != null : this.h1 != 0;
    }

    public void checkCache(Runnable runnable) throws InterruptedException {
        if (this.w1 == null) {
            je.d(runnable);
            return;
        }
        this.t1 = true;
        if (lottieCacheGenerateQueue == null) {
            createCacheGenQueue();
        }
        if (this.K0 == null) {
            rn0.B++;
            gi4 gi4Var = lottieCacheGenerateQueue;
            qwb qwbVar = new qwb(this, runnable, 0);
            this.K0 = qwbVar;
            gi4Var.b(qwbVar);
        }
    }

    public void checkCacheCancel() throws InterruptedException {
        if (this.w1 == null || lottieCacheGenerateQueue == null || this.K0 == null || !this.E0.isEmpty() || getCallback() != null) {
            return;
        }
        View view = this.p1;
        if (view == null || !view.isAttachedToWindow()) {
            Runnable runnable = this.K0;
            if (runnable != null) {
                lottieCacheGenerateQueue.a(runnable);
                rn0.c();
                this.K0 = null;
            }
            this.t1 = false;
            this.y1 = false;
        }
    }

    public void commitApplyLayerColors() {
        if (this.V0) {
            this.V0 = false;
            if (!this.f1 && this.S0) {
                if (this.W0 <= 2) {
                    this.W0 = 0;
                }
                this.J0 = false;
                this.T0 = false;
                if (!o()) {
                    this.U0 = true;
                }
            }
            invalidateInternal();
        }
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) throws InterruptedException {
        drawInternal(canvas, getPaint(), false, 0L, 0);
    }

    public void drawFrame(Canvas canvas, int i) {
        cacheFrame(i);
        if (this.D1 != null) {
            int i2 = this.a;
            int i3 = this.b;
            Rect rect = P1;
            rect.set(0, 0, i2, i3);
            canvas.drawBitmap(this.D1, rect, getBounds(), getPaint());
        }
    }

    public void drawInBackground(Canvas canvas, float f, float f2, float f3, float f4, int i, ColorFilter colorFilter, int i2) throws InterruptedException {
        RectF[] rectFArr = this.d1;
        RectF rectF = rectFArr[i2];
        Paint[] paintArr = this.e1;
        if (rectF == null) {
            rectFArr[i2] = new RectF();
            paintArr[i2] = new Paint(1);
            paintArr[i2].setFilterBitmap(true);
        }
        paintArr[i2].setAlpha(i);
        paintArr[i2].setColorFilter(colorFilter);
        rectFArr[i2].set(f, f2, f3 + f, f4 + f2);
        drawInternal(canvas, null, true, 0L, i2);
    }

    public void drawInternal(Canvas canvas, Paint paint, boolean z, long j, int i) throws InterruptedException {
        float f;
        float f2;
        if (!canLoadFrames() || this.R0) {
            return;
        }
        boolean z2 = true;
        if (!z) {
            z = !Looper.getMainLooper().isCurrentThread();
        }
        if (!z) {
            updateCurrentFrame(j, false);
        }
        RectF rectF = z ? this.d1[i] : this.c1;
        if (rectF == null) {
            rectF = this.c1;
        }
        if (paint == null) {
            paint = z ? this.e1[i] : getPaint();
        }
        if (paint.getAlpha() == 0) {
            return;
        }
        if (!hasBitmap()) {
            RLottie.getLogger().e("!hasBitmap() " + this.E1);
        }
        if (this.M0 == null) {
            RLottie.getLogger().e("rendering bitmap is null");
        }
        if (this.j1 || this.M0 == null) {
            return;
        }
        if (z) {
            float fWidth = rectF.width() / this.a;
            float fHeight = rectF.height() / this.b;
            if (Math.abs(rectF.width() - this.a) < je.a(1.0f) && Math.abs(rectF.height() - this.b) < je.a(1.0f)) {
                z2 = false;
            }
            f = fWidth;
            f2 = fHeight;
        } else {
            rectF.set(getBounds());
            if (this.a1) {
                this.Y0 = rectF.width() / this.a;
                this.Z0 = rectF.height() / this.b;
                this.a1 = false;
                if (Math.abs(rectF.width() - this.a) < je.a(1.0f) && Math.abs(rectF.height() - this.b) < je.a(1.0f)) {
                    z2 = false;
                }
                this.b1 = z2;
            }
            f = this.Y0;
            f2 = this.Z0;
            z2 = this.b1;
        }
        try {
            if (!z2) {
                canvas.drawBitmap(this.M0, rectF.left, rectF.top, paint);
            } else if (this.scaleByCanvas) {
                this.srcRect.set(0, 0, this.M0.getWidth(), this.M0.getHeight());
                canvas.drawBitmap(this.M0, this.srcRect, rectF, paint);
            } else {
                canvas.save();
                canvas.translate(rectF.left, rectF.top);
                canvas.scale(f, f2);
                canvas.drawBitmap(this.M0, 0.0f, 0.0f, paint);
                canvas.restore();
            }
        } catch (Exception e) {
            RLottie.getLogger().o(e);
        }
        if (!this.f1 || z) {
            return;
        }
        invalidateInternal();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RLottieDrawable)) {
            return false;
        }
        RLottieDrawable rLottieDrawable = (RLottieDrawable) obj;
        if (this.a == rLottieDrawable.a && this.b == rLottieDrawable.b && this.F0 == rLottieDrawable.F0) {
            return Objects.equals(this.H1, rLottieDrawable.H1);
        }
        return false;
    }

    public final void finalize() throws Throwable {
        try {
            recycle(false);
        } finally {
            super.finalize();
        }
    }

    public Bitmap getAnimatedBitmap() {
        if (this.M0 != null) {
            return this.M0;
        }
        if (this.N0 != null) {
            return this.N0;
        }
        return null;
    }

    public Bitmap getBackgroundBitmap() {
        return this.O0;
    }

    public int getCurrentFrame() {
        return this.W0;
    }

    public String getCurrentUrl() {
        return this.E1;
    }

    public int getCustomEndFrame() {
        return this.X;
    }

    public long getDuration() {
        int[] iArr = this.c;
        return (long) ((iArr[0] / iArr[1]) * 1000.0f);
    }

    public Bitmap getFirstFrame(Bitmap bitmap) {
        String string = ((File) this.q1.c).toString();
        di9 di9Var = this.q1;
        di9Var.getClass();
        int[] iArr = (int[]) di9Var.b;
        int i = di9Var.a;
        int i2 = this.b;
        long jCreate = create(string, null, this.a, i2, new int[3], false, iArr, false, i);
        if (jCreate == 0) {
            return bitmap;
        }
        getFrame(jCreate, 0, bitmap, this.a, this.b, bitmap.getRowBytes(), true);
        destroy(jCreate);
        return bitmap;
    }

    public int getFramesCount() {
        return this.c[0];
    }

    public float getGeneratingCacheProgress() {
        rn0 rn0Var = this.w1;
        if (rn0Var == null) {
            return 1.0f;
        }
        if (this.K0 == null) {
            if (rn0Var.q) {
                return this.w1.g() ? 0.0f : 1.0f;
            }
            return -2.0f;
        }
        float framesCount = rn0Var.d.get() / getFramesCount();
        if (Float.isNaN(framesCount)) {
            return 0.0f;
        }
        if (Float.isInfinite(framesCount)) {
            return 1.0f;
        }
        return Math.max(Math.min(framesCount, 1.0f), 0.0f);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.b;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.a;
    }

    public long getLastFrameTime() {
        return this.I0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.a;
    }

    @Override // defpackage.pn0
    public int getNextFrame(Bitmap bitmap) throws InterruptedException {
        long j = this.B1;
        if (j == 0) {
            return -1;
        }
        int i = this.X0 ? 2 : 1;
        if (getFrame(j, this.x1, bitmap, this.a, this.b, bitmap.getRowBytes(), true) != -5) {
            int i2 = this.x1 + i;
            this.x1 = i2;
            return i2 > this.c[0] ? 0 : 1;
        }
        try {
            Thread.sleep(100L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return getNextFrame(bitmap);
    }

    public Bitmap getNextRenderingBitmap() {
        return this.N0;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    public Bitmap getRenderingBitmap() {
        return this.M0;
    }

    public float getScaleX() {
        return this.Y0;
    }

    public float getScaleY() {
        return this.Z0;
    }

    public int getTimeBetweenFrames() {
        return this.o;
    }

    public final void h() throws InterruptedException {
        Runnable runnable = this.K0;
        if (runnable != null) {
            lottieCacheGenerateQueue.a(runnable);
            rn0.c();
            this.K0 = null;
        }
        if (hasParent() || this.N0 == null || this.L0 == null) {
            return;
        }
        this.L0 = null;
        this.N0 = null;
    }

    public boolean hasBaseDice() {
        return this.h1 != 0;
    }

    public boolean hasBitmap() {
        return (this.g1 || (this.M0 == null && this.N0 == null) || this.j1) ? false : true;
    }

    public boolean hasParent() {
        return (this.E0.isEmpty() && this.p1 == null && getCallback() == null) ? false : true;
    }

    public boolean hasParentViews() {
        return !this.E0.isEmpty();
    }

    public boolean hasVibrationPattern() {
        return this.z0 != null;
    }

    public int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        String str = this.H1;
        return Integer.hashCode(this.F0) + ((i + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final void i() throws InterruptedException {
        if (this.R0) {
            h();
            if (this.L0 == null && this.K0 == null && this.h1 != 0) {
                l(true);
            }
        }
        if (this.h1 == 0 && this.w1 == null) {
            m();
            return;
        }
        this.P0 = true;
        if (!hasParent()) {
            RLottie.getLogger().e("RLottieDrawable. Call stop because !hasParentView() " + this.E1);
            stop();
        }
        if (this.f1) {
            o();
        }
    }

    public void invalidateInternal() {
        if (this.g1) {
            return;
        }
        Iterator it = this.E0.iterator();
        while (it.hasNext()) {
            ((ImageReceiver) it.next()).invalidate();
        }
        View view = this.p1;
        if (view != null) {
            view.invalidate();
        }
        if (getCallback() != null) {
            invalidateSelf();
        }
    }

    public boolean isApplyTransformation() {
        return this.a1;
    }

    public boolean isCacheFallbacked() {
        return false;
    }

    public boolean isForceFrameRedraw() {
        return this.U0;
    }

    public boolean isGeneratingCache() {
        return this.K0 != null;
    }

    public boolean isHeavyDrawable() {
        return true;
    }

    public boolean isLastFrame() {
        return this.W0 == getFramesCount() - 1;
    }

    public boolean isLoadingFailed() {
        return (this.F1 || this.G1 == null) ? false : true;
    }

    public boolean isNeedScale() {
        return this.b1;
    }

    public boolean isRecycled() {
        return this.g1;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f1;
    }

    public boolean isWaitingForNextTask() {
        return this.P0;
    }

    public final void j() {
        this.F1 = true;
        this.G1 = null;
        if (!je.b()) {
            je.d(new pwb(this, 1));
            return;
        }
        Iterator it = new ArrayList(this.I1).iterator();
        while (it.hasNext()) {
            ((DrawableLoadListener) it.next()).onLoaded(this);
        }
    }

    public final void k(File file, int[] iArr) throws IOException {
        if (gson == null) {
            gson = new Gson();
        }
        try {
            if (file != null) {
                FileReader fileReader = new FileReader(file.getAbsolutePath());
                hr1.r(gson.fromJson(fileReader, swb.class));
                try {
                    fileReader.close();
                } catch (Exception unused) {
                }
            } else {
                hr1.r(gson.fromJson((String) null, swb.class));
            }
            throw null;
        } catch (Exception e) {
            RLottie.getLogger().o(e);
            String absolutePath = file.getAbsolutePath();
            di9 di9Var = this.q1;
            int[] iArr2 = (int[]) di9Var.b;
            boolean z = this.X0;
            int i = di9Var.a;
            long jCreate = create(absolutePath, null, this.a, this.b, iArr, false, iArr2, z, i);
            if (jCreate != 0) {
                destroy(jCreate);
            }
        }
    }

    public final void l(boolean z) {
        final long j = this.h1;
        final long j2 = 0;
        this.h1 = 0L;
        if (j == 0) {
            return;
        }
        if (z) {
            final int i = 0;
            ki4.a(new Runnable() { // from class: owb
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i) {
                        case 0:
                            RLottieDrawable.a(j, j2);
                            break;
                        default:
                            RLottieDrawable.b(j, j2);
                            break;
                    }
                }
            }, false);
        } else {
            wwc wwcVar = ez3.e.f;
            final int i2 = 1;
            ((ScheduledExecutorService) ((r7e) wwcVar.b).getValue()).execute(new Runnable() { // from class: owb
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i2) {
                        case 0:
                            RLottieDrawable.a(j, j2);
                            break;
                        default:
                            RLottieDrawable.b(j, j2);
                            break;
                    }
                }
            });
        }
    }

    public final void m() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.M0);
        arrayList.add(this.O0);
        arrayList.add(this.N0);
        this.N0 = null;
        this.M0 = null;
        this.O0 = null;
        je.c(arrayList);
        if (this.n1 != null) {
            this.n1 = null;
        }
    }

    public void multiplySpeed(float f) {
        this.o *= (int) (1.0f / f);
    }

    public final void n() {
        if (!this.V0 && !this.f1 && this.S0) {
            if (this.W0 <= 2) {
                this.W0 = 0;
            }
            this.J0 = false;
            this.T0 = false;
            if (!o()) {
                this.U0 = true;
            }
        }
        invalidateInternal();
    }

    public final boolean o() throws InterruptedException {
        boolean z;
        if (this.L0 != null || this.N0 != null || !canLoadFrames() || this.R0 || (!this.f1 && (!(z = this.S0) || (z && this.T0)))) {
            return false;
        }
        if (this.t1 && !this.z1) {
            return false;
        }
        if (!this.x0.isEmpty()) {
            this.y0.putAll(this.x0);
            this.x0.clear();
        }
        int[] iArr = this.Z;
        if (iArr != null) {
            this.w0 = iArr;
            this.Z = null;
        }
        this.L0 = this.A1;
        if (this.X0 && je.b()) {
            ki4.a(this.L0, this.Q0 != null);
        } else {
            O1.b(this.L0);
        }
        return true;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.a1 = true;
    }

    @Override // defpackage.jg9
    public void onFailed(Throwable th) {
        RLottie.getLogger().o(th);
        this.F1 = false;
        this.G1 = th;
        je.d(new hg9(this, 25, th));
    }

    @Override // defpackage.jg9
    public void onFinished(String str, File file, String str2) {
        getPaint().setFlags(2);
        this.H1 = file.getAbsolutePath();
        this.l1 = file;
        if (this.m1 && lottieCacheGenerateQueue == null) {
            createCacheGenQueue();
        }
        if (this.m1) {
            this.w1 = new rn0(file, this, new on0(), this.a, this.b, !this.X0);
            di9 di9Var = new di9(this);
            this.q1 = di9Var;
            di9Var.c = file.getAbsoluteFile();
            this.q1.getClass();
            this.h1 = create(file.getAbsolutePath(), null, this.a, this.b, this.c, this.m1, null, this.X0, 0);
            destroy(this.h1);
            this.h1 = 0L;
        } else {
            this.h1 = create(file.getAbsolutePath(), null, this.a, this.b, this.c, this.m1, null, this.X0, 0);
            if (this.h1 == 0) {
                file.delete();
            }
        }
        if (this.X0 && this.c[1] < 60) {
            this.X0 = false;
        }
        this.o = Math.max(this.X0 ? 33 : 16, (int) (1000.0f / this.c[1]));
        j();
        je.d(new pwb(this, 0));
    }

    public final void p(long j, long j2, boolean z, long j3) throws InterruptedException {
        int i;
        this.O0 = this.M0;
        this.M0 = this.N0;
        this.N0 = null;
        if (this.J0 || (this.G0 == 0 && this.F0 == 1)) {
            stop();
        }
        this.L0 = null;
        if (this.k1) {
            this.k1 = false;
        } else if (this.j1) {
            this.j1 = false;
        }
        this.T0 = true;
        this.P0 = false;
        if (RLottie.config.screenRefreshRate <= 60.0f) {
            this.I0 = j;
        } else {
            this.I0 = j - Math.min(16L, j2 - j3);
        }
        if (z && this.U0) {
            this.T0 = false;
            this.U0 = false;
        }
        Set set = this.J1;
        if (!set.isEmpty()) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((OnNextFrameRenderedListener) it.next()).onNextFrameRendered(this, this.W0);
                it.remove();
            }
        }
        if (isLastFrame() && ((i = this.F0) == 2 || i == 1 || i == 3 || this.J0)) {
            for (OnAllFramesRenderedListener onAllFramesRenderedListener : this.K1) {
                int i2 = this.F0;
                onAllFramesRenderedListener.onAllFramesRendered(this, i2 == 2 || i2 == 1 || i2 == 3);
            }
        }
        o();
    }

    public void post(Runnable runnable) throws InterruptedException {
        if (this.X0 && je.b()) {
            ki4.a(new k30(runnable, 4), this.Q0 != null);
        } else {
            O1.b(new k30(runnable, 5));
        }
    }

    @Override // defpackage.pn0
    public void prepareForGenerateCache() {
        File file;
        String string = ((File) this.q1.c).toString();
        di9 di9Var = this.q1;
        di9Var.getClass();
        int[] iArr = (int[]) di9Var.b;
        int i = di9Var.a;
        long jCreate = create(string, null, this.a, this.b, new int[3], false, iArr, false, i);
        this.B1 = jCreate;
        if (jCreate != 0 || (file = this.l1) == null) {
            return;
        }
        file.delete();
    }

    public void recycle(boolean z) throws InterruptedException, IOException {
        this.f1 = false;
        this.g1 = true;
        h();
        if (this.L0 != null || this.K0 != null || this.t1) {
            this.R0 = true;
            return;
        }
        l(z);
        rn0 rn0Var = this.w1;
        if (rn0Var != null) {
            RandomAccessFile randomAccessFile = rn0Var.u;
            if (randomAccessFile != null) {
                try {
                    randomAccessFile.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                rn0Var.u = null;
            }
            rn0Var.t = true;
            this.w1 = null;
        }
        m();
    }

    @Override // defpackage.pn0
    public void releaseForGenerateCache() {
        long j = this.B1;
        if (j != 0) {
            destroy(j);
            this.B1 = 0L;
        }
    }

    public void removeDrawableLoadListener(DrawableLoadListener drawableLoadListener) {
        this.I1.remove(drawableLoadListener);
    }

    public void removeOnAllFramesRenderedListener(OnAllFramesRenderedListener onAllFramesRenderedListener) {
        this.K1.remove(onAllFramesRenderedListener);
    }

    public void removeOnNextFrameRenderedListener(OnNextFrameRenderedListener onNextFrameRenderedListener) {
        this.J1.remove(onNextFrameRenderedListener);
    }

    public void removeParentView(ImageReceiver imageReceiver) throws InterruptedException {
        if (imageReceiver == null) {
            return;
        }
        this.E0.remove(imageReceiver);
        checkCacheCancel();
    }

    public void replaceColors(int[] iArr) {
        this.Z = iArr;
        n();
    }

    public void resetVibrationAfterRestart(boolean z) {
        this.A0 = z;
    }

    public boolean restart() {
        return restart(false);
    }

    public void setAllowDecodeSingleFrame(boolean z) throws InterruptedException {
        this.S0 = z;
        if (z) {
            o();
        }
    }

    public void setAllowDrawFramesWhileCacheGenerating(boolean z) {
        this.z1 = z;
    }

    public void setAllowVibration(boolean z) {
        this.B0 = z;
    }

    public void setAutoRepeat(int i) {
        if (this.F0 == 2 && i == 3 && this.W0 != 0) {
            return;
        }
        this.F0 = i;
    }

    public void setAutoRepeatCount(int i) {
        this.G0 = i;
    }

    public void setAutoRepeatTimeout(long j) {
    }

    public void setCurrentFrame(int i) throws InterruptedException {
        setCurrentFrame(i, true);
    }

    public void setCurrentParentView(View view) {
        this.D0 = view;
    }

    public boolean setCustomEndFrame(int i) {
        if (this.X == i || i > this.c[0]) {
            return false;
        }
        this.X = i;
        return true;
    }

    public void setGeneratingFrame(int i) {
        this.x1 = i;
    }

    public void setInvalidateOnProgressSet(boolean z) {
        this.i1 = z;
    }

    public void setLayerColor(String str, int i) {
        this.x0.put(str, Integer.valueOf(i));
        n();
    }

    public void setMasterParent(View view) {
        this.p1 = view;
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        this.n1 = runnable;
    }

    public void setOnFinishCallback(Runnable runnable, int i) {
        if (runnable != null) {
            this.C0 = new WeakReference(runnable);
        } else if (this.C0 != null) {
            this.C0 = null;
        }
    }

    public void setOnFrameReadyRunnable(Runnable runnable) {
        this.o1 = runnable;
    }

    public void setPlayInDirectionOfCustomEndFrame(boolean z) {
        this.Y = z;
    }

    public void setProgress(float f) throws InterruptedException {
        setProgress(f, true);
    }

    public void setProgressMs(long j) throws InterruptedException {
        setCurrentFrame((int) ((Math.max(0L, j) / this.o) % this.c[0]), true, true);
    }

    public void setVibrationPattern(HashMap<Integer, Integer> map) {
        this.z0 = map;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() throws InterruptedException {
        if (!RLottie.config.isEnabled || this.f1) {
            return;
        }
        if ((this.F0 < 2 || this.H0 == 0) && this.X != this.W0) {
            this.f1 = true;
            if (this.i1) {
                this.j1 = true;
                if (this.L0 != null) {
                    this.k1 = true;
                }
            }
            o();
            invalidateInternal();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        RLottie.getLogger().e("Stop url: " + getCurrentUrl() + " class: " + hashCode());
        this.f1 = false;
    }

    public void updateCurrentFrame(long j, boolean z) throws InterruptedException {
        int i;
        Integer num;
        if (j == 0) {
            j = System.currentTimeMillis();
        }
        long j2 = j;
        long j3 = j2 - this.I0;
        if (!z || this.X0) {
            float f = RLottie.config.screenRefreshRate;
            i = (f <= 60.0f || (z && f <= 80.0f)) ? this.o - 6 : this.o;
        } else {
            i = this.o - 16;
        }
        if (!this.f1) {
            if ((this.U0 || (this.S0 && j3 >= i)) && this.N0 != null) {
                p(j2, j3, true, i);
                return;
            }
            return;
        }
        if (this.M0 == null && this.N0 == null) {
            o();
            return;
        }
        if (this.N0 != null) {
            if (this.M0 == null || (j3 >= i && !this.skipFrameUpdate)) {
                HashMap map = this.z0;
                if (map != null && this.D0 != null && this.B0 && (num = (Integer) map.get(Integer.valueOf(this.W0 - 1))) != null) {
                    this.D0.performHapticFeedback(num.intValue() == 1 ? 0 : 3, 2);
                }
                p(j2, j3, false, i);
            }
        }
    }

    public RLottieDrawable(File file, int i, int i2, on0 on0Var, boolean z, int[] iArr, int i3) throws IOException {
        char c;
        int[] iArr2;
        int[] iArr3 = new int[3];
        this.c = iArr3;
        this.X = -1;
        this.x0 = new HashMap();
        this.y0 = new HashMap();
        this.A0 = false;
        this.B0 = true;
        this.E0 = new ArraySet();
        this.F0 = 1;
        this.G0 = -1;
        this.Y0 = 1.0f;
        this.Z0 = 1.0f;
        this.c1 = new RectF();
        this.d1 = new RectF[2];
        this.e1 = new Paint[2];
        this.r1 = new rwb(this, 0);
        this.s1 = new rwb(this, 1);
        this.u1 = new rwb(this, 2);
        this.v1 = new rwb(this, 3);
        this.A1 = new rwb(this, 4);
        this.srcRect = new Rect();
        this.C1 = -1;
        this.E1 = null;
        this.F1 = false;
        this.G1 = null;
        this.I1 = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        this.J1 = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        this.K1 = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        this.a = i;
        this.b = i2;
        this.X0 = z;
        this.H1 = file.getAbsolutePath();
        this.m1 = on0Var != null;
        getPaint().setFlags(2);
        this.l1 = file;
        if (this.m1 && lottieCacheGenerateQueue == null) {
            createCacheGenQueue();
        }
        if (this.m1) {
            di9 di9Var = new di9(this);
            this.q1 = di9Var;
            di9Var.c = file.getAbsoluteFile();
            di9 di9Var2 = this.q1;
            di9Var2.getClass();
            di9Var2.b = iArr;
            di9Var2.a = i3;
            k(file, iArr3);
            if (this.X0 && iArr3[1] < 60) {
                this.X0 = false;
            }
            this.w1 = new rn0(file, this, on0Var, i, i2, !z);
            c = 1;
            iArr2 = iArr3;
        } else {
            c = 1;
            iArr2 = iArr3;
            this.h1 = create(file.getAbsolutePath(), null, i, i2, iArr3, this.m1, iArr, this.X0, i3);
            if (this.h1 == 0) {
                RLottie.getLogger().e("RLottieDrawable nativePtr == 0 " + file.getAbsolutePath() + " remove file");
                file.delete();
            }
            if (this.X0 && iArr2[1] < 60) {
                this.X0 = false;
            }
        }
        this.o = Math.max(this.X0 ? 33 : 16, (int) (1000.0f / iArr2[c]));
        j();
    }

    public void draw(Canvas canvas, Paint paint) throws InterruptedException {
        drawInternal(canvas, paint, false, 0L, 0);
    }

    public boolean restart(boolean z) throws InterruptedException {
        if (!z && ((this.F0 < 2 || this.H0 == 0) && this.G0 < 0)) {
            return false;
        }
        this.H0 = 0;
        this.F0 = 2;
        start();
        return true;
    }

    public void setCurrentFrame(int i, boolean z) throws InterruptedException {
        setCurrentFrame(i, z, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0005 A[PHI: r0
  0x0005: PHI (r0v6 float) = (r0v0 float), (r0v1 float) binds: [B:3:0x0003, B:6:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setProgress(float r3, boolean r4) throws java.lang.InterruptedException {
        /*
            r2 = this;
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 >= 0) goto L7
        L5:
            r3 = r0
            goto Le
        L7:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto Le
            goto L5
        Le:
            int[] r0 = r2.c
            r1 = 0
            r0 = r0[r1]
            float r0 = (float) r0
            float r0 = r0 * r3
            int r3 = (int) r0
            r2.setCurrentFrame(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: one.me.rlottie.RLottieDrawable.setProgress(float, boolean):void");
    }

    public void setCurrentFrame(int i, boolean z, boolean z2) throws InterruptedException {
        if (i < 0 || i > this.c[0]) {
            return;
        }
        if (this.W0 != i || z2) {
            this.W0 = i;
            this.J0 = false;
            this.T0 = false;
            if (this.i1) {
                this.j1 = true;
                if (this.L0 != null) {
                    this.k1 = true;
                }
            }
            if ((!z || z2) && this.P0 && this.N0 != null) {
                this.O0 = this.N0;
                this.N0 = null;
                this.L0 = null;
                this.P0 = false;
            }
            if (!z && this.L0 == null) {
                this.Q0 = new CountDownLatch(1);
            }
            if (z2 && !this.f1) {
                this.f1 = true;
            }
            if (!o()) {
                this.U0 = true;
            } else if (!z) {
                try {
                    this.Q0.await();
                } catch (Exception e) {
                    RLottie.getLogger().o(e);
                }
                this.Q0 = null;
            }
            invalidateSelf();
        }
    }

    public RLottieDrawable(int i, String str, int i2, int i3) {
        this(i, str, i2, i3, true, (int[]) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x010d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public RLottieDrawable(int r10, java.lang.String r11, int r12, int r13, boolean r14, int[] r15) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: one.me.rlottie.RLottieDrawable.<init>(int, java.lang.String, int, int, boolean, int[]):void");
    }

    public RLottieDrawable(String str, String str2, int i, int i2, boolean z, int[] iArr) throws InterruptedException {
        int[] iArr2 = new int[3];
        this.c = iArr2;
        this.X = -1;
        this.x0 = new HashMap();
        this.y0 = new HashMap();
        this.A0 = false;
        this.B0 = true;
        this.E0 = new ArraySet();
        this.F0 = 1;
        this.G0 = -1;
        this.Y0 = 1.0f;
        this.Z0 = 1.0f;
        this.c1 = new RectF();
        this.d1 = new RectF[2];
        this.e1 = new Paint[2];
        this.r1 = new rwb(this, 0);
        this.s1 = new rwb(this, 1);
        this.u1 = new rwb(this, 2);
        this.v1 = new rwb(this, 3);
        this.A1 = new rwb(this, 4);
        this.srcRect = new Rect();
        this.C1 = -1;
        this.E1 = null;
        this.F1 = false;
        this.G1 = null;
        this.I1 = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        this.J1 = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        this.K1 = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        this.a = i;
        this.b = i2;
        this.H1 = str2;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        getPaint().setFlags(2);
        this.h1 = createWithJson(str, str2, iArr2, iArr);
        this.o = Math.max(16, (int) (1000.0f / iArr2[1]));
        if (z) {
            setAllowDecodeSingleFrame(true);
        }
        j();
    }
}
