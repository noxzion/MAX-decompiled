package one.me.calls.impl.service;

import android.app.Application;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import defpackage.aq1;
import defpackage.b65;
import defpackage.bq1;
import defpackage.bw4;
import defpackage.cj1;
import defpackage.cq1;
import defpackage.d1f;
import defpackage.di1;
import defpackage.dj1;
import defpackage.ej1;
import defpackage.ep1;
import defpackage.ete;
import defpackage.fj1;
import defpackage.g91;
import defpackage.h91;
import defpackage.hhd;
import defpackage.k11;
import defpackage.n11;
import defpackage.n30;
import defpackage.nnc;
import defpackage.o54;
import defpackage.o7a;
import defpackage.o8;
import defpackage.pz4;
import defpackage.qna;
import defpackage.r7e;
import defpackage.so1;
import defpackage.t97;
import defpackage.u3d;
import defpackage.u55;
import defpackage.udd;
import defpackage.un9;
import defpackage.v55;
import defpackage.w55;
import defpackage.x11;
import defpackage.xs7;
import defpackage.z3d;
import defpackage.zn9;
import defpackage.zw3;
import kotlin.Metadata;
import one.me.android.calls.CallNotifierBroadcastReceiver;
import one.me.android.calls.CallNotifierFixActivity;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lone/me/calls/impl/service/CallServiceImpl;", "Landroid/app/Service;", "<init>", "()V", "cj1", "dj1", "calls-impl_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class CallServiceImpl extends Service {
    public static final dj1 w0 = new dj1();
    public static Handler x0;
    public static final u3d y0;
    public MediaSession Z;
    public final r7e a = new r7e(new di1(1));
    public final r7e b = new r7e(new di1(2));
    public final r7e c = new r7e(new di1(3));
    public final r7e o = new r7e(new di1(4));
    public final r7e X = new r7e(new di1(5));
    public final r7e Y = new r7e(new di1(6));

    static {
        u3d u3dVar = new u3d();
        u3dVar.add(-1);
        u3dVar.add(2);
        u3dVar.add(32);
        if (Build.VERSION.SDK_INT >= 30) {
            u3dVar.add(128);
            u3dVar.add(64);
        }
        y0 = z3d.h(u3dVar);
    }

    public final cq1 a() {
        return (cq1) this.a.getValue();
    }

    public final void b(int i, Notification notification, boolean z, boolean z2) {
        int i2;
        r7e r7eVar = this.X;
        try {
            if (Build.VERSION.SDK_INT < 34) {
                i2 = -1;
            } else {
                i2 = ((qna) r7eVar.getValue()).b(qna.h) ? 130 : 2;
                if (((qna) r7eVar.getValue()).b(qna.l)) {
                    i2 |= 64;
                }
                if (((nnc) this.o.getValue()).c() || z2) {
                    i2 |= 32;
                }
            }
            udd.q("CallServiceTag", "CallService start foreground with particular types: ".concat(dj1.a(i2)));
            a().a();
            startForeground(i, notification, i2);
            udd.q("CallServiceTag", "CallService crosscheck types: ".concat(dj1.a(getForegroundServiceType())));
        } catch (Throwable th) {
            udd.s("CallServiceTag", "CallService can't start foreground service due to " + th.getMessage() + ". Try to start with simple permissions.", th);
            try {
                startForeground(i, notification, Build.VERSION.SDK_INT < 34 ? -1 : 2);
                udd.q("CallServiceTag", "CallService started with types: ".concat(dj1.a(getForegroundServiceType())));
            } catch (Exception unused) {
                udd.s("CallServiceTag", "CallService can't start foreground service. Try show usual notification isIncoming=" + z + ".", th);
                if (z) {
                    cq1 cq1VarA = a();
                    cq1VarA.getClass();
                    udd.q("CallsNotification", "showNotification id=" + i + " notification");
                    cq1VarA.e().a(null, i, notification);
                }
            }
        }
    }

    public final void c(zw3 zw3Var, k11 k11Var, boolean z) {
        PendingIntent broadcast;
        boolean z2;
        PendingIntent broadcast2;
        PendingIntent broadcast3;
        boolean zF = hhd.f(k11Var, k11.g);
        boolean z3 = zw3Var.g;
        ete eteVar = zw3Var.a;
        if (zF) {
            udd.q("CallServiceTag", "CallService show default push due to chat info is empty.");
            b(239, a().c(this, k11Var, eteVar != null ? eteVar.P() : false, z3), true, z);
            return;
        }
        bw4 bw4Var = bw4.a;
        if (!z3 || zw3Var.f) {
            udd.q("CallServiceTag", "CallService show active notification.");
            cq1 cq1VarA = a();
            CharSequence charSequence = k11Var.b;
            String string = charSequence != null ? charSequence.toString() : null;
            cq1VarA.getClass();
            udd.q("CallsNotification", "showActiveCallNotification");
            ((o7a) cq1VarA.d.getValue()).m();
            if (string == null) {
                string = (String) cq1VarA.f.getValue();
            }
            Bitmap bitmap = (Bitmap) xs7.M(bw4Var, new aq1(cq1VarA, k11Var.c, null));
            ((o54) cq1VarA.c.getValue()).getClass();
            un9 un9Var = new un9(this, "ru.oneme.app.new.activeCalls");
            un9Var.k = -1;
            un9Var.v = "call";
            un9Var.F.icon = ((Number) cq1VarA.j.getValue()).intValue();
            t97 t97Var = cq1VarA.i;
            un9Var.f = un9.c((String) t97Var.getValue());
            un9Var.e = un9.c(string);
            h91 h91VarD = cq1VarA.d();
            un9Var.g = h91VarD.a(h91VarD.c(), new o8(20));
            un9Var.i(2, true);
            h91 h91VarD2 = cq1VarA.d();
            un9Var.h = h91VarD2.a(h91VarD2.c(), new o8(20));
            un9Var.i(128, false);
            Application applicationC = cq1VarA.d().c();
            if (d1f.a >= 31) {
                Intent intent = new Intent(applicationC, (Class<?>) CallNotifierFixActivity.class);
                intent.setAction("action-finished-call");
                broadcast = PendingIntent.getActivity(applicationC, 0, intent, 201326592);
            } else {
                Intent intent2 = new Intent(applicationC, (Class<?>) CallNotifierBroadcastReceiver.class);
                intent2.setAction("action-finished-call");
                broadcast = PendingIntent.getBroadcast(applicationC, 0, intent2, 201326592);
            }
            PendingIntent pendingIntent = broadcast;
            if (pendingIntent != null) {
                un9Var.q(new zn9(2, cq1.b(string, (String) t97Var.getValue(), bitmap), pendingIntent, null, null));
            }
            b(239, un9Var.b(), false, z);
            return;
        }
        udd.q("CallServiceTag", "CallService show incoming notification.");
        cq1 cq1VarA2 = a();
        boolean zP = eteVar != null ? eteVar.P() : false;
        cq1VarA2.getClass();
        udd.q("CallsNotification", "showIncomingCallNotification");
        CharSequence charSequence2 = k11Var.b;
        if (charSequence2 == null) {
            charSequence2 = (String) cq1VarA2.f.getValue();
        }
        Bitmap bitmap2 = (Bitmap) xs7.M(bw4Var, new bq1(cq1VarA2, k11Var, null));
        ((o54) cq1VarA2.c.getValue()).getClass();
        un9 un9Var2 = new un9(this, "ru.oneme.app.new.incomingCalls.");
        un9Var2.F.icon = zP ? ((Number) cq1VarA2.k.getValue()).intValue() : ((Number) cq1VarA2.j.getValue()).intValue();
        un9Var2.e = un9.c(charSequence2);
        t97 t97Var2 = cq1VarA2.g;
        t97 t97Var3 = cq1VarA2.h;
        un9Var2.f = un9.c(zP ? (String) t97Var3.getValue() : (String) t97Var2.getValue());
        un9Var2.k = 2;
        un9Var2.i(2, true);
        un9Var2.i(16, true);
        Application applicationC2 = cq1VarA2.d().c();
        int i = d1f.a;
        if (i >= 31) {
            Intent intent3 = new Intent(applicationC2, (Class<?>) CallNotifierFixActivity.class);
            h91.b(intent3, k11Var, zP);
            z2 = false;
            broadcast2 = PendingIntent.getActivity(applicationC2, 0, intent3, 201326592);
        } else {
            z2 = false;
            Intent intent4 = new Intent(applicationC2, (Class<?>) CallNotifierBroadcastReceiver.class);
            h91.b(intent4, k11Var, zP);
            broadcast2 = PendingIntent.getBroadcast(applicationC2, 0, intent4, 201326592);
        }
        un9Var2.h = broadcast2;
        un9Var2.i(128, true);
        un9Var2.l = z2;
        un9Var2.v = "call";
        h91 h91VarD3 = cq1VarA2.d();
        PendingIntent pendingIntentA = h91VarD3.a(h91VarD3.c(), new g91(h91VarD3, k11Var, zP));
        if (pendingIntentA != null) {
            Application applicationC3 = cq1VarA2.d().c();
            if (i >= 31) {
                Intent intent5 = new Intent(applicationC3, (Class<?>) CallNotifierFixActivity.class);
                intent5.setAction("action-decline-call");
                broadcast3 = PendingIntent.getActivity(applicationC3, 0, intent5, 201326592);
            } else {
                Intent intent6 = new Intent(applicationC3, (Class<?>) CallNotifierBroadcastReceiver.class);
                intent6.setAction("action-decline-call");
                broadcast3 = PendingIntent.getBroadcast(applicationC3, 0, intent6, 201326592);
            }
            PendingIntent pendingIntent2 = broadcast3;
            if (pendingIntent2 != null) {
                un9Var2.q(new zn9(1, cq1.b(charSequence2, zP ? (String) t97Var3.getValue() : (String) t97Var2.getValue(), bitmap2), null, pendingIntent2, pendingIntentA));
            }
        }
        b(240, un9Var2.b(), true, z);
    }

    @Override // android.app.Service
    public final /* bridge */ /* synthetic */ IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        udd.q("CallServiceTag", "CallService onCreate");
        zw3 zw3Var = (zw3) ((ep1) ((so1) this.b.getValue())).I.getValue();
        k11 k11Var = (k11) ((x11) ((n11) this.c.getValue())).k.getValue();
        cq1 cq1VarA = a();
        ete eteVar = zw3Var.a;
        b(239, cq1VarA.c(this, k11Var, eteVar != null ? eteVar.P() : false, zw3Var.g), true, false);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        udd.q("CallServiceTag", "service call onDestroy");
        a().a();
        MediaSession mediaSession = this.Z;
        if (mediaSession != null) {
            mediaSession.release();
            udd.q("CallServiceTag", "media session stop");
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        udd.q("CallServiceTag", "CallService onStartCommand");
        r7e r7eVar = this.b;
        zw3 zw3Var = (zw3) ((ep1) ((so1) r7eVar.getValue())).I.getValue();
        k11 k11Var = (k11) ((x11) ((n11) this.c.getValue())).k.getValue();
        if (!zw3Var.g || ((ep1) ((so1) r7eVar.getValue())).q()) {
            MediaSession mediaSession = this.Z;
            if (mediaSession != null) {
                mediaSession.release();
                udd.q("CallServiceTag", "media session stop");
            }
        } else if (this.Z == null) {
            fj1 fj1Var = new fj1(this);
            MediaSession mediaSession2 = new MediaSession(this, "CallServiceTag");
            mediaSession2.setFlags(3);
            mediaSession2.setPlaybackState(new PlaybackState.Builder().setState(3, 0L, 0.0f).build());
            mediaSession2.setPlaybackToRemote(fj1Var);
            mediaSession2.setCallback(new ej1());
            mediaSession2.setActive(true);
            this.Z = mediaSession2;
            udd.q("CallServiceTag", "media session started");
        }
        if (intent != null) {
            pz4 pz4Var = cj1.Y;
            if (pz4Var.get(intent.getIntExtra("ACTION", 0)) != cj1.b) {
                if (pz4Var.get(intent.getIntExtra("ACTION", 0)) == cj1.a) {
                    udd.q("CallServiceTag", "CallService start.");
                    return 2;
                }
                b65 b65Var = zw3Var.j;
                if ((b65Var instanceof v55) || (b65Var instanceof u55) || (b65Var instanceof w55)) {
                    udd.q("CallServiceTag", "CallService finished due to call is failed or finished.");
                    dj1.c().postDelayed(new n30(i2, 3, this), 500L);
                    return 2;
                }
                if (pz4Var.get(intent.getIntExtra("ACTION", 0)) == cj1.c) {
                    udd.q("CallServiceTag", "CallService restart.");
                    c(zw3Var, k11Var, false);
                    return 2;
                }
                if (pz4Var.get(intent.getIntExtra("ACTION", 0)) != cj1.o) {
                    udd.q("CallServiceTag", "CallService simple start, no action.");
                    return 2;
                }
                udd.q("CallServiceTag", "CallService restart for screen sharing.");
                c(zw3Var, k11Var, true);
                return 2;
            }
        }
        udd.q("CallServiceTag", "CallService finished.");
        dj1.c().postDelayed(new n30(-1, 3, this), 500L);
        return 2;
    }
}
