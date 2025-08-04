package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Range;
import android.view.View;
import android.view.Window;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.io.IOException;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.locks.ReentrantLock;
import one.me.calls.ui.bottomsheet.more.CallMoreBottomSheet;
import one.me.calls.ui.ui.settings.CallAdminSettingsScreen;
import one.me.stickerssearch.StickersSearchScreen;
import ru.ok.android.externcalls.sdk.Conversation;
import ru.ok.android.externcalls.sdk.media.mute.MediaMuteManager;
import ru.ok.messages.media.crop.FrgTamCropImage;
import ru.ok.tamtam.errors.TamErrorException;

/* loaded from: classes.dex */
public final class u5g implements gm8, s3e, of3, zm3, tm0, xv7, xj4, ta9, i36, v37, otc, htd, v4 {
    public static u5g c;
    public final /* synthetic */ int a;
    public Object b;

    public /* synthetic */ u5g(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public static synchronized u5g l(Context context) {
        u5g u5gVar;
        Context applicationContext = context.getApplicationContext();
        synchronized (u5g.class) {
            u5gVar = c;
            if (u5gVar == null) {
                u5gVar = new u5g(0, false);
                vyd vydVarA = vyd.a(applicationContext);
                u5gVar.b = vydVarA;
                vydVarA.b();
                vydVarA.c();
                c = u5gVar;
            }
        }
        return u5gVar;
        return u5gVar;
    }

    @Override // defpackage.tm0
    public void B() {
        ((FrgTamCropImage) this.b).s1();
    }

    @Override // defpackage.ta9
    public void H() {
        ((sya) this.b).b();
    }

    @Override // defpackage.ta9
    public void I() {
        ((sya) this.b).b();
    }

    @Override // defpackage.ta9
    public void K() {
        ((sya) this.b).b();
    }

    @Override // defpackage.ta9
    public void N() {
        ((sya) this.b).b();
    }

    @Override // defpackage.tm0
    public void O(String str, Bitmap bitmap) {
        FrgTamCropImage frgTamCropImage = (FrgTamCropImage) this.b;
        frgTamCropImage.getClass();
        new y63(1, new sz(frgTamCropImage, 5, bitmap)).k(cnc.a()).h(de.a()).i(new pn1(new k16(frgTamCropImage, 0), 0, new j16(frgTamCropImage, 7)));
    }

    @Override // defpackage.i36, defpackage.zhd
    public void a(Object obj) {
        String.format("Released audio source successfully: 0x%x", Integer.valueOf(((d60) this.b).hashCode()));
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [java.io.Serializable, long[]] */
    @Override // defpackage.of3
    public void accept(Object obj) {
        int i = 1;
        switch (this.a) {
            case 8:
                Throwable th = (Throwable) obj;
                f02 f02Var = (f02) this.b;
                udd.s(f02Var.Z, "onUploadFailed: failed", th);
                jee jeeVarS = f02Var.s();
                long j = f02Var.b;
                jeeVarS.d(j);
                long j2 = f02Var.o;
                if (j2 != 0) {
                    i22 i22VarB = f02Var.b().B(j2);
                    if (i22VarB != null) {
                        f02Var.b().W(j2, z52.b);
                        ((gy9) f02Var.a()).j(i22VarB.b.a);
                    }
                } else {
                    d0d d0dVar = f02Var.a;
                    if (d0dVar == null) {
                        d0dVar = null;
                    }
                    ((di3) d0dVar.i.getValue()).d(0L, null, null);
                    long jS = ((lqc) f02Var.i()).s();
                    if (jS > 0) {
                        gy9 gy9Var = (gy9) f02Var.a();
                        gy9.v(gy9Var, new q92(((j2b) gy9Var.z()).a.n(), new long[]{jS}, i));
                    }
                }
                f02Var.t().c(new jh0(j, th instanceof TamErrorException ? ((TamErrorException) th).a : new uae("internal-error", th.toString(), null)));
                break;
            default:
                udd.s(((sw8) this.b).b, "postProcessText: failed", (Throwable) obj);
                break;
        }
    }

    @Override // defpackage.xj4
    public void b() {
        se9 se9Var = ((id9) this.b).y0;
        if (se9Var != null) {
            se9Var.o(new ai0(18));
        }
    }

    @Override // defpackage.xj4
    public void c(int i) {
        id9 id9Var = (id9) this.b;
        id9Var.c.c = 0;
        id9.Z1(id9Var, true, i * 10);
    }

    @Override // defpackage.v4
    public boolean d(View view) {
        SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) this.b;
        if (!swipeDismissBehavior.x(view)) {
            return false;
        }
        WeakHashMap weakHashMap = eaf.a;
        boolean z = view.getLayoutDirection() == 1;
        int i = swipeDismissBehavior.d;
        view.offsetLeftAndRight((!(i == 0 && z) && (i != 1 || z)) ? view.getWidth() : -view.getWidth());
        view.setAlpha(0.0f);
        return true;
    }

    @Override // defpackage.i36
    public void e(Throwable th) {
        String.format("An error occurred while attempting to release audio source: 0x%x", Integer.valueOf(((d60) this.b).hashCode()));
    }

    @Override // defpackage.gm8
    public void f(pl8 pl8Var, boolean z) {
        ((dn) this.b).p(pl8Var);
    }

    @Override // defpackage.v37
    public void g(ax4 ax4Var, int i) throws IOException {
        ii5 ii5VarB;
        int i2;
        fbc fbcVar = (fbc) this.b;
        if (ax4Var == null) {
            fbcVar.b.g(i, null);
            return;
        }
        wr6 wr6Var = fbcVar.d;
        ax4Var.n0();
        vr6 vr6VarCreateImageTranscoder = wr6Var.createImageTranscoder(ax4Var.c, fbcVar.c);
        vr6VarCreateImageTranscoder.getClass();
        ah0 ah0Var = fbcVar.b;
        z4b z4bVar = fbcVar.e;
        ji0 ji0Var = (ji0) z4bVar;
        ji0Var.c.j(z4bVar, "ResizeAndRotateProducer");
        tr6 tr6Var = ji0Var.a;
        qe4 qe4Var = fbcVar.h.b;
        qe4Var.getClass();
        kl8 kl8Var = new kl8((il8) qe4Var.b);
        try {
            try {
                rfc rfcVar = tr6Var.j;
                hbc hbcVar = tr6Var.i;
                ax4Var.n0();
                ii5VarB = vr6VarCreateImageTranscoder.b(ax4Var, kl8Var, rfcVar, hbcVar, ax4Var.y0);
                i2 = ii5VarB.b;
            } catch (Exception e) {
                ((ji0) z4bVar).c.d(z4bVar, "ResizeAndRotateProducer", e, null);
                if (ah0.a(i)) {
                    ah0Var.e(e);
                }
            }
            if (i2 == 2) {
                throw new RuntimeException("Error while transcoding the image");
            }
            at6 at6VarM = fbcVar.m(ax4Var, tr6Var.i, ii5VarB, vr6VarCreateImageTranscoder.a());
            t54 t54VarO0 = e13.o0(kl8Var.n());
            try {
                ax4 ax4Var2 = new ax4(t54VarO0);
                ax4Var2.c = o84.a;
                try {
                    ax4Var2.S();
                    ((ji0) z4bVar).c.a(z4bVar, "ResizeAndRotateProducer", at6VarM);
                    if (i2 != 1) {
                        i |= 16;
                    }
                    ah0Var.g(i, ax4Var2);
                } finally {
                    ax4.d(ax4Var2);
                }
            } finally {
                e13.S(t54VarO0);
            }
        } finally {
            kl8Var.close();
        }
    }

    @Override // defpackage.s3e
    public Object get() {
        n80 n80Var = (n80) this.b;
        int i = n80Var.c;
        if (i == -1) {
            i = 5;
        }
        int i2 = n80Var.b;
        if (i2 == -1) {
            i2 = 2;
        }
        int i3 = n80Var.e;
        if (i3 == -1) {
            i3 = 1;
        }
        Range range = n80.g;
        Range range2 = n80Var.d;
        int iM = range.equals(range2) ? 44100 : gwf.M(range2, i3, i2, ((Integer) range2.getUpper()).intValue());
        List list = m80.e;
        stf stfVar = new stf();
        stfVar.a = -1;
        stfVar.b = -1;
        stfVar.c = -1;
        stfVar.o = -1;
        stfVar.a = Integer.valueOf(i);
        stfVar.o = Integer.valueOf(i2);
        stfVar.c = Integer.valueOf(i3);
        stfVar.b = Integer.valueOf(iM);
        return stfVar.b();
    }

    public synchronized void h() {
        vyd vydVar = (vyd) this.b;
        ReentrantLock reentrantLock = vydVar.a;
        reentrantLock.lock();
        try {
            vydVar.b.edit().clear().apply();
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0050  */
    @Override // defpackage.otc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int i(int r7) {
        /*
            r6 = this;
            java.lang.Object r6 = r6.b
            one.me.sdk.sections.SectionRecyclerWidget r6 = (one.me.sdk.sections.SectionRecyclerWidget) r6
            r6.getClass()
            k77[] r0 = one.me.sdk.sections.SectionRecyclerWidget.c
            r1 = 0
            r0 = r0[r1]
            n0c r2 = r6.a
            java.lang.Object r0 = r2.T0(r6, r0)
            androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
            f6c r0 = r0.getAdapter()
            if (r0 != 0) goto L1b
            return r1
        L1b:
            int r2 = r0.j()
            if (r7 < r2) goto L22
            return r1
        L22:
            if (r7 >= 0) goto L25
            return r1
        L25:
            boolean r2 = r0 instanceof defpackage.t93
            r3 = 0
            if (r2 == 0) goto L2e
            r2 = r0
            t93 r2 = (defpackage.t93) r2
            goto L2f
        L2e:
            r2 = r3
        L2f:
            if (r2 == 0) goto L50
            android.util.Pair r2 = r2.E(r7)
            java.lang.Object r4 = r2.first
            g7d r5 = r6.getX()
            boolean r4 = defpackage.hhd.f(r4, r5)
            if (r4 == 0) goto L42
            goto L43
        L42:
            r2 = r3
        L43:
            if (r2 == 0) goto L50
            java.lang.Object r2 = r2.second
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L50
            int r7 = r2.intValue()
            goto L5a
        L50:
            g7d r2 = r6.getX()
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto Ldb
        L5a:
            if (r7 > 0) goto L5e
            r0 = r3
            goto L76
        L5e:
            g7d r0 = r6.getX()
            mu r0 = r0.o
            java.util.List r0 = r0.f
            int r1 = r7 + (-1)
            java.lang.Object r0 = r0.get(r1)
            e7d r0 = (defpackage.e7d) r0
            int r0 = r0.u()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L76:
            g7d r1 = r6.getX()
            mu r1 = r1.o
            java.util.List r1 = r1.f
            java.lang.Object r1 = r1.get(r7)
            e7d r1 = (defpackage.e7d) r1
            int r1 = r1.u()
            g7d r2 = r6.getX()
            mu r2 = r2.o
            java.util.List r2 = r2.f
            int r2 = r2.size()
            r4 = 1
            int r2 = r2 - r4
            if (r7 != r2) goto L99
            goto Lb0
        L99:
            g7d r6 = r6.getX()
            mu r6 = r6.o
            java.util.List r6 = r6.f
            int r7 = r7 + r4
            java.lang.Object r6 = r6.get(r7)
            e7d r6 = (defpackage.e7d) r6
            int r6 = r6.u()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
        Lb0:
            if (r0 != 0) goto Lb3
            goto Lb9
        Lb3:
            int r6 = r0.intValue()
            if (r6 == r1) goto Lc4
        Lb9:
            if (r3 != 0) goto Lbc
            goto Lc2
        Lbc:
            int r6 = r3.intValue()
            if (r1 == r6) goto Lc4
        Lc2:
            r4 = 4
            goto Lda
        Lc4:
            if (r0 != 0) goto Lc7
            goto Lda
        Lc7:
            int r6 = r0.intValue()
            if (r6 == r1) goto Lce
            goto Lda
        Lce:
            if (r3 != 0) goto Ld1
            goto Ld7
        Ld1:
            int r6 = r3.intValue()
            if (r1 == r6) goto Ld9
        Ld7:
            r4 = 3
            goto Lda
        Ld9:
            r4 = 2
        Lda:
            return r4
        Ldb:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u5g.i(int):int");
    }

    public void j(long j) {
        k77[] k77VarArr = CallMoreBottomSheet.B0;
        CallMoreBottomSheet callMoreBottomSheet = (CallMoreBottomSheet) this.b;
        nc1 nc1Var = (nc1) callMoreBottomSheet.x0.getValue();
        nc1Var.getClass();
        long j2 = o1a.w;
        aj1 aj1Var = nc1Var.c;
        if (j == j2) {
            taf.o(aj1Var.Q0, new rh1(true));
        } else if (j == o1a.y) {
            taf.o(aj1Var.Q0, new rh1(false));
        } else if (j == o1a.r) {
            taf.o(aj1Var.Q0, nh1.C);
        } else if (j == o1a.t) {
            taf.o(aj1Var.Q0, ph1.C);
        } else if (j == o1a.q) {
            taf.o(aj1Var.Q0, jh1.C);
        } else if (j == o1a.F) {
            taf.o(aj1Var.Q0, ih1.C);
        } else if (j == o1a.R0) {
            taf.o(aj1Var.Q0, new dh1(raf.c));
        } else if (j == o1a.S0) {
            taf.o(aj1Var.Q0, new dh1(raf.a));
        } else if (j == o1a.v) {
            l05 l05Var = aj1Var.Q0;
            oc1.c.getClass();
            taf.o(l05Var, new a34(":call-admin-settings"));
        }
        callMoreBottomSheet.r0(true);
    }

    public void k(long j, final boolean z) {
        final int i = 0;
        final int i2 = 1;
        final int i3 = 2;
        CallAdminSettingsScreen callAdminSettingsScreen = (CallAdminSettingsScreen) this.b;
        k77[] k77VarArr = CallAdminSettingsScreen.x0;
        bz0 bz0VarL0 = callAdminSettingsScreen.l0();
        int i4 = (int) j;
        bz0VarL0.getClass();
        int i5 = o1a.a;
        k88 k88Var = k88.c;
        k88 k88Var2 = k88.a;
        if (i4 == i5) {
            final py0 py0Var = (py0) bz0VarL0.q();
            MediaMuteManager mediaMuteManagerE = py0Var.e();
            if (mediaMuteManagerE != null) {
                ht7 ht7Var = new ht7();
                j88 j88Var = j88.b;
                if (z) {
                    k88Var = k88Var2;
                }
                ht7Var.put(j88Var, k88Var);
                MediaMuteManager.updateMediaOptionsForAll$default(mediaMuteManagerE, ht7Var.b(), null, new s16() { // from class: xx0
                    @Override // defpackage.s16
                    public final Object invoke() {
                        Object value;
                        Object value2;
                        Object value3;
                        switch (i2) {
                            case 0:
                                py0 py0Var2 = py0Var;
                                boolean z2 = z;
                                fn6 fn6Var = udd.e;
                                if (fn6Var != null && fn6Var.c()) {
                                    fn6Var.d(tn7.X, "CallAdminSettingsController", "Microphone in call was changed on " + z2 + " success", null);
                                }
                                grd grdVar = py0Var2.E0;
                                do {
                                    value = grdVar.getValue();
                                } while (!grdVar.b(value, ea.a((ea) value, false, false, z2, false, false, false, 123)));
                                py0Var2.C0.g(new ab(true, z2));
                                break;
                            case 1:
                                py0 py0Var3 = py0Var;
                                boolean z3 = z;
                                fn6 fn6Var2 = udd.e;
                                if (fn6Var2 != null && fn6Var2.c()) {
                                    fn6Var2.d(tn7.X, "CallAdminSettingsController", "Cameras in call was changed on " + z3 + " success", null);
                                }
                                grd grdVar2 = py0Var3.E0;
                                do {
                                    value2 = grdVar2.getValue();
                                } while (!grdVar2.b(value2, ea.a((ea) value2, false, z3, false, false, false, false, 125)));
                                py0Var3.C0.g(new ya(true, z3));
                                break;
                            default:
                                py0 py0Var4 = py0Var;
                                boolean z4 = z;
                                fn6 fn6Var3 = udd.e;
                                if (fn6Var3 != null && fn6Var3.c()) {
                                    fn6Var3.d(tn7.X, "CallAdminSettingsController", "Screen sharing in call was changed on " + z4 + " success", null);
                                }
                                grd grdVar3 = py0Var4.E0;
                                do {
                                    value3 = grdVar3.getValue();
                                } while (!grdVar3.b(value3, ea.a((ea) value3, false, false, false, z4, false, false, 119)));
                                py0Var4.C0.g(new eb(true, z4));
                                break;
                        }
                        return jue.a;
                    }
                }, new u16() { // from class: yx0
                    @Override // defpackage.u16
                    public final Object invoke(Object obj) {
                        l88 mediaOptionsForCall$default;
                        k88 k88Var3;
                        l88 mediaOptionsForCall$default2;
                        k88 k88Var4;
                        l88 mediaOptionsForCall$default3;
                        k88 k88Var5;
                        switch (i2) {
                            case 0:
                                py0 py0Var2 = py0Var;
                                boolean z2 = z;
                                Throwable th = (Throwable) obj;
                                fn6 fn6Var = udd.e;
                                if (fn6Var != null && fn6Var.c()) {
                                    fn6Var.d(tn7.X, "CallAdminSettingsController", "Microphone in call wasn't changed on " + z2 + " due to: " + th.getMessage(), null);
                                }
                                hcd hcdVar = py0Var2.C0;
                                MediaMuteManager mediaMuteManagerE2 = py0Var2.e();
                                hcdVar.g(new ab(false, (mediaMuteManagerE2 == null || (mediaOptionsForCall$default = MediaMuteManager.getMediaOptionsForCall$default(mediaMuteManagerE2, null, 1, null)) == null || (k88Var3 = mediaOptionsForCall$default.a) == null) ? false : py0.h(k88Var3)));
                                break;
                            case 1:
                                py0 py0Var3 = py0Var;
                                boolean z3 = z;
                                Throwable th2 = (Throwable) obj;
                                fn6 fn6Var2 = udd.e;
                                if (fn6Var2 != null && fn6Var2.c()) {
                                    fn6Var2.d(tn7.X, "CallAdminSettingsController", "Cameras in call wasn't changed on " + z3 + " due to: " + th2.getMessage(), null);
                                }
                                hcd hcdVar2 = py0Var3.C0;
                                MediaMuteManager mediaMuteManagerE3 = py0Var3.e();
                                hcdVar2.g(new ya(false, (mediaMuteManagerE3 == null || (mediaOptionsForCall$default2 = MediaMuteManager.getMediaOptionsForCall$default(mediaMuteManagerE3, null, 1, null)) == null || (k88Var4 = mediaOptionsForCall$default2.b) == null) ? false : py0.h(k88Var4)));
                                break;
                            default:
                                py0 py0Var4 = py0Var;
                                boolean z4 = z;
                                Throwable th3 = (Throwable) obj;
                                fn6 fn6Var3 = udd.e;
                                if (fn6Var3 != null && fn6Var3.c()) {
                                    fn6Var3.d(tn7.X, "CallAdminSettingsController", "Screen sharing in call wasn't changed on " + z4 + " due to: " + th3.getMessage(), null);
                                }
                                hcd hcdVar3 = py0Var4.C0;
                                MediaMuteManager mediaMuteManagerE4 = py0Var4.e();
                                hcdVar3.g(new eb(false, (mediaMuteManagerE4 == null || (mediaOptionsForCall$default3 = MediaMuteManager.getMediaOptionsForCall$default(mediaMuteManagerE4, null, 1, null)) == null || (k88Var5 = mediaOptionsForCall$default3.c) == null) ? false : py0.h(k88Var5)));
                                break;
                        }
                        return jue.a;
                    }
                }, 2, null);
                return;
            }
            return;
        }
        if (i4 == o1a.h) {
            final py0 py0Var2 = (py0) bz0VarL0.q();
            MediaMuteManager mediaMuteManagerE2 = py0Var2.e();
            if (mediaMuteManagerE2 != null) {
                ht7 ht7Var2 = new ht7();
                j88 j88Var2 = j88.a;
                if (z) {
                    k88Var = k88Var2;
                }
                ht7Var2.put(j88Var2, k88Var);
                MediaMuteManager.updateMediaOptionsForAll$default(mediaMuteManagerE2, ht7Var2.b(), null, new s16() { // from class: xx0
                    @Override // defpackage.s16
                    public final Object invoke() {
                        Object value;
                        Object value2;
                        Object value3;
                        switch (i) {
                            case 0:
                                py0 py0Var22 = py0Var2;
                                boolean z2 = z;
                                fn6 fn6Var = udd.e;
                                if (fn6Var != null && fn6Var.c()) {
                                    fn6Var.d(tn7.X, "CallAdminSettingsController", "Microphone in call was changed on " + z2 + " success", null);
                                }
                                grd grdVar = py0Var22.E0;
                                do {
                                    value = grdVar.getValue();
                                } while (!grdVar.b(value, ea.a((ea) value, false, false, z2, false, false, false, 123)));
                                py0Var22.C0.g(new ab(true, z2));
                                break;
                            case 1:
                                py0 py0Var3 = py0Var2;
                                boolean z3 = z;
                                fn6 fn6Var2 = udd.e;
                                if (fn6Var2 != null && fn6Var2.c()) {
                                    fn6Var2.d(tn7.X, "CallAdminSettingsController", "Cameras in call was changed on " + z3 + " success", null);
                                }
                                grd grdVar2 = py0Var3.E0;
                                do {
                                    value2 = grdVar2.getValue();
                                } while (!grdVar2.b(value2, ea.a((ea) value2, false, z3, false, false, false, false, 125)));
                                py0Var3.C0.g(new ya(true, z3));
                                break;
                            default:
                                py0 py0Var4 = py0Var2;
                                boolean z4 = z;
                                fn6 fn6Var3 = udd.e;
                                if (fn6Var3 != null && fn6Var3.c()) {
                                    fn6Var3.d(tn7.X, "CallAdminSettingsController", "Screen sharing in call was changed on " + z4 + " success", null);
                                }
                                grd grdVar3 = py0Var4.E0;
                                do {
                                    value3 = grdVar3.getValue();
                                } while (!grdVar3.b(value3, ea.a((ea) value3, false, false, false, z4, false, false, 119)));
                                py0Var4.C0.g(new eb(true, z4));
                                break;
                        }
                        return jue.a;
                    }
                }, new u16() { // from class: yx0
                    @Override // defpackage.u16
                    public final Object invoke(Object obj) {
                        l88 mediaOptionsForCall$default;
                        k88 k88Var3;
                        l88 mediaOptionsForCall$default2;
                        k88 k88Var4;
                        l88 mediaOptionsForCall$default3;
                        k88 k88Var5;
                        switch (i) {
                            case 0:
                                py0 py0Var22 = py0Var2;
                                boolean z2 = z;
                                Throwable th = (Throwable) obj;
                                fn6 fn6Var = udd.e;
                                if (fn6Var != null && fn6Var.c()) {
                                    fn6Var.d(tn7.X, "CallAdminSettingsController", "Microphone in call wasn't changed on " + z2 + " due to: " + th.getMessage(), null);
                                }
                                hcd hcdVar = py0Var22.C0;
                                MediaMuteManager mediaMuteManagerE22 = py0Var22.e();
                                hcdVar.g(new ab(false, (mediaMuteManagerE22 == null || (mediaOptionsForCall$default = MediaMuteManager.getMediaOptionsForCall$default(mediaMuteManagerE22, null, 1, null)) == null || (k88Var3 = mediaOptionsForCall$default.a) == null) ? false : py0.h(k88Var3)));
                                break;
                            case 1:
                                py0 py0Var3 = py0Var2;
                                boolean z3 = z;
                                Throwable th2 = (Throwable) obj;
                                fn6 fn6Var2 = udd.e;
                                if (fn6Var2 != null && fn6Var2.c()) {
                                    fn6Var2.d(tn7.X, "CallAdminSettingsController", "Cameras in call wasn't changed on " + z3 + " due to: " + th2.getMessage(), null);
                                }
                                hcd hcdVar2 = py0Var3.C0;
                                MediaMuteManager mediaMuteManagerE3 = py0Var3.e();
                                hcdVar2.g(new ya(false, (mediaMuteManagerE3 == null || (mediaOptionsForCall$default2 = MediaMuteManager.getMediaOptionsForCall$default(mediaMuteManagerE3, null, 1, null)) == null || (k88Var4 = mediaOptionsForCall$default2.b) == null) ? false : py0.h(k88Var4)));
                                break;
                            default:
                                py0 py0Var4 = py0Var2;
                                boolean z4 = z;
                                Throwable th3 = (Throwable) obj;
                                fn6 fn6Var3 = udd.e;
                                if (fn6Var3 != null && fn6Var3.c()) {
                                    fn6Var3.d(tn7.X, "CallAdminSettingsController", "Screen sharing in call wasn't changed on " + z4 + " due to: " + th3.getMessage(), null);
                                }
                                hcd hcdVar3 = py0Var4.C0;
                                MediaMuteManager mediaMuteManagerE4 = py0Var4.e();
                                hcdVar3.g(new eb(false, (mediaMuteManagerE4 == null || (mediaOptionsForCall$default3 = MediaMuteManager.getMediaOptionsForCall$default(mediaMuteManagerE4, null, 1, null)) == null || (k88Var5 = mediaOptionsForCall$default3.c) == null) ? false : py0.h(k88Var5)));
                                break;
                        }
                        return jue.a;
                    }
                }, 2, null);
                return;
            }
            return;
        }
        if (i4 == o1a.j) {
            final py0 py0Var3 = (py0) bz0VarL0.q();
            MediaMuteManager mediaMuteManagerE3 = py0Var3.e();
            if (mediaMuteManagerE3 != null) {
                ht7 ht7Var3 = new ht7();
                j88 j88Var3 = j88.c;
                if (z) {
                    k88Var = k88Var2;
                }
                ht7Var3.put(j88Var3, k88Var);
                MediaMuteManager.updateMediaOptionsForAll$default(mediaMuteManagerE3, ht7Var3.b(), null, new s16() { // from class: xx0
                    @Override // defpackage.s16
                    public final Object invoke() {
                        Object value;
                        Object value2;
                        Object value3;
                        switch (i3) {
                            case 0:
                                py0 py0Var22 = py0Var3;
                                boolean z2 = z;
                                fn6 fn6Var = udd.e;
                                if (fn6Var != null && fn6Var.c()) {
                                    fn6Var.d(tn7.X, "CallAdminSettingsController", "Microphone in call was changed on " + z2 + " success", null);
                                }
                                grd grdVar = py0Var22.E0;
                                do {
                                    value = grdVar.getValue();
                                } while (!grdVar.b(value, ea.a((ea) value, false, false, z2, false, false, false, 123)));
                                py0Var22.C0.g(new ab(true, z2));
                                break;
                            case 1:
                                py0 py0Var32 = py0Var3;
                                boolean z3 = z;
                                fn6 fn6Var2 = udd.e;
                                if (fn6Var2 != null && fn6Var2.c()) {
                                    fn6Var2.d(tn7.X, "CallAdminSettingsController", "Cameras in call was changed on " + z3 + " success", null);
                                }
                                grd grdVar2 = py0Var32.E0;
                                do {
                                    value2 = grdVar2.getValue();
                                } while (!grdVar2.b(value2, ea.a((ea) value2, false, z3, false, false, false, false, 125)));
                                py0Var32.C0.g(new ya(true, z3));
                                break;
                            default:
                                py0 py0Var4 = py0Var3;
                                boolean z4 = z;
                                fn6 fn6Var3 = udd.e;
                                if (fn6Var3 != null && fn6Var3.c()) {
                                    fn6Var3.d(tn7.X, "CallAdminSettingsController", "Screen sharing in call was changed on " + z4 + " success", null);
                                }
                                grd grdVar3 = py0Var4.E0;
                                do {
                                    value3 = grdVar3.getValue();
                                } while (!grdVar3.b(value3, ea.a((ea) value3, false, false, false, z4, false, false, 119)));
                                py0Var4.C0.g(new eb(true, z4));
                                break;
                        }
                        return jue.a;
                    }
                }, new u16() { // from class: yx0
                    @Override // defpackage.u16
                    public final Object invoke(Object obj) {
                        l88 mediaOptionsForCall$default;
                        k88 k88Var3;
                        l88 mediaOptionsForCall$default2;
                        k88 k88Var4;
                        l88 mediaOptionsForCall$default3;
                        k88 k88Var5;
                        switch (i3) {
                            case 0:
                                py0 py0Var22 = py0Var3;
                                boolean z2 = z;
                                Throwable th = (Throwable) obj;
                                fn6 fn6Var = udd.e;
                                if (fn6Var != null && fn6Var.c()) {
                                    fn6Var.d(tn7.X, "CallAdminSettingsController", "Microphone in call wasn't changed on " + z2 + " due to: " + th.getMessage(), null);
                                }
                                hcd hcdVar = py0Var22.C0;
                                MediaMuteManager mediaMuteManagerE22 = py0Var22.e();
                                hcdVar.g(new ab(false, (mediaMuteManagerE22 == null || (mediaOptionsForCall$default = MediaMuteManager.getMediaOptionsForCall$default(mediaMuteManagerE22, null, 1, null)) == null || (k88Var3 = mediaOptionsForCall$default.a) == null) ? false : py0.h(k88Var3)));
                                break;
                            case 1:
                                py0 py0Var32 = py0Var3;
                                boolean z3 = z;
                                Throwable th2 = (Throwable) obj;
                                fn6 fn6Var2 = udd.e;
                                if (fn6Var2 != null && fn6Var2.c()) {
                                    fn6Var2.d(tn7.X, "CallAdminSettingsController", "Cameras in call wasn't changed on " + z3 + " due to: " + th2.getMessage(), null);
                                }
                                hcd hcdVar2 = py0Var32.C0;
                                MediaMuteManager mediaMuteManagerE32 = py0Var32.e();
                                hcdVar2.g(new ya(false, (mediaMuteManagerE32 == null || (mediaOptionsForCall$default2 = MediaMuteManager.getMediaOptionsForCall$default(mediaMuteManagerE32, null, 1, null)) == null || (k88Var4 = mediaOptionsForCall$default2.b) == null) ? false : py0.h(k88Var4)));
                                break;
                            default:
                                py0 py0Var4 = py0Var3;
                                boolean z4 = z;
                                Throwable th3 = (Throwable) obj;
                                fn6 fn6Var3 = udd.e;
                                if (fn6Var3 != null && fn6Var3.c()) {
                                    fn6Var3.d(tn7.X, "CallAdminSettingsController", "Screen sharing in call wasn't changed on " + z4 + " due to: " + th3.getMessage(), null);
                                }
                                hcd hcdVar3 = py0Var4.C0;
                                MediaMuteManager mediaMuteManagerE4 = py0Var4.e();
                                hcdVar3.g(new eb(false, (mediaMuteManagerE4 == null || (mediaOptionsForCall$default3 = MediaMuteManager.getMediaOptionsForCall$default(mediaMuteManagerE4, null, 1, null)) == null || (k88Var5 = mediaOptionsForCall$default3.c) == null) ? false : py0.h(k88Var5)));
                                break;
                        }
                        return jue.a;
                    }
                }, 2, null);
                return;
            }
            return;
        }
        if (i4 == o1a.i) {
            if (!z) {
                boc bocVar = bz0VarL0.b.i;
                bocVar.getClass();
                if (((eoc) ((doc) bocVar).Z.getValue()).a == foc.a) {
                    taf.o(bz0VarL0.x0, ph1.C);
                    return;
                }
            }
            ((py0) bz0VarL0.q()).i(z);
            return;
        }
        if (i4 == o1a.k) {
            py0 py0Var4 = (py0) bz0VarL0.q();
            fn6 fn6Var = udd.e;
            if (fn6Var != null) {
                py0Var4.getClass();
                if (fn6Var.c()) {
                    fn6Var.d(tn7.X, "CallAdminSettingsController", us8.k("Waiting room change state to ", z), null);
                }
            }
            Conversation conversationA = py0Var4.d().a();
            if (conversationA != null) {
                Conversation.setWaitingRoomEnabled$default(conversationA, z, null, 2, null);
            }
        }
    }

    @Override // defpackage.htd
    public void m(ktd ktdVar) {
        rvd rvdVar = rvd.c;
        k77[] k77VarArr = StickersSearchScreen.y0;
        StickersSearchScreen stickersSearchScreen = (StickersSearchScreen) this.b;
        stickersSearchScreen.getClass();
        k77 k77Var = StickersSearchScreen.y0[0];
        long jLongValue = ((Number) stickersSearchScreen.a.a(stickersSearchScreen)).longValue();
        rvdVar.P1().b(":stickers/preview?sticker_id=" + ktdVar.a + "&chat_id=" + jLongValue, null);
    }

    @Override // defpackage.ta9
    public void n() {
        ((sya) this.b).b();
    }

    @Override // defpackage.ta9
    public void q() {
        ((sya) this.b).b();
    }

    @Override // defpackage.htd
    public void t(ktd ktdVar) {
        k77[] k77VarArr = StickersSearchScreen.y0;
        cwd cwdVarM0 = ((StickersSearchScreen) this.b).m0();
        long j = cwdVarM0.b;
        if (j > 0) {
            ((luf) cwdVarM0.X.getValue()).a(new u0d(new t0d(j, ktdVar.a, 1)));
            taf.o(cwdVarM0.x0, v03.b);
        }
        tt6 tt6Var = (tt6) qvd.a.getAccessor().e();
        if (tt6Var != null) {
            tt6Var.f(z3d.N(new st6(qt6.b, 1), new st6(qt6.Y, 1)), mnc.CHAT);
        }
    }

    @Override // defpackage.gm8
    public boolean x(pl8 pl8Var) {
        Window.Callback callback = ((dn) this.b).A0.getCallback();
        if (callback == null) {
            return true;
        }
        callback.onMenuOpened(108, pl8Var);
        return true;
    }

    @Override // defpackage.ta9
    public void z() {
        ((sya) this.b).b();
    }

    public /* synthetic */ u5g(int i, boolean z) {
        this.a = i;
    }

    public u5g(int i) {
        this.a = i;
        switch (i) {
            case 18:
                this.b = new CopyOnWriteArraySet();
                break;
            default:
                this.b = new ConcurrentHashMap(16);
                break;
        }
    }
}
