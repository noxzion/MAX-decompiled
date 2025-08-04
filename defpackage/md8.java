package defpackage;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.media.MediaMetadata;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;

/* loaded from: classes.dex */
public final class md8 extends m18 {
    public static final int q;
    public final nxc e;
    public final cd8 f;
    public final rd8 g;
    public final kd8 h;
    public final fx i;
    public final vc8 j;
    public final an k;
    public final ComponentName l;
    public oza m;
    public volatile long n;
    public h36 o;
    public int p;

    static {
        q = oze.a >= 31 ? 33554432 : 0;
    }

    public md8(cd8 cd8Var, Uri uri, Handler handler) {
        ComponentName componentName;
        ComponentName componentNameP;
        PendingIntent foregroundService;
        this.f = cd8Var;
        Context context = cd8Var.f;
        this.g = rd8.a(context);
        kd8 kd8Var = new kd8();
        kd8Var.X = this;
        kd8Var.a = z78.J;
        kd8Var.b = "";
        kd8Var.o = -9223372036854775807L;
        this.h = kd8Var;
        nxc nxcVar = new nxc(cd8Var);
        this.e = nxcVar;
        this.n = 300000L;
        this.i = new fx(cd8Var.l.getLooper(), nxcVar);
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
        boolean z = true;
        if (listQueryBroadcastReceivers.size() == 1) {
            ActivityInfo activityInfo = listQueryBroadcastReceivers.get(0).activityInfo;
            componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
        } else {
            if (!listQueryBroadcastReceivers.isEmpty()) {
                throw new IllegalStateException("Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found " + listQueryBroadcastReceivers.size());
            }
            componentName = null;
        }
        this.l = componentName;
        if (componentName == null || oze.a < 31) {
            componentNameP = P(context, "androidx.media3.session.MediaLibraryService");
            componentNameP = componentNameP == null ? P(context, "androidx.media3.session.MediaSessionService") : componentNameP;
            if (componentNameP == null || componentNameP.equals(componentName)) {
                z = false;
            }
        } else {
            z = false;
            componentNameP = componentName;
        }
        Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON", uri);
        if (componentNameP == null) {
            an anVar = new an(7, this);
            this.k = anVar;
            IntentFilter intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
            intentFilter.addDataScheme(uri.getScheme());
            if (oze.a < 33) {
                context.registerReceiver(anVar, intentFilter);
            } else {
                context.registerReceiver(anVar, intentFilter, 4);
            }
            intent2.setPackage(context.getPackageName());
            foregroundService = PendingIntent.getBroadcast(context, 0, intent2, q);
            componentNameP = new ComponentName(context, context.getClass());
        } else {
            intent2.setComponent(componentNameP);
            foregroundService = z ? oze.a >= 26 ? PendingIntent.getForegroundService(context, 0, intent2, q) : PendingIntent.getService(context, 0, intent2, q) : PendingIntent.getBroadcast(context, 0, intent2, q);
            this.k = null;
        }
        String strJoin = TextUtils.join(".", new String[]{"androidx.media3.session.id", cd8Var.i});
        int i = oze.a;
        vc8 vc8Var = new vc8(context, strJoin, i < 31 ? componentNameP : null, i < 31 ? foregroundService : null, cd8Var.j.a.getExtras());
        this.j = vc8Var;
        if (i >= 31 && componentName != null) {
            id8.a(vc8Var, componentName);
        }
        PendingIntent pendingIntent = cd8Var.t;
        if (pendingIntent != null) {
            vc8Var.a.a.setSessionActivity(pendingIntent);
        }
        vc8Var.a.c(this, handler);
    }

    public static void J(vc8 vc8Var, a88 a88Var) {
        qc8 qc8Var = vc8Var.a;
        qc8Var.i = a88Var;
        MediaMetadata mediaMetadata = a88Var.b;
        if (mediaMetadata == null) {
            Parcel parcelObtain = Parcel.obtain();
            try {
                a88Var.writeToParcel(parcelObtain, 0);
                parcelObtain.setDataPosition(0);
                MediaMetadata mediaMetadata2 = (MediaMetadata) MediaMetadata.CREATOR.createFromParcel(parcelObtain);
                a88Var.b = mediaMetadata2;
                parcelObtain.recycle();
                mediaMetadata = mediaMetadata2;
            } catch (Throwable th) {
                parcelObtain.recycle();
                throw th;
            }
        }
        qc8Var.a.setMetadata(mediaMetadata);
    }

    public static void K(md8 md8Var, qza qzaVar) {
        md8Var.getClass();
        int i = qzaVar.t1(20) ? 4 : 0;
        if (md8Var.p != i) {
            md8Var.p = i;
            md8Var.j.a.a.setFlags(i | 3);
        }
    }

