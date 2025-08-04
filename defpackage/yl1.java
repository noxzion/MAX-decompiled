package defpackage;

import android.os.Bundle;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.media.mute.MediaMuteManager;
import ru.ok.android.externcalls.sdk.participant.state.ParticipantStatesManager;
import ru.ok.android.externcalls.sdk.video.CameraManager;

/* loaded from: classes.dex */
public final class yl1 {
    public static final /* synthetic */ k77[] k;
    public final s16 a;
    public final po1 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public final t97 f;
    public final t97 g;
    public final e3 h;
    public final hcd i;
    public final s0c j;

    static {
        hc9 hc9Var = new hc9(yl1.class, "actionHandlerJob", "getActionHandlerJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        k = new k77[]{hc9Var};
    }

    public yl1(s16 s16Var, po1 po1Var, t97 t97Var, t97 t97Var2, t97 t97Var3) {
        t97 t97Var4 = mqc.l;
        t97 t97Var5 = mqc.b;
        this.a = s16Var;
        this.b = po1Var;
        this.c = t97Var4;
        this.d = t97Var2;
        this.e = t97Var;
        this.f = t97Var5;
        this.g = t97Var3;
        this.h = hwf.t();
        hcd hcdVarB = icd.b(0, Integer.MAX_VALUE, 0, 4);
        this.i = hcdVarB;
        this.j = new s0c(hcdVarB);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01da A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0225 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x025f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0281  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.g21 a(defpackage.le1 r22, android.graphics.Point r23) {
        /*
            Method dump skipped, instructions count: 708
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yl1.a(le1, android.graphics.Point):g21");
    }

    public final boolean b(int i, Bundle bundle) {
        le1 le1Var;
        le1 le1Var2;
        le1 le1Var3;
        le1 le1Var4;
        final le1 le1Var5;
        final py0 py0Var;
        MediaMuteManager mediaMuteManagerE;
        final le1 le1Var6;
        final py0 py0Var2;
        MediaMuteManager mediaMuteManagerE2;
        final le1 le1Var7;
        final py0 py0Var3;
        MediaMuteManager mediaMuteManagerE3;
        le1 le1Var8;
        qja qjaVar;
        String name;
        final int i2 = 2;
        final int i3 = 0;
        int i4 = o1a.L0;
        po1 po1Var = this.b;
        final int i5 = 1;
        if (i != i4) {
            int i6 = o1a.M0;
            k88 k88Var = k88.b;
            t97 t97Var = this.d;
            if (i == i6) {
                if (bundle != null && (le1Var7 = (le1) bundle.getParcelable("call_participant_id")) != null && (mediaMuteManagerE3 = (py0Var3 = (py0) ((vx0) t97Var.getValue())).e()) != null) {
                    ParticipantId participantIdD = xja.d(le1Var7);
                    ht7 ht7Var = new ht7();
                    ht7Var.put(j88.b, k88Var);
                    MediaMuteManager.updateMediaOptionsForParticipant$default(mediaMuteManagerE3, ht7Var.b(), participantIdD, null, new s16() { // from class: wx0
                        @Override // defpackage.s16
                        public final Object invoke() {
                            switch (i2) {
                                case 0:
                                    py0 py0Var4 = py0Var3;
                                    le1 le1Var9 = le1Var7;
                                    fn6 fn6Var = udd.e;
                                    if (fn6Var != null && fn6Var.c()) {
                                        fn6Var.d(tn7.X, "CallAdminSettingsController", "Disable screen sharing for " + le1Var9 + " was success", null);
                                    }
                                    py0Var4.C0.g(new jb(le1Var9));
                                    break;
                                case 1:
                                    py0 py0Var5 = py0Var3;
                                    le1 le1Var10 = le1Var7;
                                    fn6 fn6Var2 = udd.e;
                                    if (fn6Var2 != null && fn6Var2.c()) {
                                        fn6Var2.d(tn7.X, "CallAdminSettingsController", "Disable microphone for " + le1Var10 + " was success", null);
                                    }
                                    py0Var5.C0.g(new gb(le1Var10, true));
                                    break;
                                default:
                                    py0 py0Var6 = py0Var3;
                                    le1 le1Var11 = le1Var7;
                                    fn6 fn6Var3 = udd.e;
                                    if (fn6Var3 != null && fn6Var3.c()) {
                                        fn6Var3.d(tn7.X, "CallAdminSettingsController", "Disable camera for " + le1Var11 + " was success", null);
                                    }
                                    py0Var6.C0.g(new fb(le1Var11, true));
                                    break;
                            }
                            return jue.a;
                        }
                    }, new u16() { // from class: dy0
                        @Override // defpackage.u16
                        public final Object invoke(Object obj) {
                            switch (i2) {
                                case 0:
                                    py0 py0Var4 = py0Var3;
                                    le1 le1Var9 = le1Var7;
                                    Throwable th = (Throwable) obj;
                                    fn6 fn6Var = udd.e;
                                    if (fn6Var != null && fn6Var.c()) {
                                        fn6Var.d(tn7.X, "CallAdminSettingsController", "Disable screen sharing for " + le1Var9 + " failed due to: " + th.getMessage(), null);
                                    }
                                    py0Var4.C0.g(new jb(le1Var9));
                                    break;
                                case 1:
                                    py0 py0Var5 = py0Var3;
                                    le1 le1Var10 = le1Var7;
                                    Throwable th2 = (Throwable) obj;
                                    fn6 fn6Var2 = udd.e;
                                    if (fn6Var2 != null && fn6Var2.c()) {
                                        fn6Var2.d(tn7.X, "CallAdminSettingsController", "Disable microphone for " + le1Var10 + " failed due to: " + th2.getMessage(), null);
                                    }
                                    py0Var5.C0.g(new gb(le1Var10, false));
                                    break;
                                default:
                                    py0 py0Var6 = py0Var3;
                                    le1 le1Var11 = le1Var7;
                                    Throwable th3 = (Throwable) obj;
                                    fn6 fn6Var3 = udd.e;
                                    if (fn6Var3 != null && fn6Var3.c()) {
                                        fn6Var3.d(tn7.X, "CallAdminSettingsController", "Disable camera for " + le1Var11 + " failed due to: " + th3.getMessage(), null);
                                    }
                                    py0Var6.C0.g(new fb(le1Var11, false));
                                    break;
                            }
                            return jue.a;
                        }
                    }, 4, null);
                }
            } else if (i == o1a.N0) {
                if (bundle != null && (le1Var6 = (le1) bundle.getParcelable("call_participant_id")) != null && (mediaMuteManagerE2 = (py0Var2 = (py0) ((vx0) t97Var.getValue())).e()) != null) {
                    ParticipantId participantIdD2 = xja.d(le1Var6);
                    ht7 ht7Var2 = new ht7();
                    ht7Var2.put(j88.a, k88Var);
                    MediaMuteManager.updateMediaOptionsForParticipant$default(mediaMuteManagerE2, ht7Var2.b(), participantIdD2, null, new s16() { // from class: wx0
                        @Override // defpackage.s16
                        public final Object invoke() {
                            switch (i5) {
                                case 0:
                                    py0 py0Var4 = py0Var2;
                                    le1 le1Var9 = le1Var6;
                                    fn6 fn6Var = udd.e;
                                    if (fn6Var != null && fn6Var.c()) {
                                        fn6Var.d(tn7.X, "CallAdminSettingsController", "Disable screen sharing for " + le1Var9 + " was success", null);
                                    }
                                    py0Var4.C0.g(new jb(le1Var9));
                                    break;
                                case 1:
                                    py0 py0Var5 = py0Var2;
                                    le1 le1Var10 = le1Var6;
                                    fn6 fn6Var2 = udd.e;
                                    if (fn6Var2 != null && fn6Var2.c()) {
                                        fn6Var2.d(tn7.X, "CallAdminSettingsController", "Disable microphone for " + le1Var10 + " was success", null);
                                    }
                                    py0Var5.C0.g(new gb(le1Var10, true));
                                    break;
                                default:
                                    py0 py0Var6 = py0Var2;
                                    le1 le1Var11 = le1Var6;
                                    fn6 fn6Var3 = udd.e;
                                    if (fn6Var3 != null && fn6Var3.c()) {
                                        fn6Var3.d(tn7.X, "CallAdminSettingsController", "Disable camera for " + le1Var11 + " was success", null);
                                    }
                                    py0Var6.C0.g(new fb(le1Var11, true));
                                    break;
                            }
                            return jue.a;
                        }
                    }, new u16() { // from class: dy0
                        @Override // defpackage.u16
                        public final Object invoke(Object obj) {
                            switch (i5) {
                                case 0:
                                    py0 py0Var4 = py0Var2;
                                    le1 le1Var9 = le1Var6;
                                    Throwable th = (Throwable) obj;
                                    fn6 fn6Var = udd.e;
                                    if (fn6Var != null && fn6Var.c()) {
                                        fn6Var.d(tn7.X, "CallAdminSettingsController", "Disable screen sharing for " + le1Var9 + " failed due to: " + th.getMessage(), null);
                                    }
                                    py0Var4.C0.g(new jb(le1Var9));
                                    break;
                                case 1:
                                    py0 py0Var5 = py0Var2;
                                    le1 le1Var10 = le1Var6;
                                    Throwable th2 = (Throwable) obj;
                                    fn6 fn6Var2 = udd.e;
                                    if (fn6Var2 != null && fn6Var2.c()) {
                                        fn6Var2.d(tn7.X, "CallAdminSettingsController", "Disable microphone for " + le1Var10 + " failed due to: " + th2.getMessage(), null);
                                    }
                                    py0Var5.C0.g(new gb(le1Var10, false));
                                    break;
                                default:
                                    py0 py0Var6 = py0Var2;
                                    le1 le1Var11 = le1Var6;
                                    Throwable th3 = (Throwable) obj;
                                    fn6 fn6Var3 = udd.e;
                                    if (fn6Var3 != null && fn6Var3.c()) {
                                        fn6Var3.d(tn7.X, "CallAdminSettingsController", "Disable camera for " + le1Var11 + " failed due to: " + th3.getMessage(), null);
                                    }
                                    py0Var6.C0.g(new fb(le1Var11, false));
                                    break;
                            }
                            return jue.a;
                        }
                    }, 4, null);
                }
            } else if (i != o1a.O0) {
                int i7 = o1a.C;
                le1 le1Var9 = le1.c;
                if (i == i7) {
                    if (bundle != null && (le1Var4 = (le1) bundle.getParcelable("call_participant_id")) != null && !le1Var4.equals(le1Var9) && ((zw3) po1Var.b().getValue()).h) {
                        po1Var.h(le1Var4, false);
                    }
                } else if (i == o1a.D) {
                    if (bundle != null && (le1Var3 = (le1) bundle.getParcelable("call_participant_id")) != null && !le1Var3.equals(le1Var9) && ((zw3) po1Var.b().getValue()).h) {
                        po1Var.h(le1Var3, false);
                    }
                } else if (i == o1a.A) {
                    c();
                } else if (i == o1a.E) {
                    if (bundle != null && (le1Var2 = (le1) bundle.getParcelable("call_participant_id")) != null) {
                        this.h.o1(this, k[0], xs7.D((ou3) this.a.invoke(), ((n3a) ((pae) this.c.getValue())).b(), ru3.b, new wl1(this, le1Var2.a, null)));
                    }
                } else {
                    if (i != o1a.B) {
                        return false;
                    }
                    if (bundle != null && (le1Var = (le1) bundle.getParcelable("call_participant_id")) != null) {
                        py0 py0Var4 = (py0) ((vx0) t97Var.getValue());
                        ParticipantStatesManager participantStatesManagerF = py0Var4.f();
                        if (participantStatesManagerF != null) {
                            participantStatesManagerF.lowerHandParticipant(xja.d(le1Var));
                        }
                        py0Var4.C0.g(hb.a);
                    }
                }
            } else if (bundle != null && (le1Var5 = (le1) bundle.getParcelable("call_participant_id")) != null && (mediaMuteManagerE = (py0Var = (py0) ((vx0) t97Var.getValue())).e()) != null) {
                ParticipantId participantIdD3 = xja.d(le1Var5);
                ht7 ht7Var3 = new ht7();
                ht7Var3.put(j88.c, k88Var);
                MediaMuteManager.updateMediaOptionsForParticipant$default(mediaMuteManagerE, ht7Var3.b(), participantIdD3, null, new s16() { // from class: wx0
                    @Override // defpackage.s16
                    public final Object invoke() {
                        switch (i3) {
                            case 0:
                                py0 py0Var42 = py0Var;
                                le1 le1Var92 = le1Var5;
                                fn6 fn6Var = udd.e;
                                if (fn6Var != null && fn6Var.c()) {
                                    fn6Var.d(tn7.X, "CallAdminSettingsController", "Disable screen sharing for " + le1Var92 + " was success", null);
                                }
                                py0Var42.C0.g(new jb(le1Var92));
                                break;
                            case 1:
                                py0 py0Var5 = py0Var;
                                le1 le1Var10 = le1Var5;
                                fn6 fn6Var2 = udd.e;
                                if (fn6Var2 != null && fn6Var2.c()) {
                                    fn6Var2.d(tn7.X, "CallAdminSettingsController", "Disable microphone for " + le1Var10 + " was success", null);
                                }
                                py0Var5.C0.g(new gb(le1Var10, true));
                                break;
                            default:
                                py0 py0Var6 = py0Var;
                                le1 le1Var11 = le1Var5;
                                fn6 fn6Var3 = udd.e;
                                if (fn6Var3 != null && fn6Var3.c()) {
                                    fn6Var3.d(tn7.X, "CallAdminSettingsController", "Disable camera for " + le1Var11 + " was success", null);
                                }
                                py0Var6.C0.g(new fb(le1Var11, true));
                                break;
                        }
                        return jue.a;
                    }
                }, new u16() { // from class: dy0
                    @Override // defpackage.u16
                    public final Object invoke(Object obj) {
                        switch (i3) {
                            case 0:
                                py0 py0Var42 = py0Var;
                                le1 le1Var92 = le1Var5;
                                Throwable th = (Throwable) obj;
                                fn6 fn6Var = udd.e;
                                if (fn6Var != null && fn6Var.c()) {
                                    fn6Var.d(tn7.X, "CallAdminSettingsController", "Disable screen sharing for " + le1Var92 + " failed due to: " + th.getMessage(), null);
                                }
                                py0Var42.C0.g(new jb(le1Var92));
                                break;
                            case 1:
                                py0 py0Var5 = py0Var;
                                le1 le1Var10 = le1Var5;
                                Throwable th2 = (Throwable) obj;
                                fn6 fn6Var2 = udd.e;
                                if (fn6Var2 != null && fn6Var2.c()) {
                                    fn6Var2.d(tn7.X, "CallAdminSettingsController", "Disable microphone for " + le1Var10 + " failed due to: " + th2.getMessage(), null);
                                }
                                py0Var5.C0.g(new gb(le1Var10, false));
                                break;
                            default:
                                py0 py0Var6 = py0Var;
                                le1 le1Var11 = le1Var5;
                                Throwable th3 = (Throwable) obj;
                                fn6 fn6Var3 = udd.e;
                                if (fn6Var3 != null && fn6Var3.c()) {
                                    fn6Var3.d(tn7.X, "CallAdminSettingsController", "Disable camera for " + le1Var11 + " failed due to: " + th3.getMessage(), null);
                                }
                                py0Var6.C0.g(new fb(le1Var11, false));
                                break;
                        }
                        return jue.a;
                    }
                }, 4, null);
            }
        } else if (bundle != null && (le1Var8 = (le1) bundle.getParcelable("call_participant_id")) != null && (qjaVar = (qja) ((bka) ((t0c) po1Var.e()).a.getValue()).c.get(le1Var8)) != null && (name = qjaVar.b.getName()) != null) {
            hcd hcdVar = this.i;
            uh1 uh1Var = wh1.b;
            hcdVar.g(new vh1(new jge(r1a.I0, cs.g0(new Object[]{name})), new k61(this, le1Var8, name, i5)));
        }
        return true;
    }

    public final void c() {
        po1 po1Var = this.b;
        iq1 iq1Var = (iq1) po1Var.m.getValue();
        String str = po1Var.c().c;
        d11 d11Var = po1Var.e;
        int i = d11Var.b() ? 2 : 1;
        boolean z = po1Var.c().h;
        iq1Var.getClass();
        iq1.c(iq1Var, "CAMERA_CHANGED", str, null, Integer.valueOf(i), null, null, z, 52);
        int i2 = d11Var.b() ? 2 : 1;
        CameraManager cameraManagerA = d11Var.a();
        if (cameraManagerA != null) {
            cameraManagerA.switchCamera(new qu1(i2));
        }
    }
}
