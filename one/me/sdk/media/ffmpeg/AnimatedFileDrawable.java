package one.me.sdk.media.ffmpeg;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import defpackage.af;
import defpackage.bf;
import defpackage.gi4;
import defpackage.ii5;
import defpackage.je;
import defpackage.jg9;
import defpackage.ki4;
import defpackage.on0;
import defpackage.pn0;
import defpackage.rn0;
import defpackage.ze;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import one.me.rlottie.ImageReceiver;
import one.me.rlottie.RLottieDrawable;

/* loaded from: classes2.dex */
public class AnimatedFileDrawable extends BitmapDrawable implements Animatable, pn0, jg9 {
    public static final float[] M1 = new float[8];
    public static final ScheduledThreadPoolExecutor N1 = new ScheduledThreadPoolExecutor(8, new ThreadPoolExecutor.DiscardPolicy());
    public static final Rect rectTmp = new Rect();
    public int A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public boolean E0;
    public boolean F0;
    public ze F1;
    public File G0;
    public long G1;
    public final String H0;
    public Bitmap H1;
    public boolean I0;
    public long I1;
    public int J1;
    public int K1;
    public boolean L0;
    public boolean N0;
    public long O0;
    public int[] W0;
    public Runnable X;
    public Bitmap Y;
    public int Z;
    public long a;
    public boolean a1;
    public int b;
    public volatile boolean c1;
    public volatile boolean d1;
    public boolean e1;
    public gi4 f1;
    public float g1;
    public float h1;
    public final int i1;
    public boolean ignoreNoParent;
    public boolean isWebmSticker;
    public final int j1;
    public final boolean k1;
    public final on0 l1;
    public volatile long nativePtr;
    public View p1;
    public int repeatCount;
    public boolean s1;
    public boolean skipFrameUpdate;
    public boolean u1;
    public rn0 v1;
    public Bitmap w0;
    public ii5 w1;
    public int x0;
    public int y0;
    public boolean y1;
    public Bitmap z0;
    public bf z1;
    public int c = 50;
    public final int[] o = new int[6];
    public volatile long J0 = -1;
    public volatile long K0 = -1;
    public final Object M0 = new Object();
    public final RectF P0 = new RectF();
    public final BitmapShader[] Q0 = new BitmapShader[3];
    public final BitmapShader[] R0 = new BitmapShader[3];
    public final BitmapShader[] S0 = new BitmapShader[3];
    public final BitmapShader[] T0 = new BitmapShader[3];
    public final ArrayList U0 = new ArrayList();
    public final int[] V0 = new int[4];
    public final Path[] X0 = new Path[3];
    public float Y0 = 1.0f;
    public float Z0 = 1.0f;
    public final RectF b1 = new RectF();
    public float m1 = 1.0f;
    public final RectF[] n1 = new RectF[2];
    public final Paint[] o1 = new Paint[2];
    public final ArrayList q1 = new ArrayList();
    public final ArrayList r1 = new ArrayList();
    public boolean t1 = true;
    public final af x1 = new af(this, 0);
    public final af A1 = new af(this, 1);
    public final af B1 = new af(this, 2);
    public int C1 = 0;
    public final af D1 = new af(this, 3);
    public final ze E1 = new ze(this, 1);
    public final Set L1 = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));

    public interface OnNextFrameRenderedListener {
        void onNextFrameRendered(AnimatedFileDrawable animatedFileDrawable);
    }

    public AnimatedFileDrawable(File file, int i, int i2, on0 on0Var, String str) {
        setIsWebmSticker(true);
        this.i1 = i2;
        this.j1 = i;
        this.k1 = on0Var != null && i > 0 && i2 > 0;
        this.l1 = on0Var;
        this.H0 = str;
        if (file == null) {
            return;
        }
        d(file, on0Var);
    }

    public static void a(AnimatedFileDrawable animatedFileDrawable) {
        if (animatedFileDrawable.D1 == null && animatedFileDrawable.B0 && animatedFileDrawable.nativePtr != 0 && !animatedFileDrawable.y1) {
            destroyDecoder(animatedFileDrawable.nativePtr);
            animatedFileDrawable.nativePtr = 0L;
        }
        if (animatedFileDrawable.canLoadFrames()) {
            return;
        }
        Bitmap bitmap = animatedFileDrawable.Y;
        if (bitmap != null) {
            bitmap.recycle();
            animatedFileDrawable.Y = null;
        }
        Bitmap bitmap2 = animatedFileDrawable.z0;
        if (bitmap2 != null) {
            bitmap2.recycle();
            animatedFileDrawable.z0 = null;
        }
        gi4 gi4Var = animatedFileDrawable.f1;
        if (gi4Var != null) {
            gi4Var.a.getLooper().quit();
            animatedFileDrawable.f1 = null;
        }
        for (int i = 0; i < animatedFileDrawable.U0.size(); i++) {
            ((Bitmap) animatedFileDrawable.U0.get(i)).recycle();
        }
        animatedFileDrawable.U0.clear();
        animatedFileDrawable.invalidateInternal();
    }

    public static native long createDecoder(String str, int[] iArr);

    public static native void destroyDecoder(long j);

    public static native int getFrameAtTime(long j, long j2, Bitmap bitmap, int[] iArr, int i);

    public static native int getVideoFrame(long j, Bitmap bitmap, int[] iArr, int i, boolean z, float f, float f2, boolean z2);

    public static native void prepareToSeek(long j);

    public static native void seekToMs(long j, long j2, int[] iArr, boolean z);

    public static native void stopDecoder(long j);

    public void addOnNextFrameRenderedListener(OnNextFrameRenderedListener onNextFrameRenderedListener) {
        this.L1.add(onNextFrameRenderedListener);
    }

    public void addParent(ImageReceiver imageReceiver) {
        if (imageReceiver != null && !this.r1.contains(imageReceiver)) {
            this.r1.add(imageReceiver);
            if (this.c1) {
                e();
            }
        }
        checkCacheCancel();
    }

    public void addSecondParentView(View view) {
        if (view != null) {
            ArrayList arrayList = this.q1;
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
        }
    }

    public final void b(RectF rectF, Paint paint, Canvas canvas, float f, float f2) {
        canvas.translate(rectF.left, rectF.top);
        int i = this.o[2];
        if (i == 90) {
            canvas.rotate(90.0f);
            canvas.translate(0.0f, -rectF.width());
        } else if (i == 180) {
            canvas.rotate(180.0f);
            canvas.translate(-rectF.width(), -rectF.height());
        } else if (i == 270) {
            canvas.rotate(270.0f);
            canvas.translate(-rectF.height(), 0.0f);
        }
        canvas.scale(f, f2);
        canvas.drawBitmap(this.Y, 0.0f, 0.0f, paint);
    }

    public final void c() {
        Set set = this.L1;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((OnNextFrameRenderedListener) it.next()).onNextFrameRendered(this);
            it.remove();
        }
    }

    public boolean canLoadFrames() {
        return this.k1 ? this.v1 != null : (this.nativePtr == 0 && this.C0) ? false : true;
    }

    public void checkCacheCancel() {
        ze zeVar;
        if (this.v1 == null) {
            return;
        }
        boolean zIsEmpty = this.r1.isEmpty();
        if (zIsEmpty && this.F1 == null) {
            ze zeVar2 = new ze(this, 2);
            this.F1 = zeVar2;
            je.e(zeVar2, 600L);
        } else {
            if (zIsEmpty || (zeVar = this.F1) == null) {
                return;
            }
            je.a.removeCallbacks(zeVar);
            this.F1 = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0038, code lost:
    
        r3.close();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void checkCacheExist() throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r7.k1
            if (r0 == 0) goto L5f
            rn0 r7 = r7.v1
            if (r7 == 0) goto L5f
            boolean r0 = r7.r
            if (r0 == 0) goto Ld
            goto L5f
        Ld:
            r0 = 1
            r1 = 0
            java.lang.Object r2 = r7.h     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L58
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L58
            java.io.RandomAccessFile r3 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L41
            java.io.File r4 = r7.m     // Catch: java.lang.Throwable -> L41
            java.lang.String r5 = "r"
            r3.<init>(r4, r5)     // Catch: java.lang.Throwable -> L41
            boolean r1 = r3.readBoolean()     // Catch: java.lang.Throwable -> L35
            r7.s = r1     // Catch: java.lang.Throwable -> L35
            int r1 = r3.readInt()     // Catch: java.lang.Throwable -> L35
            long r4 = (long) r1     // Catch: java.lang.Throwable -> L35
            r3.seek(r4)     // Catch: java.lang.Throwable -> L35
            int r1 = r3.readInt()     // Catch: java.lang.Throwable -> L35
            if (r1 > 0) goto L37
            r1 = 0
            r7.s = r1     // Catch: java.lang.Throwable -> L35
            r7.q = r0     // Catch: java.lang.Throwable -> L35
            goto L37
        L35:
            r1 = move-exception
            goto L45
        L37:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L35
            r3.close()     // Catch: java.io.IOException -> L3c
            goto L5d
        L3c:
            r1 = move-exception
            r1.printStackTrace()
            goto L5d
        L41:
            r3 = move-exception
            r6 = r3
            r3 = r1
            r1 = r6
        L45:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L35
            throw r1     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L4a
        L47:
            r7 = move-exception
            r1 = r3
            goto L4d
        L4a:
            r1 = r3
            goto L58
        L4c:
            r7 = move-exception
        L4d:
            if (r1 == 0) goto L57
            r1.close()     // Catch: java.io.IOException -> L53
            goto L57
        L53:
            r0 = move-exception
            r0.printStackTrace()
        L57:
            throw r7
        L58:
            if (r1 == 0) goto L5d
            r1.close()     // Catch: java.io.IOException -> L3c
        L5d:
            r7.r = r0
        L5f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: one.me.sdk.media.ffmpeg.AnimatedFileDrawable.checkCacheExist():void");
    }

    public final void d(File file, on0 on0Var) {
        this.G0 = file;
        getPaint().setFlags(3);
        if (!this.k1) {
            this.nativePtr = createDecoder(file.getAbsolutePath(), this.o);
            this.e1 = this.nativePtr == 0 && (!this.isWebmSticker || this.C1 > 15);
            if (this.nativePtr != 0) {
                int[] iArr = this.o;
                if (iArr[0] > 3840 || iArr[1] > 3840) {
                    destroyDecoder(this.nativePtr);
                    this.nativePtr = 0L;
                }
            }
            g();
            this.C0 = true;
        }
        if (this.k1) {
            this.nativePtr = createDecoder(file.getAbsolutePath(), this.o);
            this.e1 = this.nativePtr == 0 && (!this.isWebmSticker || this.C1 > 15);
            if (this.nativePtr != 0) {
                int[] iArr2 = this.o;
                if (iArr2[0] > 3840 || iArr2[1] > 3840) {
                    destroyDecoder(this.nativePtr);
                    this.nativePtr = 0L;
                    return;
                }
            }
            this.v1 = new rn0(file, this, on0Var, this.j1, this.i1, !this.u1);
        }
    }

    public boolean decoderFailed() {
        return this.C0 && this.e1;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        drawInternal(canvas, false, System.currentTimeMillis(), 0);
    }

    public void drawFrame(Canvas canvas, int i) {
        if (this.nativePtr == 0) {
            return;
        }
        for (int i2 = 0; i2 < i; i2++) {
            getNextFrame(true);
        }
        Bitmap backgroundBitmap = getBackgroundBitmap();
        if (backgroundBitmap == null) {
            backgroundBitmap = getNextFrame(true);
        }
        Rect rect = rectTmp;
        rect.set(0, 0, backgroundBitmap.getWidth(), backgroundBitmap.getHeight());
        canvas.drawBitmap(getBackgroundBitmap(), rect, getBounds(), getPaint());
    }

    public void drawInBackground(Canvas canvas, float f, float f2, float f3, float f4, int i, ColorFilter colorFilter, int i2) {
        RectF[] rectFArr = this.n1;
        RectF rectF = rectFArr[i2];
        Paint[] paintArr = this.o1;
        if (rectF == null) {
            rectFArr[i2] = new RectF();
            paintArr[i2] = new Paint();
            paintArr[i2].setFilterBitmap(true);
        }
        paintArr[i2].setAlpha(i);
        paintArr[i2].setColorFilter(colorFilter);
        rectFArr[i2].set(f, f2, f3 + f, f4 + f2);
        drawInternal(canvas, true, 0L, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f5 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void drawInternal(android.graphics.Canvas r11, boolean r12, long r13, int r15) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: one.me.sdk.media.ffmpeg.AnimatedFileDrawable.drawInternal(android.graphics.Canvas, boolean, long, int):void");
    }

    public final void e() {
        f(true, false);
    }

    public final void f(boolean z, boolean z2) throws InterruptedException {
        Runnable runnable;
        Runnable runnable2;
        if ((this.X == null || z2) && this.w0 == null && canLoadFrames() && !this.B0) {
            if (!this.c1) {
                boolean z3 = this.D0;
                if (!z3) {
                    return;
                }
                if (z3 && this.E0) {
                    return;
                }
            }
            if ((this.r1.size() != 0 || this.ignoreNoParent) && !this.y1) {
                long jMin = 0;
                if (z && this.O0 != 0) {
                    long j = this.c;
                    jMin = Math.min(j, Math.max(0L, j - (System.currentTimeMillis() - this.O0)));
                }
                if (!this.s1) {
                    if (this.f1 == null) {
                        this.f1 = new gi4("decodeQueue" + this);
                    }
                    if (z2 && (runnable = this.X) != null) {
                        this.f1.a(runnable);
                    }
                    gi4 gi4Var = this.f1;
                    af afVar = this.D1;
                    this.X = afVar;
                    gi4Var.c(afVar, jMin);
                    return;
                }
                if (this.u1) {
                    af afVar2 = this.D1;
                    this.X = afVar2;
                    ki4.a(afVar2, false);
                    return;
                }
                if (z2 && (runnable2 = this.X) != null) {
                    N1.remove(runnable2);
                }
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = N1;
                af afVar3 = this.D1;
                this.X = afVar3;
                scheduledThreadPoolExecutor.schedule(afVar3, jMin, TimeUnit.MILLISECONDS);
            }
        }
    }

    public final void finalize() throws Throwable {
        try {
            this.q1.clear();
            recycle();
        } finally {
            super.finalize();
        }
    }

    public final void g() {
        int i;
        int i2;
        int[] iArr;
        int i3;
        int i4;
        if (this.isWebmSticker || (i = this.i1) <= 0 || (i2 = this.j1) <= 0 || (i3 = (iArr = this.o)[0]) <= 0 || (i4 = iArr[1]) <= 0) {
            this.m1 = 1.0f;
            return;
        }
        float fMax = Math.max(i2 / i3, i / i4);
        this.m1 = fMax;
        if (fMax <= 0.0f || fMax > 0.7d) {
            this.m1 = 1.0f;
        }
    }

    public Bitmap getAnimatedBitmap() {
        Bitmap bitmap = this.Y;
        if (bitmap != null) {
            return bitmap;
        }
        Bitmap bitmap2 = this.w0;
        if (bitmap2 != null) {
            return bitmap2;
        }
        return null;
    }

    public Bitmap getBackgroundBitmap() {
        return this.z0;
    }

    public float getCurrentProgress() {
        float f;
        int i;
        if (this.o[4] == 0) {
            return 0.0f;
        }
        if (this.K0 >= 0) {
            f = this.K0;
            i = this.o[4];
        } else {
            int[] iArr = this.o;
            f = iArr[3];
            i = iArr[4];
        }
        return f / i;
    }

    public int getCurrentProgressMs() {
        if (this.K0 >= 0) {
            return (int) this.K0;
        }
        int i = this.x0;
        return i != 0 ? i : this.Z;
    }

    public int getDurationMs() {
        return this.o[4];
    }

    public File getFilePath() {
        return this.G0;
    }

    public Bitmap getFirstFrame(Bitmap bitmap) {
        int i = this.j1;
        Bitmap bitmapCreateBitmap = bitmap == null ? Bitmap.createBitmap(i, this.i1, Bitmap.Config.ARGB_8888) : bitmap;
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        String absolutePath = this.G0.getAbsolutePath();
        int[] iArr = this.o;
        long jCreateDecoder = createDecoder(absolutePath, iArr);
        if (jCreateDecoder == 0) {
            return bitmapCreateBitmap;
        }
        if (this.H1 == null) {
            this.H1 = Bitmap.createBitmap(Math.max(1, iArr[0]), Math.max(1, iArr[1]), Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap2 = this.H1;
        getVideoFrame(jCreateDecoder, bitmap2, this.o, bitmap2.getRowBytes(), false, this.g1, this.h1, true);
        destroyDecoder(jCreateDecoder);
        bitmapCreateBitmap.eraseColor(0);
        canvas.save();
        float width = i / this.H1.getWidth();
        canvas.scale(width, width);
        canvas.drawBitmap(this.H1, 0.0f, 0.0f, (Paint) null);
        canvas.restore();
        return bitmapCreateBitmap;
    }

    public int getFps() {
        return this.o[5];
    }

    public Bitmap getFrameAtTime(long j) {
        return getFrameAtTime(j, false);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        int i = 0;
        if (this.C0) {
            int[] iArr = this.o;
            int i2 = iArr[2];
            i = (i2 == 90 || i2 == 270) ? iArr[0] : iArr[1];
        }
        return i == 0 ? je.a(100.0f) : (int) (i * this.m1);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        int i = 0;
        if (this.C0) {
            int[] iArr = this.o;
            int i2 = iArr[2];
            i = (i2 == 90 || i2 == 270) ? iArr[1] : iArr[0];
        }
        return i == 0 ? je.a(100.0f) : (int) (i * this.m1);
    }

    public long getLastFrameTimestamp() {
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        int i = 0;
        if (this.C0) {
            int[] iArr = this.o;
            int i2 = iArr[2];
            i = (i2 == 90 || i2 == 270) ? iArr[0] : iArr[1];
        }
        return i == 0 ? je.a(100.0f) : i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        int i = 0;
        if (this.C0) {
            int[] iArr = this.o;
            int i2 = iArr[2];
            i = (i2 == 90 || i2 == 270) ? iArr[1] : iArr[0];
        }
        return i == 0 ? je.a(100.0f) : i;
    }

    public Bitmap getNextFrame(boolean z) {
        if (this.nativePtr == 0) {
            return this.z0;
        }
        if (this.z0 == null) {
            if (this.U0.isEmpty()) {
                float f = this.o[0];
                float f2 = this.m1;
                this.z0 = Bitmap.createBitmap((int) (f * f2), (int) (r0[1] * f2), Bitmap.Config.ARGB_8888);
            } else {
                this.z0 = (Bitmap) this.U0.remove(0);
            }
        }
        long j = this.nativePtr;
        Bitmap bitmap = this.z0;
        getVideoFrame(j, bitmap, this.o, bitmap.getRowBytes(), false, this.g1, this.h1, z);
        return this.z0;
    }

    public Bitmap getNextRenderingBitmap() {
        return this.w0;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    public int getOrientation() {
        return this.o[2];
    }

    public int getProgressMs() {
        return this.o[3];
    }

    public Bitmap getRenderingBitmap() {
        return this.Y;
    }

    public int getRenderingHeight() {
        return this.i1;
    }

    public int getRenderingWidth() {
        return this.j1;
    }

    public long getStartTime() {
        return (long) (this.g1 * 1000.0f);
    }

    public boolean hasBitmap() {
        return canLoadFrames() && !(this.Y == null && this.w0 == null);
    }

    public void invalidateInternal() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.r1;
            if (i >= arrayList.size()) {
                return;
            }
            ((ImageReceiver) arrayList.get(i)).invalidate();
            i++;
        }
    }

    public boolean isRecycled() {
        return this.d1 || this.C1 >= 15;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.c1;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.a1 = true;
    }

    @Override // defpackage.jg9
    public void onFailed(Throwable th) {
        WebmConfig.getLogger().j("Fail load webm by url: " + this.H0, th);
    }

    @Override // defpackage.jg9
    public void onFinished(String str, File file, String str2) {
        WebmConfig.getLogger().e("Success load webm by url: " + str);
        d(file, this.l1);
        je.d(new ze(this, 0));
    }

    @Override // defpackage.pn0
    public void prepareForGenerateCache() {
        this.I1 = createDecoder(this.G0.getAbsolutePath(), this.o);
    }

    public void recycle() throws InterruptedException {
        if (!this.q1.isEmpty()) {
            this.I0 = true;
            return;
        }
        this.c1 = false;
        this.d1 = true;
        if (this.z1 != null) {
            rn0.c();
            RLottieDrawable.lottieCacheGenerateQueue.a(this.z1);
            this.z1 = null;
        }
        if (this.X == null) {
            if (this.nativePtr != 0) {
                destroyDecoder(this.nativePtr);
                this.nativePtr = 0L;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.Y);
            arrayList.add(this.w0);
            arrayList.add(this.z0);
            arrayList.addAll(this.U0);
            this.U0.clear();
            this.Y = null;
            this.w0 = null;
            this.z0 = null;
            gi4 gi4Var = this.f1;
            if (gi4Var != null) {
                gi4Var.a.getLooper().quit();
                this.f1 = null;
            }
            getPaint().setShader(null);
            je.c(arrayList);
        } else {
            this.B0 = true;
        }
        invalidateInternal();
    }

    @Override // defpackage.pn0
    public void releaseForGenerateCache() {
        long j = this.I1;
        if (j != 0) {
            destroyDecoder(j);
        }
    }

    public void removeOnNextFrameRenderedListener(OnNextFrameRenderedListener onNextFrameRenderedListener) {
        this.L1.remove(onNextFrameRenderedListener);
    }

    public void removeParent(ImageReceiver imageReceiver) {
        ArrayList arrayList = this.r1;
        arrayList.remove(imageReceiver);
        if (arrayList.isEmpty()) {
            this.repeatCount = 0;
        }
        checkCacheCancel();
    }

    public void removeSecondParentView(View view) throws InterruptedException {
        ArrayList arrayList = this.q1;
        arrayList.remove(view);
        if (arrayList.isEmpty()) {
            if (this.I0) {
                recycle();
                return;
            }
            int[] iArr = this.W0;
            if (iArr != null) {
                setRoundRadius(iArr);
            }
        }
    }

    public void replaceAnimatedBitmap(Bitmap bitmap) {
        Bitmap bitmap2 = this.Y;
        ArrayList arrayList = this.U0;
        if (bitmap2 != null) {
            arrayList.add(bitmap2);
        }
        Bitmap bitmap3 = this.w0;
        if (bitmap3 != null) {
            arrayList.add(bitmap3);
        }
        this.Y = bitmap;
        this.w0 = null;
    }

    public void resetStream(boolean z) {
        if (this.nativePtr != 0) {
            if (z) {
                stopDecoder(this.nativePtr);
            } else {
                prepareToSeek(this.nativePtr);
            }
        }
    }

    public void seekTo(long j, boolean z) {
        seekTo(j, z, false);
    }

    public void seekToSync(long j) {
        if (this.nativePtr == 0) {
            return;
        }
        seekToMs(this.nativePtr, j, this.o, true);
    }

    public void setActualDrawRect(float f, float f2, float f3, float f4) {
        float f5 = f4 + f2;
        float f6 = f3 + f;
        RectF rectF = this.P0;
        if (rectF.left == f && rectF.top == f2 && rectF.right == f6 && rectF.bottom == f5) {
            return;
        }
        rectF.set(f, f2, f6, f5);
        this.t1 = true;
    }

    public void setAllowDecodeSingleFrame(boolean z) {
        this.D0 = z;
        if (z) {
            e();
        }
    }

    public void setInvalidateParentViewWithSecond(boolean z) {
        this.N0 = z;
    }

    public void setIsWebmSticker(boolean z) {
        this.isWebmSticker = z;
        if (z) {
            this.s1 = true;
        }
    }

    public void setLimitFps(boolean z) {
        this.u1 = z;
    }

    public void setParentView(View view) {
        if (this.p1 != null) {
            return;
        }
        this.p1 = view;
    }

    public void setRoundRadius(int[] iArr) {
        boolean zIsEmpty = this.q1.isEmpty();
        int[] iArr2 = this.V0;
        if (!zIsEmpty) {
            if (this.W0 == null) {
                this.W0 = new int[4];
            }
            int[] iArr3 = this.W0;
            System.arraycopy(iArr2, 0, iArr3, 0, iArr3.length);
        }
        for (int i = 0; i < 4; i++) {
            if (!this.t1 && iArr[i] != iArr2[i]) {
                this.t1 = true;
            }
            iArr2[i] = iArr[i];
        }
    }

    public void setStartEndTime(long j, long j2) {
        this.g1 = j / 1000.0f;
        this.h1 = j2 / 1000.0f;
        if (j < 0 || getCurrentProgressMs() >= j) {
            return;
        }
        seekTo(j, true);
    }

    public void setUseSharedQueue(boolean z) {
        if (this.isWebmSticker) {
            return;
        }
        this.s1 = z;
    }

    public void skipNextFrame(boolean z) {
        if (this.nativePtr == 0) {
            return;
        }
        getVideoFrame(this.nativePtr, null, this.o, 0, false, this.g1, this.h1, z);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.c1) {
            return;
        }
        if (!this.r1.isEmpty() || this.ignoreNoParent) {
            this.c1 = true;
            e();
            je.d(this.E1);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.c1 = false;
    }

    public void updateCurrentFrame(long j, boolean z) {
        if (!this.c1) {
            if (this.c1 || !this.D0 || Math.abs(j - this.a) < this.c || this.w0 == null) {
                return;
            }
            this.U0.add(this.Y);
            this.Y = this.w0;
            this.Z = this.x0;
            for (int i = 0; i < this.T0.length; i++) {
                BitmapShader[] bitmapShaderArr = this.Q0;
                BitmapShader[] bitmapShaderArr2 = this.R0;
                bitmapShaderArr[i] = bitmapShaderArr2[i];
                BitmapShader[] bitmapShaderArr3 = this.S0;
                bitmapShaderArr2[i] = bitmapShaderArr3[i];
                bitmapShaderArr3[i] = null;
            }
            this.x0 = this.y0;
            this.w0 = null;
            this.y0 = 0;
            this.a = j;
            c();
            e();
            return;
        }
        Bitmap bitmap = this.Y;
        if (bitmap == null && this.w0 == null) {
            e();
            return;
        }
        if (this.w0 == null || (bitmap != null && (Math.abs(j - this.a) < this.c || this.skipFrameUpdate || this.K0 >= 0))) {
            invalidateInternal();
            return;
        }
        this.U0.add(this.Y);
        this.Y = this.w0;
        this.Z = this.x0;
        for (int i2 = 0; i2 < this.T0.length; i2++) {
            BitmapShader[] bitmapShaderArr4 = this.Q0;
            BitmapShader[] bitmapShaderArr5 = this.R0;
            bitmapShaderArr4[i2] = bitmapShaderArr5[i2];
            BitmapShader[] bitmapShaderArr6 = this.S0;
            bitmapShaderArr5[i2] = bitmapShaderArr6[i2];
            bitmapShaderArr6[i2] = null;
        }
        this.x0 = this.y0;
        this.w0 = null;
        this.y0 = 0;
        this.a = j;
        c();
        e();
    }

    public Bitmap getFrameAtTime(long j, boolean z) {
        if (!this.C0 || this.nativePtr == 0) {
            return null;
        }
        if (!z) {
            seekToMs(this.nativePtr, j, this.o, z);
        }
        int[] iArr = this.o;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr[0], iArr[1], Bitmap.Config.ARGB_8888);
        if ((z ? getFrameAtTime(this.nativePtr, j, bitmapCreateBitmap, this.o, bitmapCreateBitmap.getRowBytes()) : getVideoFrame(this.nativePtr, bitmapCreateBitmap, this.o, bitmapCreateBitmap.getRowBytes(), true, 0.0f, 0.0f, true)) != 0) {
            return bitmapCreateBitmap;
        }
        return null;
    }

    public void seekTo(long j, boolean z, boolean z2) {
        synchronized (this.M0) {
            try {
                this.J0 = j;
                this.K0 = j;
                if (this.nativePtr != 0) {
                    prepareToSeek(this.nativePtr);
                }
                if (z2 && this.D0) {
                    this.E0 = false;
                    if (this.X == null) {
                        f(false, true);
                    } else {
                        this.F0 = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.pn0
    public int getNextFrame(Bitmap bitmap) {
        int i;
        if (this.I1 == 0) {
            return -1;
        }
        Canvas canvas = new Canvas(bitmap);
        Bitmap bitmap2 = this.H1;
        int[] iArr = this.o;
        if (bitmap2 == null) {
            this.H1 = Bitmap.createBitmap(iArr[0], iArr[1], Bitmap.Config.ARGB_8888);
        }
        long j = this.I1;
        Bitmap bitmap3 = this.H1;
        getVideoFrame(j, bitmap3, this.o, bitmap3.getRowBytes(), false, this.g1, this.h1, true);
        long j2 = this.G1;
        if (j2 != 0 && ((i = iArr[3]) == 0 || j2 > i)) {
            return 0;
        }
        int i2 = this.K1;
        int i3 = iArr[3];
        if (i2 == i3) {
            int i4 = this.J1 + 1;
            this.J1 = i4;
            if (i4 > 5) {
                return 0;
            }
        }
        this.K1 = i3;
        bitmap.eraseColor(0);
        canvas.save();
        float width = this.j1 / this.H1.getWidth();
        canvas.scale(width, width);
        canvas.drawBitmap(this.H1, 0.0f, 0.0f, (Paint) null);
        canvas.restore();
        this.G1 = iArr[3];
        return 1;
    }
}
