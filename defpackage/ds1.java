package defpackage;

import androidx.work.CoroutineWorker;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.my.tracker.campaign.CampaignService;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import one.me.chats.search.ChatsListSearchScreen;
import one.me.chatscreen.ChatScreen;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.VideoTrack;
import org.webrtc.VpxDecoderWrapper;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class ds1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ds1(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((aq6) this.b).clear();
                return;
            case 1:
                rt1 rt1Var = (rt1) this.b;
                st1 st1Var = rt1Var.c;
                a6c a6cVar = (a6c) st1Var.h.remove(rt1Var);
                if (a6cVar == null || st1Var.g != a6cVar) {
                    return;
                }
                st1Var.g = null;
                return;
            case 2:
                fr1 fr1Var = (fr1) ((av1) this.b);
                if (fr1Var.c.W0 == 4) {
                    fr1Var.c.J(false);
                    return;
                }
                return;
            case 3:
                u5g u5gVar = (u5g) this.b;
                if (((lr1) u5gVar.b).W0 == 9) {
                    ((lr1) u5gVar.b).B();
                    return;
                }
                return;
            case 4:
                ((CampaignService) this.b).stopSelf();
                return;
            case 5:
                s4b s4bVar = (s4b) ((j54) ((sw1) this.b).b).a;
                if (s4bVar != null) {
                    xac xacVar = s4bVar.f;
                    xacVar.getClass();
                    gt0.i();
                    if (xacVar.g || xacVar.h) {
                        return;
                    }
                    xacVar.h = true;
                    lv1 lv1Var = xacVar.a.c;
                    return;
                }
                return;
            case 6:
                ww1 ww1Var = (ww1) this.b;
                synchronized (ww1Var.a) {
                    if (ww1Var.b.isEmpty()) {
                        return;
                    }
                    try {
                        ww1Var.i(ww1Var.b);
                        return;
                    } finally {
                        ww1Var.b.clear();
                    }
                }
            case 7:
                for (p7e p7eVar : (LinkedHashSet) this.b) {
                    p7eVar.getClass();
                    p7eVar.c(p7eVar);
                }
                return;
            case 8:
                ((CarouselLayoutManager) this.b).p0();
                return;
            case 9:
                k77[] k77VarArr = ChatScreen.n1;
                ((ChatScreen) this.b).J0().f(true);
                return;
            case 10:
                k77[] k77VarArr2 = ChatsListSearchScreen.N0;
                ((ChatsListSearchScreen) this.b).p0();
                return;
            case 11:
                ((wz2) this.b).t(true);
                return;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                b83 b83Var = (b83) this.b;
                Runnable runnable = b83Var.b;
                if (runnable != null) {
                    runnable.run();
                    b83Var.b = null;
                    return;
                }
                return;
            case 13:
                g83.a((g83) this.b);
                return;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                i93 i93Var = (i93) this.b;
                int i = i93Var.B0 - 1;
                i93Var.B0 = i;
                if (i > 0) {
                    return;
                }
                if (i < 0) {
                    throw new IllegalStateException(String.valueOf(i93Var.B0));
                }
                i93Var.o.a();
                return;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                Iterator it = ((jd3) this.b).i.iterator();
                while (it.hasNext()) {
                    ((dd3) it.next()).b();
                }
                return;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                ConstraintTrackingWorker constraintTrackingWorker = (ConstraintTrackingWorker) this.b;
                if (constraintTrackingWorker.o.a instanceof r0) {
                    return;
                }
                String strE = constraintTrackingWorker.getInputData().e("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
                a24 a24VarB = a24.B();
                if (strE == null || strE.length() == 0) {
                    a24VarB.x(ef3.a, "No worker to delegate to.");
                    constraintTrackingWorker.o.j(gh7.a());
                    return;
                }
                hh7 hh7VarB = constraintTrackingWorker.getWorkerFactory().b(constraintTrackingWorker.getApplicationContext(), strE, constraintTrackingWorker.a);
                constraintTrackingWorker.X = hh7VarB;
                if (hh7VarB == null) {
                    a24VarB.t(ef3.a, "No worker to delegate to.");
                    constraintTrackingWorker.o.j(gh7.a());
                    return;
                }
                itf itfVarD = itf.d(constraintTrackingWorker.getApplicationContext());
                ztf ztfVarL = itfVarD.c.y().l(constraintTrackingWorker.getId().toString());
                if (ztfVarL == null) {
                    b4d b4dVar = constraintTrackingWorker.o;
                    String str = ef3.a;
                    b4dVar.j(gh7.a());
                    return;
                }
                ydc ydcVar = new ydc(itfVarD.j, constraintTrackingWorker);
                ydcVar.G(Collections.singletonList(ztfVarL));
                if (!ydcVar.q(constraintTrackingWorker.getId().toString())) {
                    a24VarB.t(ef3.a, "Constraints not met for delegate " + strE + ". Requesting retry.");
                    constraintTrackingWorker.o.j(new eh7());
                    return;
                }
                a24VarB.t(ef3.a, "Constraints met for delegate ".concat(strE));
                try {
                    ch7 ch7VarStartWork = constraintTrackingWorker.X.startWork();
                    ch7VarStartWork.c(new dr1(constraintTrackingWorker, 13, ch7VarStartWork), constraintTrackingWorker.getBackgroundExecutor());
                    return;
                } catch (Throwable th) {
                    String str2 = ef3.a;
                    a24VarB.u(str2, wn6.i("Delegated worker ", strE, " threw exception in startWork."), th);
                    synchronized (constraintTrackingWorker.b) {
                        try {
                            if (!constraintTrackingWorker.c) {
                                constraintTrackingWorker.o.j(gh7.a());
                                return;
                            } else {
                                a24VarB.t(str2, "Constraints were unmet, Retrying.");
                                constraintTrackingWorker.o.j(new eh7());
                                return;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            case LangUtils.HASH_SEED /* 17 */:
                Iterator it2 = ((oo3) this.b).j.iterator();
                if (it2.hasNext()) {
                    hr1.r(it2.next());
                    throw null;
                }
                return;
            case 18:
                CoroutineWorker coroutineWorker = (CoroutineWorker) this.b;
                if (coroutineWorker.b.a instanceof r0) {
                    coroutineWorker.a.cancel((CancellationException) null);
                    return;
                }
                return;
            case 19:
                int andSet = ((AtomicInteger) ((kv2) this.b).Z).getAndSet(8) - 8;
                nne nneVar = nne.a;
                dp4 dp4VarB = nne.b();
                dp4VarB.getClass();
                dp4VarB.a(Collections.singletonList(new fp4("non_fatal", "max_non_fatals_per_session_reached", andSet)));
                return;
            case 20:
                ((VpxDecoderWrapper) this.b).close();
                return;
            case 21:
                g44 g44Var = (g44) this.b;
                gd gdVarA = g44Var.a();
                g44Var.J(gdVarA, 1028, new t34(gdVarA));
                g44Var.Y.d();
                return;
            case 22:
                c54 c54Var = (c54) this.b;
                if (c54Var.k0 >= 300000) {
                    ((m28) c54Var.s.b).f2 = true;
                    c54Var.k0 = 0L;
                    return;
                }
                return;
            case 23:
                w64 w64Var = (w64) this.b;
                if (w64Var.c) {
                    return;
                }
                yn4 yn4Var = w64Var.b;
                if (yn4Var != null) {
                    yn4Var.f(w64Var.a);
                }
                w64Var.o.n.remove(w64Var);
                w64Var.c = true;
                return;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                x64 x64Var = (x64) this.b;
                if (x64Var.c) {
                    return;
                }
                zn4 zn4Var = x64Var.b;
                if (zn4Var != null) {
                    zn4Var.f(x64Var.a);
                }
                x64Var.o.n.remove(x64Var);
                x64Var.c = true;
                return;
            case 25:
                ((u64) this.b).f(null);
                return;
            case 26:
                ((v64) this.b).f(null);
                return;
            case 27:
                da4 da4Var = (da4) this.b;
                synchronized (da4Var.Y) {
                    ((xwb) da4Var.b).log("DefaultRemoteVideoTracks", da4Var + ": remove remote video renderers");
                    for (Map.Entry entry : da4Var.Y.entrySet()) {
                        if (((xm1) entry.getKey()).a == w8f.a) {
                            VideoTrack videoTrack = (VideoTrack) da4Var.Z.get((String) da4Var.x0.get(entry.getKey()));
                            for (j8f j8fVar : (List) entry.getValue()) {
                                j8fVar.a = null;
                                if (videoTrack != null) {
                                    try {
                                        videoTrack.removeSink(j8fVar);
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                        }
                    }
                    da4Var.Y.clear();
                    da4Var.Z.clear();
                }
                return;
            case 28:
                ((q4e) this.b).close();
                return;
            default:
                bb4 bb4Var = (bb4) this.b;
                bb4Var.y0 = true;
                bb4Var.d();
                return;
        }
    }
}
