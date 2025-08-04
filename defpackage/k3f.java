package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.view.Surface;
import androidx.work.WorkRequest;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Map;
import org.webrtc.EglBase;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public final class k3f {
    public ByteBuffer a;
    public MediaExtractor b;
    public xc9 c;
    public ud f;
    public kha g;
    public it4 h;
    public nxc i;
    public final Context o;
    public final g15 p;
    public final String q;
    public final String r;
    public final float s;
    public final float t;
    public final rjb u;
    public final boolean v;
    public final mod w;
    public long x;
    public long y;
    public int d = -1;
    public int e = -1;
    public boolean j = false;
    public boolean k = false;
    public boolean l = false;
    public boolean m = false;
    public boolean n = false;

    public k3f(Context context, g15 g15Var, String str, String str2, float f, float f2, rjb rjbVar, boolean z, mod modVar) {
        this.o = context;
        this.p = g15Var;
        this.q = str;
        this.r = str2;
        this.s = f;
        this.t = f2;
        this.u = rjbVar;
        this.v = z;
        this.w = modVar;
    }

    public static boolean a(Context context, g15 g15Var, String str, String str2, float f, float f2, rjb rjbVar, boolean z, mod modVar) {
        MediaCodec mediaCodec;
        MediaCodec mediaCodec2;
        kha khaVar;
        MediaCodec mediaCodec3;
        MediaCodec mediaCodec4;
        MediaCodec mediaCodec5;
        MediaCodec mediaCodec6;
        MediaCodec mediaCodec7;
        MediaCodec mediaCodec8;
        k3f k3fVar = new k3f(context, g15Var, str, str2, f, f2, rjbVar, z, modVar);
        udd.p("k3f", "Start convert with parameters: \nsrcUri: %s\ndstPath: %s\nstartPosition: %f\nendPosition: %f\nquality: %s\nmute: %s", str, str2, Float.valueOf(f), Float.valueOf(f2), rjbVar, Boolean.valueOf(z));
        try {
        } catch (Throwable th) {
            try {
                if (th instanceof InterruptedException) {
                    udd.s("k3f", "execute: interrupted", null);
                    throw th;
                }
                if ((th instanceof RuntimeException) && (th.getCause() instanceof InterruptedException)) {
                    udd.s("k3f", "execute: interrupted", null);
                    throw ((InterruptedException) th.getCause());
                }
                udd.s("k3f", "failed to convert video", th);
                ((r4a) k3fVar.p).c(new HandledException(th), true);
                it4 it4Var = k3fVar.h;
                if (it4Var != null && (mediaCodec4 = (MediaCodec) it4Var.a) != null) {
                    mediaCodec4.release();
                }
                ud udVar = k3fVar.f;
                if (udVar != null && (mediaCodec3 = (MediaCodec) udVar.c) != null) {
                    mediaCodec3.release();
                }
                MediaExtractor mediaExtractor = k3fVar.b;
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                }
                xc9 xc9Var = k3fVar.c;
                if (xc9Var != null) {
                    ((MediaMuxer) xc9Var.f).release();
                }
                nxc nxcVar = k3fVar.i;
                if (nxcVar != null && ((Surface) nxcVar.o) != null) {
                    nxcVar.U();
                }
                khaVar = k3fVar.g;
                if (khaVar == null || khaVar.b == null) {
                    return false;
                }
            } catch (Throwable th2) {
                it4 it4Var2 = k3fVar.h;
                if (it4Var2 != null && (mediaCodec2 = (MediaCodec) it4Var2.a) != null) {
                    mediaCodec2.release();
                }
                ud udVar2 = k3fVar.f;
                if (udVar2 != null && (mediaCodec = (MediaCodec) udVar2.c) != null) {
                    mediaCodec.release();
                }
                MediaExtractor mediaExtractor2 = k3fVar.b;
                if (mediaExtractor2 != null) {
                    mediaExtractor2.release();
                }
                xc9 xc9Var2 = k3fVar.c;
                if (xc9Var2 != null) {
                    ((MediaMuxer) xc9Var2.f).release();
                }
                nxc nxcVar2 = k3fVar.i;
                if (nxcVar2 != null && ((Surface) nxcVar2.o) != null) {
                    nxcVar2.U();
                }
                kha khaVar2 = k3fVar.g;
                if (khaVar2 != null && khaVar2.b != null) {
                    khaVar2.a();
                }
                throw th2;
            }
        }
        if (!k3fVar.b()) {
            udd.s("k3f", "execute: failed to init recorder", null);
            it4 it4Var3 = k3fVar.h;
            if (it4Var3 != null && (mediaCodec8 = (MediaCodec) it4Var3.a) != null) {
                mediaCodec8.release();
            }
            ud udVar3 = k3fVar.f;
            if (udVar3 != null && (mediaCodec7 = (MediaCodec) udVar3.c) != null) {
                mediaCodec7.release();
            }
            MediaExtractor mediaExtractor3 = k3fVar.b;
            if (mediaExtractor3 != null) {
                mediaExtractor3.release();
            }
            xc9 xc9Var3 = k3fVar.c;
            if (xc9Var3 != null) {
                ((MediaMuxer) xc9Var3.f).release();
            }
            nxc nxcVar3 = k3fVar.i;
            if (nxcVar3 != null && ((Surface) nxcVar3.o) != null) {
                nxcVar3.U();
            }
            khaVar = k3fVar.g;
            if (khaVar == null || khaVar.b == null) {
                return false;
            }
            khaVar.a();
            return false;
        }
        long j = k3fVar.x;
        if (j > 0) {
            k3fVar.b.seekTo(j, 0);
        } else {
            k3fVar.b.seekTo(0L, 0);
        }
        while (!k3fVar.l) {
            while (true) {
                if (k3fVar.j) {
                    break;
                }
                if (Thread.currentThread().isInterrupted()) {
                    throw new InterruptedException("conversion is interrupted");
                }
                int sampleTrackIndex = k3fVar.b.getSampleTrackIndex();
                if (sampleTrackIndex != -1 && (!k3fVar.n || !k3fVar.m)) {
                    if (sampleTrackIndex == k3fVar.d) {
                        ud udVar4 = k3fVar.f;
                        MediaExtractor mediaExtractor4 = k3fVar.b;
                        MediaCodec mediaCodec9 = (MediaCodec) udVar4.c;
                        int iDequeueInputBuffer = mediaCodec9.dequeueInputBuffer(WorkRequest.MIN_BACKOFF_MILLIS);
                        if (iDequeueInputBuffer >= 0) {
                            ((MediaCodec) udVar4.c).queueInputBuffer(iDequeueInputBuffer, 0, mediaExtractor4.readSampleData(mediaCodec9.getInputBuffer(iDequeueInputBuffer), 0), mediaExtractor4.getSampleTime(), 0);
                            mediaExtractor4.advance();
                        }
                    } else {
                        int i = k3fVar.e;
                        if (sampleTrackIndex != i || i == -1) {
                            k3fVar.b.advance();
                        } else {
                            if (z || k3fVar.b.getSampleTime() >= k3fVar.y) {
                                k3fVar.n = true;
                            } else if (k3fVar.b.getSampleTime() > k3fVar.x) {
                                k3fVar.a.rewind();
                                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                                bufferInfo.offset = 0;
                                bufferInfo.size = k3fVar.b.readSampleData(k3fVar.a, 0);
                                bufferInfo.presentationTimeUs = k3fVar.b.getSampleTime();
                                bufferInfo.flags = k3fVar.b.getSampleFlags();
                                bufferInfo.presentationTimeUs -= k3fVar.x;
                                xc9 xc9Var4 = k3fVar.c;
                                ByteBuffer byteBuffer = k3fVar.a;
                                if (xc9Var4.b()) {
                                    boolean z2 = xc9Var4.c;
                                    MediaMuxer mediaMuxer = (MediaMuxer) xc9Var4.f;
                                    if (!z2) {
                                        mediaMuxer.start();
                                        xc9Var4.c = true;
                                    }
                                    xc9Var4.a();
                                    mediaMuxer.writeSampleData(xc9Var4.b, byteBuffer, bufferInfo);
                                } else {
                                    ((ArrayList) xc9Var4.g).add(new wc9(xc9Var4.b, byteBuffer, bufferInfo));
                                }
                            }
                            k3fVar.b.advance();
                        }
                    }
                }
                k3fVar.j = true;
                k3fVar.b.release();
                ud udVar5 = k3fVar.f;
                int iDequeueInputBuffer2 = ((MediaCodec) udVar5.c).dequeueInputBuffer(WorkRequest.MIN_BACKOFF_MILLIS);
                if (iDequeueInputBuffer2 >= 0) {
                    ((MediaCodec) udVar5.c).queueInputBuffer(iDequeueInputBuffer2, 0, 0, 0L, 4);
                    udVar5.b = false;
                } else {
                    udVar5.b = true;
                }
            }
            if (!k3fVar.k) {
                k3fVar.f.m();
            }
            if (!k3fVar.l) {
                k3fVar.h.e();
            }
        }
        it4 it4Var4 = k3fVar.h;
        if (it4Var4 != null && (mediaCodec6 = (MediaCodec) it4Var4.a) != null) {
            mediaCodec6.release();
        }
        ud udVar6 = k3fVar.f;
        if (udVar6 != null && (mediaCodec5 = (MediaCodec) udVar6.c) != null) {
            mediaCodec5.release();
        }
        MediaExtractor mediaExtractor5 = k3fVar.b;
        if (mediaExtractor5 != null) {
            mediaExtractor5.release();
        }
        xc9 xc9Var5 = k3fVar.c;
        if (xc9Var5 != null) {
            ((MediaMuxer) xc9Var5.f).release();
        }
        nxc nxcVar4 = k3fVar.i;
        if (nxcVar4 != null && ((Surface) nxcVar4.o) != null) {
            nxcVar4.U();
        }
        kha khaVar3 = k3fVar.g;
        if (khaVar3 != null && khaVar3.b != null) {
            khaVar3.a();
        }
        udd.q("k3f", "Video convert successfully done");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.media.MediaCrypto, android.view.Surface, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v21 */
    public final boolean b() throws IOException {
        int i;
        boolean z;
        int integer;
        File parentFile;
        this.a = ByteBuffer.allocate(262144);
        MediaExtractor mediaExtractor = new MediaExtractor();
        this.b = mediaExtractor;
        ?? r7 = 0;
        mediaExtractor.setDataSource(this.o, Uri.parse(this.q), (Map<String, String>) null);
        String str = this.r;
        File file = new File(str);
        if (!file.exists() && (parentFile = file.getParentFile()) != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        xc9 xc9Var = new xc9();
        xc9Var.c = false;
        int i2 = -1;
        xc9Var.a = -1;
        xc9Var.b = -1;
        xc9Var.d = false;
        xc9Var.e = false;
        xc9Var.g = new ArrayList();
        xc9Var.f = new MediaMuxer(str, 0);
        this.c = xc9Var;
        int trackCount = this.b.getTrackCount();
        int i3 = 0;
        while (true) {
            if (i3 >= trackCount) {
                i = i2;
                break;
            }
            MediaFormat trackFormat = this.b.getTrackFormat(i3);
            String string = trackFormat.getString("mime");
            udd.q("k3f", string);
            udd.q("k3f", trackFormat.toString());
            this.b.selectTrack(i3);
            if (string.startsWith("video/")) {
                this.d = i3;
                float f = trackFormat.getLong("durationUs");
                this.x = (long) (this.s * f);
                this.y = (long) (f * this.t);
                rjb rjbVar = this.u;
                int i4 = rjbVar.b;
                int i5 = i4 - (i4 % 4);
                int i6 = rjbVar.c;
                int i7 = i6 - (i6 % 4);
                try {
                    integer = trackFormat.getInteger("frame-rate");
                } catch (Throwable unused) {
                    integer = 15;
                }
                int i8 = rjbVar.d;
                it4 it4Var = new it4();
                it4Var.b = this;
                MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", i5, i7);
                mediaFormatCreateVideoFormat.setInteger("frame-rate", integer);
                mediaFormatCreateVideoFormat.setInteger("bitrate", i8);
                mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
                mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 1);
                MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType("video/avc");
                it4Var.a = mediaCodecCreateEncoderByType;
                mediaCodecCreateEncoderByType.configure(mediaFormatCreateVideoFormat, (Surface) r7, (MediaCrypto) r7, 1);
                it4Var.c = mediaCodecCreateEncoderByType.createInputSurface();
                mediaCodecCreateEncoderByType.start();
                this.h = it4Var;
                nxc nxcVar = new nxc();
                nxcVar.a = EGL14.EGL_NO_DISPLAY;
                nxcVar.b = EGL14.EGL_NO_CONTEXT;
                nxcVar.c = EGL14.EGL_NO_SURFACE;
                Surface surface = (Surface) it4Var.c;
                surface.getClass();
                nxcVar.o = surface;
                EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
                nxcVar.a = eGLDisplayEglGetDisplay;
                if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
                    throw new RuntimeException("unable to get EGL14 display");
                }
                int[] iArr = new int[2];
                if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
                    nxcVar.a = r7;
                    throw new RuntimeException("unable to initialize EGL14");
                }
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                if (!EGL14.eglChooseConfig((EGLDisplay) nxcVar.a, new int[]{12324, 8, 12323, 8, 12322, 8, 12352, 4, EglBase.EGL_RECORDABLE_ANDROID, 1, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
                    throw new RuntimeException("unable to find RGB888+recordable ES2 EGL config");
                }
                nxcVar.b = EGL14.eglCreateContext((EGLDisplay) nxcVar.a, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
                nxc.p("eglCreateContext");
                if (((EGLContext) nxcVar.b) == null) {
                    throw new RuntimeException("null context");
                }
                nxcVar.c = EGL14.eglCreateWindowSurface((EGLDisplay) nxcVar.a, eGLConfigArr[0], (Surface) nxcVar.o, new int[]{12344}, 0);
                nxc.p("eglCreateWindowSurface");
                EGLSurface eGLSurface = (EGLSurface) nxcVar.c;
                if (eGLSurface == null) {
                    throw new RuntimeException("surface was null");
                }
                this.i = nxcVar;
                if (!EGL14.eglMakeCurrent((EGLDisplay) nxcVar.a, eGLSurface, eGLSurface, (EGLContext) nxcVar.b)) {
                    throw new RuntimeException("eglMakeCurrent failed");
                }
                this.g = new kha();
                this.f = new ud(string, trackFormat, this.g, this);
                this.c.d = true;
                z = false;
            } else {
                z = r7;
                if (string.startsWith("audio/")) {
                    this.e = i3;
                    if (this.v) {
                        this.c.e = false;
                        z = r7;
                    } else {
                        xc9 xc9Var2 = this.c;
                        xc9Var2.e = true;
                        xc9Var2.b = ((MediaMuxer) xc9Var2.f).addTrack(trackFormat);
                        z = r7;
                    }
                }
            }
            i = -1;
            if (this.e != -1 && this.d != -1) {
                break;
            }
            i3++;
            i2 = -1;
            r7 = z;
        }
        return this.d != i;
    }
}
