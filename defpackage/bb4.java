package defpackage;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class bb4 implements r4e, SurfaceTexture.OnFrameAvailableListener {
    public final AtomicBoolean X;
    public final float[] Y;
    public final float[] Z;
    public final vj4 a;
    public final HandlerThread b;
    public final vd6 c;
    public final Handler o;
    public final LinkedHashMap w0;
    public int x0;
    public boolean y0;
    public final ArrayList z0;

    public bb4(zq4 zq4Var) {
        Map mapEmptyMap = Collections.emptyMap();
        this.X = new AtomicBoolean(false);
        this.Y = new float[16];
        this.Z = new float[16];
        this.w0 = new LinkedHashMap();
        this.x0 = 0;
        this.y0 = false;
        this.z0 = new ArrayList();
        HandlerThread handlerThread = new HandlerThread("GL Thread");
        this.b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.o = handler;
        this.c = new vd6(handler);
        this.a = new vj4();
        try {
            try {
                hwf.f(new xz(this, zq4Var, mapEmptyMap, 5)).get();
            } catch (InterruptedException | ExecutionException e) {
                e = e;
                e = e instanceof ExecutionException ? e.getCause() : e;
                if (!(e instanceof RuntimeException)) {
                    throw new IllegalStateException("Failed to create DefaultSurfaceProcessor", e);
                }
                throw ((RuntimeException) e);
            }
        } catch (RuntimeException e2) {
            release();
            throw e2;
        }
    }

    @Override // defpackage.r4e
    public final void a(y4e y4eVar) {
        if (this.X.get()) {
            y4eVar.d();
        } else {
            e(new dr1(this, 25, y4eVar), new za4(y4eVar, 0));
        }
    }

    @Override // defpackage.r4e
    public final ch7 b(int i, int i2) {
        return ct0.A(hwf.f(new y34(i, i2, this)));
    }

    @Override // defpackage.r4e
    public final void c(q4e q4eVar) {
        if (this.X.get()) {
            q4eVar.close();
            return;
        }
        dr1 dr1Var = new dr1(this, 24, q4eVar);
        Objects.requireNonNull(q4eVar);
        e(dr1Var, new ds1(28, q4eVar));
    }

    public final void d() {
        if (this.y0 && this.x0 == 0) {
            LinkedHashMap linkedHashMap = this.w0;
            Iterator it = linkedHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((q4e) it.next()).close();
            }
            Iterator it2 = this.z0.iterator();
            while (it2.hasNext()) {
                ((b90) it2.next()).c.d(new Exception("Failed to snapshot: DefaultSurfaceProcessor is released."));
            }
            linkedHashMap.clear();
            this.a.q();
            this.b.quit();
        }
    }

    public final void e(Runnable runnable, Runnable runnable2) {
        try {
            this.c.execute(new g5(this, runnable2, runnable, 19));
        } catch (RejectedExecutionException unused) {
            runnable2.run();
        }
    }

    public final void f(Exception exc) {
        ArrayList arrayList = this.z0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((b90) it.next()).c.d(exc);
        }
        arrayList.clear();
    }

    public final Bitmap g(Size size, float[] fArr, int i) {
        float[] fArr2 = (float[]) fArr.clone();
        e07.G(fArr2, i);
        e07.H(fArr2);
        Size sizeG = hqe.g(size, i);
        vj4 vj4Var = this.a;
        vj4Var.getClass();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(sizeG.getHeight() * sizeG.getWidth() * 4);
        e07.j("ByteBuffer capacity is not equal to width * height * 4.", byteBufferAllocateDirect.capacity() == (sizeG.getHeight() * sizeG.getWidth()) * 4);
        e07.j("ByteBuffer is not direct.", byteBufferAllocateDirect.isDirect());
        int[] iArr = w36.a;
        int[] iArr2 = new int[1];
        GLES20.glGenTextures(1, iArr2, 0);
        w36.b("glGenTextures");
        int i2 = iArr2[0];
        GLES20.glActiveTexture(33985);
        w36.b("glActiveTexture");
        GLES20.glBindTexture(3553, i2);
        w36.b("glBindTexture");
        GLES20.glTexImage2D(3553, 0, 6407, sizeG.getWidth(), sizeG.getHeight(), 0, 6407, 5121, null);
        w36.b("glTexImage2D");
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        int[] iArr3 = new int[1];
        GLES20.glGenFramebuffers(1, iArr3, 0);
        w36.b("glGenFramebuffers");
        int i3 = iArr3[0];
        GLES20.glBindFramebuffer(36160, i3);
        w36.b("glBindFramebuffer");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i2, 0);
        w36.b("glFramebufferTexture2D");
        GLES20.glActiveTexture(33984);
        w36.b("glActiveTexture");
        GLES20.glBindTexture(36197, vj4Var.b);
        w36.b("glBindTexture");
        vj4Var.k = null;
        GLES20.glViewport(0, 0, sizeG.getWidth(), sizeG.getHeight());
        GLES20.glScissor(0, 0, sizeG.getWidth(), sizeG.getHeight());
        u36 u36Var = (u36) vj4Var.m;
        u36Var.getClass();
        if (u36Var instanceof v36) {
            GLES20.glUniformMatrix4fv(((v36) u36Var).f, 1, false, fArr2, 0);
            w36.b("glUniformMatrix4fv");
        }
        GLES20.glDrawArrays(5, 0, 4);
        w36.b("glDrawArrays");
        GLES20.glReadPixels(0, 0, sizeG.getWidth(), sizeG.getHeight(), 6408, 5121, byteBufferAllocateDirect);
        w36.b("glReadPixels");
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glDeleteTextures(1, new int[]{i2}, 0);
        w36.b("glDeleteTextures");
        GLES20.glDeleteFramebuffers(1, new int[]{i3}, 0);
        w36.b("glDeleteFramebuffers");
        int i4 = vj4Var.b;
        GLES20.glActiveTexture(33984);
        w36.b("glActiveTexture");
        GLES20.glBindTexture(36197, i4);
        w36.b("glBindTexture");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(sizeG.getWidth(), sizeG.getHeight(), Bitmap.Config.ARGB_8888);
        byteBufferAllocateDirect.rewind();
        ImageProcessingUtil.e(bitmapCreateBitmap, byteBufferAllocateDirect, sizeG.getWidth() * 4);
        return bitmapCreateBitmap;
    }

    public final void h(ese eseVar) throws IOException {
        ArrayList arrayList = this.z0;
        if (arrayList.isEmpty()) {
            return;
        }
        if (eseVar == null) {
            f(new Exception("Failed to snapshot: no JPEG Surface."));
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                Iterator it = arrayList.iterator();
                int i = -1;
                int i2 = -1;
                Bitmap bitmapG = null;
                byte[] byteArray = null;
                while (it.hasNext()) {
                    b90 b90Var = (b90) it.next();
                    int i3 = b90Var.b;
                    if (i != i3 || bitmapG == null) {
                        if (bitmapG != null) {
                            bitmapG.recycle();
                        }
                        bitmapG = g((Size) eseVar.b, (float[]) eseVar.c, i3);
                        i2 = -1;
                        i = i3;
                    }
                    int i4 = b90Var.a;
                    if (i2 != i4) {
                        byteArrayOutputStream.reset();
                        bitmapG.compress(Bitmap.CompressFormat.JPEG, i4, byteArrayOutputStream);
                        byteArray = byteArrayOutputStream.toByteArray();
                        i2 = i4;
                    }
                    Surface surface = (Surface) eseVar.a;
                    Objects.requireNonNull(byteArray);
                    ImageProcessingUtil.f(byteArray, surface);
                    b90Var.c.b(null);
                    it.remove();
                }
                byteArrayOutputStream.close();
            } finally {
            }
        } catch (IOException e) {
            f(e);
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) throws IOException {
        if (this.X.get()) {
            return;
        }
        surfaceTexture.updateTexImage();
        float[] fArr = this.Y;
        surfaceTexture.getTransformMatrix(fArr);
        ese eseVar = null;
        for (Map.Entry entry : this.w0.entrySet()) {
            Surface surface = (Surface) entry.getValue();
            q4e q4eVar = (q4e) entry.getKey();
            float[] fArr2 = this.Z;
            q4eVar.n(fArr2, fArr);
            int i = q4eVar.c;
            if (i == 34) {
                try {
                    this.a.t(surfaceTexture.getTimestamp(), fArr2, surface);
                } catch (RuntimeException unused) {
                }
            } else {
                e07.p("Unsupported format: " + i, i == 256);
                e07.p("Only one JPEG output is supported.", eseVar == null);
                eseVar = new ese(surface, q4eVar.o, (float[]) fArr2.clone());
            }
        }
        try {
            h(eseVar);
        } catch (RuntimeException e) {
            f(e);
        }
    }

    @Override // defpackage.r4e
    public final void release() {
        if (this.X.getAndSet(true)) {
            return;
        }
        e(new ds1(29, this), new lc(5));
    }
}
