package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Size;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import org.webrtc.AudioTrack;
import org.webrtc.DataChannel;
import org.webrtc.IceCandidate;
import org.webrtc.Logging;
import org.webrtc.MediaConstraints;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLibraryLoader;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.RtpSender;
import org.webrtc.SessionDescription;
import org.webrtc.VideoFrame;
import org.webrtc.VideoTrack;

/* loaded from: classes2.dex */
public final class zla implements ll7, kl7, dh5, myf, rja {
    public static final Pattern A1 = Pattern.compile("^a=rtpmap:(\\d+) H264(/\\d+)+[\r]?$", 8);
    public static final Pattern B1 = Pattern.compile("^a=animoji:(\\d+)", 8);
    public static volatile afc C1 = null;
    public static final za6 D1 = new za6();
    public final boolean E0;
    public final b79 F0;
    public final ocd H0;
    public final d I0;
    public final ExecutorService J0;
    public final dia K0;
    public final int L0;
    public final Context M0;
    public final axb N0;
    public final xwb O0;
    public final fe1 P0;
    public final stf Q0;
    public final vn6 R0;
    public final dhc S0;
    public final km4 T0;
    public final eh5 U0;
    public final boolean V0;
    public final String[] W0;
    public final boolean X;
    public final String[] X0;
    public final boolean Y;
    public final Integer Z;
    public volatile PeerConnection Z0;
    public final boolean a;
    public boolean a1;
    public final koc b;
    public MediaConstraints b1;
    public final b0d c;
    public MediaConstraints c1;
    public yla d1;
    public RtpSender e1;
    public RtpSender f1;
    public RtpSender g1;
    public List h1;
    public RtpSender i1;
    public jl7 k1;
    public volatile boolean m1;
    public volatile boolean n1;
    public final boolean o;
    public boolean o1;
    public volatile boolean p1;
    public ema r1;
    public final nw3 s1;
    public final cf3 t1;
    public final onc u1;
    public final boolean v1;
    public final Integer w0;
    public final float w1;
    public final kj x0;
    public final float x1;
    public boolean y0;
    public final boolean y1;
    public final ni z0;
    public final int z1;
    public int A0 = 0;
    public int B0 = 0;
    public int C0 = 0;
    public int D0 = 0;
    public final Handler G0 = new Handler(Looper.getMainLooper());
    public long Y0 = -1;
    public final ArrayList j1 = new ArrayList();
    public boolean l1 = true;
    public volatile boolean q1 = true;

    public zla(xla xlaVar) {
        dia diaVar;
        wka wkaVar;
        int i = xlaVar.q;
        this.L0 = i;
        Context applicationContext = xlaVar.e.getApplicationContext();
        this.M0 = applicationContext;
        axb axbVar = xlaVar.f;
        this.N0 = axbVar;
        xwb xwbVar = xlaVar.g;
        this.O0 = xwbVar;
        fe1 fe1Var = xlaVar.d;
        this.P0 = fe1Var;
        this.F0 = new b79(xwbVar);
        ocd ocdVar = xlaVar.a;
        this.H0 = ocdVar;
        ExecutorService executorService = ocdVar != null ? ocdVar.a : xlaVar.c;
        this.J0 = executorService;
        this.V0 = xlaVar.n;
        this.W0 = xlaVar.o;
        this.X0 = xlaVar.p;
        this.E0 = xlaVar.B;
        if (executorService == null) {
            fe1Var.getClass();
            diaVar = new dia(axbVar);
        } else {
            diaVar = null;
        }
        this.K0 = diaVar;
        this.I0 = xlaVar.b;
        fe1Var.getClass();
        this.R0 = new vn6(axbVar, xwbVar, i);
        gvf gvfVar = xlaVar.w;
        if (xlaVar.h) {
            Object za6Var = fe1Var.A.c.b ? new za6(gvfVar) : new y76(16);
            v4b v4bVar = new v4b(3);
            v4bVar.c = za6Var;
            v4bVar.b = xwbVar;
            this.S0 = new dhc(v4bVar);
        } else {
            this.S0 = null;
        }
        if (xlaVar.i) {
            s5c s5cVar = new s5c(1, false);
            s5cVar.b = null;
            s5cVar.c = null;
            s5cVar.b = new duf(gvfVar, xwbVar);
            s5cVar.c = xwbVar;
            km4 km4Var = new km4();
            km4Var.a = new CopyOnWriteArrayList();
            km4Var.Y = new Handler(Looper.getMainLooper());
            km4Var.Z = new AtomicBoolean(false);
            km4Var.w0 = new AtomicReference(null);
            km4Var.x0 = new owf(0, km4Var);
            duf dufVar = (duf) s5cVar.b;
            if (dufVar == null) {
                throw new IllegalArgumentException("Illegal 'serializer' value: null");
            }
            xwb xwbVar2 = (xwb) s5cVar.c;
            if (xwbVar2 == null) {
                throw new IllegalArgumentException("Illegal 'log' value: null");
            }
            km4Var.b = dufVar;
            km4Var.c = xwbVar2;
            HandlerThread handlerThread = new HandlerThread("RtcNotifRecv");
            km4Var.o = handlerThread;
            handlerThread.start();
            km4Var.X = new Handler(handlerThread.getLooper());
            this.T0 = km4Var;
        } else {
            this.T0 = null;
        }
        de1 de1Var = fe1Var.B;
        this.v1 = de1Var.b;
        this.w1 = de1Var.c;
        this.x1 = de1Var.d;
        Future futureSubmit = (executorService == null || ocdVar == null) ? null : executorService.submit(new m5(11, ocdVar));
        if (!xlaVar.j || futureSubmit == null) {
            this.b = null;
        } else {
            this.b = new koc(xlaVar.g, gvfVar, futureSubmit, this, xlaVar.C);
        }
        if (xlaVar.k) {
            this.c = new b0d(gvfVar);
        } else {
            this.c = null;
        }
        this.y0 = xlaVar.l;
        this.U0 = new eh5(this);
        this.a = xlaVar.r;
        this.o = xlaVar.t;
        this.Y = xlaVar.u;
        this.X = xlaVar.v;
        bma bmaVar = A().j;
        if (bmaVar != null) {
            this.Z = bmaVar.g;
            this.w0 = bmaVar.h;
        } else {
            this.Z = null;
            this.w0 = null;
        }
        if (xlaVar.s) {
            this.t1 = new vja(new ula(this), xwbVar, new qla(this), gvfVar);
        } else {
            this.t1 = new da4(new ula(this), xwbVar, new qla(this), gvfVar);
        }
        this.x0 = xlaVar.x;
        this.z0 = xlaVar.y;
        this.z1 = xlaVar.z;
        this.Q0 = xlaVar.A;
        if (ocdVar != null && (wkaVar = ocdVar.j) != null) {
            wkaVar.Y.add(this);
        }
        this.s1 = new nw3(ocdVar, applicationContext, fe1Var, xwbVar);
        this.u1 = xlaVar.D;
        this.y1 = xlaVar.m;
    }

