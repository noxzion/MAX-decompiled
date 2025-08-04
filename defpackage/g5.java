package defpackage;

import android.content.Context;
import android.graphics.Path;
import android.graphics.Rect;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.util.ArrayMap;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.camera.video.internal.compat.quirk.StopCodecAfterSurfaceRemovalCrashMediaServerQuirk;
import androidx.camera.video.internal.encoder.EncodeException;
import androidx.fragment.app.a;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.exoplayer.video.VideoSink$VideoSinkException;
import com.my.tracker.campaign.CampaignService;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.json.JSONObject;
import org.webrtc.EglBase;
import org.webrtc.EglRenderer;
import org.webrtc.PeerConnectionFactory;
import ru.ok.android.externcalls.sdk.audio.CallsAudioDeviceInfo;
import ru.ok.android.externcalls.sdk.audio.CallsAudioManager;
import ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl;
import ru.ok.android.webrtc.opengl.CallOpenGLContext$CallOpenGLContextException;
import ru.ok.android.webrtc.opengl.CallOpenGLContext$CallOpenGLContextGLException;
import ru.ok.messages.media.attaches.ActAttachesView;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class g5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ g5(ix4 ix4Var, int i, String str, Throwable th) {
        this.a = 28;
        this.b = ix4Var;
        this.c = str;
        this.o = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        is4 is4Var;
        Rect rect;
        Iterator it;
        char c;
        char c2;
        char c3;
        AbstractMap.SimpleEntry simpleEntry;
        Rect rect2;
        Iterator it2;
        Iterator it3;
        char c4 = 6;
        char c5 = 5;
        switch (this.a) {
            case 0:
                h5 h5Var = (h5) this.b;
                h5Var.getClass();
                HashSet hashSet = ActAttachesView.D1;
                h5Var.c.j0((a) this.c, (xm8) this.o);
                return;
            case 1:
                qe4 qe4Var = (qe4) this.b;
                qe4Var.getClass();
                int i = oze.a;
                n45 n45Var = ((h45) qe4Var.c).a;
                n45Var.getClass();
                g44 g44Var = n45Var.H0;
                gd gdVarI = g44Var.I();
                g44Var.J(gdVarI, 1009, new v34(gdVarI, (xu5) this.c, (q24) this.o, 1));
                return;
            case 2:
                otf otfVar = (otf) this.b;
                otfVar.getClass();
                int i2 = mze.a;
                g45 g45Var = (g45) otfVar.b;
                g45Var.getClass();
                m45 m45Var = g45Var.a;
                m45Var.getClass();
                f44 f44Var = m45Var.G0;
                fd fdVarP = f44Var.P();
                f44Var.Q(fdVarP, 1009, new no3(fdVarP, (vu5) this.c, (p24) this.o));
                return;
            case 3:
                d60 d60Var = (d60) this.b;
                int iT = hr1.t(d60Var.g);
                if (iT == 0) {
                    d60Var.j = (Executor) this.c;
                    d60Var.k = (f2b) this.o;
                    return;
                } else {
                    if (iT == 1 || iT == 2) {
                        throw new AssertionError("The audio recording callback must be registered before the audio source is started.");
                    }
                    return;
                }
            case 4:
                ((ls0) this.b).g.a((nfc) this.c, (ryc) ((Executor) this.o));
                return;
            case 5:
                ov0 ov0Var = (ov0) this.c;
                ax4 ax4Var = (ax4) this.o;
                ys0 ys0Var = (ys0) this.b;
                mod modVar = ys0Var.g;
                try {
                    ys0Var.f(ov0Var, ax4Var);
                    return;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        modVar.Q(ov0Var, ax4Var);
                        ax4.d(ax4Var);
                    }
                }
            case 6:
                gx0 gx0Var = (gx0) this.b;
                ocd ocdVar = (ocd) this.c;
                String str = (String) this.o;
                gx0Var.getClass();
                try {
                    PeerConnectionFactory peerConnectionFactory = ocdVar.d;
                    if (peerConnectionFactory == null) {
                        return;
                    }
                    peerConnectionFactory.submitDumpRequest(str, Integer.MAX_VALUE, null);
                    return;
                } catch (Throwable th2) {
                    gx0Var.Z0.logException("OKRTCCall", "Error starting local audio dump", th2);
                    return;
                }
            case 7:
                g41 g41Var = (g41) this.c;
                Object obj = this.o;
                gx0 gx0Var2 = (gx0) this.b;
                Iterator it4 = gx0Var2.Q0.iterator();
                while (it4.hasNext()) {
                    try {
                        ((dx0) it4.next()).onEvent(gx0Var2, g41Var, obj);
                    } catch (Throwable th3) {
                        gx0Var2.Z0.logException("OKRTCCall", "Error on dispatch event " + g41Var, th3);
                    }
                }
                return;
            case 8:
                gx0 gx0Var3 = (gx0) this.b;
                ge1 ge1Var = (ge1) this.c;
                JSONObject jSONObject = (JSONObject) this.o;
                cx0 cx0Var = gx0Var3.A1;
                if (cx0Var != null) {
                    cx0Var.onCustomData(ge1Var, jSONObject);
                    return;
                }
                return;
            case 9:
                rc1 rc1Var = (rc1) this.b;
                xwb xwbVar = rc1Var.a;
                String str2 = rc1Var.j;
                xwbVar.log(str2, "Initialize OpenGL context on openGL thread");
                EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
                if (eGLDisplayEglGetDisplay == EGL14.EGL_NO_DISPLAY) {
                    xwbVar.log(str2, "No default display found, will not initialize");
                    return;
                }
                int[] iArr = new int[2];
                if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
                    throw new CallOpenGLContext$CallOpenGLContextGLException(EGL14.eglGetError(), "Unable to initialize EGL14");
                }
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                int[] iArr2 = new int[1];
                if (!EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, (int[]) this.c, 0, eGLConfigArr, 0, 1, iArr2, 0)) {
                    throw new CallOpenGLContext$CallOpenGLContextGLException(EGL14.eglGetError(), "getEglConfig()");
                }
                if (iArr2[0] <= 0) {
                    throw new CallOpenGLContext$CallOpenGLContextException("No valid OpenGL context present, can not continue");
                }
                EGLConfig eGLConfig = eGLConfigArr[0];
                if (eGLConfig == null) {
                    throw new CallOpenGLContext$CallOpenGLContextException("Returned matching OpenGL context is null");
                }
                EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfig, (EGLContext) this.o, new int[]{12440, EglBase.getOpenGlesVersionFromConfig(EglBase.CONFIG_PLAIN), 12344}, 0);
                if (eGLContextEglCreateContext == EGL14.EGL_NO_CONTEXT) {
                    throw new CallOpenGLContext$CallOpenGLContextGLException(EGL14.eglGetError(), "Failed to create EGL context");
                }
                rc1Var.d = eGLContextEglCreateContext;
                rc1Var.e = eGLDisplayEglGetDisplay;
                rc1Var.f = eGLConfig;
                return;
            case 10:
                AppCompatTextView appCompatTextView = (AppCompatTextView) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                appCompatTextView.setText(charSequence);
                appCompatTextView.setVisibility((charSequence == null || h0e.c0(charSequence)) ^ true ? 0 : 8);
                ((zj1) this.o).x();
                return;
            case 11:
                CallsAudioManagerV3Impl.reportAudioDeviceOnMainThread$lambda$9((CallsAudioManagerV3Impl) this.b, (CallsAudioDeviceInfo) this.c, (CallsAudioManager.OnAudioDeviceInfoChangeListener) this.o);
                return;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                wq1 wq1Var = ((zq1) this.b).z;
                HashSet hashSet2 = (HashSet) wq1Var.b;
                ps1 ps1Var = (ps1) this.o;
                hashSet2.add(ps1Var);
                ((ArrayMap) wq1Var.c).put(ps1Var, (Executor) this.c);
                return;
            case 13:
                es1 es1Var = (es1) this.b;
                es1Var.getClass();
                es1Var.d.a(TimeUnit.SECONDS.toMillis(3L) + System.currentTimeMillis(), (cs1) ((AtomicReference) this.c).get());
                ((sn1) this.o).b(null);
                return;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                ((CampaignService) this.b).a((String) this.c, (ds1) ((Runnable) this.o));
                return;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                t52 t52Var = (t52) this.b;
                t52Var.getClass();
                md4 md4Var = (md4) this.c;
                String strName = md4Var.name();
                Collection<Long> collection = (Collection) this.o;
                udd.p("t52", "syncMessages, itemType = %s, chatIds size = %d", strName, Integer.valueOf(collection.size()));
                for (Long l : collection) {
                    udd.p("t52", "syncMessages, itemType = %s, chatId = %d", md4Var.name(), l);
                    ((jee) t52Var.t.get()).g(new n1d(((j2b) t52Var.n).a.n(), l.longValue(), 0, md4Var), 0L, 0);
                }
                o1d.y((luf) t52Var.w.get());
                return;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                h93 h93Var = (h93) this.b;
                h93Var.getClass();
                xu5 xu5Var = h93Var.f;
                oyb.l(xu5Var);
                ((p8f) this.c).k(new VideoSink$VideoSinkException((VideoFrameProcessingException) this.o, xu5Var));
                return;
            case LangUtils.HASH_SEED /* 17 */:
                List listSingletonList = Collections.singletonList((mv3) this.c);
                ((oa2) ((kv2) this.b).Y).getClass();
                oa2.I(listSingletonList);
                ((CountDownLatch) this.o).countDown();
                return;
            case 18:
                ((ViewGroup) this.b).endViewTransition((View) this.c);
                qa4 qa4Var = (qa4) this.o;
                ((jmd) qa4Var.c.b).c(qa4Var);
                return;
            case 19:
                if (((bb4) this.b).y0) {
                    ((Runnable) this.c).run();
                    return;
                } else {
                    ((Runnable) this.o).run();
                    return;
                }
            case 20:
                ji4 ji4Var = (ji4) this.b;
                ji4Var.getClass();
                ((Runnable) this.c).run();
                je.d(new ii4(ji4Var, 0, (gi4) this.o));
                return;
            case 21:
                ki4 ki4Var = (ki4) this.b;
                ki4Var.getClass();
                ((Runnable) this.c).run();
                ((ScheduledExecutorService) ((r7e) ez3.e.f.b).getValue()).execute(new ii4(ki4Var, 1, (gi4) this.o));
                return;
            case 22:
                eo4 eo4Var = (eo4) this.b;
                ((go4) this.c).g(eo4Var.a, eo4Var.b, (Exception) this.o);
                return;
            case 23:
                fo4 fo4Var = (fo4) this.b;
                ((ho4) this.c).s(fo4Var.a, fo4Var.b, (Exception) this.o);
                return;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                if (((pp4) this.b).Y) {
                    ((Runnable) this.c).run();
                    return;
                } else {
                    ((Runnable) this.o).run();
                    return;
                }
            case 25:
                ls4 ls4Var = (ls4) this.b;
                ls4Var.getClass();
                Rect rect3 = new Rect();
                js4 js4Var = (js4) this.c;
                sd0 sd0Var = (sd0) this.o;
                ps4 ps4Var = ls4Var.a;
                if (js4Var != null && js4Var.o) {
                    int width = ps4Var.getWidth();
                    int height = ps4Var.getHeight();
                    sd0Var.c = width;
                    sd0Var.d = height;
                } else if (sd0Var.c == -1 && sd0Var.d == -1) {
                    if (js4Var != null) {
                        Rect rect4 = js4Var.c;
                        int iWidth = rect4.width();
                        int iHeight = rect4.height();
                        sd0Var.c = iWidth;
                        sd0Var.d = iHeight;
                    } else {
                        int width2 = ps4Var.getWidth();
                        int measuredHeight = ps4Var.getMeasuredHeight();
                        sd0Var.c = width2;
                        sd0Var.d = measuredHeight;
                    }
                }
                sd0.a(sd0Var, ps4Var.getMeasuredWidth(), ps4Var.getMeasuredHeight(), rect3);
                ps4Var.setBounds(rect3);
                if (js4Var != null) {
                    Rect bounds = ps4Var.getBounds();
                    ArrayList arrayList = new ArrayList();
                    HashMap map = new HashMap();
                    Iterator it5 = js4Var.a.iterator();
                    while (it5.hasNext()) {
                        o97 o97Var = (o97) it5.next();
                        if (hr1.t(o97Var.b) != 0) {
                            rect = bounds;
                            c2 = c4;
                            c3 = c5;
                            it = it5;
                            simpleEntry = null;
                            c = 7;
                        } else {
                            float fWidth = bounds.width();
                            Rect rect5 = js4Var.c;
                            float fWidth2 = fWidth / rect5.width();
                            float fHeight = bounds.height() / rect5.height();
                            List list = o97Var.X;
                            Iterator it6 = list.iterator();
                            while (it6.hasNext()) {
                                float[] fArr = ((sn4) it6.next()).b;
                                if (fArr != null) {
                                    for (int i3 = 0; i3 < fArr.length; i3++) {
                                        if (i3 % 2 == 0) {
                                            float f = fArr[i3] - rect5.left;
                                            fArr[i3] = f;
                                            float f2 = f * fWidth2;
                                            fArr[i3] = f2;
                                            fArr[i3] = f2 + bounds.left;
                                        } else {
                                            float f3 = fArr[i3] - rect5.top;
                                            fArr[i3] = f3;
                                            float f4 = f3 * fHeight;
                                            fArr[i3] = f4;
                                            fArr[i3] = f4 + bounds.top;
                                        }
                                    }
                                }
                            }
                            rn4 rn4Var = new rn4(o97Var.c, (bounds.width() / rect5.width()) * o97Var.o);
                            for (Iterator it7 = list.iterator(); it7.hasNext(); it7 = it2) {
                                sn4 sn4Var = (sn4) it7.next();
                                float[] fArr2 = sn4Var.b;
                                int iT2 = hr1.t(sn4Var.a);
                                Path path = rn4Var.b;
                                ArrayList arrayList2 = rn4Var.a;
                                if (iT2 == 0) {
                                    rect2 = bounds;
                                    float f5 = fArr2[0];
                                    float f6 = fArr2[1];
                                    float f7 = fArr2[2];
                                    float f8 = fArr2[3];
                                    it2 = it7;
                                    it3 = it5;
                                    arrayList2.add(new sn4(1, new float[]{f5, f6, f7, f8}));
                                    path.moveTo(f5, f6);
                                    path.lineTo(f7, f8);
                                } else if (iT2 != 1) {
                                    rect2 = bounds;
                                    it2 = it7;
                                    it3 = it5;
                                } else {
                                    float f9 = fArr2[0];
                                    float f10 = fArr2[1];
                                    float f11 = fArr2[2];
                                    float f12 = fArr2[3];
                                    float f13 = fArr2[4];
                                    float f14 = fArr2[5];
                                    float f15 = fArr2[6];
                                    float f16 = fArr2[7];
                                    rect2 = bounds;
                                    arrayList2.add(new sn4(2, new float[]{f9, f10, f11, f12, f13, f14, f15, f16}));
                                    path.moveTo(f9, f10);
                                    path.cubicTo(f11, f12, f13, f14, f15, f16);
                                    it2 = it7;
                                    it3 = it5;
                                }
                                bounds = rect2;
                                it5 = it3;
                            }
                            rect = bounds;
                            it = it5;
                            c = 7;
                            c2 = 6;
                            c3 = 5;
                            simpleEntry = new AbstractMap.SimpleEntry(Integer.valueOf(o97Var.a), rn4Var);
                        }
                        if (simpleEntry != null) {
                            arrayList.add((is4) simpleEntry.getValue());
                            map.put((Integer) simpleEntry.getKey(), (is4) simpleEntry.getValue());
                        }
                        bounds = rect;
                        c4 = c2;
                        c5 = c3;
                        it5 = it;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    for (v33 v33Var : js4Var.b) {
                        w9 w9Var = (hr1.t(v33Var.a) == 0 && (is4Var = (is4) map.get(Integer.valueOf(v33Var.b))) != null) ? new w9(is4Var) : null;
                        if (w9Var != null) {
                            arrayList3.add(w9Var);
                        }
                    }
                    Iterator it8 = arrayList.iterator();
                    while (it8.hasNext()) {
                        ps4Var.a.add((is4) it8.next());
                        ps4Var.invalidate();
                    }
                    ls4Var.d.addAll(arrayList3);
                    ps4Var.setDrawStickerEnabled(js4Var.o);
                }
                ls4Var.b();
                return;
            case 26:
                ((EglRenderer) this.b).lambda$removeFrameListener$2((CountDownLatch) this.c, (EglRenderer.FrameListener) this.o);
                return;
            case 27:
                gvf gvfVar = (gvf) this.b;
                a06 a06Var = (a06) this.c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.o;
                gvfVar.getClass();
                try {
                    tt5 tt5VarH = xs7.h((Context) gvfVar.b);
                    if (tt5VarH == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    st5 st5Var = (st5) tt5VarH.a;
                    synchronized (st5Var.o) {
                        st5Var.Y = threadPoolExecutor;
                    }
                    tt5VarH.a.c(new st4(a06Var, threadPoolExecutor));
                    return;
                } catch (Throwable th4) {
                    a06Var.A(th4);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 28:
                ((ix4) this.b).g(new EncodeException((String) this.c, (Throwable) this.o));
                return;
            default:
                xx4 xx4Var = (xx4) this.b;
                List list2 = (List) this.c;
                Runnable runnable = (Runnable) this.o;
                if (xx4Var.D != 8) {
                    list2.isEmpty();
                    if ((xx4Var.f instanceof wx4) && !xx4Var.A && xf4.a.j(StopCodecAfterSurfaceRemovalCrashMediaServerQuirk.class) == null) {
                        xx4Var.e.flush();
                        xx4Var.z = true;
                    } else {
                        xx4Var.e.stop();
                    }
                }
                if (runnable != null) {
                    runnable.run();
                }
                int i4 = xx4Var.D;
                if (i4 == 7) {
                    xx4Var.f();
                    return;
                }
                if (!xx4Var.z) {
                    xx4Var.h();
                }
                xx4Var.i(1);
                if (i4 == 5 || i4 == 6) {
                    xx4Var.k();
                    if (i4 == 6) {
                        xx4Var.e();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ g5(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.o = obj3;
    }
}
