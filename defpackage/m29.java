package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Handler;
import android.os.Looper;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;
import one.me.android.OneMeApplication;
import one.me.android.di.ConcurrentComponent;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.messages.settings.MessagesSettingsScreen;
import one.me.notifications.settings.NotificationsSettingsScreen;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.android.services.HeartbeatScheduler$TaskHeartbeatWorker;
import ru.ok.tamtam.nano.Protos;
import ru.ok.tamtam.nano.b;

/* loaded from: classes2.dex */
public final /* synthetic */ class m29 implements s16 {
    public final /* synthetic */ int a;

    public /* synthetic */ m29(int i) {
        this.a = i;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        int i = 9;
        int i2 = 0;
        z = false;
        boolean z = false;
        int i3 = 3;
        int i4 = 2;
        int i5 = 1;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = MessagesSettingsScreen.Y;
                return new o29((ip) i29.a.getAccessor().c(ip.class));
            case 1:
                Paint paint = new Paint();
                paint.setColor(-13908412);
                paint.setAntiAlias(true);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                return paint;
            case 2:
                return new r94(kg9.c, 1);
            case 3:
                return new r94(kg9.c, 2);
            case 4:
                k77[] k77VarArr2 = NotificationsSettingsScreen.z0;
                return mnc.SETTINGS_NOTIFICATIONS;
            case 5:
                k77[] k77VarArr3 = NotificationsSettingsScreen.z0;
                return new cr9();
            case 6:
                k77[] k77VarArr4 = NotificationsSettingsScreen.z0;
                return new xf0(mq9.a.getAccessor().d(eq9.class), true, null, 46);
            case 7:
                int i6 = OneMeApplication.w0;
                kdf kdfVar = (kdf) y0f.a.getAccessor().c(kdf.class);
                kdfVar.getClass();
                udd.q("kdf", "registerSelf");
                kdfVar.j.a.add(kdfVar);
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    k4b.w0.Y.a(kdfVar.m);
                } else {
                    new Handler(Looper.getMainLooper()).post(new idf(kdfVar, i2));
                }
                return jue.a;
            case 8:
                int i7 = OneMeApplication.w0;
                ((vqc) i2b.a.getAccessor().c(vqc.class)).h.add((yae) nqc.a.getAccessor().c(yae.class));
                return jue.a;
            case 9:
                int i8 = OneMeApplication.w0;
                byte[] bArr = b.a;
                xy6.d = new kk9();
                return jue.a;
            case 10:
                int i9 = OneMeApplication.w0;
                ((c5) z4.a.getAccessor().d(c5.class).getValue()).b();
                return jue.a;
            case 11:
                int i10 = OneMeApplication.w0;
                xs7.E(n1g.a(((n3a) nqc.a.s()).b().plus(lp.a())), null, null, new uy9(2, null), 3);
                return jue.a;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                int i11 = OneMeApplication.w0;
                ConcurrentComponent.INSTANCE.getExecutors().b().execute(new lc(i));
                return jue.a;
            case 13:
                int i12 = OneMeApplication.w0;
                q15 q15Var = y93.a;
                xs7.B = mk9.c;
                xs7.C = dr9.b;
                xs7.D = smc.b;
                return jue.a;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                int i13 = OneMeApplication.w0;
                op opVar = op.a;
                fb6 fb6Var = (fb6) ((ezd) y0f.a.getAccessor().c(ezd.class));
                opVar.b("services_name", fb6Var.f);
                int i14 = fb6Var.d;
                Context context = fb6Var.a;
                if (i14 == -1) {
                    fb6Var.d = ma6.d.b(context, na6.a);
                }
                opVar.b("services_status", String.valueOf(fb6Var.d));
                if (fb6Var.e == -1) {
                    Object obj = ma6.c;
                    int i15 = xa6.e;
                    try {
                        i2 = context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                    fb6Var.e = i2;
                }
                opVar.b("services_version", String.valueOf(fb6Var.e));
                return jue.a;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                int i16 = OneMeApplication.w0;
                i6a i6aVar = (i6a) o2a.a.getAccessor().c(i6a.class);
                i6aVar.d(tn7.Y, i6aVar.getClass().getName(), "oneMeLogger init", null);
                return jue.a;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                int i17 = OneMeApplication.w0;
                return new su5();
            case LangUtils.HASH_SEED /* 17 */:
                int i18 = OneMeApplication.w0;
                return (ka3) o2a.a.getAccessor().c(ka3.class);
            case 18:
                int i19 = OneMeApplication.w0;
                fn6 fn6Var = udd.e;
                if (fn6Var != null && fn6Var.c()) {
                    fn6Var.d(tn7.X, "Concurrency", wn6.h(((Number) y93.b.getValue()).intValue(), "ioPoolSize="), null);
                }
                return jue.a;
            case 19:
                int i20 = OneMeApplication.w0;
                ((zs8) nqc.a.getAccessor().c(zs8.class)).a();
                return jue.a;
            case 20:
                int i21 = OneMeApplication.w0;
                gm4 gm4Var = (gm4) nqc.a.getAccessor().c(gm4.class);
                if (gm4Var.e.compareAndSet(false, true)) {
                    gm4Var.a.b(new oc4(i4, gm4Var));
                }
                return jue.a;
            case 21:
                int i22 = OneMeApplication.w0;
                nqc nqcVar = nqc.a;
                voa voaVar = (voa) ((noa) nqcVar.getAccessor().c(noa.class));
                voaVar.Z.add((xoa) nqcVar.getAccessor().c(xoa.class));
                di3 di3VarG = nqcVar.g();
                CopyOnWriteArraySet copyOnWriteArraySet = voaVar.Z;
                copyOnWriteArraySet.add(di3VarG);
                copyOnWriteArraySet.add((nae) nqcVar.getAccessor().c(nae.class));
                return jue.a;
            case 22:
                int i23 = OneMeApplication.w0;
                nqc nqcVar2 = nqc.a;
                if (nqcVar2.d().d() && !nqcVar2.d().e()) {
                    z = true;
                }
                b9e b9eVar = (b9e) y0f.a.getAccessor().c(b9e.class);
                xs7.E(b9eVar.Z, null, null, new a9e(b9eVar, z, null), 3);
                return jue.a;
            case 23:
                int i24 = OneMeApplication.w0;
                return jue.a;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                int i25 = OneMeApplication.w0;
                return jue.a;
            case 25:
                int i26 = OneMeApplication.w0;
                lb1 lb1Var = (lb1) o2a.a.getAccessor().c(lb1.class);
                pn1 pn1Var = lb1Var.d;
                if (pn1Var == null || pn1Var.h()) {
                    nx7 nx7Var = new nx7(new jx7(((nb1) lb1Var.a.getValue()).a.n().h(s59.a), i4, gk9.c), hk9.c, 1);
                    List listEmptyList = Collections.emptyList();
                    Objects.requireNonNull(listEmptyList, "defaultItem is null");
                    mhd mhdVar = new mhd(new au9(new lx7(new o73(nx7Var, i4, listEmptyList).m((qmc) lb1Var.b.getValue()), new dd9(i3), i3), new ak0(i), i3).w(new yz(5)).i((qmc) lb1Var.c.getValue()), new ak0(10), i5);
                    ak0 ak0Var = new ak0(11);
                    pn1 pn1Var2 = new pn1(new rgc(16, lb1Var), 2, z3d.k);
                    Objects.requireNonNull(pn1Var2, "observer is null");
                    try {
                        mhdVar.k(new ohd(i5, ak0Var, pn1Var2));
                        lb1Var.d = pn1Var2;
                    } catch (NullPointerException e) {
                        throw e;
                    } catch (Throwable th) {
                        ek8.a0(th);
                        NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
                        nullPointerException.initCause(th);
                        throw nullPointerException;
                    }
                }
                return jue.a;
            case 26:
                int i27 = OneMeApplication.w0;
                return jue.a;
            case 27:
                int i28 = OneMeApplication.w0;
                vl vlVar = (vl) o2a.a.getAccessor().c(vl.class);
                vlVar.getClass();
                wce.b0 = vlVar;
                udd.q("vl", "onCreate finish");
                y0f.a.b().getClass();
                m4b.a = 1;
                cqc.Y = new tzc();
                uzc.a.add(new ny9());
                return jue.a;
            case 28:
                int i29 = OneMeApplication.w0;
                o2a o2aVar = o2a.a;
                ue0 ue0Var = (ue0) o2aVar.getAccessor().c(ue0.class);
                ck5 ck5VarB = ue0Var.c.b();
                int i30 = zp4.o;
                ez3.N(new ck5(new bc(new uv(new ck5(vx3.M(ck5VarB, mt0.P(1, eq4.SECONDS)), new se0(2, null)), i3), 2, ue0Var), new te0(ue0Var, null), 5), ue0Var.o);
                ((ydd) o2aVar.getAccessor().c(ydd.class)).d();
                return jue.a;
            default:
                int i31 = OneMeApplication.w0;
                of6 of6Var = (of6) nqc.a.getAccessor().c(of6.class);
                of6Var.getClass();
                yma ymaVar = (yma) ((xma) new xma(HeartbeatScheduler$TaskHeartbeatWorker.class, 15L, TimeUnit.MINUTES).addTag("HEART_BEAT")).build();
                udd.p("of6", "work %s try to add %s request", ymaVar.getId(), "HEART_BEAT");
                mtf.e(of6Var.a, "HEART_BEAT", 2, ymaVar, true, 8);
                return jue.a;
        }
    }
}