    public static cma A() {
        if (C1 != null) {
            return (cma) C1.a;
        }
        Boolean bool = Boolean.FALSE;
        return new cma(true, true, null, null, null, false, false, false, false, new bma(false, null, null, bool, bool, null, null, null), false, null);
    }

    public static void D(Context context, afc afcVar, NativeLibraryLoader nativeLibraryLoader) {
        if (C1 == null) {
            C1 = afcVar;
            xwb xwbVar = (xwb) C1.b;
            if (xwbVar != null) {
                za6 za6Var = D1;
                za6Var.getClass();
                za6Var.a = new WeakReference(xwbVar);
            }
            PeerConnectionFactory.InitializationOptions.Builder injectableLogger = PeerConnectionFactory.InitializationOptions.builder(context.getApplicationContext()).setInjectableLogger(D1, Logging.Severity.LS_VERBOSE);
            if (nativeLibraryLoader != null) {
                injectableLogger.setNativeLibraryLoader(nativeLibraryLoader);
            }
            PeerConnectionFactory.initialize(injectableLogger.createInitializationOptions());
        }
    }

    public static LinkedList e(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        for (String str : strArr) {
            if (str != null && !str.isEmpty()) {
                int length = str.length();
                int iCharCount = 0;
                while (true) {
                    if (iCharCount < length) {
                        int iCodePointAt = str.codePointAt(iCharCount);
                        if (!Character.isWhitespace(iCodePointAt)) {
                            linkedList.add(str);
                            break;
                        }
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }
            }
        }
        if (linkedList.isEmpty()) {
            return null;
        }
        return linkedList;
    }

    public final dhc B() {
        dhc dhcVar = this.S0;
        if (dhcVar != null) {
            return dhcVar;
        }
        throw new IllegalStateException("Command executor is not enabled");
    }

    public final PeerConnection.IceConnectionState C() {
        PeerConnection peerConnection = this.Z0;
        if (peerConnection == null) {
            return null;
        }
        try {
            return peerConnection.iceConnectionState();
        } catch (Exception e) {
            this.O0.reportException("PCRTCClient", "pc.conn.state", e);
            return null;
        }
    }

    public final boolean E() {
        return (this.m1 || this.n1 || this.Z0 == null) ? false : true;
    }

    public final void F() {
        jl7 jl7Var = this.k1;
        if (jl7Var != null) {
            this.O0.log("PCRTCClient", "maybeUpdateSenders, " + this + ", " + d59.c(jl7Var));
            if (G() != null) {
                RtpSender rtpSender = this.f1;
                RtpSender rtpSender2 = this.e1;
                jl7Var.n.log("OKRTCLmsAdapter", "bindTracksWith, " + jl7Var + ", audio sender=" + d59.c(rtpSender) + " & video sender= " + d59.c(rtpSender2));
                jl7Var.i.t(rtpSender);
                if (jl7Var.f.d) {
                    jl7Var.y.t(rtpSender2);
                }
            }
        }
    }

    public final PeerConnection G() {
        if (this.Z0 != null && !this.m1 && !this.a1) {
            return this.Z0;
        }
        StringBuilder sb = new StringBuilder();
        if (this.Z0 == null) {
            sb.append("No web-rtc peer connection");
        }
        if (this.a1) {
            if (sb.length() > 0) {
                sb.append(", fatal error occurred");
            } else {
                sb.append("Fatal error occurred");
            }
        }
        if (this.m1) {
            this.O0.log("PCRTCClient", this + ": (closed) " + ((Object) sb));
            return null;
        }
        this.O0.log("PCRTCClient", this + ": (unclosed null peer connection) " + ((Object) sb));
        return null;
    }

    public final void H(IceCandidate[] iceCandidateArr) {
        this.O0.log("PCRTCClient", "removeRemoteIceCandidates, " + this);
        i("removeRemoteIceCandidates", new tyf(this, new mf3(2, iceCandidateArr), 1));
    }

    public final void I(ema emaVar) {
        if (emaVar == null || emaVar.equals(this.r1)) {
            return;
        }
        ema emaVar2 = this.r1;
        boolean z = (emaVar2 == null || Objects.equals(emaVar2.i, emaVar.i)) ? false : true;
        this.r1 = emaVar;
        this.s1.j = emaVar;
        this.O0.log("PCRTCClient", "setPeerVideoSettings, " + this + " settings=" + emaVar.toString());
        i("setPeerVideoSettings", new tyf(this, new jla(this, z, 1), 1));
    }

    public final void J(SessionDescription sessionDescription) {
        this.O0.log("PCRTCClient", "setRemoteDescription, " + this + ", sdp=" + sessionDescription.type);
        this.q1 = false;
        this.p1 = false;
        vn6 vn6Var = this.R0;
        if (vn6Var.f == 0) {
            vn6Var.f = SystemClock.elapsedRealtime();
        }
        i("setRemoteDescription", new tyf(this, new mla(this, sessionDescription, 1), 1));
    }

    @Override // defpackage.rja
    public final void a(ge1 ge1Var, VideoFrame videoFrame) {
        stf stfVar = this.Q0;
        if (stfVar != null) {
            ((fje) ((eje) stfVar.b)).getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            cnc.a().b(new wo5(stfVar, ge1Var, new Size(videoFrame.getRotatedWidth(), videoFrame.getRotatedHeight()), jElapsedRealtime, 1));
        }
        this.t1.a(ge1Var, videoFrame);
    }

    @Override // defpackage.ll7
    public final void b(jl7 jl7Var) {
        this.O0.log("PCRTCClient", "onLocalMediaStreamChanged, " + this + " ms=" + d59.c(jl7Var));
        final org.webrtc.Size sizeH = jl7Var.h();
        pnc pncVar = jl7Var.t;
        final int i = pncVar != null ? pncVar.g : 0;
        pnc pncVar2 = jl7Var.t;
        final int i2 = pncVar2 != null ? pncVar2.f : 0;
        i("maybeUpdateSenders", new tyf(this, new pf3() { // from class: lla
            @Override // defpackage.pf3
            public final void accept(Object obj) {
                PeerConnection peerConnection = (PeerConnection) obj;
                zla zlaVar = this.a;
                zlaVar.F();
                org.webrtc.Size size = sizeH;
                int i3 = size.width;
                int i4 = size.height;
                int i5 = zlaVar.C0;
                nw3 nw3Var = zlaVar.s1;
                if (i5 != i3 || zlaVar.D0 != i4) {
                    nw3Var.f = i4;
                    nw3Var.c = i3;
                    StringBuilder sb = new StringBuilder("Camera video size changed: ");
                    sb.append(zlaVar.C0);
                    sb.append("x");
                    th2.l(sb, zlaVar.D0, " -> ", i3, "x");
                    sb.append(i4);
                    zlaVar.O0.log("PCRTCClient", sb.toString());
                    zlaVar.C0 = i3;
                    zlaVar.D0 = i4;
                    zlaVar.u(peerConnection, false);
                }
                int i6 = zlaVar.A0;
                int i7 = i;
                int i8 = i2;
                if (i6 == i7 && zlaVar.B0 == i8) {
                    return;
                }
                nw3Var.g = i7;
                nw3Var.h = i8;
                zlaVar.A0 = i7;
                zlaVar.B0 = i8;
                zlaVar.k(peerConnection, false);
            }
        }, 1));
    }

    public final az3 c(String str, DataChannel.Init init) {
        init.ordered = true;
        init.maxRetransmitTimeMs = 10000000;
        DataChannel dataChannelCreateDataChannel = this.Z0.createDataChannel(str, init);
        xwb xwbVar = this.O0;
        StringBuilder sbM = hr1.m("DATACH create data channel: name: ", str, ", id: ");
        sbM.append(dataChannelCreateDataChannel.id());
        xwbVar.log("PCRTCClient", sbM.toString());
        return new az3(dataChannelCreateDataChannel, this.O0);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00cd A[PHI: r13
  0x00cd: PHI (r13v4 vxf) = (r13v3 vxf), (r13v6 vxf), (r13v6 vxf) binds: [B:34:0x00ba, B:36:0x00c0, B:39:0x00c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x014a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String d(java.lang.String r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zla.d(java.lang.String, boolean):java.lang.String");
    }

    @Override // defpackage.dh5
    public final void f(long j) {
        yla ylaVar = this.d1;
        if (ylaVar != null) {
            ylaVar.p(this, j);
        }
    }

    public final PeerConnection.RTCConfiguration g(List list) {
        ArrayList arrayList = new ArrayList();
        this.P0.getClass();
        Iterator it = list.iterator();
        boolean z = false;
        boolean z2 = false;
        int i = 1;
        while (it.hasNext()) {
            PeerConnection.IceServer iceServer = (PeerConnection.IceServer) it.next();
            String str = iceServer.uri;
            if (str == null || iceServer.password == null || iceServer.username == null) {
                throw new NullPointerException(iceServer.toString());
            }
            if (str.startsWith("turn")) {
                if (!iceServer.username.isEmpty() && !iceServer.password.isEmpty()) {
                    arrayList.add(iceServer);
                    if (i > 0) {
                        arrayList.add(PeerConnection.IceServer.builder(iceServer.uri.concat("?transport=tcp")).setUsername(iceServer.username).setPassword(iceServer.password).setTlsCertPolicy(iceServer.tlsCertPolicy).setHostname(iceServer.hostname).createIceServer());
                        i--;
                    }
                    z = true;
                }
            } else if (iceServer.uri.startsWith("stun")) {
                arrayList.add(iceServer);
                z2 = true;
            }
        }
        xwb xwbVar = this.O0;
        if (!z || !z2) {
            xwbVar.log("PCRTCClient", this + ": stun or turn servers are absent");
        }
        xwbVar.log("PCRTCClient", this + ": iceServers=" + arrayList);
        PeerConnection.RTCConfiguration rTCConfiguration = new PeerConnection.RTCConfiguration(arrayList);
        rTCConfiguration.tcpCandidatePolicy = PeerConnection.TcpCandidatePolicy.ENABLED;
        rTCConfiguration.bundlePolicy = PeerConnection.BundlePolicy.MAXBUNDLE;
        rTCConfiguration.rtcpMuxPolicy = PeerConnection.RtcpMuxPolicy.REQUIRE;
        rTCConfiguration.continualGatheringPolicy = PeerConnection.ContinualGatheringPolicy.GATHER_CONTINUALLY;
        rTCConfiguration.keyType = PeerConnection.KeyType.ECDSA;
        rTCConfiguration.iceTransportsType = this.a ? PeerConnection.IceTransportsType.RELAY : PeerConnection.IceTransportsType.ALL;
        rTCConfiguration.sdpSemantics = PeerConnection.SdpSemantics.UNIFIED_PLAN;
        rTCConfiguration.suspendBelowMinBitrate = this.E0;
        return rTCConfiguration;
    }

    public final void h(String str) {
        this.O0.log("PCRTCClient", "handleSdpCreateFailure, " + this + ", error=" + str);
        i("handleSdpCreateFailure", new kla(this, str, 1));
    }

    public final void i(String str, Runnable runnable) {
        ExecutorService executorService = this.J0;
        if (executorService != null) {
            executorService.execute(runnable);
            return;
        }
        dia diaVar = this.K0;
        diaVar.getClass();
        diaVar.a.execute(new eyf(diaVar, str, runnable));
    }

    public final void j(String str, String str2) {
        this.O0.reportException("PCRTCClient", me4.j("reportError, ", str, " ", str2), new Exception(rf0.h("peer.connection.error.", str)));
        i("reportError", new ola(this, 6));
    }

    public final void k(PeerConnection peerConnection, boolean z) {
        xwb xwbVar = this.O0;
        try {
            l(peerConnection, z, true, this.i1);
        } catch (IllegalStateException e) {
            xwbVar.log("PCRTCClient", "IllegalStateException, " + this + " ex=" + e);
        } catch (Exception e2) {
            xwbVar.log("PCRTCClient", "Exception, " + this + " ex=" + e2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0181  */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(org.webrtc.PeerConnection r25, boolean r26, boolean r27, org.webrtc.RtpSender r28) {
        /*
            Method dump skipped, instructions count: 1258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zla.l(org.webrtc.PeerConnection, boolean, boolean, org.webrtc.RtpSender):void");
    }

    public final void m(SessionDescription sessionDescription) {
        this.O0.log("PCRTCClient", "handleSdpCreateSuccess, " + this + ", sdp=" + sessionDescription.type);
        i("handleSdpCreateSuccess", new tyf(this, new mla(this, sessionDescription, 0), 1));
    }

    public final void n(final SessionDescription sessionDescription, final boolean z) {
        this.O0.log("PCRTCClient", "handleSdpSetSuccess, " + this + ", sdp=" + sessionDescription.type + ", local ? " + z);
        i("handleSdpSetSuccess", new tyf(this, new pf3() { // from class: pla
            @Override // defpackage.pf3
            public final void accept(Object obj) {
                final zla zlaVar = this.a;
                Handler handler = zlaVar.G0;
                boolean z2 = z;
                final SessionDescription sessionDescription2 = sessionDescription;
                if (z2) {
                    final int i = 0;
                    handler.post(new Runnable() { // from class: tla
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i) {
                                case 0:
                                    zla zlaVar2 = zlaVar;
                                    zlaVar2.getClass();
                                    SessionDescription sessionDescription3 = sessionDescription2;
                                    String str = sessionDescription3.description;
                                    eh5 eh5Var = zlaVar2.U0;
                                    if (eh5Var.c) {
                                        eh5Var.b = 0L;
                                        eh5Var.a = 0L;
                                        eh5Var.c = false;
                                    }
                                    long jA = eh5.a(str);
                                    eh5Var.b = jA;
                                    if (jA != 0) {
                                        long j = eh5Var.a;
                                        if (j != 0) {
                                            eh5Var.c = true;
                                            eh5Var.d.f(j ^ jA);
                                        }
                                    }
                                    yla ylaVar = zlaVar2.d1;
                                    if (ylaVar != null) {
                                        ylaVar.n(zlaVar2, sessionDescription3);
                                        break;
                                    }
                                    break;
                                default:
                                    zla zlaVar3 = zlaVar;
                                    zlaVar3.getClass();
                                    SessionDescription sessionDescription4 = sessionDescription2;
                                    String str2 = sessionDescription4.description;
                                    eh5 eh5Var2 = zlaVar3.U0;
                                    if (eh5Var2.c) {
                                        eh5Var2.b = 0L;
                                        eh5Var2.a = 0L;
                                        eh5Var2.c = false;
                                    }
                                    long jA2 = eh5.a(str2);
                                    eh5Var2.a = jA2;
                                    long j2 = eh5Var2.b;
                                    if (j2 != 0 && jA2 != 0) {
                                        eh5Var2.c = true;
                                        eh5Var2.d.f(jA2 ^ j2);
                                    }
                                    yla ylaVar2 = zlaVar3.d1;
                                    if (ylaVar2 != null) {
                                        ylaVar2.b(zlaVar3, sessionDescription4);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                } else {
                    final int i2 = 1;
                    handler.post(new Runnable() { // from class: tla
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i2) {
                                case 0:
                                    zla zlaVar2 = zlaVar;
                                    zlaVar2.getClass();
                                    SessionDescription sessionDescription3 = sessionDescription2;
                                    String str = sessionDescription3.description;
                                    eh5 eh5Var = zlaVar2.U0;
                                    if (eh5Var.c) {
                                        eh5Var.b = 0L;
                                        eh5Var.a = 0L;
                                        eh5Var.c = false;
                                    }
                                    long jA = eh5.a(str);
                                    eh5Var.b = jA;
                                    if (jA != 0) {
                                        long j = eh5Var.a;
                                        if (j != 0) {
                                            eh5Var.c = true;
                                            eh5Var.d.f(j ^ jA);
                                        }
                                    }
                                    yla ylaVar = zlaVar2.d1;
                                    if (ylaVar != null) {
                                        ylaVar.n(zlaVar2, sessionDescription3);
                                        break;
                                    }
                                    break;
                                default:
                                    zla zlaVar3 = zlaVar;
                                    zlaVar3.getClass();
                                    SessionDescription sessionDescription4 = sessionDescription2;
                                    String str2 = sessionDescription4.description;
                                    eh5 eh5Var2 = zlaVar3.U0;
                                    if (eh5Var2.c) {
                                        eh5Var2.b = 0L;
                                        eh5Var2.a = 0L;
                                        eh5Var2.c = false;
                                    }
                                    long jA2 = eh5.a(str2);
                                    eh5Var2.a = jA2;
                                    long j2 = eh5Var2.b;
                                    if (j2 != 0 && jA2 != 0) {
                                        eh5Var2.c = true;
                                        eh5Var2.d.f(jA2 ^ j2);
                                    }
                                    yla ylaVar2 = zlaVar3.d1;
                                    if (ylaVar2 != null) {
                                        ylaVar2.b(zlaVar3, sessionDescription4);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                }
            }
        }, 1));
    }

    public final void o(SessionDescription sessionDescription, boolean z, String str) {
        String str2 = "handleSdpSetFailure " + sessionDescription.type + " " + z + " " + sessionDescription.description;
        xwb xwbVar = this.O0;
        xwbVar.log("PCRTCClient", str2);
        xwbVar.reportException("PCRTCClient", wn6.l(new StringBuilder("set."), z ? "local" : "remote", ".sdp.failed"), new Exception(str));
        i("onSetFailure", new kla(this, str, 0));
    }

    public final void p(boolean z) {
        wka wkaVar;
        this.m1 = true;
        this.q1 = false;
        this.p1 = false;
        this.d1 = null;
        this.t1.f();
        ocd ocdVar = this.H0;
        if (ocdVar != null && (wkaVar = ocdVar.j) != null) {
            wkaVar.Y.remove(this);
        }
        this.G0.removeCallbacksAndMessages(null);
        if (z) {
            i("releaseInternal", new ola(this, 7));
        } else {
            i("closeInternal", new ola(this, 8));
        }
    }

    public final void q() throws InterruptedException {
        az3 az3Var;
        this.O0.log("PCRTCClient", "closeInternal, " + this);
        Object obj = null;
        this.f1 = null;
        this.e1 = null;
        this.g1 = null;
        this.i1 = null;
        jl7 jl7Var = this.k1;
        if (jl7Var != null) {
            if (jl7Var.v == this) {
                jl7Var.v = null;
                noc nocVar = jl7Var.u;
                if (nocVar != null) {
                    nocVar.b.c(new sbc(nocVar, 10, obj));
                }
            }
            this.k1.c.remove(this);
            this.k1 = null;
        }
        dhc dhcVar = this.S0;
        if (dhcVar != null && dhcVar.j.compareAndSet(false, true)) {
            dhcVar.g.removeCallbacksAndMessages(null);
            Handler handler = dhcVar.f;
            handler.removeCallbacksAndMessages(null);
            handler.post(new t50(12, dhcVar));
            dhcVar.e.quitSafely();
        }
        km4 km4Var = this.T0;
        if (km4Var != null && ((AtomicBoolean) km4Var.Z).compareAndSet(false, true)) {
            Handler handler2 = (Handler) km4Var.X;
            handler2.removeCallbacksAndMessages(null);
            handler2.post(new t50(13, km4Var));
            ((HandlerThread) km4Var.o).quitSafely();
        }
        b0d b0dVar = this.c;
        if (b0dVar != null && (az3Var = (az3) b0dVar.b) != null) {
            owf owfVar = (owf) b0dVar.c;
            if (owfVar != null) {
                az3Var.c(owfVar);
            }
            b0dVar.b = null;
            b0dVar.c = null;
        }
        dhc dhcVar2 = this.S0;
        if (dhcVar2 != null) {
            try {
                dhcVar2.e.join(500L);
            } catch (InterruptedException e) {
                this.O0.reportException("PCRTCClient", "command.exec.shutdown", e);
            }
        }
        km4 km4Var2 = this.T0;
        if (km4Var2 != null) {
            try {
                ((HandlerThread) km4Var2.o).join(500);
            } catch (InterruptedException e2) {
                this.O0.reportException("PCRTCClient", "notif.recv.shutdown", e2);
            }
        }
        koc kocVar = this.b;
        if (kocVar != null) {
            kocVar.f = true;
            for (nxf nxfVar : kocVar.a.values()) {
                if (nxfVar != null) {
                    nxfVar.a();
                }
            }
            az3 az3Var2 = kocVar.d;
            if (az3Var2 != null) {
                owf owfVar2 = kocVar.g;
                if (owfVar2 != null) {
                    az3Var2.c(owfVar2);
                }
                kocVar.d = null;
                kocVar.g = null;
            }
        }
        ni niVar = this.z0;
        if (niVar != null) {
            az3 az3Var3 = niVar.c;
            if (az3Var3 != null) {
                az3Var3.c(niVar);
            }
            niVar.c = null;
        }
        kj kjVar = this.x0;
        if (kjVar != null) {
            kjVar.b();
        }
        kj kjVar2 = this.x0;
        if (kjVar2 != null) {
            kjVar2.b();
        }
        ni niVar2 = this.z0;
        if (niVar2 != null) {
            az3 az3Var4 = niVar2.c;
            if (az3Var4 != null) {
                az3Var4.c(niVar2);
            }
            niVar2.c = null;
        }
        if (this.Z0 != null) {
            this.Z0.dispose();
            this.O0.log("PCRTCClient", this + ": " + d59.c(this.Z0) + " was disposed");
            this.Z0 = null;
        }
        this.O0.log("PCRTCClient", this + ": " + d59.c(this) + " was closed");
    }

    public final void r(IceCandidate iceCandidate) {
        this.O0.log("PCRTCClient", "addRemoteIceCandidate, " + this);
        i("addRemoteIceCandidate", new tyf(this, new nla(this, iceCandidate, 0), 1));
    }

    public final void s(cc9 cc9Var) {
        onc oncVar = this.u1;
        if (oncVar == null) {
            this.O0.reportException("PCRTCClient", "No permission provider passed", new IllegalStateException("No permission provider passed"));
            return;
        }
        boolean z = cc9Var.b;
        if (z != this.o1) {
            this.o1 = z;
            i("screenCaptureEnable", new px4(this, cc9Var, oncVar, 21));
        }
    }

    public final void t() {
        MediaConstraints mediaConstraints = new MediaConstraints();
        this.b1 = mediaConstraints;
        mediaConstraints.optional.add(new MediaConstraints.KeyValuePair("DtlsSrtpKeyAgreement", "true"));
        if (this.L0 == 2) {
            this.O0.log("PCRTCClient", this + ": video capture is disabled.");
        }
        this.c1 = new MediaConstraints();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        boolean z = d59.a;
        sb.append(Integer.toString(System.identityHashCode(this)));
        sb.append('@');
        int i = this.L0;
        sb.append(i != 0 ? i != 1 ? i != 2 ? "?" : "Receive" : "Send" : "SendReceive");
        sb.append("PeerConnection@");
        PeerConnection peerConnection = this.Z0;
        sb.append(peerConnection != null ? Integer.toString(System.identityHashCode(peerConnection)) : "Ø");
        return sb.toString();
    }

    public final void u(PeerConnection peerConnection, boolean z) {
        xwb xwbVar = this.O0;
        try {
            l(peerConnection, z, false, this.e1);
        } catch (IllegalStateException e) {
            xwbVar.log("PCRTCClient", "IllegalStateException, " + this + " ex=" + e);
        } catch (Exception e2) {
            xwbVar.log("PCRTCClient", "Exception, " + this + " ex=" + e2);
        }
    }

    public final void v(PeerConnection peerConnection) {
        b79 b79Var = this.F0;
        b79Var.getClass();
        int iG = b79Var.g(this.i1) + b79Var.g(this.e1) + b79Var.g(this.g1) + b79Var.g(this.f1);
        peerConnection.setBitrate(6000, null, Integer.valueOf(iG));
        this.O0.log("PCRTCClient", "Bitrate constraints were set to [6000:" + iG + "]");
    }

    public final void w() {
        this.O0.log("PCRTCClient", "createAnswer, " + this);
        this.q1 = false;
        i("createAnswer", new tyf(this, new rla(this, 1), 1));
    }

    public final void x(boolean z) {
        this.O0.log("PCRTCClient", "createOffer, " + this + " iceRestart=" + z);
        this.q1 = false;
        i("createOffer", new tyf(this, new jla(this, z, 0), 1));
    }

    public final void y(List list) {
        if (C1 == null) {
            this.O0.log("PCRTCClient", "Creating peer connection without initializing factory.");
            return;
        }
        if (!this.n1) {
            this.n1 = true;
            i("createPeerConnection", new hg9(this, 11, list));
            return;
        }
        this.O0.log("PCRTCClient", this + ": creation of a peer connection is already scheduled");
    }

    public final void z() {
        this.O0.log("PCRTCClient", "createPeerConnectionInternal, " + this);
        if (this.a1) {
            this.O0.log("PCRTCClient", this + ": fatal error occurred");
            return;
        }
        PeerConnectionFactory peerConnectionFactory = this.H0.d;
        if (peerConnectionFactory == null) {
            this.O0.log("PCRTCClient", this + ": no peer connection factory");
            return;
        }
        this.O0.log("PCRTCClient", this + ": peer connection constraints: " + this.b1.toString());
        PeerConnection.RTCConfiguration rTCConfigurationG = g(this.h1);
        if ((this.K0 == null || dia.X.get() != dia.o) && this.J0 == null) {
            this.G0.post(new eq6(23, new RuntimeException()));
        }
        this.Z0 = peerConnectionFactory.createPeerConnection(rTCConfigurationG, this.b1, new ula(this));
        if (this.Z0 == null) {
            throw new IllegalStateException("peerconnection is null");
        }
        boolean z = true;
        if (this.L0 != 2) {
            jl7 jl7Var = (jl7) this.I0.a().b;
            this.k1 = jl7Var;
            if (jl7Var != null) {
                this.O0.log("PCRTCClient", this + ": has " + d59.c(this.k1));
                org.webrtc.Size sizeH = this.k1.h();
                this.C0 = sizeH.width;
                this.D0 = sizeH.height;
                pnc pncVar = this.k1.t;
                this.B0 = pncVar != null ? pncVar.f : 0;
                pnc pncVar2 = this.k1.t;
                this.A0 = pncVar2 != null ? pncVar2.g : 0;
                nw3 nw3Var = this.s1;
                nw3Var.f = this.D0;
                nw3Var.c = this.C0;
                pnc pncVar3 = this.k1.t;
                nw3Var.h = pncVar3 != null ? pncVar3.f : 0;
                nw3 nw3Var2 = this.s1;
                pnc pncVar4 = this.k1.t;
                nw3Var2.g = pncVar4 != null ? pncVar4.g : 0;
                PeerConnection peerConnection = this.Z0;
                jl7 jl7Var2 = this.k1;
                List<String> listSingletonList = Collections.singletonList(jl7Var2.m);
                l50 l50Var = jl7Var2.i;
                AudioTrack audioTrack = l50Var != null ? (AudioTrack) ((MediaStreamTrack) l50Var.X) : null;
                if (audioTrack != null) {
                    b79 b79Var = this.F0;
                    RtpSender rtpSenderAddTrack = peerConnection.addTrack(audioTrack, listSingletonList);
                    b79Var.c(rtpSenderAddTrack, MediaStreamTrack.AUDIO_TRACK_KIND);
                    this.f1 = rtpSenderAddTrack;
                }
                VideoTrack videoTrack = (VideoTrack) ((MediaStreamTrack) jl7Var2.y.X);
                if (videoTrack != null) {
                    b79 b79Var2 = this.F0;
                    RtpSender rtpSenderAddTrack2 = peerConnection.addTrack(videoTrack, listSingletonList);
                    b79Var2.d(rtpSenderAddTrack2, MediaStreamTrack.VIDEO_TRACK_KIND, 30000, 2048000, null, false);
                    this.e1 = rtpSenderAddTrack2;
                }
                v(peerConnection);
                RtpSender rtpSender = this.e1;
                if (this.v1 && rtpSender != null) {
                    rtpSender.setVideoEncoderObserver(new xp0(this, z));
                }
                this.O0.log("PCRTCClient", this + ": " + d59.c(this.f1) + "(audio) created");
                this.O0.log("PCRTCClient", this + ": " + d59.c(this.e1) + "(video) created");
                F();
                this.k1.c.add(this);
                if (this.y1) {
                    jl7 jl7Var3 = this.k1;
                    az3 az3VarC = c("consumerScreenShare", new DataChannel.Init());
                    kl7 kl7Var = jl7Var3.v;
                    if (kl7Var != null) {
                        zla zlaVar = (zla) kl7Var;
                        zlaVar.O0.log("PCRTCClient", "Data channel screen capturer unbound from " + zlaVar);
                    }
                    jl7Var3.v = this;
                    this.O0.log("PCRTCClient", "Data channel screen capturer bound to " + this);
                    noc nocVar = jl7Var3.u;
                    if (nocVar == null) {
                        nocVar = new noc(jl7Var3.a, jl7Var3.d.getApplicationContext(), jl7Var3.n, jl7Var3.E, jl7Var3.C);
                        jl7Var3.u = nocVar;
                    }
                    nocVar.b.c(new sbc(nocVar, 10, az3VarC));
                }
            }
        }
        if (this.S0 != null) {
            az3 az3VarC2 = c("producerCommand", new DataChannel.Init());
            dhc dhcVar = this.S0;
            if (dhcVar.j.get()) {
                throw new IllegalStateException("Instance is disposed");
            }
            dhcVar.f.post(new sbc(dhcVar, 6, az3VarC2));
        }
        if (this.T0 != null) {
            az3 az3VarC3 = c("producerNotification", new DataChannel.Init());
            km4 km4Var = this.T0;
            if (((AtomicBoolean) km4Var.Z).get()) {
                throw new IllegalStateException("Instance is disposed");
            }
            ((Handler) km4Var.X).post(new sbc(km4Var, 7, az3VarC3));
        }
        koc kocVar = this.b;
        if (kocVar != null) {
            az3 az3VarC4 = c("producerScreenShare", new DataChannel.Init());
            az3 az3Var = kocVar.d;
            if (az3Var != null) {
                owf owfVar = kocVar.g;
                if (owfVar != null) {
                    az3Var.c(owfVar);
                }
                kocVar.d = null;
                kocVar.g = null;
            }
            kocVar.d = az3VarC4;
            owf owfVar2 = new owf(3, kocVar);
            kocVar.g = owfVar2;
            az3VarC4.a(owfVar2);
        }
        if (this.c != null) {
            az3 az3VarC5 = c("asr", new DataChannel.Init());
            b0d b0dVar = this.c;
            az3 az3Var2 = (az3) b0dVar.b;
            if (az3Var2 != null) {
                owf owfVar3 = (owf) b0dVar.c;
                if (owfVar3 != null) {
                    az3Var2.c(owfVar3);
                }
                b0dVar.b = null;
                b0dVar.c = null;
            }
            b0dVar.b = az3VarC5;
            owf owfVar4 = new owf(1, b0dVar);
            b0dVar.c = owfVar4;
            az3VarC5.a(owfVar4);
        }
        int i = this.z1;
        if (i == 1 || i == 3) {
            DataChannel.Init init = new DataChannel.Init();
            if (this.z1 == 3) {
                init.id = 1;
                init.negotiated = true;
            }
            az3 az3VarC6 = c("animoji", init);
            kj kjVar = this.x0;
            if (kjVar != null) {
                kjVar.d(az3VarC6);
            }
            ni niVar = this.z0;
            if (niVar != null) {
                az3 az3Var3 = niVar.c;
                if (az3Var3 != null) {
                    az3Var3.c(niVar);
                }
                niVar.c = az3VarC6;
                h2d h2dVar = niVar.b;
                ((AtomicInteger) h2dVar.X).set(0);
                ((AtomicInteger) h2dVar.Y).set(0);
                az3VarC6.a(niVar);
            }
        }
        this.O0.log("PCRTCClient", this + ": peer connection created");
    }
}
