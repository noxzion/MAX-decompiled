package defpackage;

import android.app.Activity;
import android.hardware.camera2.CameraCharacteristics;
import androidx.camera.core.ImageCaptureException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import one.me.calllist.ui.callinfo.CallLinkInfoScreen;
import one.me.calls.ui.bottomsheet.opponents.CallOpponentsListWidget;
import one.me.calls.ui.ui.settings.CallAdminSettingsScreen;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.webrtc.NativeDoubleArrayConsumer;
import ru.ok.android.externcalls.analytics.internal.api.CallAnalyticsApiRequest;
import ru.ok.android.externcalls.sdk.audio.CallsAudioManager;
import ru.ok.android.externcalls.sdk.audio.VideoTracker;
import ru.ok.android.externcalls.sdk.media.mute.MediaMuteManager;
import ru.ok.android.externcalls.sdk.participant.state.ParticipantStatesManager;
import ru.ok.messages.video.widgets.LiveVideoPlaceHolderView;

/* loaded from: classes.dex */
public final /* synthetic */ class rgc implements NativeDoubleArrayConsumer.Consumer, kx9, of3, tn1, otc, h67, d1a, ym1, VideoTracker, CallsAudioManager.OnAudioDeviceInfoChangeListener, au, mr6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rgc(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.ym1
    public void a(boolean z) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 18:
                gm1.J((gm1) obj, z);
                break;
            default:
                sm1.w((sm1) obj, z);
                break;
        }
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        switch (this.a) {
            case 3:
                uy uyVar = (uy) this.b;
                LiveVideoPlaceHolderView liveVideoPlaceHolderView = uyVar.s;
                if (liveVideoPlaceHolderView == null || liveVideoPlaceHolderView.getVisibility() != 0) {
                    return;
                }
                if (ete.a0(((o2a) vl.b()).n(), uyVar.i)) {
                    uyVar.s.x();
                } else {
                    uyVar.s.setVisibility(8);
                }
                ty tyVar = uyVar.h;
                if (tyVar != null) {
                    tyVar.j();
                    return;
                }
                return;
            case 4:
                udd.s("oz", "Can't download attach", null);
                ((oz) this.b).a.C(false);
                return;
            case 5:
                ((n83) this.b).a((xi4) obj);
                return;
            case 6:
                ((Map) this.b).putAll((Map) obj);
                return;
            case 7:
                m00 m00Var = (m00) obj;
                if (!(m00Var.e != null) && m00Var.d == null && m00Var.r == null) {
                    udd.s("w10", "Attach is not audio/video/file. Ignore", null);
                    return;
                } else if (m00Var.w == c10.c) {
                    udd.s("w10", "Try to update processingOnServerStatus from PROCESSED. Ignore", null);
                    return;
                } else {
                    m00Var.w = (c10) this.b;
                    return;
                }
            case 8:
            default:
                lb1 lb1Var = (lb1) this.b;
                List list = (List) obj;
                synchronized (lb1Var) {
                    udd.q("lb1", "onLoaded: " + list.size());
                    Iterator it = lb1Var.e.iterator();
                    if (it.hasNext()) {
                        hr1.r(it.next());
                        throw null;
                    }
                }
                return;
            case 9:
                sh0 sh0Var = (sh0) this.b;
                sh0Var.a.w((om0) obj);
                sh0Var.a.y();
                return;
        }
    }

    @Override // defpackage.au
    public ch7 apply(Object obj) {
        yr1 yr1Var = (yr1) this.b;
        yr1Var.getClass();
        if (!Boolean.TRUE.equals((Boolean) obj)) {
            return as6.c;
        }
        long j = yr1Var.g;
        ak0 ak0Var = new ak0(12);
        long millis = TimeUnit.NANOSECONDS.toMillis(j);
        as1 as1Var = new as1(ak0Var);
        zq1 zq1Var = yr1Var.d;
        zq1Var.p(as1Var);
        dr1 dr1Var = new dr1(zq1Var, 4, as1Var);
        vn1 vn1Var = as1Var.b;
        vn1Var.b.c(dr1Var, zq1Var.c);
        return hwf.f(new vd4(vn1Var, yr1Var.c, millis));
    }

    public Object b(CameraCharacteristics.Key key) {
        return ((et1) this.b).a(key);
    }

    @Override // defpackage.d1a
    public void c(int i) {
        final py0 py0Var;
        ParticipantStatesManager participantStatesManagerF;
        final int i2 = 0;
        k77[] k77VarArr = CallOpponentsListWidget.L0;
        int i3 = o1a.U0;
        CallOpponentsListWidget callOpponentsListWidget = (CallOpponentsListWidget) this.b;
        if (i == i3) {
            td1 td1VarP0 = callOpponentsListWidget.p0();
            td1VarP0.getClass();
            taf.o(td1VarP0.G0, new gh1(at7.W(((zw3) td1VarP0.X.b().getValue()).d)));
            return;
        }
        if (i == o1a.T0) {
            td1 td1VarP02 = callOpponentsListWidget.p0();
            td1VarP02.getClass();
            taf.o(td1VarP02.G0, new qh1(at7.W(((zw3) td1VarP02.X.b().getValue()).d)));
            return;
        }
        int i4 = o1a.b;
        k88 k88Var = k88.b;
        if (i == i4) {
            td1 td1VarP03 = callOpponentsListWidget.p0();
            final py0 py0Var2 = (py0) ((vx0) td1VarP03.w0.getValue());
            MediaMuteManager mediaMuteManagerE = py0Var2.e();
            if (mediaMuteManagerE != null) {
                ht7 ht7Var = new ht7();
                ht7Var.put(j88.b, k88Var);
                final int i5 = 1;
                MediaMuteManager.updateMediaOptionsForAll$default(mediaMuteManagerE, ht7Var.b(), null, new by0(py0Var2, 3), new u16() { // from class: cy0
                    @Override // defpackage.u16
                    public final Object invoke(Object obj) {
                        int i6 = i5;
                        py0 py0Var3 = py0Var2;
                        Throwable th = (Throwable) obj;
                        switch (i6) {
                            case 0:
                                fn6 fn6Var = udd.e;
                                if (fn6Var != null && fn6Var.c()) {
                                    fn6Var.d(tn7.X, "CallAdminSettingsController", rf0.h("Low hands for all failed due to: ", th.getMessage()), null);
                                }
                                py0Var3.C0.g(new cb(false));
                                break;
                            case 1:
                                fn6 fn6Var2 = udd.e;
                                if (fn6Var2 != null && fn6Var2.c()) {
                                    fn6Var2.d(tn7.X, "CallAdminSettingsController", rf0.h("Disable cameras for all once failed due to: ", th.getMessage()), null);
                                }
                                py0Var3.C0.g(new za(false));
                                break;
                            default:
                                fn6 fn6Var3 = udd.e;
                                if (fn6Var3 != null && fn6Var3.c()) {
                                    fn6Var3.d(tn7.X, "CallAdminSettingsController", rf0.h("Disable microphone for all once failed due to: ", th.getMessage()), null);
                                }
                                py0Var3.C0.g(new bb(false));
                                break;
                        }
                        return jue.a;
                    }
                }, 2, null);
            }
            taf.o(td1VarP03.G0, ch1.C);
            return;
        }
        if (i != o1a.d) {
            if (i != o1a.c || (participantStatesManagerF = (py0Var = (py0) ((vx0) callOpponentsListWidget.p0().w0.getValue())).f()) == null) {
                return;
            }
            participantStatesManagerF.lowerHandForAll(new by0(py0Var, i2), new u16() { // from class: cy0
                @Override // defpackage.u16
                public final Object invoke(Object obj) {
                    int i6 = i2;
                    py0 py0Var3 = py0Var;
                    Throwable th = (Throwable) obj;
                    switch (i6) {
                        case 0:
                            fn6 fn6Var = udd.e;
                            if (fn6Var != null && fn6Var.c()) {
                                fn6Var.d(tn7.X, "CallAdminSettingsController", rf0.h("Low hands for all failed due to: ", th.getMessage()), null);
                            }
                            py0Var3.C0.g(new cb(false));
                            break;
                        case 1:
                            fn6 fn6Var2 = udd.e;
                            if (fn6Var2 != null && fn6Var2.c()) {
                                fn6Var2.d(tn7.X, "CallAdminSettingsController", rf0.h("Disable cameras for all once failed due to: ", th.getMessage()), null);
                            }
                            py0Var3.C0.g(new za(false));
                            break;
                        default:
                            fn6 fn6Var3 = udd.e;
                            if (fn6Var3 != null && fn6Var3.c()) {
                                fn6Var3.d(tn7.X, "CallAdminSettingsController", rf0.h("Disable microphone for all once failed due to: ", th.getMessage()), null);
                            }
                            py0Var3.C0.g(new bb(false));
                            break;
                    }
                    return jue.a;
                }
            });
            return;
        }
        td1 td1VarP04 = callOpponentsListWidget.p0();
        final py0 py0Var3 = (py0) ((vx0) td1VarP04.w0.getValue());
        MediaMuteManager mediaMuteManagerE2 = py0Var3.e();
        if (mediaMuteManagerE2 != null) {
            ht7 ht7Var2 = new ht7();
            ht7Var2.put(j88.a, k88Var);
            final int i6 = 2;
            MediaMuteManager.updateMediaOptionsForAll$default(mediaMuteManagerE2, ht7Var2.b(), null, new by0(py0Var3, 4), new u16() { // from class: cy0
                @Override // defpackage.u16
                public final Object invoke(Object obj) {
                    int i62 = i6;
                    py0 py0Var32 = py0Var3;
                    Throwable th = (Throwable) obj;
                    switch (i62) {
                        case 0:
                            fn6 fn6Var = udd.e;
                            if (fn6Var != null && fn6Var.c()) {
                                fn6Var.d(tn7.X, "CallAdminSettingsController", rf0.h("Low hands for all failed due to: ", th.getMessage()), null);
                            }
                            py0Var32.C0.g(new cb(false));
                            break;
                        case 1:
                            fn6 fn6Var2 = udd.e;
                            if (fn6Var2 != null && fn6Var2.c()) {
                                fn6Var2.d(tn7.X, "CallAdminSettingsController", rf0.h("Disable cameras for all once failed due to: ", th.getMessage()), null);
                            }
                            py0Var32.C0.g(new za(false));
                            break;
                        default:
                            fn6 fn6Var3 = udd.e;
                            if (fn6Var3 != null && fn6Var3.c()) {
                                fn6Var3.d(tn7.X, "CallAdminSettingsController", rf0.h("Disable microphone for all once failed due to: ", th.getMessage()), null);
                            }
                            py0Var32.C0.g(new bb(false));
                            break;
                    }
                    return jue.a;
                }
            }, 2, null);
        }
        taf.o(td1VarP04.G0, ch1.C);
    }

    @Override // org.webrtc.NativeDoubleArrayConsumer.Consumer
    public void consume(Double[] dArr) {
        ((AtomicInteger) ((h2d) ((bd4) this.b).o).Z).incrementAndGet();
    }

    public void d() {
        sgc sgcVar = (sgc) this.b;
        if (sgcVar.f) {
            Iterator it = sgcVar.e().iterator();
            int i = 0;
            while (it.hasNext()) {
                ww9 ww9Var = ((vgc) it.next()).a.onBackPressedCallback;
                int i2 = i + 1;
                boolean z = true;
                if (i <= 0 && sgcVar.e == 1) {
                    z = false;
                }
                ww9Var.f(z);
                i = i2;
            }
        }
    }

    @Override // defpackage.mr6
    public void f(nr6 nr6Var) throws Exception {
        j54 j54Var = (j54) this.b;
        j54Var.getClass();
        try {
            lr6 lr6VarC = nr6Var.c();
            if (lr6VarC != null) {
                j54Var.I(lr6VarC);
            } else {
                s4b s4bVar = (s4b) j54Var.a;
                if (s4bVar != null) {
                    j54Var.K(new eb0(s4bVar.a, new ImageCaptureException("Failed to acquire latest image", null)));
                }
            }
        } catch (IllegalStateException e) {
            s4b s4bVar2 = (s4b) j54Var.a;
            if (s4bVar2 != null) {
                j54Var.K(new eb0(s4bVar2.a, new ImageCaptureException("Failed to acquire latest image", e)));
            }
        }
    }

    @Override // defpackage.otc
    public int i(int i) {
        switch (this.a) {
            case 13:
                yy0 yy0Var = (yy0) ((pg7) ((CallAdminSettingsScreen) this.b).c.C(i));
                int iA = yy0Var.a();
                if (yy0Var.i()) {
                    return iA;
                }
                return 0;
            default:
                return ((ua1) ((pg7) ((CallLinkInfoScreen) this.b).D0.C(i))).v();
        }
    }

    @Override // ru.ok.android.externcalls.sdk.audio.CallsAudioManager.OnAudioDeviceInfoChangeListener
    public void onAudioDeviceChanged(CallsAudioManager.AudioDeviceInfoChangedEvent audioDeviceInfoChangedEvent) {
        Object value;
        mc9 mc9Var = (mc9) ((po1) this.b).p.getValue();
        do {
            value = mc9Var.getValue();
        } while (!mc9Var.b(value, audioDeviceInfoChangedEvent.getNewDevice()));
    }

    @Override // defpackage.kx9
    public void onFailure(Exception exc) {
        vp.a.getClass();
        ek8.G((Activity) this.b, up.b);
    }

    @Override // defpackage.h67
    public Object parse(m67 m67Var) {
        return ((CallAnalyticsApiRequest) this.b).lambda$getOkParser$0(m67Var);
    }

    @Override // ru.ok.android.externcalls.sdk.audio.VideoTracker
    public boolean preferSpeakerOverEarpiece() {
        return ((Boolean) ((gc9) ((e77) this.b)).invoke()).booleanValue();
    }

    @Override // defpackage.tn1
    public String z(sn1 sn1Var) {
        switch (this.a) {
            case 8:
                d60 d60Var = (d60) this.b;
                d60Var.a.execute(new c(d60Var, 10, sn1Var));
                return "AudioSource-release";
            case 22:
                zq1 zq1Var = (zq1) this.b;
                zq1Var.getClass();
                zq1Var.c.execute(new c(zq1Var, 28, sn1Var));
                return "updateSessionConfigAsync";
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                tr1 tr1Var = (tr1) this.b;
                tr1Var.a.h.d(sn1Var);
                tr1Var.b.b = true;
                return "AePreCapture";
            case 25:
                ((vr1) this.b).b.i.c();
                sn1Var.b(null);
                return "invokePostCaptureFuture";
            default:
                ((as1) this.b).a = sn1Var;
                return "waitFor3AResult";
        }
    }
}
