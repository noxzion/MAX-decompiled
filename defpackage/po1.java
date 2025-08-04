package defpackage;

import android.os.Handler;
import android.os.Looper;
import ru.ok.android.externcalls.sdk.AudioLevelListener;
import ru.ok.android.externcalls.sdk.audio.CallsAudioDeviceInfo;
import ru.ok.android.externcalls.sdk.audio.CallsAudioManager;
import ru.ok.android.externcalls.sdk.audio.MicrophoneManager;
import ru.ok.android.externcalls.sdk.video.CameraManager;

/* loaded from: classes.dex */
public final class po1 {
    public static final /* synthetic */ k77[] y;
    public final so1 a;
    public final qz0 b;
    public final dq4 c;
    public final aka d;
    public final d11 e;
    public final n11 f;
    public final eq1 g;
    public final nnc h;
    public final boc i;
    public final mib j;
    public final ro1 k;
    public final vx0 l;
    public final t97 m;
    public final grd n;
    public final t0c o;
    public final r7e p;
    public final r7e q;
    public final r7e r;
    public final p14 s;
    public final r7e t;
    public final r7e u;
    public final e3 v;
    public final ck5 w;
    public final r7e x;

    static {
        hc9 hc9Var = new hc9(po1.class, "vpnStatusJob", "getVpnStatusJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        y = new k77[]{hc9Var};
    }

    public po1(so1 so1Var, qz0 qz0Var, dq4 dq4Var, aka akaVar, d11 d11Var, n11 n11Var, eq1 eq1Var, nnc nncVar, boc bocVar, mib mibVar, ro1 ro1Var, vx0 vx0Var, t97 t97Var, ed3 ed3Var) {
        final int i = 1;
        final int i2 = 5;
        final int i3 = 2;
        this.a = so1Var;
        this.b = qz0Var;
        this.c = dq4Var;
        this.d = akaVar;
        this.e = d11Var;
        this.f = n11Var;
        this.g = eq1Var;
        this.h = nncVar;
        this.i = bocVar;
        this.j = mibVar;
        this.k = ro1Var;
        this.l = vx0Var;
        this.m = t97Var;
        grd grdVarA = hrd.a(new lm1(false, null, 127));
        this.n = grdVarA;
        this.o = new t0c(grdVarA);
        final byte b = 0 == true ? 1 : 0;
        this.p = new r7e(new s16(this) { // from class: go1
            public final /* synthetic */ po1 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (b) {
                    case 0:
                        return hrd.a(((rz0) this.b.b).b());
                    case 1:
                        return (mc9) this.b.p.getValue();
                    case 2:
                        ((lc9) this.b.r.getValue()).g(Boolean.TRUE);
                        return jue.a;
                    case 3:
                        return (lc9) this.b.r.getValue();
                    case 4:
                        return new AudioLevelListener((short) 500, new Handler(Looper.getMainLooper()), new b(24, this.b));
                    default:
                        return new ko1(this.b);
                }
            }
        });
        this.q = new r7e(new s16(this) { // from class: go1
            public final /* synthetic */ po1 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return hrd.a(((rz0) this.b.b).b());
                    case 1:
                        return (mc9) this.b.p.getValue();
                    case 2:
                        ((lc9) this.b.r.getValue()).g(Boolean.TRUE);
                        return jue.a;
                    case 3:
                        return (lc9) this.b.r.getValue();
                    case 4:
                        return new AudioLevelListener((short) 500, new Handler(Looper.getMainLooper()), new b(24, this.b));
                    default:
                        return new ko1(this.b);
                }
            }
        });
        this.r = new r7e(new di1(20));
        int i4 = p14.g;
        int i5 = zp4.o;
        this.s = new p14(new o14(mt0.P(10, eq4.SECONDS)), new tg0(i3, new s16(this) { // from class: go1
            public final /* synthetic */ po1 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        return hrd.a(((rz0) this.b.b).b());
                    case 1:
                        return (mc9) this.b.p.getValue();
                    case 2:
                        ((lc9) this.b.r.getValue()).g(Boolean.TRUE);
                        return jue.a;
                    case 3:
                        return (lc9) this.b.r.getValue();
                    case 4:
                        return new AudioLevelListener((short) 500, new Handler(Looper.getMainLooper()), new b(24, this.b));
                    default:
                        return new ko1(this.b);
                }
            }
        }), null);
        final int i6 = 3;
        this.t = new r7e(new s16(this) { // from class: go1
            public final /* synthetic */ po1 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i6) {
                    case 0:
                        return hrd.a(((rz0) this.b.b).b());
                    case 1:
                        return (mc9) this.b.p.getValue();
                    case 2:
                        ((lc9) this.b.r.getValue()).g(Boolean.TRUE);
                        return jue.a;
                    case 3:
                        return (lc9) this.b.r.getValue();
                    case 4:
                        return new AudioLevelListener((short) 500, new Handler(Looper.getMainLooper()), new b(24, this.b));
                    default:
                        return new ko1(this.b);
                }
            }
        });
        final int i7 = 4;
        this.u = new r7e(new s16(this) { // from class: go1
            public final /* synthetic */ po1 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i7) {
                    case 0:
                        return hrd.a(((rz0) this.b.b).b());
                    case 1:
                        return (mc9) this.b.p.getValue();
                    case 2:
                        ((lc9) this.b.r.getValue()).g(Boolean.TRUE);
                        return jue.a;
                    case 3:
                        return (lc9) this.b.r.getValue();
                    case 4:
                        return new AudioLevelListener((short) 500, new Handler(Looper.getMainLooper()), new b(24, this.b));
                    default:
                        return new ko1(this.b);
                }
            }
        });
        this.v = hwf.t();
        this.w = new ck5(ez3.z(ez3.h(new no1(ed3Var, null))), new oo1(this, null), i2);
        this.x = new r7e(new s16(this) { // from class: go1
            public final /* synthetic */ po1 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return hrd.a(((rz0) this.b.b).b());
                    case 1:
                        return (mc9) this.b.p.getValue();
                    case 2:
                        ((lc9) this.b.r.getValue()).g(Boolean.TRUE);
                        return jue.a;
                    case 3:
                        return (lc9) this.b.r.getValue();
                    case 4:
                        return new AudioLevelListener((short) 500, new Handler(Looper.getMainLooper()), new b(24, this.b));
                    default:
                        return new ko1(this.b);
                }
            }
        });
        ((ep1) so1Var).d(new ho1(this));
        ez3.N(new ck5(new ik5(ez3.z(new zi1(e(), i)), i3), new io1(this, null), i2), ro1Var);
    }

    public final void a(raf rafVar) {
        grd grdVar;
        Object value;
        do {
            grdVar = this.n;
            value = grdVar.getValue();
        } while (!grdVar.b(value, lm1.a((lm1) value, null, null, null, rafVar, false, null, 111)));
    }

    public final grd b() {
        return ((ep1) this.a).I;
    }

    public final zw3 c() {
        return (zw3) ((ep1) this.a).I.getValue();
    }

    public final qja d() {
        return ((oka) this.d).c();
    }

    public final zqd e() {
        return ((oka) this.d).A0;
    }

    public final grd f() {
        return ((doc) this.i).Z;
    }

    public final void g(boolean z) {
        if (this.h.c()) {
            return;
        }
        CameraManager cameraManagerA = this.e.a();
        if (cameraManagerA != null) {
            cameraManagerA.setCameraEnabled(z);
        }
        CallsAudioManager callsAudioManager = (CallsAudioManager) ((rz0) this.b).c.get();
        if (callsAudioManager != null) {
            CallsAudioManager.setSpeakerEnabledAsync$default(callsAudioManager, z, false, null, null, 12, null);
        }
    }

    public final void h(le1 le1Var, boolean z) {
        grd grdVar;
        Object value;
        lm1 lm1Var;
        le1 le1Var2;
        do {
            grdVar = this.n;
            value = grdVar.getValue();
            lm1Var = (lm1) value;
            le1Var2 = (!z && hhd.f(lm1Var.a, le1Var)) ? null : le1Var;
        } while (!grdVar.b(value, lm1.a(lm1Var, le1Var2, null, null, le1Var2 != null ? raf.a : lm1Var.e, false, null, 110)));
    }

    public final void i(le1 le1Var) {
        grd grdVar;
        Object value;
        do {
            grdVar = this.n;
            value = grdVar.getValue();
        } while (!grdVar.b(value, lm1.a((lm1) value, null, le1Var, null, null, false, null, 125)));
    }

    public final void j(CallsAudioDeviceInfo callsAudioDeviceInfo) {
        iq1 iq1Var = (iq1) this.m.getValue();
        String str = c().c;
        int i = jo1.$EnumSwitchMapping$0[callsAudioDeviceInfo.getDeviceType().ordinal()];
        String str2 = i != 1 ? i != 2 ? "HEADPHONES" : "DYNAMIC" : "PHONE";
        boolean z = c().h;
        iq1Var.getClass();
        iq1.c(iq1Var, "SPEAKER_MODE_CHANGED", str, str2, null, null, null, z, 56);
        CallsAudioManager callsAudioManager = (CallsAudioManager) ((rz0) this.b).c.get();
        if (callsAudioManager != null) {
            CallsAudioManager.setAudioDeviceAsync$default(callsAudioManager, callsAudioDeviceInfo, null, null, 6, null);
        }
    }

    public final void k() {
        Object value;
        rz0 rz0Var;
        mc9 mc9Var = (mc9) this.p.getValue();
        do {
            value = mc9Var.getValue();
            rz0Var = (rz0) this.b;
        } while (!mc9Var.b(value, rz0Var.b()));
        rgc rgcVar = new rgc(21, this);
        CallsAudioManager callsAudioManager = (CallsAudioManager) rz0Var.c.get();
        if (callsAudioManager != null) {
            callsAudioManager.setOnAudioDeviceChangeListener(rgcVar);
        }
    }

    public final void l() {
        AudioLevelListener audioLevelListener = (AudioLevelListener) this.u.getValue();
        rz0 rz0Var = (rz0) this.b;
        rz0Var.getClass();
        try {
            MicrophoneManager microphoneManagerC = rz0Var.c();
            if (microphoneManagerC != null) {
                microphoneManagerC.registerAudioSampleCallback(250L, audioLevelListener);
            }
        } catch (Exception e) {
            udd.S("CallAudioController", "CallAudioController can't register mic audio listener due to: " + e.getMessage() + ".", e);
        }
    }

    public final void m(vye vyeVar) {
        Object value;
        grd grdVar = this.n;
        if (((lm1) grdVar.getValue()).g != vye.c || vyeVar == vye.o) {
            do {
                value = grdVar.getValue();
            } while (!grdVar.b(value, lm1.a((lm1) value, null, null, null, null, false, vyeVar, 63)));
        }
    }
}
