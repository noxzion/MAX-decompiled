package defpackage;

import android.app.ActivityManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.work.WorkRequest;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class qa6 implements Handler.Callback {
    public static final Status D0 = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status E0 = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object F0 = new Object();
    public static qa6 G0;
    public final bs A0;
    public final z59 B0;
    public volatile boolean C0;
    public final Context X;
    public final ma6 Y;
    public final s5c Z;
    public long a;
    public boolean b;
    public ree c;
    public l0g o;
    public final AtomicInteger w0;
    public final AtomicInteger x0;
    public final ConcurrentHashMap y0;
    public final bs z0;

    public qa6(Context context, Looper looper) {
        ma6 ma6Var = ma6.d;
        this.a = WorkRequest.MIN_BACKOFF_MILLIS;
        this.b = false;
        this.w0 = new AtomicInteger(1);
        this.x0 = new AtomicInteger(0);
        this.y0 = new ConcurrentHashMap(5, 0.75f, 1);
        this.z0 = new bs(0);
        this.A0 = new bs(0);
        this.C0 = true;
        this.X = context;
        z59 z59Var = new z59(looper, this, 2);
        Looper.getMainLooper();
        this.B0 = z59Var;
        this.Y = ma6Var;
        this.Z = new s5c(12);
        PackageManager packageManager = context.getPackageManager();
        if (oyb.f == null) {
            oyb.f = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (oyb.f.booleanValue()) {
            this.C0 = false;
        }
        z59Var.sendMessage(z59Var.obtainMessage(6));
    }

    public static Status c(zk zkVar, nd3 nd3Var) {
        return new Status(17, me4.j("API: ", (String) zkVar.b.c, " is not available on this device. Connection failed with: ", String.valueOf(nd3Var)), nd3Var.c, nd3Var);
    }

    public static qa6 f(Context context) {
        qa6 qa6Var;
        HandlerThread handlerThread;
        synchronized (F0) {
            if (G0 == null) {
                synchronized (c6g.h) {
                    try {
                        handlerThread = c6g.j;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            c6g.j = handlerThread2;
                            handlerThread2.start();
                            handlerThread = c6g.j;
                        }
                    } finally {
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = ma6.c;
                G0 = new qa6(applicationContext, looper);
            }
            qa6Var = G0;
        }
        return qa6Var;
    }

    public final boolean a() {
        if (this.b) {
            return false;
        }
        ofc ofcVar = (ofc) nfc.o().b;
        if (ofcVar != null && !ofcVar.b) {
            return false;
        }
        int i = ((SparseIntArray) this.Z.b).get(203400000, -1);
        return i == -1 || i == 0;
    }

    public final boolean b(nd3 nd3Var, int i) {
        boolean zBooleanValue;
        PendingIntent activity;
        Boolean bool;
        ma6 ma6Var = this.Y;
        Context context = this.X;
        ma6Var.getClass();
        synchronized (xy6.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = xy6.a;
            if (context2 == null || (bool = xy6.b) == null || context2 != applicationContext) {
                xy6.b = null;
                boolean zIsInstantApp = applicationContext.getPackageManager().isInstantApp();
                xy6.b = Boolean.valueOf(zIsInstantApp);
                xy6.a = applicationContext;
                zBooleanValue = zIsInstantApp;
            } else {
                zBooleanValue = bool.booleanValue();
            }
        }
        if (zBooleanValue) {
            return false;
        }
        int i2 = nd3Var.b;
        if (i2 == 0 || (activity = nd3Var.c) == null) {
            Intent intentA = ma6Var.a(i2, context, null);
            activity = intentA != null ? PendingIntent.getActivity(context, 0, intentA, 201326592) : null;
        }
        if (activity == null) {
            return false;
        }
        int i3 = nd3Var.b;
        int i4 = GoogleApiActivity.b;
        Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
        intent.putExtra("pending_intent", activity);
        intent.putExtra("failing_client_id", i);
        intent.putExtra("notify_manager", true);
        ma6Var.f(context, i3, PendingIntent.getActivity(context, 0, intent, n0g.a | 134217728));
        return true;
    }

    public final dzf d(la6 la6Var) {
        ConcurrentHashMap concurrentHashMap = this.y0;
        zk zkVar = la6Var.X;
        dzf dzfVar = (dzf) concurrentHashMap.get(zkVar);
        if (dzfVar == null) {
            dzfVar = new dzf(this, la6Var);
            concurrentHashMap.put(zkVar, dzfVar);
        }
        if (dzfVar.d.j()) {
            this.A0.add(zkVar);
        }
        dzfVar.j();
        return dzfVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(defpackage.vde r7, int r8, defpackage.la6 r9) {
        /*
            r6 = this;
            if (r8 == 0) goto L7a
            zk r9 = r9.X
            boolean r0 = r6.a()
            if (r0 != 0) goto Lb
            goto L47
        Lb:
            nfc r0 = defpackage.nfc.o()
            java.lang.Object r0 = r0.b
            ofc r0 = (defpackage.ofc) r0
            r1 = 1
            if (r0 == 0) goto L49
            boolean r2 = r0.b
            if (r2 == 0) goto L47
            java.util.concurrent.ConcurrentHashMap r2 = r6.y0
            java.lang.Object r2 = r2.get(r9)
            dzf r2 = (defpackage.dzf) r2
            if (r2 == 0) goto L44
            ok r3 = r2.d
            boolean r4 = r3 instanceof com.google.android.gms.common.internal.a
            if (r4 == 0) goto L47
            com.google.android.gms.common.internal.a r3 = (com.google.android.gms.common.internal.a) r3
            p4g r4 = r3.J0
            if (r4 == 0) goto L44
            boolean r4 = r3.c()
            if (r4 != 0) goto L44
            ud3 r0 = defpackage.a62.b(r2, r3, r8)
            if (r0 == 0) goto L47
            int r3 = r2.n
            int r3 = r3 + r1
            r2.n = r3
            boolean r1 = r0.c
            goto L49
        L44:
            boolean r1 = r0.c
            goto L49
        L47:
            r8 = 0
            goto L69
        L49:
            a62 r0 = new a62
            r2 = 0
            if (r1 == 0) goto L54
            long r4 = java.lang.System.currentTimeMillis()
            goto L55
        L54:
            r4 = r2
        L55:
            if (r1 == 0) goto L5b
            long r2 = android.os.SystemClock.elapsedRealtime()
        L5b:
            r0.<init>()
            r0.o = r6
            r0.a = r8
            r0.X = r9
            r0.b = r4
            r0.c = r2
            r8 = r0
        L69:
            if (r8 == 0) goto L7a
            n6g r7 = r7.a
            z59 r6 = r6.B0
            r6.getClass()
            ul0 r9 = new ul0
            r9.<init>(r6)
            r7.b(r9, r8)
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qa6.e(vde, int, la6):void");
    }

    public final void g(nd3 nd3Var, int i) {
        if (b(nd3Var, i)) {
            return;
        }
        z59 z59Var = this.B0;
        z59Var.sendMessage(z59Var.obtainMessage(5, i, 0, nd3Var));
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        dzf dzfVar;
        ib5[] ib5VarArrG;
        int i = message.what;
        z59 z59Var = this.B0;
        ConcurrentHashMap concurrentHashMap = this.y0;
        switch (i) {
            case 1:
                this.a = true == ((Boolean) message.obj).booleanValue() ? WorkRequest.MIN_BACKOFF_MILLIS : 300000L;
                z59Var.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    z59Var.sendMessageDelayed(z59Var.obtainMessage(12, (zk) it.next()), this.a);
                }
                return true;
            case 2:
                hr1.r(message.obj);
                throw null;
            case 3:
                for (dzf dzfVar2 : concurrentHashMap.values()) {
                    a24.j(dzfVar2.o.B0);
                    dzfVar2.m = null;
                    dzfVar2.j();
                }
                return true;
            case 4:
            case 8:
            case 13:
                ozf ozfVar = (ozf) message.obj;
                dzf dzfVarD = (dzf) concurrentHashMap.get(ozfVar.c.X);
                if (dzfVarD == null) {
                    dzfVarD = d(ozfVar.c);
                }
                boolean zJ = dzfVarD.d.j();
                j0g j0gVar = ozfVar.a;
                if (!zJ || this.x0.get() == ozfVar.b) {
                    dzfVarD.l(j0gVar);
                } else {
                    j0gVar.a(D0);
                    dzfVarD.o();
                }
                return true;
            case 5:
                int i2 = message.arg1;
                nd3 nd3Var = (nd3) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        dzfVar = (dzf) it2.next();
                        if (dzfVar.i == i2) {
                        }
                    } else {
                        dzfVar = null;
                    }
                }
                if (dzfVar != null) {
                    int i3 = nd3Var.b;
                    if (i3 == 13) {
                        this.Y.getClass();
                        int i4 = xa6.e;
                        StringBuilder sbM = hr1.m("Error resolution was canceled by the user, original error message: ", nd3.b(i3), ": ");
                        sbM.append(nd3Var.o);
                        dzfVar.b(new Status(17, sbM.toString(), null, null));
                    } else {
                        dzfVar.b(c(dzfVar.e, nd3Var));
                    }
                } else {
                    Log.wtf("GoogleApiManager", rf0.f(i2, "Could not find API instance ", " while trying to fail enqueued calls."), new Exception());
                }
                return true;
            case 6:
                Context context = this.X;
                if (context.getApplicationContext() instanceof Application) {
                    rd0.a((Application) context.getApplicationContext());
                    rd0 rd0Var = rd0.X;
                    czf czfVar = new czf(this);
                    rd0Var.getClass();
                    synchronized (rd0Var) {
                        rd0Var.c.add(czfVar);
                    }
                    AtomicBoolean atomicBoolean = rd0Var.b;
                    boolean z = atomicBoolean.get();
                    AtomicBoolean atomicBoolean2 = rd0Var.a;
                    if (!z) {
                        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                        ActivityManager.getMyMemoryState(runningAppProcessInfo);
                        if (!atomicBoolean.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                            atomicBoolean2.set(true);
                        }
                    }
                    if (!atomicBoolean2.get()) {
                        this.a = 300000L;
                    }
                }
                return true;
            case 7:
                d((la6) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    dzf dzfVar3 = (dzf) concurrentHashMap.get(message.obj);
                    a24.j(dzfVar3.o.B0);
                    if (dzfVar3.k) {
                        dzfVar3.j();
                    }
                }
                return true;
            case 10:
                bs bsVar = this.A0;
                bsVar.getClass();
                ur urVar = new ur(bsVar);
                while (urVar.hasNext()) {
                    dzf dzfVar4 = (dzf) concurrentHashMap.remove((zk) urVar.next());
                    if (dzfVar4 != null) {
                        dzfVar4.o();
                    }
                }
                bsVar.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    dzf dzfVar5 = (dzf) concurrentHashMap.get(message.obj);
                    qa6 qa6Var = dzfVar5.o;
                    a24.j(qa6Var.B0);
                    boolean z2 = dzfVar5.k;
                    if (z2) {
                        if (z2) {
                            qa6 qa6Var2 = dzfVar5.o;
                            z59 z59Var2 = qa6Var2.B0;
                            zk zkVar = dzfVar5.e;
                            z59Var2.removeMessages(11, zkVar);
                            qa6Var2.B0.removeMessages(9, zkVar);
                            dzfVar5.k = false;
                        }
                        dzfVar5.b(qa6Var.Y.b(qa6Var.X, na6.a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        dzfVar5.d.b("Timing out connection while resuming.");
                    }
                }
                return true;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                if (concurrentHashMap.containsKey(message.obj)) {
                    dzf dzfVar6 = (dzf) concurrentHashMap.get(message.obj);
                    a24.j(dzfVar6.o.B0);
                    ok okVar = dzfVar6.d;
                    if (okVar.isConnected() && dzfVar6.h.isEmpty()) {
                        d4b d4bVar = dzfVar6.f;
                        if (((Map) d4bVar.b).isEmpty() && ((Map) d4bVar.c).isEmpty()) {
                            okVar.b("Timing out service connection.");
                        } else {
                            dzfVar6.g();
                        }
                    }
                }
                return true;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                hr1.r(message.obj);
                throw null;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                ezf ezfVar = (ezf) message.obj;
                if (concurrentHashMap.containsKey(ezfVar.a)) {
                    dzf dzfVar7 = (dzf) concurrentHashMap.get(ezfVar.a);
                    if (dzfVar7.l.contains(ezfVar) && !dzfVar7.k) {
                        if (dzfVar7.d.isConnected()) {
                            dzfVar7.d();
                        } else {
                            dzfVar7.j();
                        }
                    }
                }
                return true;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                ezf ezfVar2 = (ezf) message.obj;
                if (concurrentHashMap.containsKey(ezfVar2.a)) {
                    dzf dzfVar8 = (dzf) concurrentHashMap.get(ezfVar2.a);
                    if (dzfVar8.l.remove(ezfVar2)) {
                        qa6 qa6Var3 = dzfVar8.o;
                        qa6Var3.B0.removeMessages(15, ezfVar2);
                        qa6Var3.B0.removeMessages(16, ezfVar2);
                        LinkedList linkedList = dzfVar8.c;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        Iterator it3 = linkedList.iterator();
                        while (true) {
                            boolean zHasNext = it3.hasNext();
                            ib5 ib5Var = ezfVar2.b;
                            if (zHasNext) {
                                j0g j0gVar2 = (j0g) it3.next();
                                if ((j0gVar2 instanceof hzf) && (ib5VarArrG = ((hzf) j0gVar2).g(dzfVar8)) != null) {
                                    int length = ib5VarArrG.length;
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 >= length) {
                                            break;
                                        }
                                        if (!x87.F(ib5VarArrG[i5], ib5Var)) {
                                            i5++;
                                        } else if (i5 >= 0) {
                                            arrayList.add(j0gVar2);
                                        }
                                    }
                                }
                            } else {
                                int size = arrayList.size();
                                for (int i6 = 0; i6 < size; i6++) {
                                    j0g j0gVar3 = (j0g) arrayList.get(i6);
                                    linkedList.remove(j0gVar3);
                                    j0gVar3.b(new UnsupportedApiCallException(ib5Var));
                                }
                            }
                        }
                    }
                }
                return true;
            case LangUtils.HASH_SEED /* 17 */:
                ree reeVar = this.c;
                if (reeVar != null) {
                    if (reeVar.a > 0 || a()) {
                        if (this.o == null) {
                            this.o = new l0g(this.X, l0g.z0, tee.b, ka6.c);
                        }
                        this.o.d(reeVar);
                    }
                    this.c = null;
                }
                return true;
            case 18:
                nzf nzfVar = (nzf) message.obj;
                long j = nzfVar.c;
                t39 t39Var = nzfVar.a;
                int i7 = nzfVar.b;
                if (j == 0) {
                    ree reeVar2 = new ree(i7, Arrays.asList(t39Var));
                    if (this.o == null) {
                        this.o = new l0g(this.X, l0g.z0, tee.b, ka6.c);
                    }
                    this.o.d(reeVar2);
                } else {
                    ree reeVar3 = this.c;
                    if (reeVar3 != null) {
                        List list = reeVar3.b;
                        if (reeVar3.a != i7 || (list != null && list.size() >= nzfVar.d)) {
                            z59Var.removeMessages(17);
                            ree reeVar4 = this.c;
                            if (reeVar4 != null) {
                                if (reeVar4.a > 0 || a()) {
                                    if (this.o == null) {
                                        this.o = new l0g(this.X, l0g.z0, tee.b, ka6.c);
                                    }
                                    this.o.d(reeVar4);
                                }
                                this.c = null;
                            }
                        } else {
                            ree reeVar5 = this.c;
                            if (reeVar5.b == null) {
                                reeVar5.b = new ArrayList();
                            }
                            reeVar5.b.add(t39Var);
                        }
                    }
                    if (this.c == null) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(t39Var);
                        this.c = new ree(i7, arrayList2);
                        z59Var.sendMessageDelayed(z59Var.obtainMessage(17), nzfVar.c);
                    }
                }
                return true;
            case 19:
                this.b = false;
                return true;
            default:
                return false;
        }
    }
}
