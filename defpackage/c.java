package defpackage;

import android.content.Context;
import android.content.Intent;
import android.hardware.camera2.TotalCaptureResult;
import android.media.MediaCodec;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.ArrayMap;
import androidx.camera.video.internal.audio.AudioSourceAccessException;
import androidx.media3.common.VideoFrameProcessingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.PeerConnectionFactory;
import ru.ok.android.externcalls.sdk.audio.CallsAudioDeviceInfo;
import ru.ok.android.externcalls.sdk.audio.internal.impl.CallsAudioManagerV2Impl;
import ru.ok.android.webrtc.opengl.CallOpenGLContext$CallOpenGLContextNotInitialized;
import ru.ok.tamtam.nano.Protos;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 5;
        int i2 = 0;
        int i3 = 1;
        switch (this.a) {
            case 0:
                d dVar = (d) this.b;
                qu1 qu1Var = (qu1) this.c;
                if (dVar.D0 != null) {
                    dVar.D0.l(qu1Var);
                    return;
                } else {
                    dVar.K0 = qu1Var;
                    return;
                }
            case 1:
                xp0 xp0VarA = ((d) this.b).a();
                if (xp0VarA.a) {
                    return;
                }
                ((jl7) xp0VarA.b).d((cc9) this.c);
                return;
            case 2:
                ud udVar = (ud) this.b;
                udVar.getClass();
                ((mr6) this.c).f(udVar);
                return;
            case 3:
                Runnable runnable = (Runnable) this.c;
                qm qmVar = (qm) this.b;
                qmVar.getClass();
                try {
                    runnable.run();
                    return;
                } finally {
                    qmVar.a();
                }
            case 4:
                Set set = (Set) this.c;
                vc2 vc2Var = (vc2) this.b;
                vc2Var.getClass();
                try {
                    vc2Var.b.c(set);
                    return;
                } catch (Exception e) {
                    udd.s(vc2Var.a, "deleteHistoryItem: exception", e);
                    vc2Var.Y.a(new HandledException(e));
                    return;
                }
            case 5:
                kx kxVar = (kx) this.b;
                MediaCodec mediaCodec = (MediaCodec) this.c;
                synchronized (kxVar.a) {
                    try {
                    } catch (Throwable th) {
                        throw th;
                    }
                    if (kxVar.l) {
                        return;
                    }
                    long j = kxVar.k - 1;
                    kxVar.k = j;
                    if (j > 0) {
                        return;
                    }
                    if (j < 0) {
                        IllegalStateException illegalStateException = new IllegalStateException();
                        synchronized (kxVar.a) {
                            kxVar.m = illegalStateException;
                        }
                        return;
                    }
                    kxVar.b();
                    if (mediaCodec != null) {
                        try {
                            mediaCodec.start();
                        } catch (IllegalStateException e2) {
                            synchronized (kxVar.a) {
                                kxVar.m = e2;
                            }
                        } catch (Exception e3) {
                            IllegalStateException illegalStateException2 = new IllegalStateException(e3);
                            synchronized (kxVar.a) {
                                kxVar.m = illegalStateException2;
                            }
                        }
                    }
                    return;
                    throw th;
                }
            case 6:
                otf otfVar = (otf) this.b;
                otfVar.getClass();
                int i4 = mze.a;
                f44 f44Var = ((g45) otfVar.b).a.G0;
                fd fdVarP = f44Var.P();
                f44Var.Q(fdVarP, 1012, new t34(fdVarP, 12, (String) this.c));
                return;
            case 7:
                qe4 qe4Var = (qe4) this.b;
                qe4Var.getClass();
                int i5 = oze.a;
                g44 g44Var = ((h45) qe4Var.c).a.H0;
                gd gdVarI = g44Var.I();
                g44Var.J(gdVarI, 1012, new o34(gdVarI, (String) this.c, 3));
                return;
            case 8:
                f2b f2bVar = (f2b) this.b;
                f2bVar.getClass();
                Throwable th2 = (Throwable) this.c;
                if (th2 instanceof AudioSourceAccessException) {
                    ((rf3) f2bVar.b).accept(th2);
                    return;
                }
                return;
            case 9:
                d60 d60Var = (d60) this.b;
                int iT = hr1.t(d60Var.g);
                if (iT != 0 && iT != 1) {
                    if (iT == 2) {
                        throw new AssertionError("AudioSource is released");
                    }
                    return;
                }
                tx4 tx4Var = d60Var.l;
                tx4 tx4Var2 = (tx4) this.c;
                if (tx4Var != tx4Var2) {
                    d60Var.b(tx4Var2);
                    return;
                }
                return;
            case 10:
                sn1 sn1Var = (sn1) this.c;
                d60 d60Var2 = (d60) this.b;
                d60Var2.getClass();
                ls0 ls0Var = d60Var2.d;
                try {
                    int iT2 = hr1.t(d60Var2.g);
                    if (iT2 == 0 || iT2 == 1) {
                        d60Var2.b(null);
                        d60Var2.e.release();
                        ls0Var.release();
                        if (d60Var2.i) {
                            d60Var2.i = false;
                            ls0Var.stop();
                        }
                        d60Var2.g = 3;
                    }
                    sn1Var.b(null);
                    return;
                } catch (Throwable th3) {
                    sn1Var.d(th3);
                    return;
                }
            case 11:
                ((y5c) ((f2b) this.c).c).c0 = ((d60) this.b).t;
                return;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                ((lh0) this.b).d.c(VideoFrameProcessingException.a((Exception) this.c));
                return;
            case 13:
                v4b v4bVar = ((gx0) this.b).Q1;
                xwb xwbVar = (xwb) v4bVar.b;
                try {
                    boolean zShouldHideSensitiveInformation = ((ywb) v4bVar.c).shouldHideSensitiveInformation();
                    JSONObject jSONObject = (JSONObject) this.c;
                    if (zShouldHideSensitiveInformation) {
                        xwbVar.log("OKRTCCall", "handleSignalingNotification, " + new JSONObject(am7.l(jSONObject.toString())).toString(2));
                    } else {
                        xwbVar.log("OKRTCCall", "handleSignalingNotification, " + jSONObject.toString(2));
                    }
                    return;
                } catch (JSONException e4) {
                    xwbVar.log("OKRTCCall", "error during notification logging: " + e4.getMessage());
                    return;
                }
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                try {
                    ((e11) this.b).b = (e4b) ((ch7) this.c).get();
                    return;
                } catch (Throwable th4) {
                    udd.u("CameraPreviewHelper", th4, th4.getMessage(), new Object[0]);
                    return;
                }
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                rc1 rc1Var = (rc1) this.b;
                String str = rc1Var.j;
                xwb xwbVar2 = rc1Var.a;
                try {
                    xwbVar2.log(str, "Starting release process");
                    EGLContext eGLContext = rc1Var.d;
                    if (eGLContext == null) {
                        return;
                    }
                    xwbVar2.log(str, "Not yet released, continue");
                    EGLDisplay eGLDisplay = rc1Var.e;
                    if (eGLDisplay == null) {
                        throw new CallOpenGLContext$CallOpenGLContextNotInitialized();
                    }
                    GLES20.glUseProgram(0);
                    try {
                        rc1Var.b.invoke(rc1Var);
                    } catch (Throwable th5) {
                        xwbVar2.reportException(str, "Error on call dependent release callback", th5);
                    }
                    EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                    rc1Var.g = eGLSurface;
                    EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
                    EGL14.eglDestroyContext(eGLDisplay, eGLContext);
                    EGL14.eglReleaseThread();
                    EGL14.eglTerminate(eGLDisplay);
                    rc1Var.d = null;
                    rc1Var.e = null;
                    rc1Var.f = null;
                    xwbVar2.log(str, "Quitting handler thread");
                    rc1Var.c.quit();
                    return;
                } finally {
                    xwbVar2.log(str, "Released, notify awaiting...");
                    countDownLatch.countDown();
                }
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                try {
                    ((Context) this.b).startForegroundService((Intent) this.c);
                    return;
                } catch (Throwable th6) {
                    udd.s("CallServiceTag", "cant start foreground service... handle exception: " + th6.getMessage(), null);
                    ((ep1) z11.a.c()).v();
                    return;
                }
            case LangUtils.HASH_SEED /* 17 */:
                ik1.A((ik1) this.b, (List) this.c);
                return;
            case 18:
                CallsAudioManagerV2Impl.reportAudioDeviceOnMainThread$lambda$4((CallsAudioManagerV2Impl) this.b, (CallsAudioDeviceInfo) this.c);
                return;
            case 19:
                rp1 rp1Var = (rp1) this.b;
                t89 t89Var = (t89) this.c;
                rp1Var.getClass();
                if (t89Var.a == rp1Var.x0) {
                    rp1Var.x0 = 0L;
                    if (iu7.F(t89Var.b.b)) {
                        return;
                    }
                    udd.q("rp1", "onEvent: MsgGetErrorEvent, remove " + t89Var.o.size() + " messagesIds from state");
                    for (Long l : t89Var.o) {
                        List list = (List) ((LinkedHashMap) rp1Var.c.Y.a).get(Long.valueOf(t89Var.c));
                        if (list != null) {
                            list.remove(l);
                        }
                    }
                    rp1Var.h();
                    return;
                }
                return;
            case 20:
                rp1 rp1Var2 = (rp1) this.b;
                rp1Var2.getClass();
                long j2 = ((jh0) this.c).a;
                if (j2 == rp1Var2.Z) {
                    rp1Var2.Z = 0L;
                    int i6 = 1;
                    if (!rp1Var2.Y.isEmpty()) {
                        rp1Var2.g(new pp1(rp1Var2, i6));
                        return;
                    }
                    return;
                }
                if (j2 == rp1Var2.w0) {
                    rp1Var2.w0 = 0L;
                    if (!rp1Var2.Y.isEmpty()) {
                        rp1Var2.d();
                        return;
                    }
                    return;
                }
                return;
            case 21:
                rp1 rp1Var3 = (rp1) this.b;
                l2f l2fVar = (l2f) this.c;
                long j3 = rp1Var3.Z;
                long j4 = l2fVar.a;
                if ((j3 == j4 || rp1Var3.w0 == j4) && l2fVar.Z.b() > 0) {
                    s77 s77Var = l2fVar.Z;
                    udd.q("rp1", "onMissedMessages size: " + s77Var.b());
                    s77 s77Var2 = rp1Var3.c.Y;
                    s77Var2.getClass();
                    for (Map.Entry entry : ((LinkedHashMap) s77Var.a).entrySet()) {
                        Iterator it = ((List) entry.getValue()).iterator();
                        while (it.hasNext()) {
                            s77Var2.a(entry.getKey(), it.next());
                        }
                    }
                    rp1Var3.h();
                }
                long j5 = rp1Var3.Z;
                long j6 = l2fVar.a;
                if (j5 != j6) {
                    if (rp1Var3.w0 == j6) {
                        long j7 = l2fVar.b;
                        long j8 = l2fVar.c;
                        long j9 = l2fVar.X;
                        boolean z = l2fVar.Y;
                        rp1Var3.w0 = 0L;
                        if (j7 == 0 || j7 >= rp1Var3.c.a.a) {
                            j7 = rp1Var3.c.a.a;
                        }
                        if (rp1Var3.c.a.b != 0) {
                            j8 = rp1Var3.c.a.b;
                        }
                        h62 h62Var = new h62(j7, j8);
                        udd.q("rp1", "onLoadNext: chunk change \nfrom: " + oyb.N(rp1Var3.c.a) + "\n  to: " + oyb.N(h62Var));
                        udd.q("rp1", "onLoadNext: hasNext change from: " + rp1Var3.c.o + " to: " + z);
                        rp1Var3.c.a = h62Var;
                        rp1Var3.c.o = z;
                        rp1Var3.c.c = j9;
                        rp1Var3.h();
                        rp1Var3.g(new t50((Object) rp1Var3, false, 5));
                        return;
                    }
                    return;
                }
                long j10 = l2fVar.b;
                long j11 = l2fVar.c;
                long j12 = l2fVar.o;
                long j13 = l2fVar.X;
                boolean z2 = l2fVar.Y;
                rp1Var3.Z = 0L;
                long j14 = rp1Var3.c.a.a == 0 ? j10 : rp1Var3.c.a.a;
                if (j11 <= rp1Var3.c.a.b) {
                    j11 = rp1Var3.c.a.b;
                }
                h62 h62Var2 = new h62(j14, j11);
                udd.q("rp1", "onSync: chunk change \nfrom: " + oyb.N(rp1Var3.c.a) + "\n  to: " + oyb.N(h62Var2));
                udd.q("rp1", "onSync: hasPrev change from: " + rp1Var3.c.X + " to: " + z2);
                rp1Var3.c.a = h62Var2;
                rp1Var3.c.X = z2;
                if (j12 != 0) {
                    rp1Var3.c.b = j12;
                }
                if (rp1Var3.c.c == 0) {
                    udd.q("rp1", "onSync: set backwardMarker to: " + j13);
                    rp1Var3.c.c = j13;
                }
                rp1Var3.h();
                if (rp1Var3.a) {
                    Iterator it2 = rp1Var3.o.iterator();
                    long j15 = 0;
                    while (it2.hasNext()) {
                        long j16 = ((xm8) it2.next()).a.o;
                        if (j16 > j15) {
                            j15 = j16;
                        }
                    }
                    long j17 = j15 + 1;
                    long j18 = rp1Var3.c.a.b;
                    udd.q("rp1", "onSync: load from db" + ez3.T(Long.valueOf(j17)) + " to: " + ez3.T(Long.valueOf(j18)));
                    rp1Var3.b(0, rp1Var3.B0.m(j17, j18));
                } else {
                    rp1Var3.g(new pp1(rp1Var3, 5));
                }
                rp1Var3.f();
                if (!rp1Var3.c.X) {
                    rp1Var3.i();
                    return;
                } else {
                    udd.q("rp1", "onSync: hasPrev == true, load one more page");
                    rp1Var3.g(new pp1(rp1Var3, 1));
                    return;
                }
            case 22:
                rp1 rp1Var4 = (rp1) this.b;
                gv6 gv6Var = (gv6) this.c;
                rp1Var4.getClass();
                long j19 = gv6Var.c;
                rp1Var4.e();
                udd.q("rp1", "onNewMessage hasPrev=" + rp1Var4.c.X);
                if (rp1Var4.c.X) {
                    return;
                }
                sk7 sk7Var = rp1Var4.z0;
                sk7Var.getClass();
                xm8 xm8Var = (xm8) sk7.b(sk7Var, j19, true, 26).e();
                if (xm8Var.a.t()) {
                    h62 h62Var3 = new h62(rp1Var4.c.a.a == 0 ? xm8Var.a.o : rp1Var4.c.a.a, xm8Var.a.o);
                    udd.q("rp1", "inIncomingMessage: chunk change \nfrom: " + oyb.N(rp1Var4.c.a) + "\n  to: " + oyb.N(h62Var3));
                    rp1Var4.c.a = h62Var3;
                    rp1Var4.h();
                    if (rp1Var4.a) {
                        rp1Var4.b(0, Collections.singletonList(xm8Var));
                        rp1Var4.f();
                    }
                    rp1Var4.i();
                    return;
                }
                return;
            case 23:
                rp1 rp1Var5 = (rp1) this.b;
                to7 to7Var = (to7) this.c;
                rp1Var5.getClass();
                boolean z3 = to7Var.o;
                rp1Var5.e();
                long j20 = ((j2b) rp1Var5.G0).a.g.getLong("user.callsLastSync", 0L);
                udd.q("rp1", "onLogin: hasNewCalls: " + z3 + " callsLastSync: " + j20);
                if (z3) {
                    rp1Var5.c.X = true;
                    rp1Var5.g(new pp1(rp1Var5, i3));
                } else if (j20 == 0) {
                    rp1Var5.c.X = false;
                    rp1Var5.c.o = false;
                    rp1Var5.i();
                } else {
                    rp1Var5.g(new pp1(rp1Var5, i));
                    rp1Var5.c();
                }
                rp1Var5.h();
                return;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                rp1 rp1Var6 = (rp1) this.b;
                u89 u89Var = (u89) this.c;
                if (rp1Var6.x0 == u89Var.a) {
                    long j21 = u89Var.b;
                    List list2 = u89Var.o;
                    List<Long> list3 = u89Var.X;
                    rp1Var6.x0 = 0L;
                    i22 i22VarY = rp1Var6.C0.y(j21);
                    if (i22VarY != null) {
                        udd.q("rp1", "onMsgGet: insert " + list2.size() + " messages");
                        long c = rp1Var6.c.a.a;
                        long c2 = rp1Var6.c.a.b;
                        Iterator it3 = rp1Var6.H0.b(rp1Var6.B0.k(i22VarY.a, list3)).iterator();
                        while (it3.hasNext()) {
                            xm8 xm8Var2 = (xm8) it3.next();
                            int iBinarySearch = Collections.binarySearch(rp1Var6.o, xm8Var2, new yz(6));
                            if (iBinarySearch < 0) {
                                iBinarySearch = Math.abs(iBinarySearch) - 1;
                            }
                            if (xm8Var2.getC() < c) {
                                c = xm8Var2.getC();
                            }
                            if (xm8Var2.getC() > c2) {
                                c2 = xm8Var2.getC();
                            }
                            rp1Var6.o.add(iBinarySearch, xm8Var2);
                            rp1Var6.X.add(Long.valueOf(xm8Var2.a.b));
                        }
                        rp1Var6.c.a = new h62(c, c2);
                        for (Long l2 : list3) {
                            List list4 = (List) ((LinkedHashMap) rp1Var6.c.Y.a).get(Long.valueOf(j21));
                            if (list4 != null) {
                                list4.remove(l2);
                            }
                            if (((List) ((LinkedHashMap) rp1Var6.c.Y.a).get(Long.valueOf(j21))).isEmpty()) {
                                ((LinkedHashMap) rp1Var6.c.Y.a).remove(Long.valueOf(j21));
                            }
                        }
                        rp1Var6.f();
                    } else {
                        ((LinkedHashMap) rp1Var6.c.Y.a).remove(Long.valueOf(j21));
                    }
                    rp1Var6.h();
                    rp1Var6.c();
                    return;
                }
                return;
            case 25:
                rp1 rp1Var7 = (rp1) this.b;
                mw2 mw2Var = (mw2) this.c;
                if (rp1Var7.c == null || !rp1Var7.a || Collections.disjoint(((LinkedHashMap) rp1Var7.c.Y.a).keySet(), mw2Var.w0)) {
                    return;
                }
                rp1Var7.c();
                return;
            case 26:
                rp1 rp1Var8 = (rp1) this.b;
                rp1Var8.getClass();
                l89 l89Var = (l89) this.c;
                long j22 = l89Var.b;
                if (rp1Var8.a) {
                    ArrayList arrayList = new ArrayList();
                    CopyOnWriteArrayList copyOnWriteArrayList = rp1Var8.o;
                    List list5 = l89Var.X;
                    if (list5 != null && list5.size() > 0) {
                        Iterator it4 = copyOnWriteArrayList.iterator();
                        while (it4.hasNext()) {
                            xm8 xm8Var3 = (xm8) it4.next();
                            if (list5.contains(Long.valueOf(xm8Var3.a.b))) {
                                arrayList.add(xm8Var3);
                            }
                        }
                    }
                    long j23 = l89Var.c;
                    long j24 = l89Var.o;
                    if (j23 > 0 || j24 > 0) {
                        Iterator it5 = copyOnWriteArrayList.iterator();
                        while (it5.hasNext()) {
                            xm8 xm8Var4 = (xm8) it5.next();
                            vo8 vo8Var = xm8Var4.a;
                            if (vo8Var.x0 == j22) {
                                long j25 = vo8Var.o;
                                if (j25 >= j23 && j25 <= j24) {
                                    arrayList.add(xm8Var4);
                                }
                            }
                        }
                    }
                    if (arrayList.size() > 0) {
                        udd.q("rp1", "MsgDeleteEvent: remove " + arrayList.size() + " messages");
                        copyOnWriteArrayList.removeAll(arrayList);
                        rp1Var8.f();
                        return;
                    }
                    return;
                }
                return;
            case 27:
                wq1 wq1Var = ((zq1) this.b).z;
                HashSet hashSet = (HashSet) wq1Var.b;
                ps1 ps1Var = (ps1) this.c;
                hashSet.remove(ps1Var);
                ((ArrayMap) wq1Var.c).remove(ps1Var);
                return;
            case 28:
                zq1 zq1Var = (zq1) this.b;
                ct0.C(hwf.f(new sq1(zq1Var, zq1Var.A(), i2)), (sn1) this.c);
                return;
            default:
                xq1 xq1Var = (xq1) this.b;
                xq1Var.getClass();
                HashSet hashSet2 = new HashSet();
                HashSet hashSet3 = (HashSet) xq1Var.b;
                Iterator it6 = hashSet3.iterator();
                while (it6.hasNext()) {
                    yq1 yq1Var = (yq1) it6.next();
                    if (yq1Var.a((TotalCaptureResult) this.c)) {
                        hashSet2.add(yq1Var);
                    }
                }
                if (hashSet2.isEmpty()) {
                    return;
                }
                hashSet3.removeAll(hashSet2);
                return;
        }
    }
}
