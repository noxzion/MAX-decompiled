package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.play.core.review.internal.zzu;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class f6g {
    public static final HashMap n = new HashMap();
    public final Context a;
    public final mj4 b;
    public boolean g;
    public final Intent h;
    public a6g l;
    public IInterface m;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final u4g j = new u4g(0, this);
    public final AtomicInteger k = new AtomicInteger(0);
    public final String c = "com.google.android.finsky.inappreviewservice.InAppReviewService";
    public final WeakReference i = new WeakReference(null);

    public f6g(Context context, mj4 mj4Var, Intent intent) {
        this.a = context;
        this.b = mj4Var;
        this.h = intent;
    }

    public static void b(f6g f6gVar, m4g m4gVar) {
        IInterface iInterface = f6gVar.m;
        ArrayList arrayList = f6gVar.d;
        mj4 mj4Var = f6gVar.b;
        if (iInterface != null || f6gVar.g) {
            if (!f6gVar.g) {
                m4gVar.run();
                return;
            } else {
                mj4Var.b("Waiting to bind to the service.", new Object[0]);
                arrayList.add(m4gVar);
                return;
            }
        }
        mj4Var.b("Initiate binding to the service.", new Object[0]);
        arrayList.add(m4gVar);
        a6g a6gVar = new a6g(0, f6gVar);
        f6gVar.l = a6gVar;
        f6gVar.g = true;
        if (f6gVar.a.bindService(f6gVar.h, a6gVar, 1)) {
            return;
        }
        mj4Var.b("Failed to bind to the service.", new Object[0]);
        f6gVar.g = false;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m4g m4gVar2 = (m4g) it.next();
            zzu zzuVar = new zzu();
            vde vdeVar = m4gVar2.a;
            if (vdeVar != null) {
                vdeVar.c(zzuVar);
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

    public final void c() {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((vde) it.next()).c(new RemoteException(String.valueOf(this.c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
