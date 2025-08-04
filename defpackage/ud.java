package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.hardware.camera2.CameraCharacteristics;
import android.media.Image;
import android.media.ImageReader;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Surface;
import androidx.work.WorkRequest;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import org.webrtc.IceCandidate;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class ud implements nr6, h28, h36, zhd, i36, n8c {
    public final /* synthetic */ int a;
    public boolean b;
    public Object c;
    public Object o;

    public ud() {
        this.a = 20;
        this.o = new Object();
    }

    public static boolean i(zq4 zq4Var, zq4 zq4Var2) {
        e07.p("Fully specified range is not actually fully specified.", zq4Var2.b());
        int i = zq4Var.a;
        int i2 = zq4Var2.a;
        if (i == 2 && i2 == 1) {
            return false;
        }
        if (i != 2 && i != 0 && i != i2) {
            return false;
        }
        int i3 = zq4Var.b;
        return i3 == 0 || i3 == zq4Var2.b;
    }

    public static boolean k(zq4 zq4Var, zq4 zq4Var2, HashSet hashSet) {
        if (hashSet.contains(zq4Var2)) {
            return i(zq4Var, zq4Var2);
        }
        zq4Var.toString();
        zq4Var2.toString();
        return false;
    }

    public static zq4 q(zq4 zq4Var, LinkedHashSet linkedHashSet, HashSet hashSet) {
        if (zq4Var.a == 1) {
            return null;
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            zq4 zq4Var2 = (zq4) it.next();
            e07.o(zq4Var2, "Fully specified DynamicRange cannot be null.");
            e07.p("Fully specified DynamicRange must have fully defined encoding.", zq4Var2.b());
            if (zq4Var2.a != 1 && k(zq4Var, zq4Var2, hashSet)) {
                return zq4Var2;
            }
        }
        return null;
    }

    private final void r(Throwable th) {
    }

    public static void w(HashSet hashSet, zq4 zq4Var, mod modVar) {
        e07.p("Cannot update already-empty constraints.", !hashSet.isEmpty());
        Set setC = ((dr4) modVar.b).c(zq4Var);
        if (setC.isEmpty()) {
            return;
        }
        HashSet hashSet2 = new HashSet(hashSet);
        hashSet.retainAll(setC);
        if (hashSet.isEmpty()) {
            throw new IllegalArgumentException("Constraints of dynamic range cannot be combined with existing constraints.\nDynamic range:\n  " + zq4Var + "\nConstraints:\n  " + TextUtils.join("\n  ", setC) + "\nExisting constraints:\n  " + TextUtils.join("\n  ", hashSet2));
        }
    }

    @Override // defpackage.h36
    public void a(Object obj) {
        int i;
        switch (this.a) {
            case 5:
                Bitmap bitmap = (Bitmap) obj;
                if (!this.b) {
                    un9 un9Var = (un9) this.c;
                    un9Var.k(bitmap);
                    og0 og0Var = new og0(un9Var.b());
                    ph0 ph0Var = (ph0) this.o;
                    ue ueVar = (ue) ph0Var.c;
                    ((y44) ueVar.g).execute(new nx4(ueVar, ph0Var.b, (kc8) ph0Var.o, og0Var, 2));
                    break;
                }
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                cd8 cd8Var = (cd8) this.o;
                cd8Var.getClass();
                am7.B(cd8Var.s, (jc8) obj);
                oze.I(cd8Var.s);
                if (this.b) {
                    cd8Var.p((ic8) this.c);
                    break;
                }
                break;
            case 13:
                jc8 jc8Var = (jc8) obj;
                cd8 cd8Var2 = ((md8) this.o).f;
                Handler handler = cd8Var2.l;
                boolean z = this.b;
                ic8 ic8Var = (ic8) this.c;
                oze.W(handler, new zo5(cd8Var2, ic8Var, new se5(3, this, jc8Var, ic8Var, z), 19));
                break;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                if (!this.b) {
                    ((zhd) this.c).a(obj);
                    break;
                }
                break;
            default:
                h2f h2fVar = (h2f) this.o;
                if (((ch7) this.c) == h2fVar.t && (i = h2fVar.v) != 3) {
                    int i2 = this.b ? 1 : 2;
                    if (i2 != i) {
                        h2fVar.v = i2;
                        h2fVar.L().b(i2);
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b5 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:11:0x0024, B:13:0x002f, B:14:0x0034, B:18:0x003a, B:20:0x0046, B:23:0x004d, B:25:0x0050, B:28:0x005e, B:31:0x0064, B:33:0x006e, B:36:0x00dd, B:34:0x00b5, B:35:0x00d8), top: B:45:0x0024 }] */
    @Override // defpackage.n8c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void accept(java.lang.Object r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ud.accept(java.lang.Object, java.lang.Object):void");
    }

    @Override // defpackage.nr6
    public lr6 c() {
        Image imageAcquireLatestImage;
        synchronized (this.o) {
            try {
                imageAcquireLatestImage = ((ImageReader) this.c).acquireLatestImage();
            } catch (RuntimeException e) {
                if (!"ImageReaderContext is not initialized".equals(e.getMessage())) {
                    throw e;
                }
                imageAcquireLatestImage = null;
            }
            if (imageAcquireLatestImage == null) {
                return null;
            }
            return new sd(imageAcquireLatestImage);
        }
    }

    @Override // defpackage.nr6
    public void close() {
        synchronized (this.o) {
            ((ImageReader) this.c).close();
        }
    }

    @Override // defpackage.zhd
    public void d(xi4 xi4Var) {
        zhd zhdVar = (zhd) this.c;
        try {
            ((of3) this.o).accept(xi4Var);
            zhdVar.d(xi4Var);
        } catch (Throwable th) {
            ek8.a0(th);
            this.b = true;
            xi4Var.f();
            cw4.c(th, zhdVar);
        }
    }

    @Override // defpackage.h36
    public void e(Throwable th) {
        switch (this.a) {
            case 5:
                if (!this.b) {
                    ez3.j0("Failed to load bitmap: " + th.getMessage());
                    break;
                }
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                if (th instanceof UnsupportedOperationException) {
                    ez3.k0("UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    ez3.B("Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                cd8 cd8Var = (cd8) this.o;
                oze.I(cd8Var.s);
                if (this.b) {
                    cd8Var.p((ic8) this.c);
                    break;
                }
                break;
            case 13:
                break;
            default:
                boolean z = th instanceof CancellationException;
                break;
        }
    }

    @Override // defpackage.nr6
    public int f() {
        int imageFormat;
        synchronized (this.o) {
            imageFormat = ((ImageReader) this.c).getImageFormat();
        }
        return imageFormat;
    }

    public void g(ke1 ke1Var, zla zlaVar) {
        ((xwb) this.o).log("IceCandidatesHandler", "handle, participant=" + ke1Var + ", client=" + zlaVar);
        if (!this.b || !ke1Var.b() || zlaVar == null || !zlaVar.p1) {
            ((xwb) this.o).log("IceCandidatesHandler", "Cant apply ice candidates, isIceApplyPermitted=" + this.b + ", " + ke1Var + ", client=" + zlaVar);
            return;
        }
        ((xwb) this.o).log("IceCandidatesHandler", zlaVar + " is iceable for " + ke1Var);
        Map map = (Map) ((HashMap) this.c).get(ke1Var);
        if (map != null) {
            if (Objects.equals(ke1Var.j, ke1.r)) {
                ((xwb) this.o).log("IceCandidatesHandler", "push all ice candidates to " + zlaVar);
                for (Map.Entry entry : map.entrySet()) {
                    Iterator it = ((List) ((wia) entry.getValue()).a).iterator();
                    while (it.hasNext()) {
                        zlaVar.r((IceCandidate) it.next());
                    }
                    if (!((List) ((wia) entry.getValue()).b).isEmpty()) {
                        zlaVar.H((IceCandidate[]) ((List) ((wia) entry.getValue()).b).toArray(new IceCandidate[((List) ((wia) entry.getValue()).b).size()]));
                    }
                }
            } else {
                wia wiaVar = (wia) map.get(ke1Var.j);
                if (wiaVar != null) {
                    Iterator it2 = ((List) wiaVar.a).iterator();
                    while (it2.hasNext()) {
                        zlaVar.r((IceCandidate) it2.next());
                    }
                    if (!((List) wiaVar.b).isEmpty()) {
                        List list = (List) wiaVar.b;
                        zlaVar.H((IceCandidate[]) list.toArray(new IceCandidate[list.size()]));
                    }
                }
            }
            map.clear();
        }
    }

    @Override // defpackage.nr6
    public int getHeight() {
        int height;
        synchronized (this.o) {
            height = ((ImageReader) this.c).getHeight();
        }
        return height;
    }

    @Override // defpackage.nr6
    public Surface getSurface() {
        Surface surface;
        synchronized (this.o) {
            surface = ((ImageReader) this.c).getSurface();
        }
        return surface;
    }

    @Override // defpackage.nr6
    public int getWidth() {
        int width;
        synchronized (this.o) {
            width = ((ImageReader) this.c).getWidth();
        }
        return width;
    }

    @Override // defpackage.nr6
    public void h() {
        synchronized (this.o) {
            this.b = true;
            ((ImageReader) this.c).setOnImageAvailableListener(null, null);
        }
    }

    @Override // defpackage.nr6
    public void j(final mr6 mr6Var, final Executor executor) {
        synchronized (this.o) {
            this.b = false;
            ((ImageReader) this.c).setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: td
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    ud udVar = this.a;
                    Executor executor2 = executor;
                    mr6 mr6Var2 = mr6Var;
                    synchronized (udVar.o) {
                        try {
                            if (!udVar.b) {
                                executor2.execute(new c(udVar, 2, mr6Var2));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }, xs7.z());
        }
    }

    @Override // defpackage.nr6
    public int l() {
        int maxImages;
        synchronized (this.o) {
            maxImages = ((ImageReader) this.c).getMaxImages();
        }
        return maxImages;
    }

    public void m() throws MediaCodec.CryptoException {
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        int iDequeueOutputBuffer = ((MediaCodec) this.c).dequeueOutputBuffer(bufferInfo, WorkRequest.MIN_BACKOFF_MILLIS);
        if (this.b) {
            int iDequeueInputBuffer = ((MediaCodec) this.c).dequeueInputBuffer(WorkRequest.MIN_BACKOFF_MILLIS);
            if (iDequeueInputBuffer >= 0) {
                ((MediaCodec) this.c).queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                this.b = false;
            } else {
                this.b = true;
            }
        }
        if (iDequeueOutputBuffer == -3 || iDequeueOutputBuffer == -2 || iDequeueOutputBuffer == -1) {
            return;
        }
        if (iDequeueOutputBuffer < 0) {
            udd.s("ud", "unexpected result from encoder.dequeueOutputBuffer: " + iDequeueOutputBuffer, null);
            return;
        }
        boolean z = bufferInfo.size != 0;
        ((MediaCodec) this.c).releaseOutputBuffer(iDequeueOutputBuffer, z);
        k3f k3fVar = (k3f) this.o;
        if (k3fVar != null) {
            if (z) {
                long j = bufferInfo.presentationTimeUs;
                long j2 = k3fVar.x;
                if (j >= j2) {
                    if (j >= k3fVar.y) {
                        k3fVar.m = true;
                    } else {
                        bufferInfo.presentationTimeUs = j - j2;
                        nxc nxcVar = k3fVar.i;
                        EGLDisplay eGLDisplay = (EGLDisplay) nxcVar.a;
                        EGLSurface eGLSurface = (EGLSurface) nxcVar.c;
                        if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, (EGLContext) nxcVar.b)) {
                            throw new RuntimeException("eglMakeCurrent failed");
                        }
                        kha khaVar = k3fVar.g;
                        synchronized (khaVar.c) {
                            while (!khaVar.o) {
                                try {
                                    khaVar.c.wait(500L);
                                } catch (InterruptedException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                            khaVar.o = false;
                        }
                        khaVar.X.getClass();
                        hhe.a("before updateTexImage");
                        khaVar.a.updateTexImage();
                        kha khaVar2 = k3fVar.g;
                        khaVar2.getClass();
                        khaVar2.X.b(khaVar2.a, 36197);
                        nxc nxcVar2 = k3fVar.i;
                        EGLExt.eglPresentationTimeANDROID((EGLDisplay) nxcVar2.a, (EGLSurface) nxcVar2.c, bufferInfo.presentationTimeUs * 1000);
                        nxc nxcVar3 = k3fVar.i;
                        EGL14.eglSwapBuffers((EGLDisplay) nxcVar3.a, (EGLSurface) nxcVar3.c);
                    }
                }
            }
            if ((bufferInfo.flags & 4) != 0) {
                k3f k3fVar2 = (k3f) this.o;
                ((MediaCodec) k3fVar2.h.a).signalEndOfInputStream();
                MediaCodec mediaCodec = (MediaCodec) k3fVar2.f.c;
                if (mediaCodec != null) {
                    mediaCodec.stop();
                }
                MediaCodec mediaCodec2 = (MediaCodec) k3fVar2.f.c;
                if (mediaCodec2 != null) {
                    mediaCodec2.release();
                }
                k3fVar2.i.U();
                k3fVar2.k = true;
            }
        }
    }

    @Override // defpackage.nr6
    public lr6 n() {
        Image imageAcquireNextImage;
        synchronized (this.o) {
            try {
                imageAcquireNextImage = ((ImageReader) this.c).acquireNextImage();
            } catch (RuntimeException e) {
                if (!"ImageReaderContext is not initialized".equals(e.getMessage())) {
                    throw e;
                }
                imageAcquireNextImage = null;
            }
            if (imageAcquireNextImage == null) {
                return null;
            }
            return new sd(imageAcquireNextImage);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003c A[Catch: Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:4:0x001a, B:6:0x001e, B:11:0x002b, B:13:0x0033, B:17:0x004c, B:16:0x003c), top: B:31:0x001a }] */
    @Override // defpackage.h28
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.ex b(defpackage.f28 r6) throws java.lang.Exception {
        /*
            r5 = this;
            java.lang.String r0 = "createCodec:"
            p28 r1 = r6.a
            java.lang.String r1 = r1.a
            r2 = 0
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L6b
            r3.<init>(r0)     // Catch: java.lang.Exception -> L6b
            r3.append(r1)     // Catch: java.lang.Exception -> L6b
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Exception -> L6b
            android.os.Trace.beginSection(r0)     // Catch: java.lang.Exception -> L6b
            android.media.MediaCodec r0 = android.media.MediaCodec.createByCodecName(r1)     // Catch: java.lang.Exception -> L6b
            boolean r1 = r5.b     // Catch: java.lang.Exception -> L3a
            if (r1 == 0) goto L3c
            xu5 r1 = r6.c     // Catch: java.lang.Exception -> L3a
            int r3 = defpackage.oze.a     // Catch: java.lang.Exception -> L3a
            r4 = 34
            if (r3 >= r4) goto L27
            goto L3c
        L27:
            r4 = 35
            if (r3 >= r4) goto L33
            java.lang.String r1 = r1.n     // Catch: java.lang.Exception -> L3a
            boolean r1 = defpackage.c49.k(r1)     // Catch: java.lang.Exception -> L3a
            if (r1 == 0) goto L3c
        L33:
            ygd r1 = new ygd     // Catch: java.lang.Exception -> L3a
            r1.<init>(r0)     // Catch: java.lang.Exception -> L3a
            r3 = 4
            goto L4c
        L3a:
            r5 = move-exception
            goto L6d
        L3c:
            jx r1 = new jx     // Catch: java.lang.Exception -> L3a
            java.lang.Object r3 = r5.o     // Catch: java.lang.Exception -> L3a
            p3e r3 = (defpackage.p3e) r3     // Catch: java.lang.Exception -> L3a
            java.lang.Object r3 = r3.get()     // Catch: java.lang.Exception -> L3a
            android.os.HandlerThread r3 = (android.os.HandlerThread) r3     // Catch: java.lang.Exception -> L3a
            r1.<init>(r0, r3)     // Catch: java.lang.Exception -> L3a
            r3 = 0
        L4c:
            ex r4 = new ex     // Catch: java.lang.Exception -> L3a
            java.lang.Object r5 = r5.c     // Catch: java.lang.Exception -> L3a
            p3e r5 = (defpackage.p3e) r5     // Catch: java.lang.Exception -> L3a
            java.lang.Object r5 = r5.get()     // Catch: java.lang.Exception -> L3a
            android.os.HandlerThread r5 = (android.os.HandlerThread) r5     // Catch: java.lang.Exception -> L3a
            r4.<init>(r0, r5, r1)     // Catch: java.lang.Exception -> L3a
            android.os.Trace.endSection()     // Catch: java.lang.Exception -> L68
            android.media.MediaFormat r5 = r6.b     // Catch: java.lang.Exception -> L68
            android.view.Surface r1 = r6.d     // Catch: java.lang.Exception -> L68
            android.media.MediaCrypto r6 = r6.e     // Catch: java.lang.Exception -> L68
            defpackage.ex.m(r4, r5, r1, r6, r3)     // Catch: java.lang.Exception -> L68
            return r4
        L68:
            r5 = move-exception
            r2 = r4
            goto L6d
        L6b:
            r5 = move-exception
            r0 = r2
        L6d:
            if (r2 != 0) goto L75
            if (r0 == 0) goto L78
            r0.release()
            goto L78
        L75:
            r2.release()
        L78:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ud.b(f28):ex");
    }

    @Override // defpackage.zhd
    public void onError(Throwable th) {
        if (this.b) {
            xs7.F(th);
        } else {
            ((zhd) this.c).onError(th);
        }
    }

    public void p() {
        this.b = true;
    }

    public void s() {
        zkc zkcVar = (zkc) this.c;
        pc7 pc7VarR = zkcVar.R();
        if (pc7VarR.d != ob7.b) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage".toString());
        }
        pc7VarR.a(new d6c(0, zkcVar));
        mm mmVar = (mm) this.o;
        if (!(!mmVar.c)) {
            throw new IllegalStateException("SavedStateRegistry was already attached.".toString());
        }
        pc7VarR.a(new v73(2, mmVar));
        mmVar.c = true;
        this.b = true;
    }

    public void t(Bundle bundle) {
        if (!this.b) {
            s();
        }
        pc7 pc7VarR = ((zkc) this.c).R();
        if (!(!pc7VarR.d.a(ob7.o))) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + pc7VarR.d).toString());
        }
        mm mmVar = (mm) this.o;
        if (!mmVar.c) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).".toString());
        }
        if (!(!mmVar.d)) {
            throw new IllegalStateException("SavedStateRegistry was already restored.".toString());
        }
        mmVar.a = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        mmVar.d = true;
    }

    public void u(Bundle bundle) {
        mm mmVar = (mm) this.o;
        mmVar.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) mmVar.a;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        ijc ijcVar = (ijc) mmVar.f;
        ijcVar.getClass();
        gjc gjcVar = new gjc(ijcVar);
        ijcVar.c.put(gjcVar, Boolean.FALSE);
        while (gjcVar.hasNext()) {
            Map.Entry entry = (Map.Entry) gjcVar.next();
            bundle2.putBundle((String) entry.getKey(), ((ykc) entry.getValue()).a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    public void v() {
        if (this.b) {
            ((Context) this.c).unregisterReceiver((n20) this.o);
            this.b = false;
        }
    }

    public synchronized lt4 x() {
        return (lt4) this.c;
    }

    public void y(s5g s5gVar) {
        synchronized (this.o) {
            try {
                if (((ArrayDeque) this.c) == null) {
                    this.c = new ArrayDeque();
                }
                ((ArrayDeque) this.c).add(s5gVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void z(Task task) {
        s5g s5gVar;
        synchronized (this.o) {
            if (((ArrayDeque) this.c) != null && !this.b) {
                this.b = true;
                while (true) {
                    synchronized (this.o) {
                        try {
                            s5gVar = (s5g) ((ArrayDeque) this.c).poll();
                            if (s5gVar == null) {
                                this.b = false;
                                return;
                            }
                        } finally {
                        }
                    }
                    s5gVar.b(task);
                }
            }
        }
    }

    public /* synthetic */ ud(int i, byte b) {
        this.a = i;
    }

    public /* synthetic */ ud(Object obj, int i, Object obj2) {
        this.a = i;
        this.c = obj;
        this.o = obj2;
    }

    public /* synthetic */ ud(Object obj, Object obj2, boolean z, int i) {
        this.a = i;
        this.c = obj2;
        this.b = z;
        this.o = obj;
    }

    public ud(l0g l0gVar, lt4 lt4Var) {
        this.a = 19;
        this.o = l0gVar;
        this.b = true;
        this.c = lt4Var;
    }

    public ud(ke1 ke1Var, boolean z, w2d w2dVar) {
        this.a = 17;
        this.c = ke1Var;
        this.b = z;
        this.o = w2dVar;
    }

    public ud(xwb xwbVar) {
        this.a = 18;
        this.c = new HashMap();
        this.o = xwbVar;
    }

    public ud(Context context) {
        Sensor defaultSensor;
        this.a = 11;
        grd grdVarA = hrd.a(Float.valueOf(100.0f));
        this.c = grdVarA;
        this.o = new t0c(grdVarA);
        SensorManager sensorManager = (SensorManager) hq3.b(context, SensorManager.class);
        if (sensorManager == null || (defaultSensor = sensorManager.getDefaultSensor(5)) == null) {
            return;
        }
        sensorManager.registerListener(new sc7(0, this), defaultSensor, 3, 2500000);
    }

    public ud(String str, MediaFormat mediaFormat, kha khaVar, k3f k3fVar) throws IOException {
        this.a = 4;
        this.b = false;
        MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(str);
        this.c = mediaCodecCreateDecoderByType;
        udd.q("ud", mediaFormat.toString());
        mediaCodecCreateDecoderByType.configure(mediaFormat, khaVar.b, (MediaCrypto) null, 0);
        mediaCodecCreateDecoderByType.start();
        this.o = k3fVar;
    }

    public ud(zkc zkcVar) {
        this.a = 14;
        this.c = zkcVar;
        this.o = new mm();
    }

    public ud(Context context, Handler handler, g45 g45Var) {
        this.a = 2;
        this.c = context.getApplicationContext();
        this.o = new n20(this, handler, g45Var, 0);
    }

    public ud(Context context, Handler handler, h45 h45Var) {
        this.a = 3;
        this.c = context.getApplicationContext();
        this.o = new n20(this, handler, h45Var, 1);
    }

    public ud(ImageReader imageReader) {
        this.a = 0;
        this.o = new Object();
        this.b = true;
        this.c = imageReader;
    }

    public ud(et1 et1Var) {
        this.a = 6;
        this.c = et1Var;
        this.o = mod.y(et1Var);
        int[] iArr = (int[]) et1Var.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        boolean z = false;
        if (iArr != null) {
            int length = iArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (iArr[i] == 18) {
                    z = true;
                    break;
                }
                i++;
            }
        }
        this.b = z;
    }

    public ud(int i) {
        this.a = 1;
        cx cxVar = new cx(i, 1);
        cx cxVar2 = new cx(i, 3);
        this.c = cxVar;
        this.o = cxVar2;
        this.b = true;
    }

    public ud(zq1 zq1Var, ryc rycVar) {
        this.a = 7;
        this.b = false;
        this.c = new og0(6, (byte) 0);
        this.o = rycVar;
    }

    public ud(cd8 cd8Var, ic8 ic8Var, boolean z, eya eyaVar) {
        this.a = 12;
        this.o = cd8Var;
        this.c = ic8Var;
        this.b = z;
    }
}
