package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.Camera;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.AndroidVideoDecoder;
import org.webrtc.EglBase;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NetworkChangeDetector;
import org.webrtc.NetworkMonitor;
import org.webrtc.PeerConnection;
import org.webrtc.StatsReport;
import ru.ok.android.externcalls.analytics.CallAnalyticsSender;
import ru.ok.android.externcalls.analytics.events.EventItemValueKt;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;
import ru.ok.android.externcalls.analytics.events.SdkIntervalStatEvent;
import ru.ok.android.externcalls.sdk.b;
import ru.ok.android.externcalls.sdk.events.end.ConversationEndReason;

/* loaded from: classes2.dex */
public final class gx0 implements rl1, ll7, NetworkMonitor.NetworkObserver {
    public static final ExecutorService s2 = Executors.newSingleThreadExecutor();
    public static final ExecutorService t2 = Executors.newSingleThreadExecutor();
    public boolean A0;
    public volatile cx0 A1;
    public final EglBase B0;
    public boolean B1;
    public final tc1 C0;
    public final cc9 C1;
    public final kp0 D1;
    public boolean E0;
    public boolean E1;
    public boolean F0;
    public final boolean F1;
    public final boolean G0;
    public final boolean G1;
    public final ct3 H0;
    public final gvf H1;
    public final boolean I0;
    public final bd4 I1;
    public String J0;
    public final eje J1;
    public long K0;
    public final onc K1;
    public long L0;
    public ge1 M1;
    public List N1;
    public volatile boolean O1;
    public List P0;
    public final qb1 P1;
    public final v4b Q1;
    public boolean R0;
    public final gvf R1;
    public final int S0;
    public final xw2 S1;
    public boolean T0;
    public final jg8 T1;
    public fe6 U0;
    public final dr9 U1;
    public boolean V0;
    public final pf8 V1;
    public final wjf W0;
    public final rk1 W1;
    public final wjf X0;
    public final zfd X1;
    public final axb Y0;
    public final km4 Y1;
    public mfd Z;
    public final xwb Z0;
    public final e3 Z1;
    public boolean a;
    public final me0 a1;
    public final ob1 a2;
    public rk9 b;
    public final boolean b1;
    public final qe4 b2;
    public final oj1 c2;
    public final wf1 d2;
    public boolean e1;
    public final kz0 e2;
    public b f1;
    public final stf f2;
    public boolean g1;
    public final sh5 g2;
    public pf3 h1;
    public final boolean h2;
    public final mv4 i1;
    public final td4 i2;
    public long j1;
    public qqd j2;
    public final nu7 k2;
    public final pd l2;
    public volatile boolean m2;
    public final ox3 n1;
    public final w4g n2;
    public final ocd o1;
    public final qe4 o2;
    public final d p1;
    public ema p2;
    public final k40 q1;
    public ema q2;
    public final zk7 r1;
    public final kk9 r2;
    public final c2b s1;
    public final pe1 t1;
    public boolean w1;
    public final Context x0;
    public sl1 x1;
    public final fe1 y0;
    public sl1 y1;
    public String z0;
    public pd4 z1;
    public final nw0 c = new nw0(this, 2);
    public final nw0 o = new nw0(this, 0);
    public final kxf X = new kxf(this);
    public final ow0 Y = new ow0(this);
    public final Handler w0 = new Handler(Looper.getMainLooper());
    public final EnumSet D0 = EnumSet.noneOf(fx0.class);
    public boolean M0 = false;
    public final lde N0 = new lde(10, this);
    public boolean O0 = false;
    public final ArrayList Q0 = new ArrayList();
    public boolean c1 = true;
    public boolean d1 = true;
    public final rxf k1 = new rxf(this);
    public final ld3 l1 = new ld3(1, this);
    public final sbf m1 = new sbf(this);
    public final CopyOnWriteArraySet u1 = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet v1 = new CopyOnWriteArraySet();
    public int L1 = 0;

