package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.view.animation.LinearInterpolator;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import one.me.android.OneMeApplication;
import one.me.android.di.ConcurrentComponent;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.rlottie.RLottie;
import one.me.sdk.media.ffmpeg.WebmConfig;
import one.me.sdk.uikit.qr.QrCodeGenerator;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.messages.analytics.DailyAnalyticsWorker;
import ru.ok.tamtam.android.notifications.messages.tracker.NotificationTrackerCleanupScheduler$NotificationTrackerCleanupWorker;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class my9 implements s16 {
    public final /* synthetic */ int a;

    public /* synthetic */ my9(int i) {
        this.a = i;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        int i = 0;
        int i2 = 15;
        int i3 = 3;
        jue jueVar = jue.a;
        switch (this.a) {
            case 0:
                int i4 = OneMeApplication.w0;
                nqc nqcVar = nqc.a;
                dce dceVar = (dce) nqcVar.getAccessor().c(dce.class);
                if (dceVar.Z.get() == null) {
                    dceVar.i();
                }
                dceVar.f(true);
                f3d f3dVar = (f3d) nqcVar.getAccessor().c(f3d.class);
                dcc dccVar = (dcc) o2a.a.getAccessor().c(dcc.class);
                grd grdVar = dccVar.o;
                int i5 = zp4.o;
                xs7.E(dccVar.c, null, ru3.a, new mk5(new ck5(new u09(vx3.M(grdVar, mt0.P(10, eq4.SECONDS)), 24), new ccc(dccVar, null), 5), null), 1);
                ((h3d) f3dVar).a(dccVar);
                return jueVar;
            case 1:
                int i6 = OneMeApplication.w0;
                return jueVar;
            case 2:
                int i7 = OneMeApplication.w0;
                h0a h0aVar = (h0a) o2a.a.getAccessor().c(h0a.class);
                i03 i03Var = (i03) h0aVar.b;
                String string = i03Var.g.getString("version.force.update.received", "");
                h0aVar.d.getClass();
                if (!hhd.f(string, "25.7.2")) {
                    i03Var.l("version.force.update.received", null);
                }
                return jueVar;
            case 3:
                int i8 = OneMeApplication.w0;
                ((luf) o2a.a.getAccessor().c(luf.class)).a(new e0d());
                return jueVar;
            case 4:
                int i9 = OneMeApplication.w0;
                oo3 oo3Var = (oo3) o2a.a.getAccessor().c(oo3.class);
                oo3Var.a.d(oo3Var);
                return jueVar;
            case 5:
                int i10 = OneMeApplication.w0;
                rp1 rp1Var = (rp1) o2a.a.getAccessor().c(rp1.class);
                rp1Var.getClass();
                rp1Var.D0.b(new pp1(rp1Var, i3));
                return jueVar;
            case 6:
                int i11 = OneMeApplication.w0;
                o2a o2aVar = o2a.a;
                o2aVar.l().i = new mv4(19, o2aVar.b());
                return jueVar;
            case 7:
                int i12 = OneMeApplication.w0;
                nqc nqcVar2 = nqc.a;
                nqcVar2.g().b();
                nqcVar2.f().e();
                return jueVar;
            case 8:
                int i13 = OneMeApplication.w0;
                ((q0a) o2a.a.getAccessor().c(q0a.class)).getClass();
                return Boolean.FALSE;
            case 9:
                int i14 = OneMeApplication.w0;
                ConcurrentComponent.INSTANCE.getExecutors().b().execute(new eq6(25, new mv4(20, new r7e(new my9(i2)))));
                return jueVar;
            case 10:
                int i15 = OneMeApplication.w0;
                ((xce) o2a.a.getAccessor().c(xce.class)).f();
                return jueVar;
            case 11:
                int i16 = OneMeApplication.w0;
                p7c p7cVar = DailyAnalyticsWorker.x0;
                mtf mtfVar = (mtf) nqc.a.getAccessor().c(mtf.class);
                yma ymaVar = (yma) ((xma) ((xma) new xma(DailyAnalyticsWorker.class, 1L, TimeUnit.DAYS).setConstraints(new if3(1, false, false, false, false, -1L, -1L, o23.w0(new LinkedHashSet())))).addTag("ru.ok.messages.analytics.DailyAnalyticsWorker")).build();
                udd.q("ru.ok.messages.analytics.DailyAnalyticsWorker", "work " + ymaVar.getId() + " try to add ru.ok.messages.analytics.DailyAnalyticsWorker request");
                mtf.e(mtfVar, "ru.ok.messages.analytics.DailyAnalyticsWorker", 2, ymaVar, false, 24);
                return jueVar;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                int i17 = OneMeApplication.w0;
                vp9 vp9Var = (vp9) nqc.a.getAccessor().c(vp9.class);
                vp9Var.getClass();
                udd.q("NotificationTrackerCleanupScheduler", "schedule task");
                TimeUnit timeUnit = TimeUnit.DAYS;
                mtf.e(vp9Var.a, "NotificationTrackerCleanupScheduler", 2, (yma) ((xma) ((xma) new xma(NotificationTrackerCleanupScheduler$NotificationTrackerCleanupWorker.class, 7L, timeUnit).setInitialDelay(7L, timeUnit)).addTag("NotificationTrackerCleanupScheduler")).build(), true, 8);
                return jueVar;
            case 13:
                int i18 = OneMeApplication.w0;
                ((f87) o2a.a.getAccessor().c(f87.class)).a();
                return jueVar;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                int i19 = OneMeApplication.w0;
                if (QrCodeGenerator.b) {
                    QrCodeGenerator.a.getClass();
                    udd.q("QrCodeGenerator", "Native library (qrcode) was successfully loaded");
                }
                return jueVar;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                int i20 = OneMeApplication.w0;
                return (gl7) o2a.a.getAccessor().c(gl7.class);
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                int i21 = OneMeApplication.w0;
                o2a o2aVar2 = o2a.a;
                ez3.e = (eg9) o2aVar2.getAccessor().c(eg9.class);
                RLottie.init((RLottie.Config) o2aVar2.getAccessor().c(RLottie.Config.class));
                WebmConfig.init((WebmConfig.Config) o2aVar2.getAccessor().c(WebmConfig.Config.class));
                return jueVar;
            case LangUtils.HASH_SEED /* 17 */:
                int i22 = OneMeApplication.w0;
                wv4 wv4Var = (wv4) o2a.a.getAccessor().c(wv4.class);
                bv4 bv4Var = (bv4) wv4Var.e.getValue();
                int length = ((Bitmap[]) bv4Var.a.a).length - 1;
                if (length >= 0) {
                    while (true) {
                        bv4Var.g.computeIfAbsent(Integer.valueOf(i), new di(9, new q8(i, 2, bv4Var)));
                        if (i != length) {
                            i++;
                        }
                    }
                }
                return jueVar;
            case 18:
                int i23 = OneMeApplication.w0;
                gj gjVar = (gj) o2a.a.getAccessor().c(gj.class);
                gjVar.k.o1(gjVar, gj.p[0], xs7.E(gjVar.j, null, ru3.b, new ej(gjVar, null), 1));
                return jueVar;
            case 19:
                return new sz9("", "", 2, rz9.e, null, null);
            case 20:
                return fye.c(phc.T1).toString();
            case 21:
                ha4 ha4Var = oi4.a;
                return MainDispatcherLoader.dispatcher;
            case 22:
                return new v3a(999, rhc.s0, Integer.valueOf(phc.y0), "NARNIA");
            case 23:
                t97 t97VarO = ez3.O(3, new opd(16));
                t97 t97VarO2 = ez3.O(3, new opd(17));
                return new f7e((GradientDrawable) t97VarO2.getValue(), (GradientDrawable) t97VarO.getValue(), (GradientDrawable) t97VarO2.getValue(), (GradientDrawable) t97VarO.getValue());
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return new f7e((GradientDrawable) ez3.O(3, new opd(13)).getValue(), (GradientDrawable) ez3.O(3, new opd(12)).getValue(), (GradientDrawable) ez3.O(3, new opd(14)).getValue(), (GradientDrawable) ez3.O(3, new opd(i2)).getValue());
            case 25:
                return new ida(a24.X(3 * dh4.c().getDisplayMetrics().density), dh4.c().getDisplayMetrics().density * 4.0f);
            case 26:
                return new yfe();
            case 27:
                return new LinearInterpolator();
            case 28:
                return new LinearInterpolator();
            default:
                fyb fybVar = new fyb();
                fybVar.a = new ThreadLocal();
                fybVar.b = new ThreadLocal();
                return fybVar;
        }
    }
}
