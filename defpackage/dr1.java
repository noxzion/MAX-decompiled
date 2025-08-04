package defpackage;

import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.StrictMode;
import android.os.Trace;
import android.view.Surface;
import androidx.fragment.app.b;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class dr1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dr1(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() throws SecurityException, IllegalArgumentException {
        vo8 vo8Var;
        hs1 hs1Var;
        int i = 1;
        int i2 = 0;
        switch (this.a) {
            case 0:
                ((Surface) this.b).release();
                ((SurfaceTexture) this.c).release();
                return;
            case 1:
                lr1 lr1Var = (lr1) this.b;
                s39 s39Var = lr1Var.L0;
                sn1 sn1Var = (sn1) this.c;
                if (s39Var == null) {
                    sn1Var.b(Boolean.FALSE);
                    return;
                } else {
                    sn1Var.b(Boolean.valueOf(lr1Var.a.B(lr1.w(s39Var))));
                    return;
                }
            case 2:
                lr1 lr1Var2 = (lr1) this.b;
                lr1Var2.getClass();
                lr1Var2.toString();
                LinkedHashMap linkedHashMap = (LinkedHashMap) lr1Var2.a.b;
                String str = (String) this.c;
                if (linkedHashMap.containsKey(str)) {
                    nye nyeVar = (nye) linkedHashMap.get(str);
                    nyeVar.f = false;
                    if (!nyeVar.e) {
                        linkedHashMap.remove(str);
                    }
                }
                lr1Var2.K();
                return;
            case 3:
                ((a2d) this.b).a((c2d) this.c);
                return;
            case 4:
                ((HashSet) ((zq1) this.b).b.b).remove((as1) this.c);
                return;
            case 5:
                ((st1) this.b).a = (wu1) this.c;
                return;
            case 6:
                List<p62> list = (List) this.c;
                t52 t52Var = (t52) this.b;
                nj4 nj4Var = t52Var.l;
                nj4 nj4Var2 = t52Var.A;
                ((lne) nj4Var2.get()).getClass();
                lne.a("ChatController.load().nonParticipantChats");
                try {
                    ((hz3) ((a04) nj4Var.get())).a();
                    for (p62 p62Var : list) {
                        ((hz3) ((a04) nj4Var.get())).c.a(p62Var.b, Long.MAX_VALUE, md4.REGULAR);
                        xdc xdcVar = ((hz3) ((a04) nj4Var.get())).b;
                        long j = p62Var.b;
                        xdcVar.getClass();
                        ((OneMeRoomDatabase) xdcVar.a.m()).p(new wdc(0, new nv2(xdcVar, j, 2)));
                        ((gy9) ((pk) t52Var.p.get())).k(p62Var.c.a, true);
                    }
                    ((hz3) ((a04) nj4Var.get())).c();
                    ((hz3) ((a04) nj4Var.get())).b();
                    ((lne) nj4Var2.get()).getClass();
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    ((hz3) ((a04) nj4Var.get())).b();
                    throw th;
                }
            case 7:
                t52 t52Var2 = (t52) this.b;
                t52Var2.getClass();
                StringBuilder sb = new StringBuilder("syncPins, pins size = ");
                Map map = (Map) this.c;
                sb.append(map.size());
                udd.q("t52", sb.toString());
                Iterator it = ((tr) ((to8) t52Var2.s.get()).l(new ArrayList(map.keySet())).entrySet()).iterator();
                while (true) {
                    wr wrVar = (wr) it;
                    if (!wrVar.hasNext()) {
                        return;
                    }
                    wrVar.next();
                    Long l = (Long) map.get(wrVar.getKey());
                    if (l != null && (vo8Var = (vo8) wrVar.getValue()) != null) {
                        ((gy9) ((pk) t52Var2.p.get())).E(l.longValue(), Collections.singletonList(Long.valueOf(vo8Var.c)));
                        udd.q("t52", "syncPin, chatId = " + l);
                    }
                }
                break;
            case 8:
                b bVar = (b) ((e83) this.b);
                int i3 = e83.H0;
                bVar.a.a(new y73((ex9) this.c, i2, bVar));
                return;
            case 9:
                fga fgaVar = (fga) this.b;
                jib jibVar = (jib) this.c;
                if (fgaVar.b != fga.d) {
                    throw new IllegalStateException("provide() can be called only once.");
                }
                synchronized (fgaVar) {
                    hs1Var = fgaVar.a;
                    fgaVar.a = null;
                    fgaVar.b = jibVar;
                }
                hs1Var.getClass();
                return;
            case 10:
                z97 z97Var = (z97) this.b;
                jib jibVar2 = (jib) this.c;
                synchronized (z97Var) {
                    try {
                        if (z97Var.b == null) {
                            z97Var.a.add(jibVar2);
                        } else {
                            z97Var.b.add(jibVar2.get());
                        }
                    } finally {
                    }
                }
                return;
            case 11:
                ls9 ls9Var = (ls9) this.c;
                ie3 ie3Var = (ie3) this.b;
                ie3Var.getClass();
                try {
                    ls9Var.a(ie3Var.a.b);
                    return;
                } catch (InterruptedException | ExecutionException e) {
                    ls9Var.onError(e);
                    return;
                }
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                for (oe3 oe3Var : (List) this.b) {
                    Object obj = ((cf3) this.c).o;
                    oe3Var.d = obj;
                    oe3Var.d(oe3Var.e, obj);
                }
                return;
            case 13:
                ConstraintTrackingWorker constraintTrackingWorker = (ConstraintTrackingWorker) this.b;
                ch7 ch7Var = (ch7) this.c;
                synchronized (constraintTrackingWorker.b) {
                    try {
                        if (constraintTrackingWorker.c) {
                            b4d b4dVar = constraintTrackingWorker.o;
                            String str2 = ef3.a;
                            b4dVar.j(new eh7());
                        } else {
                            constraintTrackingWorker.o.l(ch7Var);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                jr3 jr3Var = (jr3) this.b;
                jr3Var.getClass();
                ((Runnable) this.c).run();
                ((CountDownLatch) jr3Var.d).countDown();
                return;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                List listSingletonList = Collections.singletonList((mv3) this.c);
                ((oa2) ((kv2) this.b).Y).getClass();
                oa2.I(listSingletonList);
                return;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                px3 px3Var = (px3) this.b;
                px3Var.getClass();
                try {
                    Process.setThreadPriority(px3Var.b);
                } catch (Throwable unused) {
                }
                ((Runnable) this.c).run();
                return;
            case LangUtils.HASH_SEED /* 17 */:
                qx3 qx3Var = (qx3) this.b;
                Process.setThreadPriority(qx3Var.c);
                StrictMode.ThreadPolicy threadPolicy = qx3Var.o;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                ((Runnable) this.c).run();
                return;
            case 18:
                qe4 qe4Var = ((m28) ((lhd) this.b).b).V1;
                Handler handler = (Handler) qe4Var.b;
                if (handler != null) {
                    handler.post(new r50(qe4Var, (z50) this.c, i2));
                    return;
                }
                return;
            case 19:
                w64 w64Var = (w64) this.b;
                y64 y64Var = w64Var.o;
                if (y64Var.p == 0 || w64Var.c) {
                    return;
                }
                Looper looper = y64Var.t;
                looper.getClass();
                w64Var.b = y64Var.e(looper, w64Var.a, (vu5) this.c, false);
                y64Var.n.add(w64Var);
                return;
            case 20:
                x64 x64Var = (x64) this.b;
                z64 z64Var = x64Var.o;
                if (z64Var.p == 0 || x64Var.c) {
                    return;
                }
                Looper looper2 = z64Var.t;
                looper2.getClass();
                x64Var.b = z64Var.e(looper2, x64Var.a, (xu5) this.c, false);
                z64Var.n.add(x64Var);
                return;
            case 21:
                d84 d84Var = (d84) this.b;
                d84Var.x0 = false;
                d84Var.b((Uri) this.c);
                return;
            case 22:
                e84 e84Var = (e84) this.b;
                e84Var.x0 = false;
                e84Var.d((Uri) this.c);
                return;
            case 23:
                ((bb4) this.b).z0.add((b90) this.c);
                return;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                bb4 bb4Var = (bb4) this.b;
                vd6 vd6Var = bb4Var.c;
                q4e q4eVar = (q4e) this.c;
                Surface surfaceD = q4eVar.d(vd6Var, new cv1(bb4Var, i, q4eVar));
                bb4Var.a.p(surfaceD);
                bb4Var.w0.put(q4eVar, surfaceD);
                return;
            case 25:
                final bb4 bb4Var2 = (bb4) this.b;
                bb4Var2.x0++;
                vj4 vj4Var = bb4Var2.a;
                w36.d((AtomicBoolean) vj4Var.c, true);
                w36.c((Thread) vj4Var.e);
                final SurfaceTexture surfaceTexture = new SurfaceTexture(vj4Var.b);
                final y4e y4eVar = (y4e) this.c;
                surfaceTexture.setDefaultBufferSize(y4eVar.b.getWidth(), y4eVar.b.getHeight());
                final Surface surface = new Surface(surfaceTexture);
                e44 e44Var = new e44(bb4Var2, 3, y4eVar);
                vd6 vd6Var2 = bb4Var2.c;
                y4eVar.c(vd6Var2, e44Var);
                y4eVar.b(surface, vd6Var2, new rf3() { // from class: ab4
                    @Override // defpackage.rf3
                    public final void accept(Object obj2) {
                        bb4 bb4Var3 = bb4Var2;
                        bb4Var3.getClass();
                        y4e y4eVar2 = y4eVar;
                        synchronized (y4eVar2.a) {
                            y4eVar2.n = null;
                            y4eVar2.o = null;
                        }
                        SurfaceTexture surfaceTexture2 = surfaceTexture;
                        surfaceTexture2.setOnFrameAvailableListener(null);
                        surfaceTexture2.release();
                        surface.release();
                        bb4Var3.x0--;
                        bb4Var3.d();
                    }
                });
                surfaceTexture.setOnFrameAvailableListener(bb4Var2, bb4Var2.o);
                return;
            case 26:
                rc4 rc4Var = (rc4) this.b;
                rc4Var.getClass();
                int i4 = ((jn) this.c).b;
                rc4Var.f.J();
                return;
            case 27:
                rc4 rc4Var2 = (rc4) this.b;
                rc4Var2.getClass();
                rc4Var2.f.c(VideoFrameProcessingException.a((InterruptedException) this.c));
                return;
            case 28:
                Callable callable = (Callable) this.b;
                c9 c9Var = (c9) this.c;
                try {
                    ((ce4) c9Var.b).i(callable.call());
                    return;
                } catch (Exception e2) {
                    ((ce4) c9Var.b).j(e2);
                    return;
                }
            default:
                hi4 hi4Var = (hi4) this.b;
                if (!hi4Var.d.offer((Runnable) this.c)) {
                    throw new IllegalStateException("cannot enqueue any more runnables".toString());
                }
                hi4Var.a();
                return;
        }
    }
}
