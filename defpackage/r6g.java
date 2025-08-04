package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.play.core.appupdate.internal.zzy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class r6g {
    public static final HashMap n = new HashMap();
    public final Context a;
    public final o15 b;
    public final String c;
    public final ArrayList d;
    public final HashSet e;
    public final Object f;
    public boolean g;
    public final Intent h;
    public final WeakReference i;
    public final u4g j;
    public final AtomicInteger k;
    public a6g l;
    public IInterface m;

    public r6g(Context context, o15 o15Var) {
        Intent intent = y5g.f;
        this.d = new ArrayList();
        this.e = new HashSet();
        this.f = new Object();
        this.j = new u4g(1, this);
        this.k = new AtomicInteger(0);
        this.a = context;
        this.b = o15Var;
        this.c = "AppUpdateService";
        this.h = intent;
        this.i = new WeakReference(null);
    }

    public static void b(r6g r6gVar, j5g j5gVar) {
        IInterface iInterface = r6gVar.m;
        ArrayList arrayList = r6gVar.d;
        o15 o15Var = r6gVar.b;
        if (iInterface != null || r6gVar.g) {
            if (!r6gVar.g) {
                j5gVar.run();
                return;
            } else {
                o15Var.b("Waiting to bind to the service.", new Object[0]);
                arrayList.add(j5gVar);
                return;
            }
        }
        o15Var.b("Initiate binding to the service.", new Object[0]);
        arrayList.add(j5gVar);
        a6g a6gVar = new a6g(1, r6gVar);
        r6gVar.l = a6gVar;
        r6gVar.g = true;
        if (r6gVar.a.bindService(r6gVar.h, a6gVar, 1)) {
            return;
        }
        o15Var.b("Failed to bind to the service.", new Object[0]);
        r6gVar.g = false;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            j5g j5gVar2 = (j5g) it.next();
            zzy zzyVar = new zzy();
            vde vdeVar = j5gVar2.a;
            if (vdeVar != null) {
                vdeVar.c(zzyVar);
            }
        }
        arrayList.clear();
    }

    public final Handler a() {
        Handler handler;
        HashMap map = n;
        synchronized (map) {
            try {
                if (!map.containsKey(this.c)) {
                    HandlerThread handlerThread = new HandlerThread(this.c, 10);
                    handlerThread.start();
                    map.put(this.c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final void c(vde vdeVar) {
        synchronized (this.f) {
            this.e.remove(vdeVar);
        }
        a().post(new z5g(0, this));
    }

    public final void d() {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((vde) it.next()).c(new RemoteException(String.valueOf(this.c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
