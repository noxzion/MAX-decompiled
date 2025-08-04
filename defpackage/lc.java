package defpackage;

import android.graphics.Bitmap;
import android.os.Handler;
import androidx.work.WorkRequest;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import one.me.android.OneMeApplication;
import org.webrtc.EglBase10Impl;
import org.webrtc.EglBase14Impl;

/* loaded from: classes.dex */
public final /* synthetic */ class lc implements Runnable {
    public final /* synthetic */ int a;

    public /* synthetic */ lc(int i) {
        this.a = i;
    }

    private final void a() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                int i = AlarmManagerSchedulerBroadcastReceiver.a;
                return;
            case 1:
                float andSet = yf.a.getAndSet(0);
                float andSet2 = yf.b.getAndSet(0);
                float andSet3 = yf.c.getAndSet(0);
                float f = andSet + andSet2 + andSet3;
                if (f > 0.0f) {
                    float f2 = andSet / f;
                    float f3 = andSet2 / f;
                    float f4 = andSet3 / f;
                    ConcurrentHashMap concurrentHashMap = yf.d;
                    if (f3 > 0.25f || f4 > 0.1f) {
                        for (Map.Entry entry : concurrentHashMap.entrySet()) {
                            yf.a((dz5) entry.getKey(), -((Number) entry.getValue()).intValue());
                        }
                    } else if (f2 > 0.98f) {
                        for (Map.Entry entry2 : concurrentHashMap.entrySet()) {
                            yf.a((dz5) entry2.getKey(), ((Number) entry2.getValue()).intValue());
                        }
                    }
                    concurrentHashMap.clear();
                }
                ((Handler) yf.e.getValue()).postDelayed(yf.f, 2000L);
                return;
            case 2:
                long jCurrentTimeMillis = System.currentTimeMillis() - WorkRequest.MIN_BACKOFF_MILLIS;
                ConcurrentHashMap concurrentHashMap2 = cz5.d;
                Date date = new Date(jCurrentTimeMillis);
                ConcurrentHashMap concurrentHashMap3 = cz5.d;
                synchronized (concurrentHashMap3) {
                    try {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry3 : concurrentHashMap3.entrySet()) {
                            if (((dve) entry3.getValue()).b.compareTo(date) < 0) {
                                linkedHashMap.put(entry3.getKey(), entry3.getValue());
                            }
                        }
                        for (Map.Entry entry4 : linkedHashMap.entrySet()) {
                            cs0 cs0Var = ((dve) entry4.getValue()).a;
                            ConcurrentHashMap concurrentHashMap4 = cs0Var.f;
                            Iterator it = concurrentHashMap4.values().iterator();
                            while (it.hasNext()) {
                                e13.S(((bs0) it.next()).a);
                            }
                            concurrentHashMap4.clear();
                            cs0Var.j = -1;
                            cz5.d.remove(entry4.getKey());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                ((Handler) yf.e.getValue()).postDelayed(yf.g, WorkRequest.MIN_BACKOFF_MILLIS);
                return;
            case 3:
                jn jnVar = rn0.C;
                if (jnVar != null) {
                    ArrayList arrayList = null;
                    for (int i2 = 0; i2 < rn0.z; i2++) {
                        Bitmap[] bitmapArr = (Bitmap[]) jnVar.o;
                        if (bitmapArr[i2] != null) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(bitmapArr[i2]);
                        }
                        bitmapArr[i2] = null;
                        ((ls6[]) jnVar.c)[i2] = null;
                    }
                    if (!arrayList.isEmpty()) {
                        ((ScheduledExecutorService) ((r7e) ez3.e.f.b).getValue()).execute(new ie(arrayList, 2));
                    }
                    rn0.C = null;
                    return;
                }
                return;
            case 4:
                ExecutorService executorService = gx0.s2;
                return;
            case 5:
                return;
            case 6:
                int i3 = es1.g;
                return;
            case 7:
                EglBase10Impl.EglConnection.lambda$new$1();
                return;
            case 8:
                EglBase14Impl.EglConnection.lambda$new$1();
                return;
            case 9:
                int i4 = OneMeApplication.w0;
                zy9 zy9VarD = nqc.a.d();
                zy9VarD.getClass();
                udd.q("zy9", "invalidate");
                if (zy9VarD.d()) {
                    return;
                }
                zy9VarD.g(false);
                return;
            case 10:
                dia.X.set(dia.o);
                return;
            case 11:
                int i5 = s0d.o;
                return;
            default:
                String[] strArr = nxf.F;
                return;
        }
    }
}