    /* JADX WARN: Type inference failed for: r12v19, types: [bx0] */
    /* JADX WARN: Type inference failed for: r4v13, types: [xw0] */
    /* JADX WARN: Type inference failed for: r5v10, types: [bx0] */
    /* JADX WARN: Type inference failed for: r5v5, types: [xw0] */
    public gx0(Context context, fe1 fe1Var, boolean z, boolean z2, ke1 ke1Var, dt3 dt3Var, boolean z3, boolean z4, axb axbVar, xwb xwbVar, ywb ywbVar, cs9 cs9Var, boolean z5, ufc ufcVar, bi biVar, fje fjeVar, CallAnalyticsSender callAnalyticsSender, c2b c2bVar, onc oncVar) {
        ob1 ob1Var = new ob1();
        this.a2 = ob1Var;
        qe4 qe4Var = new qe4(ob1Var);
        this.b2 = qe4Var;
        this.r2 = new kk9();
        this.J1 = fjeVar;
        final pe1 pe1Var = new pe1(ke1Var, ob1Var, qe4Var, xwbVar);
        this.t1 = pe1Var;
        this.y0 = fe1Var;
        this.i1 = new mv4(9);
        this.F0 = z;
        this.G0 = z2;
        cc9 cc9Var = ke1Var.c;
        this.C1 = cc9Var;
        this.D1 = new kp0();
        this.H0 = dt3Var;
        this.I0 = z4;
        this.Y0 = axbVar;
        this.Z0 = xwbVar;
        d4b d4bVar = new d4b(xwbVar);
        this.s1 = c2bVar;
        this.F1 = z5;
        this.h2 = fe1Var.i;
        gvf gvfVar = new gvf(18);
        this.H1 = gvfVar;
        this.R1 = new gvf(5, xwbVar);
        pe0 pe0Var = fe1Var.A;
        this.a1 = new me0(pe0Var.a != null, pe0Var.c.a);
        this.S1 = new xw2(1, xwbVar);
        final int i = 0;
        final int i2 = 1;
        this.V1 = new pf8(xwbVar, d4bVar, new u16(this) { // from class: xw0
            public final /* synthetic */ gx0 b;

            {
                this.b = this;
            }

            @Override // defpackage.u16
            public final Object invoke(Object obj) {
                switch (i) {
                    case 0:
                        this.b.x1.C((jsd) obj);
                        break;
                    default:
                        this.b.x1.P((zrd) obj);
                        break;
                }
                return jue.a;
            }
        }, new u16(this) { // from class: xw0
            public final /* synthetic */ gx0 b;

            {
                this.b = this;
            }

            @Override // defpackage.u16
            public final Object invoke(Object obj) {
                switch (i2) {
                    case 0:
                        this.b.x1.C((jsd) obj);
                        break;
                    default:
                        this.b.x1.P((zrd) obj);
                        break;
                }
                return jue.a;
            }
        }, new ow0(this), fjeVar);
        Context applicationContext = context.getApplicationContext();
        this.x0 = applicationContext;
        NetworkMonitor.init(applicationContext);
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        otf otfVar = new otf();
        otfVar.a = axbVar;
        otfVar.b = callAnalyticsSender;
        callAnalyticsSender.setIdle(false);
        rk1 rk1Var = new rk1(applicationContext, otfVar, fjeVar, connectivityManager, telephonyManager, xwbVar, new mw0(this, 1), dt3Var);
        this.W1 = rk1Var;
        rk1Var.m.c.getClass();
        xwbVar.log("OKRTCCall", "Call<init> caller = " + z + " " + Build.MANUFACTURER + " " + Build.MODEL + " " + Build.DEVICE);
        this.x1 = new tp4(pe1Var, fe1Var, xwbVar, axbVar, ob1Var);
        ox3 ox3Var = new ox3();
        ox3Var.d = new Hashtable();
        ox3Var.e = new qf8();
        ox3Var.f = fe1Var;
        ox3Var.g = axbVar;
        ox3Var.h = xwbVar;
        ox3Var.i = ke1Var;
        this.n1 = ox3Var;
        v("rtc.init.sw.codec.false");
        v("rtc.abi." + Build.CPU_ABI);
        w4g w4gVar = new w4g(xwbVar, axbVar);
        this.n2 = w4gVar;
        f73 f73VarK = new y63(2, new m5(3, w4gVar)).k(cnc.a());
        bw1 bw1Var = new bw1(1);
        f73VarK.i(bw1Var);
        ((n83) w4gVar.o).a(bw1Var);
        EglBase eglBaseCreate = EglBase.create();
        this.B0 = eglBaseCreate;
        xwbVar.log("OKRTCCall", d59.c(eglBaseCreate) + " was created");
        this.C0 = new tc1(xwbVar, eglBaseCreate.getEglBaseContext(), EglBase.CONFIG_PLAIN, null);
        int numberOfCameras = Camera.getNumberOfCameras();
        this.S0 = numberOfCameras;
        u(tqd.callDevices, numberOfCameras + "_1");
        this.W0 = new wjf("pc_created", xwbVar);
        this.X0 = new wjf("accepted", xwbVar);
        td4 td4Var = new td4(xwbVar);
        this.i2 = td4Var;
        ocd ocdVar = new ocd(eglBaseCreate, xwbVar, fe1Var, td4Var);
        this.o1 = ocdVar;
        zk7 zk7Var = new zk7(context, xwbVar);
        this.r1 = zk7Var;
        pd pdVar = new pd();
        pdVar.a = false;
        pdVar.Y = context;
        pdVar.o = fe1Var.j;
        pdVar.b = cs9Var;
        pdVar.X = zk7Var;
        pdVar.a = fe1Var.B.a;
        pdVar.c = xwbVar;
        if (((cs9) pdVar.b) == null || ((zk7) pdVar.X) == null) {
            throw new IllegalStateException();
        }
        k40 k40Var = new k40(pdVar);
        this.q1 = k40Var;
        ygd ygdVar = new ygd(this);
        kcd kcdVar = new kcd();
        kcdVar.a = ocdVar;
        kcdVar.b = k40Var;
        kcdVar.j = fe1Var.B.e;
        kcdVar.c = cc9Var;
        kcdVar.i = null;
        kcdVar.d = context;
        kcdVar.e = xwbVar;
        kcdVar.k = fe1Var.c;
        kcdVar.l = eglBaseCreate.getEglBaseContext();
        kcdVar.f = fe1Var;
        kcdVar.g = new ow0(this);
        kcdVar.m = zk7Var;
        kcdVar.o = ufcVar;
        kcdVar.n = fjeVar;
        kcdVar.p = new rgc(12, d4bVar);
        kcdVar.h = ygdVar;
        if (kcdVar.a == null || kcdVar.b == null || kcdVar.m == null || kcdVar.d == null || kcdVar.c == null || kcdVar.e == null || kcdVar.f == null || kcdVar.g == null || kcdVar.o == null || kcdVar.h == null) {
            throw new IllegalStateException();
        }
        d dVar = new d(kcdVar);
        this.p1 = dVar;
        dVar.C0.add(this);
        qqe qqeVar = new qqe(this);
        dVar.L0 = qqeVar;
        if (dVar.D0 != null) {
            dVar.D0.x = qqeVar;
        }
        this.G1 = z3;
        cc9Var.a.add(new bc9() { // from class: pw0
            @Override // defpackage.bc9
            public final void j(cc9 cc9Var2) {
                u7 u7Var = this.a.W1.m;
                boolean z6 = cc9Var2.f;
                w7 w7Var = u7Var.b;
                if (!z6) {
                    w7Var.a();
                } else {
                    if (w7Var.b) {
                        return;
                    }
                    w7Var.b = true;
                    ((fje) ((eje) w7Var.c)).getClass();
                    w7Var.a = SystemClock.elapsedRealtime();
                }
            }
        });
        cc9Var.a.add(new ax3(new rgc(10, pe1Var)));
        AndroidVideoDecoder.errorCallback = new qw0(this);
        NetworkMonitor.getInstance().addObserver(this);
        this.b1 = fe1Var.k;
        this.Q1 = new v4b(xwbVar, 5, ywbVar);
        this.T1 = new jg8(new k40(new vle(this), new c9(28, this), xwbVar, fe1Var));
        this.U1 = new dr9(16);
        this.I1 = new bd4(this, ocdVar, xwbVar, gvfVar, biVar, cc9Var, eglBaseCreate);
        final int i3 = 0;
        qb1 qb1Var = new qb1(pe1Var, xwbVar, new bk(1, this), new jk9(), new s16() { // from class: bx0
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        return pe1Var.k;
                    default:
                        return Integer.valueOf(pe1Var.r());
                }
            }
        }, zk7Var);
        this.P1 = qb1Var;
        zfd zfdVar = new zfd(xwbVar, pe1Var.a, qb1Var);
        this.X1 = zfdVar;
        oj1 oj1Var = new oj1(xwbVar, pe1Var, qe4Var, qb1Var, ob1Var, new afc(zfdVar.g, new mw0(this, 2)), new otf(zfdVar.o, new mw0(this, 3)), this.J1);
        this.c2 = oj1Var;
        bk bkVar = new bk(1, this);
        ob1 ob1Var2 = this.a2;
        fe1 fe1Var2 = this.y0;
        km4 km4Var = new km4();
        km4Var.b = new jj7(pe1Var, zfdVar.a, bkVar);
        km4Var.c = new b0d(bkVar, xwbVar, zfdVar.b, zfdVar.d, 4);
        km4Var.a = new wjf(zfdVar.m, zfdVar.n, zfdVar.o, oj1Var, fe1Var2.t);
        km4Var.o = new b0d(xwbVar, zfdVar.c, zfdVar.h, ob1Var2.j, 8);
        km4Var.X = new v2b(zfdVar.p, ob1Var2.d, false, 15);
        km4Var.Y = ob1Var2.p;
        km4Var.Z = new jg8(pe1Var, zfdVar.q, ob1Var2.k, 5);
        km4Var.w0 = new s5c(ob1Var2.q, zfdVar.k, false, 8);
        km4Var.x0 = new otf(ob1Var2.r, zfdVar.l);
        this.Y1 = km4Var;
        e3 e3Var = new e3();
        e3Var.a = new c9(26, ob1Var.l);
        this.Z1 = e3Var;
        this.d2 = new wf1(zfdVar.i, ob1Var);
        this.e2 = new kz0(zfdVar.j, ob1Var);
        x41 x41Var = rk1Var.j;
        stf stfVar = new stf();
        stfVar.a = x41Var;
        stfVar.b = fjeVar;
        stfVar.c = new LinkedHashMap();
        stfVar.o = new LinkedHashSet();
        this.f2 = stfVar;
        final int i4 = 1;
        this.g2 = new sh5(rk1Var.j, d4bVar, fjeVar, z, new mw0(this, 4), new s16() { // from class: bx0
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        return pe1Var.k;
                    default:
                        return Integer.valueOf(pe1Var.r());
                }
            }
        }, xwbVar);
        this.k2 = new nu7(this);
        this.K1 = oncVar;
        mw0 mw0Var = new mw0(this, 0);
        pd pdVar2 = new pd();
        pdVar2.b = xwbVar;
        pdVar2.c = mw0Var;
        ajb ajbVar = new ajb();
        pdVar2.o = ajbVar;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        qmc qmcVarA = cnc.a();
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(qmcVarA, "scheduler is null");
        pdVar2.X = new dt9(ajbVar, timeUnit, qmcVarA, 0).n(de.a()).p(new fzd(4, pdVar2));
        this.l2 = pdVar2;
        pdVar2.Y = new rgc(10, pe1Var);
        odf odfVar = new odf((short) 500, new Handler(Looper.getMainLooper()), new pfe(14, new rgc(11, pdVar2)));
        ocd ocdVar2 = this.o1;
        ocdVar2.getClass();
        ocdVar2.a.execute(new v82(ocdVar2, odfVar, 200L, 6));
        this.o2 = new qe4(7, xwbVar);
    }

    public static boolean t(ke1 ke1Var) {
        for (je1 je1Var : ke1Var.e) {
            if (je1Var == je1.b || je1Var == je1.a) {
                return true;
            }
        }
        return false;
    }

    public final void A(sl1 sl1Var, PeerConnection.IceConnectionState iceConnectionState) {
        int i;
        this.Z0.log("OKRTCCall", "handleTopologyIceConnectionChange, " + sl1Var + ", state=" + iceConnectionState);
        u(tqd.callIceConnectionState, iceConnectionState.toString());
        if (sl1Var != this.x1) {
            if (sl1Var != this.y1) {
                this.Z0.reportException("OKRTCCall", "topology.ice.conn.change", new Exception("unexpected.topology"));
                return;
            }
            return;
        }
        boolean z = iceConnectionState == PeerConnection.IceConnectionState.CONNECTED;
        this.W1.k = z;
        if (!z) {
            if (iceConnectionState == PeerConnection.IceConnectionState.DISCONNECTED) {
                if (this.O0) {
                    this.K0 = (SystemClock.elapsedRealtime() - this.L0) + this.K0;
                }
                this.O0 = false;
                k(g41.b, null);
                return;
            }
            if (iceConnectionState == PeerConnection.IceConnectionState.FAILED) {
                sl1 sl1Var2 = this.x1;
                ane aneVar = ane.c;
                if (sl1Var2.H(aneVar) && NetworkMonitor.isOnline() && (i = this.L1) < 3) {
                    this.L1 = i + 1;
                    e(aneVar, true);
                    c(this.x1);
                }
                this.w0.removeCallbacks(this.N0);
                boolean zH = sl1Var.H(ane.b);
                if (!(this.J0 == null && this.j1 == 0 && this.G1) && zH) {
                    return;
                }
                Handler handler = this.w0;
                lde ldeVar = this.N0;
                this.y0.b.getClass();
                handler.postDelayed(ldeVar, 30000);
                return;
            }
            return;
        }
        rk1 rk1Var = this.W1;
        ok1 ok1Var = rk1Var.h;
        ok1Var.i.b();
        ok1Var.j.c();
        afc afcVar = (afc) ok1Var.l.o;
        afcVar.a = null;
        afcVar.b = null;
        ok1Var.k.d();
        ydc ydcVar = ok1Var.m;
        ((wwc) ydcVar.b).b = null;
        ((wwc) ydcVar.c).b = null;
        ((k2e) rk1Var.g.o).a = null;
        this.O0 = true;
        if (this.c1) {
            final stf stfVar = this.W1.f;
            stfVar.getClass();
            long jX = sl1Var.x();
            if (jX != -1) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime() - jX;
                sl1Var.C(new jsd() { // from class: nk1
                    @Override // defpackage.jsd
                    public final void a(StatsReport[] statsReportArr, StatsReport[] statsReportArr2, xp0[] xp0VarArr, Map map, sl1 sl1Var3) {
                        stf stfVar2 = stfVar;
                        uwb uwbVar = new uwb((xwb) stfVar2.o, statsReportArr);
                        HashMap map2 = new HashMap();
                        otf otfVar = (otf) stfVar2.a;
                        map2.put("vcid", ((axb) otfVar.a).conversationId);
                        String str = (String) uwbVar.d;
                        if (str == null) {
                            str = "";
                        }
                        map2.put("local_connection_type", str);
                        String str2 = (String) uwbVar.c;
                        if (str2 == null) {
                            str2 = "";
                        }
                        map2.put("remote_connection_type", str2);
                        String str3 = (String) uwbVar.e;
                        if (str3 == null) {
                            str3 = "";
                        }
                        map2.put("local_address", str3);
                        String str4 = (String) uwbVar.f;
                        map2.put("remote_address", str4 != null ? str4 : "");
                        map2.put("network_type", d59.b((ConnectivityManager) stfVar2.b, (TelephonyManager) stfVar2.c));
                        map2.put("stat_time_delta", String.valueOf(jElapsedRealtime));
                        ((axb) otfVar.a).log(axb.COLLECTOR_WEBRTC, "callStatConnect", map2);
                    }
                });
            }
        }
        this.c1 = false;
        this.L0 = SystemClock.elapsedRealtime();
        k(g41.a, null);
        this.w0.removeCallbacks(this.N0);
        if (this.b1) {
            me0 me0Var = this.a1;
            me0Var.c.b = 0.0d;
            me0Var.b.b = 0.0d;
            me0Var.m = false;
            me0Var.p = Double.NaN;
            me0Var.o = Double.NaN;
            me0Var.a();
        }
        this.L1 = 0;
        sl1 sl1Var3 = this.y1;
        if (sl1Var3 != null) {
            sl1Var3.L();
            this.y1 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void B(boolean r7) {
        /*
            r6 = this;
            xwb r0 = r6.Z0
            java.lang.String r1 = "OKRTCCall"
            java.lang.String r2 = "onUserAnswered"
            r0.log(r1, r2)
            boolean r0 = r6.O1
            r1 = 1
            if (r0 == 0) goto L4c
            nu7 r0 = r6.k2
            fx0 r2 = defpackage.fx0.X
            java.lang.Object r0 = r0.a
            gx0 r0 = (defpackage.gx0) r0
            java.util.EnumSet r0 = r0.D0
            boolean r0 = r0.contains(r2)
            if (r0 != 0) goto L1f
            return
        L1f:
            nu7 r0 = r6.k2
            java.lang.Object r2 = r0.a
            gx0 r2 = (defpackage.gx0) r2
            pe1 r3 = r2.t1
            java.util.Collection r3 = r3.i()
            boolean r3 = r3.isEmpty()
            r3 = r3 ^ r1
            if (r3 == 0) goto L33
            goto L4c
        L33:
            java.lang.Object r6 = r0.b
            yja r6 = (defpackage.yja) r6
            if (r6 != 0) goto L4b
            yja r6 = new yja
            r6.<init>(r0)
            ob1 r7 = r2.a2
            yja r7 = r7.c
            java.lang.Object r7 = r7.b
            java.util.concurrent.CopyOnWriteArraySet r7 = (java.util.concurrent.CopyOnWriteArraySet) r7
            r7.add(r6)
            r0.b = r6
        L4b:
            return
        L4c:
            nu7 r0 = r6.k2
            java.lang.Object r2 = r0.b
            yja r2 = (defpackage.yja) r2
            r3 = 0
            if (r2 == 0) goto L66
            java.lang.Object r4 = r0.a
            gx0 r4 = (defpackage.gx0) r4
            ob1 r4 = r4.a2
            yja r4 = r4.c
            java.lang.Object r4 = r4.b
            java.util.concurrent.CopyOnWriteArraySet r4 = (java.util.concurrent.CopyOnWriteArraySet) r4
            r4.remove(r2)
            r0.b = r3
        L66:
            boolean r0 = r6.E1
            r0 = r0 ^ r1
            r6.E1 = r1
            boolean r2 = r6.i()
            if (r2 != 0) goto L72
            return
        L72:
            boolean r2 = r6.m2
            r4 = 0
            if (r2 == 0) goto L8f
            if (r7 == 0) goto L90
            zk7 r2 = r6.r1
            boolean r2 = r2.d
            if (r2 != 0) goto L90
            zk7 r7 = r6.r1
            boolean r7 = r7.a()
            if (r7 == 0) goto L8f
            zk7 r7 = r6.r1
            boolean r7 = r7.d
            if (r7 == 0) goto L8f
            r7 = r1
            goto L90
        L8f:
            r7 = r4
        L90:
            r6.w1 = r1
            tqd r2 = defpackage.tqd.callAcceptIncoming
            if (r7 == 0) goto L99
            java.lang.String r5 = "video"
            goto L9b
        L99:
            java.lang.String r5 = "audio"
        L9b:
            r6.u(r2, r5)
            r6.m(r7)
            pe1 r7 = r6.t1
            ke1 r7 = r7.a
            if (r0 == 0) goto Lae
            boolean r0 = r7.b()
            if (r0 == 0) goto Lae
            goto Laf
        Lae:
            r1 = r4
        Laf:
            boolean r0 = r7.b()
            if (r0 != 0) goto Lbe
            wia r0 = defpackage.ke1.r
            r7.e(r0)
            r6.w()
            goto Lc1
        Lbe:
            r6.x()
        Lc1:
            if (r1 == 0) goto Lcd
            sl1 r7 = r6.x1
            r6.c(r7)
            g41 r7 = defpackage.g41.y0
            r6.k(r7, r3)
        Lcd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gx0.B(boolean):void");
    }

    public final void C() {
        if (this.M0) {
            this.Z0.log("OKRTCCall", "Can't start interaction twice. Ignore");
            return;
        }
        this.M0 = true;
        x();
        Iterator it = this.t1.i().iterator();
        while (it.hasNext()) {
            this.x1.u((ke1) it.next(), true);
        }
        boolean z = this.I0;
        m(z);
        u(tqd.callStart, z ? MediaStreamTrack.VIDEO_TRACK_KIND : MediaStreamTrack.AUDIO_TRACK_KIND);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void D(boolean r7) {
        /*
            r6 = this;
            boolean r0 = r6.i()
            if (r0 != 0) goto L7
            return
        L7:
            sl1 r0 = r6.x1
            ane r1 = defpackage.ane.c
            boolean r0 = r0.H(r1)
            if (r0 == 0) goto L88
            r0 = 0
            if (r7 == 0) goto L39
            d r7 = r6.p1
            cc9 r1 = r6.C1
            boolean r1 = r1.c
            jl7 r7 = r7.D0
            if (r7 == 0) goto L39
            if (r1 == 0) goto L2b
            pnc r7 = r7.t
            if (r7 == 0) goto L39
            org.webrtc.ScreenCapturerAndroid r7 = r7.a
            android.media.projection.MediaProjection r7 = r7.getMediaProjection()
            goto L3a
        L2b:
            noc r7 = r7.u
            if (r7 != 0) goto L30
            goto L39
        L30:
            py5 r7 = r7.o
            org.webrtc.ScreenCapturerAndroid r7 = r7.Y
            android.media.projection.MediaProjection r7 = r7.getMediaProjection()
            goto L3a
        L39:
            r7 = r0
        L3a:
            g41 r1 = defpackage.g41.X
            if (r7 == 0) goto L63
            ocd r2 = r6.o1
            d r3 = r6.p1
            r2.getClass()
            ncd r4 = new ncd
            r5 = 1
            r4.<init>(r2, r3, r7, r5)
            java.util.concurrent.ExecutorService r7 = r2.a
            r7.execute(r4)
            cc9 r7 = r6.C1
            boolean r2 = r7.b
            if (r2 == 0) goto L88
            r2 = 1
            r7.d = r2
            r7.a()
            r6.x()
            r6.k(r1, r0)
            goto L88
        L63:
            ocd r7 = r6.o1
            d r2 = r6.p1
            r7.getClass()
            sbc r3 = new sbc
            r4 = 17
            r3.<init>(r7, r4, r2)
            java.util.concurrent.ExecutorService r7 = r7.a
            r7.execute(r3)
            cc9 r7 = r6.C1
            boolean r2 = r7.b
            if (r2 == 0) goto L88
            r2 = 0
            r7.d = r2
            r7.a()
            r6.x()
            r6.k(r1, r0)
        L88:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gx0.D(boolean):void");
    }

    public final void E(boolean z) {
        if (i()) {
            if (!z) {
                if (!this.r1.c && this.r1.a() && this.r1.c) {
                    ocd ocdVar = this.o1;
                    ocdVar.getClass();
                    ocdVar.a.execute(new mcd(ocdVar, 0));
                } else if (zla.A().g) {
                    ocd ocdVar2 = this.o1;
                    ocdVar2.getClass();
                    ocdVar2.a.execute(new mcd(ocdVar2, 0));
                }
            }
            qb1 qb1Var = this.P1;
            if (z) {
                qb1Var.getClass();
            } else {
                if (!qb1Var.f.c) {
                    return;
                }
                if (!qb1.d(new zn1(0, 1, ac9.class, qb1Var.i, "audioState", "getAudioState()Lru/ok/android/webrtc/media_options/MediaOptionState;"))) {
                    return;
                }
            }
            ocd ocdVar3 = this.o1;
            ocdVar3.getClass();
            ocdVar3.a.execute(new lcd(ocdVar3, z, 0));
            cc9 cc9Var = this.C1;
            boolean z2 = !z;
            if (cc9Var.e != z2) {
                cc9Var.e = z2;
                cc9Var.a();
            }
            x();
        }
    }

    public final void F(final rk9 rk9Var) {
        final ocd ocdVar = this.o1;
        if (ocdVar == null) {
            return;
        }
        boolean z = rk9Var.c;
        boolean z2 = this.e1;
        boolean z3 = rk9Var.d;
        boolean z4 = rk9Var.b;
        if (z2) {
            z |= z3;
            z4 |= z3;
            z3 = false;
        }
        boolean z5 = z4;
        final boolean z6 = z;
        this.b = rk9Var;
        this.Z0.log("OKRTCCall", "new debug params " + rk9Var);
        boolean z7 = this.e1;
        final String str = rk9Var.f;
        final boolean z8 = (z7 || !z3 || str == null) ? false : true;
        s2.execute(new Runnable() { // from class: ww0
            @Override // java.lang.Runnable
            public final void run() {
                gx0 gx0Var = this.a;
                rk9 rk9Var2 = rk9Var;
                ocd ocdVar2 = ocdVar;
                boolean z9 = z6;
                boolean z10 = z8;
                String str2 = str;
                gx0Var.getClass();
                Runnable runnable = rk9Var2.m;
                ocdVar2.getClass();
                ocdVar2.a.execute(new lcd(ocdVar2, z9, 2));
                ocdVar2.d.setPreprocessorParams(z10, rk9Var2.e, str2, rk9Var2.g, rk9Var2.h, rk9Var2.i, rk9Var2.j, rk9Var2.k, rk9Var2.l, z10 ? new zw0(gx0Var, runnable, 0) : new lc(4));
            }
        });
        kp0 kp0Var = this.D1;
        kp0Var.a = rk9Var.a;
        kp0Var.b = z5;
        this.Z.i(new qfd(kp0Var));
    }

    public final void G(boolean z) {
        if (i()) {
            v("rtc.video.switch");
            m(z);
            x();
        }
    }

    public final void H(ge1 ge1Var) {
        this.t1.f(new pja(ge1Var, new dr9(14), new dr9(14), new dr9(14), new dr9(14), new dr9(14), new dr9(14)), u2d.a);
    }

    public final void a(fx0 fx0Var) {
        int i = gxf.a[fx0Var.ordinal()];
        k(i != 1 ? i != 2 ? i != 3 ? i != 4 ? g41.T0 : g41.S0 : g41.R0 : g41.Q0 : g41.P0, null);
    }

    @Override // defpackage.ll7
    public final void b(jl7 jl7Var) {
        this.Z0.log("OKRTCCall", "onLocalMediaStreamChanged, " + d59.c(jl7Var));
        this.w0.post(new lw0(this, 2));
    }

    public final void c(sl1 sl1Var) {
        String str = "maybeSetTopologyState, " + sl1Var + ", state=" + sl1.B(1);
        xwb xwbVar = this.Z0;
        xwbVar.log("OKRTCCall", str);
        if (!this.g1) {
            xwbVar.log("OKRTCCall", "cant set " + sl1Var + " to active state, conversation is not ready yet");
            return;
        }
        if (!this.F0) {
            if (!this.w1) {
                xwbVar.log("OKRTCCall", "cant set " + sl1Var + " to active state, conversation is not started yet");
                return;
            }
            if (!this.E1) {
                xwbVar.log("OKRTCCall", "cant set " + sl1Var + " to active state, user is not accepted call yet");
                return;
            }
        }
        sl1Var.Q(this.P0);
        d59.e();
        if (true != sl1Var.E0) {
            sl1Var.E0 = true;
            sl1Var.F();
        }
        d59.e();
        if (1 != sl1Var.D0) {
            sl1Var.D0 = 1;
            sl1Var.G();
        }
        this.C1.a();
    }

    public final void d(fe6 fe6Var) {
        this.Z0.log("OKRTCCall", "hangup, " + d59.c(fe6Var) + ", unknown");
        d59.e();
        u(tqd.callHangup, fe6Var.toString());
        if (this.Z == null) {
            p(fe6Var, "hangup." + fe6Var + ".unknown");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("reason", fe6Var.toString());
            mfd mfdVar = this.Z;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("command", "hangup");
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject2.put(next, jSONObject.get(next));
                }
                mfdVar.p = false;
                d59.e();
                pzb pzbVar = new pzb(14, mfdVar);
                mfdVar.c.postDelayed(pzbVar, 8000L);
                mfdVar.d(new x66(jSONObject2), true, new wu0(mfdVar, pzbVar), null);
                this.d1 = false;
                p(fe6Var, "hangup." + fe6Var + ".unknown");
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        } catch (JSONException e2) {
            throw new RuntimeException(e2);
        }
    }

    public final void e(ane aneVar, boolean z) {
        py7 py7Var;
        sl1 izcVar;
        xp0 xp0Var;
        py7 py7Var2;
        xp0 xp0Var2;
        ane aneVarY = this.x1.y();
        this.i2.a(this.x1);
        sl1 sl1Var = this.y1;
        if (sl1Var != null) {
            sl1Var.L();
            this.y1 = null;
        }
        if (this.x1.H(aneVar)) {
            this.x1.L();
        } else {
            this.y1 = this.x1;
        }
        ane aneVar2 = ane.b;
        ane aneVar3 = ane.c;
        if (aneVar == aneVar2) {
            hh4 hh4Var = new hh4();
            hh4Var.e = this.x0;
            hh4Var.h = this.t1;
            hh4Var.g = this.C1;
            hh4Var.i = this.Z;
            hh4Var.s = this.X;
            hh4Var.l = this.Y0;
            xwb xwbVar = this.Z0;
            hh4Var.k = xwbVar;
            hh4Var.m = this.g2;
            fe1 fe1Var = this.y0;
            hh4Var.j = fe1Var;
            hh4Var.a = this.o1;
            hh4Var.d = s2;
            hh4Var.f = this.B0;
            hh4Var.c = this.m1;
            hh4Var.b = this.p1;
            hh4Var.n = this.F1;
            hh4Var.o = this.H1;
            hh4Var.p = this.I1;
            hh4Var.q = this.a2;
            hh4Var.t = this.J1;
            mn mnVar = fe1Var.w;
            if (mnVar == null || (xp0Var2 = (xp0) mnVar.b) == null || !xp0Var2.a) {
                py7Var2 = null;
            } else {
                if (this.j2 == null) {
                    this.j2 = new qqd(this.V1, xwbVar, fe1Var.A.a != null);
                }
                py7Var2 = new py7(this.j2, (my7) ((xp0) this.y0.w.b).b, this.Y0, this.J1, this.Z0, this.H0);
            }
            hh4Var.r = py7Var2;
            if (hh4Var.a == null || hh4Var.e == null || hh4Var.h == null || hh4Var.g == null || hh4Var.i == null || hh4Var.j == null || hh4Var.k == null || hh4Var.l == null || hh4Var.f == null || hh4Var.c == null || hh4Var.b == null || hh4Var.o == null || hh4Var.q == null || hh4Var.t == null) {
                throw new IllegalStateException();
            }
            izcVar = new ih4(hh4Var);
        } else {
            if (aneVar != aneVar3) {
                throw new IllegalArgumentException("Unsupported topology: " + aneVar);
            }
            hzc hzcVar = new hzc();
            hzcVar.e = this.x0;
            hzcVar.h = this.t1;
            hzcVar.g = this.C1;
            hzcVar.i = this.Z;
            hzcVar.j.add(new ehc(this.Z0));
            hzcVar.k.add(this.X);
            hzcVar.k.add(new jhc(this.Z0));
            hzcVar.p = this.Y0;
            hzcVar.q = this.g2;
            hzcVar.o = this.Z0;
            hzcVar.m = this.y0;
            hzcVar.n = this.i1;
            hzcVar.a = this.o1;
            hzcVar.d = s2;
            hzcVar.f = this.B0;
            hzcVar.c = this.m1;
            hzcVar.b = this.p1;
            hzcVar.r = this.s1;
            hzcVar.s = z;
            hzcVar.t = this.H1;
            hzcVar.u = this.I1;
            hzcVar.v = this.a2;
            hzcVar.x = this.f2;
            hzcVar.l.add(this.Y);
            fe1 fe1Var2 = this.y0;
            mn mnVar2 = fe1Var2.w;
            if (mnVar2 == null || (xp0Var = (xp0) mnVar2.c) == null || !xp0Var.a) {
                py7Var = null;
            } else {
                if (this.j2 == null) {
                    this.j2 = new qqd(this.V1, this.Z0, fe1Var2.A.a != null);
                }
                py7Var = new py7(this.j2, (my7) ((xp0) this.y0.w.c).b, this.Y0, this.J1, this.Z0, this.H0);
            }
            hzcVar.w = py7Var;
            hzcVar.y = this.y0.z;
            eje ejeVar = this.J1;
            hzcVar.z = ejeVar;
            hzcVar.A = this.K1;
            if (hzcVar.e == null || hzcVar.h == null || hzcVar.g == null || hzcVar.i == null || hzcVar.m == null || hzcVar.o == null || hzcVar.p == null || hzcVar.f == null || hzcVar.c == null || hzcVar.b == null || hzcVar.t == null || hzcVar.v == null || ejeVar == null) {
                throw new IllegalStateException();
            }
            izcVar = new izc(hzcVar);
        }
        izcVar.Q(this.P0);
        d59.e();
        izcVar.C0 = this;
        this.x1 = izcVar;
        td4 td4Var = this.i2;
        py7 py7Var3 = izcVar.B0;
        td4Var.a.log("MediaAdaptation", "Set new condition provider source. Is null = " + (py7Var3 == null));
        mh9 mh9Var = td4Var.b;
        if (mh9Var != null) {
            mh9Var.a(td4Var.e);
        }
        td4Var.b = py7Var3;
        if (py7Var3 == null) {
            jy7 jy7Var = new jy7(1, null, true);
            td4Var.a.log("MediaAdaptation", "Since there are no new provider, trigger state change to " + jy7Var);
            td4Var.e.q(jy7Var);
        } else {
            py7Var3.d(td4Var.e);
        }
        this.i2.b(this.x1);
        boolean z2 = aneVarY == aneVar2;
        boolean z3 = aneVar == aneVar3;
        if (z2 && z3) {
            k(g41.V0, null);
        }
        ane aneVarY2 = this.x1.y();
        Iterator it = this.v1.iterator();
        while (it.hasNext()) {
            ((bne) it.next()).onTopologyUpdated(aneVarY, aneVarY2);
        }
    }

    public final void f(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            String string = jSONArray.getString(i);
            try {
                arrayList.add(fx0.valueOf(string));
            } catch (IllegalArgumentException unused) {
                this.Z0.log("OKRTCCall", wn6.i("got unknown conversation option '", string, "'"));
            }
        }
        EnumSet enumSet = this.D0;
        ArrayList arrayList2 = new ArrayList(enumSet);
        arrayList2.removeAll(arrayList);
        ArrayList arrayList3 = new ArrayList(arrayList);
        arrayList3.removeAll(enumSet);
        enumSet.clear();
        enumSet.addAll(arrayList);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            a((fx0) it.next());
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            a((fx0) it2.next());
        }
    }

    public final void g(JSONObject jSONObject) {
        boolean z = true;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("features");
        km4 km4Var = this.Y1;
        ((b0d) km4Var.c).x(jSONObject);
        ((b0d) km4Var.c).y(jSONObject);
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                if ("ADD_PARTICIPANT".equalsIgnoreCase(jSONArrayOptJSONArray.optString(i))) {
                    break;
                }
            }
            z = false;
        } else {
            z = false;
        }
        StringBuilder sb = new StringBuilder("setFeatureAddParticipantEnabled, ");
        boolean z2 = d59.a;
        sb.append(z ? "yes" : "no");
        this.Z0.log("OKRTCCall", sb.toString());
        if (this.B1 != z) {
            this.B1 = z;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(37:141|(3:143|(1:145)(1:146)|147)(1:148)|149|(3:151|(1:153)(1:154)|155)(1:156)|157|(1:160)|161|(3:165|(6:168|271|169|(3:301|173|304)(1:303)|302|166)|300)|174|(1:176)|177|(2:183|(1:185)(2:186|(1:188)))(1:182)|189|(2:193|(1:195))|196|(1:198)(1:199)|200|(1:202)|203|(1:205)|206|(1:208)|209|(3:269|210|(4:212|265|213|221)(2:226|221))|(1:230)|231|(1:235)(1:234)|236|275|237|(1:239)(1:243)|(1:247)|248|273|249|(1:251)(1:255)|(1:314)(4:259|(1:261)(1:262)|263|264)) */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x0700, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0704, code lost:
    
        ((defpackage.xwb) r4.a).logException("AsrParser", r5, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x0759, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x075d, code lost:
    
        ((defpackage.xwb) r2.b).logException("UrlSharingParser", "Can't parse url sharing", r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:230:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x06d4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x06dd  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x06f7 A[Catch: JSONException -> 0x0700, TRY_LEAVE, TryCatch #5 {JSONException -> 0x0700, blocks: (B:237:0x06f1, B:239:0x06f7), top: B:275:0x06f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0702  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0711  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0734 A[Catch: JSONException -> 0x0759, TRY_LEAVE, TryCatch #4 {JSONException -> 0x0759, blocks: (B:249:0x072e, B:251:0x0734), top: B:273:0x072e }] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x075b  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x076c  */
    /* JADX WARN: Removed duplicated region for block: B:314:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02f1  */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r42v0, types: [gx0] */
    /* JADX WARN: Type inference failed for: r43v0, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [ge1, java.lang.Object, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(org.json.JSONObject r43, boolean r44, boolean r45) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1928
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gx0.h(org.json.JSONObject, boolean, boolean):void");
    }

    public final boolean i() {
        if (!this.E0) {
            return true;
        }
        this.Z0.log("OKRTCCall", "Call is already destroyed, reason=" + this.z0);
        return false;
    }

    public final void j(ge1 ge1Var, Boolean bool, Boolean bool2, lfd lfdVar) {
        xwb xwbVar = this.Z0;
        xwbVar.log("OKRTCCall", "addParticipant, participant=" + ge1Var);
        if (i()) {
            ke1 ke1VarJ = this.t1.j(ge1Var);
            j8e j8eVar = this.W1.g;
            Long lG = ((k2e) j8eVar.o).g();
            if (lG != null) {
                long jLongValue = lG.longValue();
                HashMap map = new HashMap();
                otf otfVar = (otf) j8eVar.a;
                map.put("vcid", ((axb) otfVar.a).conversationId);
                map.put("stat_time_delta", String.valueOf(jLongValue));
                map.put("network_type", d59.b((ConnectivityManager) j8eVar.b, (TelephonyManager) j8eVar.c));
                j8e.k(ge1Var, ke1VarJ, map);
                ((axb) otfVar.a).log(axb.COLLECTOR_WEBRTC, "callAddParticipant", map);
            }
            try {
                this.Z.d(x87.v(ge1Var, bool, bool2.booleanValue()), false, new uw0(this, ge1Var, lfdVar), lfdVar);
            } catch (JSONException e) {
                xwbVar.reportException("OKRTCCall", "add.participant", e);
            }
        }
    }

    public final void k(g41 g41Var, Object obj) {
        xwb xwbVar = this.Z0;
        xwbVar.log("OKRTCCall", "dispatch [ " + g41Var + " ]");
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.w0.post(new g5(this, g41Var, obj, 7));
            return;
        }
        Iterator it = this.Q0.iterator();
        while (it.hasNext()) {
            try {
                ((dx0) it.next()).onEvent(this, g41Var, obj);
            } catch (Throwable th) {
                xwbVar.logException("OKRTCCall", "Error on dispatch event " + g41Var, th);
            }
        }
    }

    public final void l(JSONObject jSONObject) {
        dgd dgdVarC;
        try {
            if (jSONObject.has("rooms")) {
                wjf wjfVar = (wjf) this.Y1.a;
                JSONObject jSONObject2 = jSONObject.getJSONObject("rooms");
                if (wjfVar.b && (dgdVarC = ((ul7) wjfVar.o).C(jSONObject2)) != null) {
                    ((oj1) wjfVar.X).e(dgdVarC);
                }
            }
        } catch (JSONException e) {
            this.Z0.logException("OKRTCCall", "Can't parse rooms from connection", e);
        }
    }

    public final void m(boolean z) {
        if (i()) {
            if (z) {
                this.r1.a();
            }
            qb1 qb1Var = this.P1;
            if (!z) {
                qb1Var.getClass();
            } else {
                if (!qb1Var.f.d) {
                    return;
                }
                if (!qb1.d(new zn1(0, 3, ac9.class, qb1Var.i, "videoState", "getVideoState()Lru/ok/android/webrtc/media_options/MediaOptionState;"))) {
                    return;
                }
            }
            if (z && this.C1.g) {
                this.I1.getClass();
            }
            this.Z0.log("OKRTCCall", "Update my settings with video enabled=" + z);
            cc9 cc9Var = this.C1;
            if (cc9Var.f != z) {
                cc9Var.f = z;
                cc9Var.a();
            }
            k(g41.X, null);
        }
    }

    public final void n(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject != null) {
            if (jSONObjectOptJSONObject.opt("sdk") == null) {
                this.w0.post(new g5(this, x87.J(jSONObject), jSONObjectOptJSONObject, 8));
                return;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("sdk");
            if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.optString("type").equals("bad-net") && this.b1) {
                me0 me0Var = this.a1;
                me0Var.getClass();
                if ("bad-net".equals(jSONObjectOptJSONObject2.optString("type"))) {
                    me0Var.m = jSONObjectOptJSONObject2.optBoolean("value");
                    me0Var.n = jSONObjectOptJSONObject2.has("value");
                    me0Var.o = jSONObjectOptJSONObject2.optDouble("rtt");
                    me0Var.p = jSONObjectOptJSONObject2.optDouble("loss");
                    me0Var.a();
                }
            }
        }
    }

    public final void o(String str) {
        k(g41.c, null);
        mfd mfdVar = this.Z;
        if (mfdVar != null) {
            mfdVar.g();
        }
        p(null, "conversation_ended." + str);
    }

    @Override // org.webrtc.NetworkMonitor.NetworkObserver
    public final void onConnectionTypeChanged(NetworkChangeDetector.ConnectionType connectionType) {
        this.w0.post(new lw0(this, connectionType != NetworkChangeDetector.ConnectionType.CONNECTION_NONE));
    }

    public final void p(fe6 fe6Var, String str) {
        ConversationEndReason error;
        long jElapsedRealtime;
        int i;
        this.Z0.log("OKRTCCall", rf0.h("destroy.reason=", str));
        d59.e();
        if (this.E0) {
            this.Z0.log("OKRTCCall", "   already destroyed, reason=" + this.z0);
            return;
        }
        this.E0 = true;
        qe4 qe4Var = this.o2;
        switch (fe6Var == null ? -1 : ge6.$EnumSwitchMapping$0[fe6Var.ordinal()]) {
            case -1:
                error = null;
                break;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                error = ConversationEndReason.SignalingTimeout.INSTANCE;
                break;
            case 2:
                error = ConversationEndReason.Busy.INSTANCE;
                break;
            case 3:
                error = ConversationEndReason.Missed.INSTANCE;
                break;
            case 4:
                error = ConversationEndReason.Rejected.INSTANCE;
                break;
            case 5:
                error = new ConversationEndReason.Error(new RuntimeException("Call error"));
                break;
            case 6:
                error = ConversationEndReason.Hangup.INSTANCE;
                break;
            case 7:
                error = ConversationEndReason.Canceled.INSTANCE;
                break;
            case 8:
                error = ConversationEndReason.CallTimeout.INSTANCE;
                break;
            case 9:
                error = ConversationEndReason.RemovedFromCall.INSTANCE;
                break;
            case 10:
                error = new ConversationEndReason.ObsoleteClient(null);
                break;
        }
        qe4Var.J(error);
        tz0 tz0Var = this.W1.l;
        ez2 ez2Var = (ez2) tz0Var.c;
        ez2Var.o = null;
        try {
            ((Context) ez2Var.a).unregisterReceiver((an) ez2Var.X);
        } catch (Exception e) {
            ((xwb) ez2Var.b).log("CallBatteryRetriever", rf0.h("Can't unregister BroadcastReceiver: ", e.getMessage()));
        }
        sz0 sz0Var = (sz0) tz0Var.e;
        if (sz0Var != null && tz0Var.a) {
            sz0 sz0Var2 = (sz0) tz0Var.f;
            sz0 sz0Var3 = (sz0) tz0Var.g;
            eje ejeVar = (eje) tz0Var.d;
            if (sz0Var2 == null || sz0Var3 == null) {
                ((fje) ejeVar).getClass();
                jElapsedRealtime = SystemClock.elapsedRealtime() - sz0Var.c;
                i = 0;
            } else {
                i = sz0Var3.b - sz0Var2.b;
                jElapsedRealtime = sz0Var3.c - sz0Var2.c;
            }
            Long lA = ((fje) ejeVar).a();
            if (lA != null) {
                Map mapT = ju7.T(new wia("battery_level_change", EventItemValueKt.toEventItemValue(Math.abs(i))), new wia("stat_time_delta", EventItemValueKt.toEventItemValue(jElapsedRealtime)), new wia("timestamp", EventItemValueKt.toEventItemValue(lA.longValue())));
                EventItemsMap eventItemsMap = (EventItemsMap) tz0Var.i;
                if (eventItemsMap != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap(eventItemsMap.getItems());
                    linkedHashMap.putAll(mapT);
                    ((CallAnalyticsSender) tz0Var.b).send(new SdkIntervalStatEvent.Builder().addAll(new EventItemsMap(linkedHashMap)).build());
                }
            }
        }
        u7 u7Var = this.W1.m;
        u7Var.b.a();
        u7Var.c.b = null;
        tc1 tc1Var = this.C0;
        if (tc1Var != null) {
            tc1Var.a();
        }
        bd4 bd4Var = this.I1;
        ((bi) ((nu7) bd4Var.X).a).getClass();
        pi piVar = (pi) bd4Var.Y;
        if (!piVar.i) {
            piVar.i = true;
            piVar.c.removeCallbacksAndMessages(null);
            piVar.c.postAtFrontOfQueue(new b(8, piVar));
            piVar.h.a();
            piVar.b.quitSafely();
            piVar.f.clear();
            piVar.d.quitSafely();
            piVar.a.getClass();
        }
        NetworkMonitor.getInstance().removeObserver(this);
        this.u1.clear();
        this.v1.clear();
        pf8 pf8Var = this.V1;
        pf8Var.g = true;
        ((Handler) pf8Var.k).removeCallbacks((xqd) pf8Var.m);
        ((LinkedHashSet) pf8Var.f).clear();
        c97 c97Var = (c97) pf8Var.l;
        if (c97Var != null) {
            bj4.a(c97Var);
        }
        pf8Var.l = null;
        this.w0.removeCallbacks(this.N0);
        this.x1.L();
        td4 td4Var = this.i2;
        if (td4Var != null) {
            td4Var.a(this.x1);
        }
        this.x1 = new tp4(this.t1, this.y0, this.Z0, this.Y0, this.a2);
        sl1 sl1Var = this.y1;
        if (sl1Var != null) {
            sl1Var.L();
            this.y1 = null;
        }
        qqd qqdVar = this.j2;
        if (qqdVar != null) {
            ((HashMap) qqdVar.a.d).remove(qqdVar);
        }
        v("rtc.destroy." + str);
        this.z0 = str;
        if (this.O0) {
            this.K0 = (SystemClock.elapsedRealtime() - this.L0) + this.K0;
            this.O0 = false;
        }
        long j = this.K0;
        if (j == 0) {
            v("rtc.connected.time2.-1");
        } else {
            long j2 = j / 60000;
            this.K0 = j2;
            this.K0 = Math.min(j2, 10L);
            v("rtc.connected.time2." + this.K0);
        }
        mfd mfdVar = this.Z;
        if (mfdVar != null && this.d1) {
            mfdVar.k.remove(this.c);
            this.Z.l.remove(this.o);
            this.Z.g();
            this.Z = null;
        }
        this.t1.h();
        pe1 pe1Var = this.t1;
        pe1Var.e.b = qw4.a;
        pe1Var.i = null;
        pe1Var.f.clear();
        pe1Var.g.clear();
        pe1Var.h.clear();
        pe1Var.c.t();
        d dVar = this.p1;
        dVar.E0 = null;
        jl7 jl7Var = dVar.D0;
        if (jl7Var != null) {
            jl7Var.k(null);
        }
        d dVar2 = this.p1;
        dVar2.z0.log("SlmsSource", "release");
        dVar2.C0.clear();
        dVar2.X.a.remove(dVar2);
        dVar2.c.a.execute(new b(0, dVar2));
        this.q1.w0 = null;
        ocd ocdVar = this.o1;
        ocdVar.b.log("SharedPeerConnectionFac", "release");
        ocdVar.a.execute(new mcd(ocdVar, 1));
        this.y0.getClass();
        s2.execute(new lw0(this, 1));
        k(g41.w0, null);
        this.M1 = null;
        this.P1.getClass();
        c97 c97Var2 = (c97) this.T1.o;
        c97Var2.getClass();
        bj4.a(c97Var2);
        rk1 rk1Var = this.W1;
        ((CallAnalyticsSender) rk1Var.a.b).setIdle(true);
        c97 c97Var3 = (c97) rk1Var.i.c;
        if (c97Var3 != null) {
            bj4.a(c97Var3);
        }
        c97 c97Var4 = (c97) this.l2.X;
        c97Var4.getClass();
        bj4.a(c97Var4);
        AndroidVideoDecoder.errorCallback = null;
        ((n83) this.n2.o).f();
    }

    public final ge1 q() {
        pe1 pe1Var = this.t1;
        pe1Var.getClass();
        ArrayList arrayList = new ArrayList(pe1Var.d(pe1Var.k).keySet());
        if (arrayList.size() == 1) {
            return (ge1) arrayList.get(0);
        }
        return null;
    }

    public final void r(eef eefVar, List list, boolean z) {
        Intent intentRegisterReceiver;
        xwb xwbVar = this.Z0;
        xwbVar.log("OKRTCCall", "init");
        d59.e();
        if (this.R0) {
            throw new IllegalStateException("Is already initialized");
        }
        boolean z2 = true;
        this.R0 = true;
        fe1 fe1Var = this.y0;
        fe1Var.b.getClass();
        de1 de1Var = fe1Var.B;
        mfd mfdVar = new mfd(eefVar, (dt3) this.H0, this.Z0, this.Y0, fe1Var.l, de1Var.i);
        this.Z = mfdVar;
        mfdVar.k.add(this.c);
        this.Z.l.add(this.o);
        this.P0 = list;
        StringBuilder sb = new StringBuilder();
        pe1 pe1Var = this.t1;
        sb.append(pe1Var.r());
        sb.append(" participants");
        xwbVar.log("OKRTCCall", sb.toString());
        if (pe1Var.r() > 1) {
            e(ane.c, false);
        } else if (pe1Var.r() == 1) {
            e(ane.b, false);
            if (z) {
                sl1 sl1Var = this.x1;
                sl1Var.getClass();
                d59.e();
                if (1 != sl1Var.D0) {
                    sl1Var.D0 = 1;
                    sl1Var.G();
                }
            }
        }
        if (this.F0 && !de1Var.j) {
            C();
        }
        if (this.b1) {
            this.a1.k.add(new jyf(this));
        }
        tz0 tz0Var = this.W1.l;
        ez2 ez2Var = (ez2) tz0Var.c;
        ez2Var.o = (nfc) tz0Var.h;
        sz0 sz0Var = null;
        try {
            intentRegisterReceiver = ((Context) ez2Var.a).registerReceiver((an) ez2Var.X, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        } catch (Exception e) {
            ((xwb) ez2Var.b).log("CallBatteryRetriever", rf0.h("Can't register BroadcastReceiver: ", e.getMessage()));
            intentRegisterReceiver = null;
        }
        if (intentRegisterReceiver != null) {
            int intExtra = intentRegisterReceiver.getIntExtra("level", 0);
            ((fje) ((eje) ez2Var.c)).getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            int intExtra2 = intentRegisterReceiver.getIntExtra("status", -1);
            if (intExtra2 != 2 && intExtra2 != 5) {
                z2 = false;
            }
            sz0Var = new sz0(intExtra, jElapsedRealtime, z2);
        }
        tz0Var.e = sz0Var;
    }

    public final boolean s() {
        return this.F0 ? this.X0.b : this.E1;
    }

    public final void u(tqd tqdVar, String str) {
        this.Y0.log(tqdVar, str, (String) null);
    }

    public final void v(String str) {
        u(tqd.app_event, str);
    }

    public final void w() {
        this.U1.getClass();
        yfd yfdVarH = dr9.h(this.C1);
        this.T1.c(yfdVarH);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("command", "accept-call");
            jSONObject.put("mediaSettings", x87.s(yfdVarH, false, false));
            this.Z.h(new x66(jSONObject), new nw0(this, 1));
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public final void x() {
        this.Z0.log("OKRTCCall", "sendMediaSettingsChange");
        this.U1.getClass();
        this.T1.a(dr9.h(this.C1));
    }

    public final int y(ge1 ge1Var, JSONObject jSONObject) {
        ke1 ke1VarF;
        u2d u2dVar = u2d.a;
        pe1 pe1Var = this.t1;
        if (jSONObject == null) {
            ke1VarF = pe1Var.f(new pja(ge1Var, new dr9(14), new dr9(14), new dr9(14), new dr9(14), new dr9(14), new dr9(14)), u2dVar);
        } else {
            if ("ACCEPTED".equals(jSONObject.optString("state"))) {
                return 2;
            }
            qb1 qb1Var = this.P1;
            ac9 ac9VarF = qb1Var.f(jSONObject, ge1Var, "onParticipantAddedToCall", qb1Var.h(u2dVar).a(), true);
            dja dr9Var = new dr9(14);
            dja dr9Var2 = new dr9(14);
            nfc nfcVar = new nfc(22, x87.t(jSONObject));
            nfc nfcVar2 = new nfc(22, ac9VarF);
            cc9 cc9VarR = x87.r(jSONObject);
            if (cc9VarR != null) {
                dr9Var = new nfc(22, cc9VarR);
            }
            dja djaVar = dr9Var;
            nfc nfcVar3 = new nfc(22, x87.B(jSONObject));
            y41 y41VarM = x87.m(jSONObject);
            if (y41VarM != null) {
                dr9Var2 = new nfc(22, y41VarM);
            }
            ke1VarF = pe1Var.f(new pja(ge1Var, nfcVar, nfcVar2, djaVar, nfcVar3, dr9Var2, new nfc(22, this.X1.a.h(jSONObject, u2dVar))), u2dVar);
        }
        this.x1.u(ke1VarF, true);
        return 1;
    }

    public final void z(sl1 sl1Var) {
        this.Z0.log("OKRTCCall", "handleTopologyCreated, " + sl1Var);
        wjf wjfVar = this.W0;
        if (wjfVar.b) {
            return;
        }
        wjfVar.c();
    }
}