    public static void L(vc8 vc8Var, ArrayList arrayList) {
        if (arrayList != null) {
            vc8Var.getClass();
            HashSet hashSet = new HashSet();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sc8 sc8Var = (sc8) it.next();
                if (sc8Var == null) {
                    throw new IllegalArgumentException("queue shouldn't have null items");
                }
                long j = sc8Var.b;
                if (hashSet.contains(Long.valueOf(j))) {
                    new IllegalArgumentException("id of each queue item should be unique");
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        qc8 qc8Var = vc8Var.a;
        qc8Var.h = arrayList;
        MediaSession mediaSession = qc8Var.a;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            sc8 sc8Var2 = (sc8) it2.next();
            MediaSession.QueueItem queueItemA = sc8Var2.c;
            if (queueItemA == null) {
                queueItemA = rc8.a(sc8Var2.a.b(), sc8Var2.b);
                sc8Var2.c = queueItemA;
            }
            queueItemA.getClass();
            arrayList2.add(queueItemA);
        }
        mediaSession.setQueue(arrayList2);
    }

    public static l68 M(String str, Uri uri, String str2, Bundle bundle) {
        r58 r58Var = new r58();
        po5 po5Var = ws6.b;
        e8c e8cVar = e8c.X;
        Collections.emptyList();
        e8c e8cVar2 = e8c.X;
        x58 x58Var = new x58();
        d68 d68Var = d68.d;
        if (str == null) {
            str = "";
        }
        String str3 = str;
        it4 it4Var = new it4();
        it4Var.a = uri;
        it4Var.b = str2;
        it4Var.c = bundle;
        return new l68(str3, new v58(r58Var), null, new z58(x58Var), z78.J, new d68(it4Var));
    }

    public static ComponentName P(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            return null;
        }
        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
        return new ComponentName(serviceInfo.packageName, serviceInfo.name);
    }

    @Override // defpackage.m18
    public final void A(int i) {
        N(15, new gd8(this, i, 0), this.j.b(), true);
    }

    @Override // defpackage.m18
    public final void B(int i) {
        N(14, new gd8(this, i, 1), this.j.b(), true);
    }

    @Override // defpackage.m18
    public final void C() {
        boolean zT1 = this.f.s.t1(9);
        vc8 vc8Var = this.j;
        if (zT1) {
            N(9, new dd8(this, 8), vc8Var.b(), true);
        } else {
            N(8, new dd8(this, 9), vc8Var.b(), true);
        }
    }

    @Override // defpackage.m18
    public final void D() {
        boolean zT1 = this.f.s.t1(7);
        vc8 vc8Var = this.j;
        if (zT1) {
            N(7, new dd8(this, 2), vc8Var.b(), true);
        } else {
            N(6, new dd8(this, 3), vc8Var.b(), true);
        }
    }

    @Override // defpackage.m18
    public final void E(long j) {
        if (j < 0) {
            return;
        }
        N(10, new ed8(this, j, 0), this.j.b(), true);
    }

    @Override // defpackage.m18
    public final void F() {
        N(3, new dd8(this, 6), this.j.b(), true);
    }

