package defpackage;

import android.content.Context;
import android.media.projection.MediaProjection;
import android.text.TextUtils;
import android.util.Size;
import androidx.media3.transformer.ExportException;
import com.my.tracker.obfuscated.g0;
import com.my.tracker.obfuscated.t;
import com.my.tracker.obfuscated.z0;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.ContextUtils;
import org.webrtc.EglBase;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;
import org.webrtc.audio.JavaAudioDeviceModule;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.stereo.internal.StereoRoomManagerImpl;
import ru.ok.android.externcalls.sdk.urlsharing.external.internal.listener.UrlSharingListenerManagerImpl;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class ncd implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ ncd(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.o = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        boolean z;
        int i;
        int i2 = 5;
        boolean z2 = false;
        z2 = false;
        switch (this.a) {
            case 0:
                ocd ocdVar = (ocd) this.b;
                EglBase eglBase = (EglBase) this.c;
                xwb xwbVar = (xwb) this.o;
                ocdVar.h = eglBase;
                xwbVar.log("SharedPeerConnectionFac", "create");
                ocdVar.c = "H264";
                xwbVar.log("SharedPeerConnectionFac", "Preferred video codec: " + ocdVar.c);
                xwbVar.log("SharedPeerConnectionFac", "Create internal peer connection factory ...");
                m50 m50Var = new m50(xwbVar);
                JavaAudioDeviceModule.AudioRecordErrorCallback f2bVar = new f2b(m50Var, xwbVar, z2, i2);
                JavaAudioDeviceModule.Builder builder = JavaAudioDeviceModule.builder(ContextUtils.getApplicationContext());
                e3 e3Var = new e3(20);
                ocdVar.f = e3Var;
                ocdVar.g = builder.setAudioRecordSampleHook(e3Var).setAudioRecordStateCallback(m50Var).setAudioRecordErrorCallback(f2bVar).setAudioTrackStateCallback(m50Var).setAudioTrackErrorCallback(m50Var).setUseSilenceProvider(true).createAudioDeviceModule();
                if (zla.A().g) {
                    ocdVar.g.setMicrophoneMute(true);
                }
                cma cmaVarA = zla.A();
                String str = ((Object) "WebRTC-IntelVP8/Enabled/WebRTC-Audio-SendSideBwe/Enabled/WebRTC-SendSideBwe-WithOverhead/Enabled/WebRTC-FeedbackTimeout/Enabled/WebRTC-Bwe-SafeResetOnRouteChange/Enabled/".concat((cmaVarA.a || cmaVarA.b) ? "WebRTC-Audio-Red-For-Opus/Enabled-2/" : "WebRTC-Audio-Red-For-Opus/Disabled/")) + "WebRTC-SpsPpsIdrIsH264Keyframe/Enabled/";
                String str2 = cmaVarA.c;
                if (!TextUtils.isEmpty(str2)) {
                    str = ((Object) str) + "WebRTC-OK-StunCustomAttr/Enabled-" + str2 + "/";
                }
                String str3 = cmaVarA.d;
                if (!TextUtils.isEmpty(str3)) {
                    str = ((Object) str) + "WebRTC-OK-TurnChannelDataMark/" + str3 + "/";
                }
                Integer num = cmaVarA.e;
                if (num != null) {
                    int iIntValue = num.intValue();
                    if (iIntValue < 0) {
                        iIntValue = 1000;
                    }
                    str = ((Object) str) + "WebRTC-RttMult/Enabled-1.0," + iIntValue + "/";
                }
                String str4 = ((Object) str) + "WebRTC-Bwe-LossBasedBweV2/Enabled:true,CandidateFactors:1.02|1.0|0.95,DelayBasedCandidate:true,HigherBwBiasFactor:0.0002,HigherLogBwBiasFactor:0.02,ObservationDurationLowerBound:250ms,InstantUpperBoundBwBalance:75kbps,BwRampupUpperBoundFactor:1000000.0,InstantUpperBoundTemporalWeightFactor:0.9,TemporalWeightFactor:0.9,MaxIncreaseFactor:1.3,NewtonStepSize:0.75,InherentLossUpperBoundBwBalance:75kbps,LossThresholdOfHighBandwidthPreference:0.15,NotIncreaseIfInherentLossLessThanAverageLoss:true,_20230522/";
                if (cmaVarA.f) {
                    str4 = ((Object) str4) + "CallsSDK-Audio-EarlyStartPlayout/Enabled/";
                }
                if (cmaVarA.g) {
                    str4 = ((Object) str4) + "CallsSDK-Audio-EarlyStartRecording/Enabled/";
                }
                if (cmaVarA.h) {
                    str4 = ((Object) str4) + "WebRTC-IceFieldTrials/skip_relay_to_non_relay_connections:true/";
                }
                bma bmaVar = cmaVarA.j;
                if (bmaVar == null || !bmaVar.a) {
                    z = false;
                } else {
                    Boolean bool = Boolean.TRUE;
                    if (hhd.f(bmaVar.c, bool)) {
                        str4 = ((Object) str4) + "CallsSDK-Audio-OpusFECWithDRED/Enabled/";
                    }
                    if (hhd.f(bmaVar.b, bool)) {
                        str4 = ((Object) str4) + "CallsSDK-Audio-OpusNOLACE/Enabled/";
                        z = true;
                    } else {
                        z = false;
                    }
                    Integer num2 = bmaVar.f;
                    if (num2 != null) {
                        str4 = ((Object) str4) + "CallsSDK-Audio-OpusDREDByBitrate/Enabled:" + num2 + "/";
                    }
                    Integer num3 = bmaVar.e;
                    if (num3 != null) {
                        str4 = ((Object) str4) + "CallsSDK-Audio-OpusAdapterMinBitrate/Enabled:" + num3 + "/";
                    }
                    if (hhd.f(bmaVar.d, bool)) {
                        str4 = ((Object) str4) + cma.a(z);
                        z2 = true;
                    }
                }
                ama amaVarB = cmaVarA.b();
                Integer num4 = amaVarB.b;
                int iIntValue2 = num4 != null ? num4.intValue() : 6;
                Integer num5 = amaVarB.a;
                int iIntValue3 = num5 != null ? num5.intValue() : 6;
                Boolean bool2 = amaVarB.c;
                String str5 = ((Object) str4) + "WebRTC-Audio-AdaptivePtime/enabled:true,min_payload_bitrate:" + iIntValue2 + "kbps,min_encoder_bitrate:" + iIntValue3 + "kbps,use_slow_adaptation:" + (bool2 != null ? bool2.booleanValue() : true) + "/";
                if (cmaVarA.k && !z2) {
                    str5 = ((Object) str5) + cma.a(z);
                }
                String str6 = cmaVarA.l;
                if (str6 != null && str6.length() != 0) {
                    str5 = ((Object) str5) + str6;
                }
                xwbVar.log("SharedPeerConnectionFac", "Field trials: " + str5);
                PeerConnectionFactory.initializeFieldTrials(str5);
                ocdVar.d = PeerConnectionFactory.builder().setVideoDecoderFactory(ocdVar.e).setVideoEncoderFactory(ocdVar.j).setAudioDeviceModule(ocdVar.g).createPeerConnectionFactory();
                if (ocdVar.d == null) {
                    throw new IllegalStateException();
                }
                xwbVar.log("SharedPeerConnectionFac", d59.c(ocdVar.d) + " was created");
                boolean z3 = d59.a ^ true;
                xwbVar.log("SharedPeerConnectionFac", "Is VIDEO HW acceleration enabled? ".concat(z3 ? "yes" : "no"));
                if (!z3 || eglBase == null) {
                    return;
                }
                xwbVar.log("SharedPeerConnectionFac", "Enable video hardware acceleration options for " + d59.c(ocdVar.d));
                return;
            case 1:
                ocd ocdVar2 = (ocd) this.b;
                d dVar = (d) this.c;
                MediaProjection mediaProjection = (MediaProjection) this.o;
                ocdVar2.getClass();
                jl7 jl7Var = dVar.D0;
                if (jl7Var != null) {
                    jl7Var.j(true);
                }
                ocdVar2.g.startDeviceAudioShare(mediaProjection);
                return;
            case 2:
                mfd mfdVar = (mfd) this.b;
                boolean z4 = mfdVar.p;
                JSONObject jSONObject = (JSONObject) this.c;
                xwb xwbVar2 = mfdVar.b;
                if (!z4) {
                    xwbVar2.log("OKSignaling", "<!> ignoring " + jSONObject.toString());
                    return;
                } else {
                    try {
                        Iterator it = mfdVar.l.iterator();
                        while (it.hasNext()) {
                            ((lfd) it.next()).k(jSONObject);
                        }
                        return;
                    } catch (JSONException e) {
                        xwbVar2.reportException("OKSignaling", (String) this.o, e);
                        return;
                    }
                }
            case 3:
                ((StereoRoomManagerImpl) this.b).idNotResolved((ParticipantId) this.c, (u16) this.o);
                return;
            case 4:
                ssd ssdVar = ((rsd) this.b).a;
                if (ssdVar.f == null) {
                    return;
                }
                String str7 = (String) this.o;
                boolean zP = r1g.p(str7);
                File file = (File) this.c;
                if (!zP) {
                    mg5 mg5Var = (mg5) ssdVar.e;
                    mg5Var.getClass();
                    File fileR = lp.r(mg5.g(mg5Var.b(), "stickerCache"), js.e(str7));
                    if (fileR.exists() && fileR.canRead()) {
                        file = fileR;
                    } else {
                        try {
                            fileR.getParentFile().mkdirs();
                            ete.r(file, fileR);
                            file = fileR;
                        } catch (IOException unused) {
                        }
                    }
                }
                ssdVar.c(ssdVar.f, file);
                return;
            case 5:
                ((ydc) this.b).t((o4e) this.c, (Map.Entry) this.o);
                return;
            case 6:
                b5e b5eVar = ((c5e) this.b).f;
                y4e y4eVar = b5eVar.b;
                if (y4eVar != null) {
                    Objects.toString(y4eVar);
                    b5eVar.b.d();
                }
                boolean z5 = b5eVar.Z;
                y4e y4eVar2 = (y4e) this.c;
                if (z5) {
                    b5eVar.Z = false;
                    y4eVar2.d();
                    y4eVar2.j.b(null);
                    return;
                }
                b5eVar.b = y4eVar2;
                b5eVar.o = (xz) this.o;
                Size size = y4eVar2.b;
                b5eVar.a = size;
                b5eVar.Y = false;
                if (b5eVar.a()) {
                    return;
                }
                b5eVar.w0.e.getHolder().setFixedSize(size.getWidth(), size.getHeight());
                return;
            case 7:
                oqe oqeVar = (oqe) this.b;
                oqeVar.getClass();
                e8c e8cVarJ = ((ts6) this.c).j();
                ydc ydcVar = oqeVar.d;
                String str8 = (String) ydcVar.c;
                String str9 = (String) ydcVar.o;
                k2e k2eVar = oqeVar.e;
                k2eVar.getClass();
                ExportException exportException = (ExportException) this.o;
                int i3 = exportException.a;
                kqe kqeVar = (kqe) k2eVar.a;
                if (i3 == 7003 && ((i = kqeVar.v) == 5 || i == 6 || i == 1 || i == 2 || i == 3 || i == 4)) {
                    kqeVar.s = null;
                    kqeVar.r = null;
                    m55 m55Var = kqeVar.q;
                    m55Var.b();
                    m55Var.p = 6;
                    kqe.a(kqeVar);
                    return;
                }
                kqeVar.q.a.e(e8cVarJ);
                m55 m55Var2 = kqeVar.q;
                if (str8 != null) {
                    m55Var2.g = str8;
                }
                if (str9 != null) {
                    m55Var2.n = str9;
                }
                m55Var2.q = exportException;
                kqeVar.r = null;
                joc jocVar = new joc(kqeVar, 9, exportException);
                qh7 qh7Var = kqeVar.f;
                qh7Var.c(-1, jocVar);
                qh7Var.b();
                kqeVar.v = 0;
                return;
            case 8:
                UrlSharingListenerManagerImpl.saveUrlSharing$lambda$0((UrlSharingListenerManagerImpl) this.b, (egd) this.c, (w2d) this.o);
                return;
            case 9:
                ch7 ch7Var = (ch7) this.b;
                a4d a4dVar = (a4d) this.c;
                try {
                    try {
                        a4dVar.n(((zt) this.o).apply(swb.u(ch7Var)));
                        return;
                    } catch (Throwable th) {
                        a4dVar.m(th);
                        return;
                    }
                } catch (Error | RuntimeException e2) {
                    a4dVar.m(e2);
                    return;
                } catch (CancellationException unused2) {
                    a4dVar.cancel(false);
                    return;
                } catch (ExecutionException e3) {
                    e = e3;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    a4dVar.m(e);
                    return;
                }
            case 10:
                a4d a4dVar2 = (a4d) this.b;
                Runnable runnable = (Runnable) this.c;
                Object obj = this.o;
                try {
                    if (a4dVar2.a instanceof q0) {
                        return;
                    }
                    runnable.run();
                    a4dVar2.l(obj);
                    return;
                } catch (Throwable th2) {
                    a4dVar2.m(th2);
                    return;
                }
            case 11:
                e07.p("Surface update cancellation should only occur on main thread.", gt0.C());
                ((AtomicBoolean) this.b).set(true);
                y1d y1dVar = (y1d) this.c;
                ArrayList arrayList = (ArrayList) y1dVar.b.d;
                ps1 ps1Var = (ps1) this.o;
                arrayList.remove(ps1Var);
                y1dVar.e.remove(ps1Var);
                return;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                ((VideoFileRenderer) this.b).lambda$renderFrameOnRenderThread$1((VideoFrame.I420Buffer) this.c, (VideoFrame) this.o);
                return;
            case 13:
                v4b v4bVar = (v4b) this.b;
                v4bVar.getClass();
                int i4 = oze.a;
                n45 n45Var = ((h45) v4bVar.c).a;
                n45Var.getClass();
                g44 g44Var = n45Var.H0;
                gd gdVarI = g44Var.I();
                g44Var.J(gdVarI, 1017, new v34(gdVarI, (xu5) this.c, (q24) this.o, z2 ? 1 : 0));
                return;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                d4b d4bVar = (d4b) this.b;
                d4bVar.getClass();
                int i5 = mze.a;
                g45 g45Var = (g45) d4bVar.c;
                g45Var.getClass();
                m45 m45Var = g45Var.a;
                m45Var.getClass();
                f44 f44Var = m45Var.G0;
                fd fdVarP = f44Var.P();
                f44Var.Q(fdVarP, 1017, new t34(fdVarP, (vu5) this.c, (p24) this.o));
                return;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                ahc ahcVar = (ahc) this.c;
                khc khcVar = (khc) this.o;
                jj7 jj7Var = (jj7) this.b;
                Iterator it2 = ((CopyOnWriteArrayList) jj7Var.b).iterator();
                while (it2.hasNext()) {
                    ehc ehcVar = (ehc) it2.next();
                    try {
                        Long l = (Long) ehcVar.d.get(ahcVar);
                        if (l != null) {
                            ehcVar.b.log(ehcVar.a, "<- [" + l + "]: " + khcVar);
                        }
                    } catch (Throwable th3) {
                        ((xwb) jj7Var.a).reportException("CallsListeners", "rtc.command.handle.listeners.oncommandsuccess", th3);
                    }
                }
                return;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                ahc ahcVar2 = (ahc) this.c;
                Throwable th4 = (Throwable) this.o;
                jj7 jj7Var2 = (jj7) this.b;
                Iterator it3 = ((CopyOnWriteArrayList) jj7Var2.b).iterator();
                while (it3.hasNext()) {
                    ehc ehcVar2 = (ehc) it3.next();
                    try {
                        Long l2 = (Long) ehcVar2.d.get(ahcVar2);
                        if (l2 != null) {
                            ehcVar2.b.log(ehcVar2.a, "<- [" + l2 + "]: " + th4);
                        }
                    } catch (Throwable th5) {
                        ((xwb) jj7Var2.a).reportException("CallsListeners", "rtc.command.handle.listeners.oncommanderror", th5);
                    }
                }
                return;
            default:
                g0.a((Context) this.b, (z0) this.c, (t) this.o);
                return;
        }
    }
}