    public final void N(final int i, final ld8 ld8Var, final pd8 pd8Var, final boolean z) {
        cd8 cd8Var = this.f;
        if (cd8Var.i()) {
            return;
        }
        if (pd8Var != null) {
            oze.W(cd8Var.l, new Runnable() { // from class: hd8
                @Override // java.lang.Runnable
                public final void run() {
                    md8 md8Var = this.a;
                    cd8 cd8Var2 = md8Var.f;
                    if (cd8Var2.i()) {
                        return;
                    }
                    boolean zIsActive = md8Var.j.a.a.isActive();
                    int i2 = i;
                    pd8 pd8Var2 = pd8Var;
                    if (!zIsActive) {
                        StringBuilder sbM = me4.m(i2, "Ignore incoming player command before initialization. command=", ", pid=");
                        sbM.append(pd8Var2.a.b);
                        ez3.j0(sbM.toString());
                        return;
                    }
                    ic8 ic8VarR = md8Var.R(pd8Var2);
                    if (!md8Var.e.N(ic8VarR, i2)) {
                        if (i2 != 1 || cd8Var2.s.u()) {
                            return;
                        }
                        ez3.j0("Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
                        return;
                    }
                    cd8Var2.s(ic8VarR);
                    cd8Var2.e.getClass();
                    try {
                        ld8Var.b(ic8VarR);
                    } catch (RemoteException e) {
                        ez3.k0("Exception in " + ic8VarR, e);
                    }
                    if (z) {
                        new SparseBooleanArray().append(i2, true);
                        cd8Var2.p(ic8VarR);
                    }
                }
            });
            return;
        }
        ez3.v("RemoteUserInfo is null, ignoring command=" + i);
    }

    public final void O(v1d v1dVar, int i, ld8 ld8Var, pd8 pd8Var) {
        if (pd8Var != null) {
            oze.W(this.f.l, new tw0(this, v1dVar, i, pd8Var, ld8Var, 3));
            return;
        }
        StringBuilder sb = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object objValueOf = v1dVar;
        if (v1dVar == null) {
            objValueOf = Integer.valueOf(i);
        }
        sb.append(objValueOf);
        ez3.v(sb.toString());
    }

    public final void Q(l68 l68Var, boolean z) {
        N(31, new qa5(this, l68Var, z, 5), this.j.b(), false);
    }

    public final ic8 R(pd8 pd8Var) {
        ic8 ic8VarX = this.e.x(pd8Var);
        if (ic8VarX == null) {
            ic8VarX = new ic8(pd8Var, 0, 0, this.g.b(pd8Var), new jd8(pd8Var), Bundle.EMPTY);
            gc8 gc8VarL = this.f.l(ic8VarX);
            this.e.l(pd8Var, ic8VarX, gc8VarL.a, gc8VarL.b);
        }
        fx fxVar = this.i;
        long j = this.n;
        fxVar.removeMessages(MultiFileUploader.MSG_TRY_UPLOAD_NEXT, ic8VarX);
        fxVar.sendMessageDelayed(fxVar.obtainMessage(MultiFileUploader.MSG_TRY_UPLOAD_NEXT, ic8VarX), j);
        return ic8VarX;
    }

    public final void S(qza qzaVar) {
        oze.W(this.f.l, new fd8(this, qzaVar, 1));
    }

    @Override // defpackage.m18
    public final void f(c58 c58Var) {
        if (c58Var != null) {
            N(20, new ph0(this, c58Var, -1, 10), this.j.b(), false);
        }
    }

    @Override // defpackage.m18
    public final void g(c58 c58Var, int i) {
        if (c58Var != null) {
            if (i == -1 || i >= 0) {
                N(20, new ph0(this, c58Var, i, 10), this.j.b(), false);
            }
        }
    }

    @Override // defpackage.m18
    public final void h(String str, Bundle bundle, ResultReceiver resultReceiver) {
        oyb.l(str);
        if (TextUtils.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN", str) && resultReceiver != null) {
            resultReceiver.send(0, this.f.j.b());
        } else {
            v1d v1dVar = new v1d(str, Bundle.EMPTY);
            O(v1dVar, 0, new xz(this, v1dVar, bundle, resultReceiver), this.j.b());
        }
    }

    @Override // defpackage.m18
    public final void i(String str, Bundle bundle) {
        v1d v1dVar = new v1d(str, Bundle.EMPTY);
        O(v1dVar, 0, new w48(this, v1dVar, bundle), this.j.b());
    }

    @Override // defpackage.m18
    public final void j() {
        N(12, new dd8(this, 0), this.j.b(), true);
    }

    @Override // defpackage.m18
    public final boolean k(Intent intent) {
        pd8 pd8VarB = this.j.b();
        pd8VarB.getClass();
        return this.f.n(new ic8(pd8VarB, 0, 0, false, null, Bundle.EMPTY), intent);
    }

    @Override // defpackage.m18
    public final void l() {
        N(1, new dd8(this, 11), this.j.b(), true);
    }

    @Override // defpackage.m18
    public final void m() {
        N(1, new dd8(this, 10), this.j.b(), false);
    }

    @Override // defpackage.m18
    public final void n(String str, Bundle bundle) {
        Q(M(str, null, null, bundle), true);
    }

    @Override // defpackage.m18
    public final void o(String str, Bundle bundle) {
        Q(M(null, null, str, bundle), true);
    }

    @Override // defpackage.m18
    public final void p(Uri uri, Bundle bundle) {
        Q(M(null, uri, null, bundle), true);
    }

    @Override // defpackage.m18
    public final void q() {
        N(2, new dd8(this, 5), this.j.b(), true);
    }

    @Override // defpackage.m18
    public final void r(String str, Bundle bundle) {
        Q(M(str, null, null, bundle), false);
    }

    @Override // defpackage.m18
    public final void s(String str, Bundle bundle) {
        Q(M(null, null, str, bundle), false);
    }

    @Override // defpackage.m18
    public final void t(Uri uri, Bundle bundle) {
        Q(M(null, uri, null, bundle), false);
    }

    @Override // defpackage.m18
    public final void u(c58 c58Var) {
        if (c58Var == null) {
            return;
        }
        N(20, new w48(this, 2, c58Var), this.j.b(), true);
    }

    @Override // defpackage.m18
    public final void v() {
        N(11, new dd8(this, 4), this.j.b(), true);
    }

    @Override // defpackage.m18
    public final void w(long j) {
        N(5, new ed8(this, j, 1), this.j.b(), true);
    }

    @Override // defpackage.m18
    public final void x(float f) {
        if (f <= 0.0f) {
            return;
        }
        N(13, new a44(this, f), this.j.b(), true);
    }

    @Override // defpackage.m18
    public final void y(dyb dybVar) {
        z(dybVar);
    }

    @Override // defpackage.m18
    public final void z(dyb dybVar) {
        ayb aybVarQ = qa7.q(dybVar);
        if (aybVarQ != null) {
            O(null, 40010, new dd8(this, aybVarQ), this.j.b());
            return;
        }
        ez3.j0("Ignoring invalid RatingCompat " + dybVar);
    }
}
