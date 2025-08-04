package defpackage;

import android.graphics.drawable.Drawable;
import android.view.Surface;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.sdk.zoom.ZoomableDraweeView;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSource;
import ru.ok.android.externcalls.sdk.watch_together.internal.listener.WatchTogetherListenerManagerImpl;
import ru.ok.android.externcalls.sdk.watch_together.listener.WatchTogetherListener;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class zbe implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zbe(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                j6 j6Var = (j6) this.c;
                bce bceVar = (bce) this.b;
                bceVar.getClass();
                try {
                    j6Var.run();
                    return;
                } catch (Throwable th) {
                    udd.s("bce", "fail", th);
                    ((r4a) ((g15) bceVar.k.getValue())).c(th, true);
                    return;
                }
            case 1:
                u1d u1dVar = (u1d) this.b;
                dce dceVar = (dce) this.c;
                if (u1dVar.f.get() == 1) {
                    return;
                }
                String str = dceVar.x0;
                fn6 fn6Var = udd.e;
                if (fn6Var != null && fn6Var.c()) {
                    fn6Var.d(tn7.X, str, "old_session=" + u1dVar + " close", null);
                }
                u1dVar.d(true);
                return;
            case 2:
                jhe jheVar = (jhe) this.b;
                y4e y4eVar = jheVar.h;
                if (y4eVar != null && y4eVar == ((y4e) this.c)) {
                    jheVar.h = null;
                    jheVar.g = null;
                }
                xz xzVar = jheVar.l;
                if (xzVar != null) {
                    xzVar.h();
                    jheVar.l = null;
                    return;
                }
                return;
            case 3:
                Runnable runnable = (Runnable) this.b;
                qm qmVar = (qm) this.c;
                try {
                    runnable.run();
                    return;
                } finally {
                    qmVar.a();
                }
            case 4:
                oqe oqeVar = (oqe) this.b;
                oqeVar.getClass();
                e8c e8cVarJ = ((ts6) this.c).j();
                ydc ydcVar = oqeVar.d;
                String str2 = (String) ydcVar.c;
                String str3 = (String) ydcVar.o;
                kqe kqeVar = (kqe) oqeVar.e.a;
                kqeVar.q.a.e(e8cVarJ);
                m55 m55Var = kqeVar.q;
                if (str2 != null) {
                    m55Var.g = str2;
                }
                if (str3 != null) {
                    m55Var.n = str3;
                }
                kqeVar.r = null;
                int i = kqeVar.v;
                if (i == 1) {
                    kqeVar.v = 2;
                    j93 j93Var = kqeVar.t;
                    j93Var.getClass();
                    udd.g(j93Var, true, false);
                    kqeVar.s.getClass();
                    kqeVar.s.b();
                    throw null;
                }
                if (i == 2) {
                    kqeVar.s = null;
                    kqeVar.v = 3;
                    throw null;
                }
                if (i == 3) {
                    kqeVar.v = 4;
                    throw null;
                }
                if (i != 5) {
                    if (i != 6) {
                        kqe.b(kqeVar);
                        return;
                    }
                    kqeVar.w = null;
                    m55Var.p = 1;
                    kqe.b(kqeVar);
                    return;
                }
                kqeVar.v = 6;
                j93 j93Var2 = kqeVar.t;
                oyb.g(j93Var2);
                gs4 gs4Var = (gs4) ((hs4) j93Var2.a.get(0)).a.get(0);
                t79 t79Var = kqeVar.w;
                oyb.g(t79Var);
                v58 v58Var = gs4Var.a.e;
                long j = v58Var.b;
                j93 j93VarH = udd.h(kqeVar.t, t79Var.b, v58Var.d, t79Var.a, true, true);
                oyb.g(kqeVar.s);
                kqeVar.s.b();
                kqeVar.f(j93VarH, kqeVar.s, kqeVar.p, t79Var.b - j);
                return;
            case 5:
                a4d a4dVar = (a4d) this.b;
                ch7 ch7Var = (ch7) this.c;
                if (a4dVar.a instanceof q0) {
                    ch7Var.cancel(false);
                    return;
                }
                return;
            case 6:
                h2f h2fVar = (h2f) this.b;
                if (((xc4) this.c) == h2fVar.p) {
                    h2fVar.I();
                    return;
                }
                return;
            case 7:
                d2f d2fVar = (d2f) this.b;
                d2fVar.getClass();
                y1d y1dVar = (y1d) this.c;
                ((ArrayList) y1dVar.b.d).remove(d2fVar);
                y1dVar.e.remove(d2fVar);
                return;
            case 8:
                ((fx4) ((vj4) this.b).j).a((Surface) this.c);
                return;
            case 9:
                ((VideoFileRenderer) this.b).lambda$onFrame$0((VideoFrame) this.c);
                return;
            case 10:
                ((VideoFileRenderer) this.b).lambda$release$2((CountDownLatch) this.c);
                return;
            case 11:
                i4f i4fVar = (i4f) this.c;
                ew0 ew0Var = (ew0) this.b;
                ew0Var.getClass();
                try {
                    i4fVar.run();
                    return;
                } catch (Exception e) {
                    ew0Var.e(e);
                    return;
                }
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                h6f h6fVar = (h6f) this.b;
                if (h6fVar.z0) {
                    udd.s(h6fVar.a, "postToGl, GL is already RELEASED, skip action!", null);
                    return;
                } else {
                    ((s16) this.c).invoke();
                    return;
                }
            case 13:
                d4b d4bVar = (d4b) this.b;
                d4bVar.getClass();
                int i2 = mze.a;
                m45 m45Var = ((g45) d4bVar.c).a;
                m45Var.getClass();
                m45Var.B0.m(25, new c44((q8f) this.c));
                return;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                v4b v4bVar = (v4b) this.b;
                v4bVar.getClass();
                int i3 = oze.a;
                n45 n45Var = ((h45) v4bVar.c).a;
                r8f r8fVar = (r8f) this.c;
                n45Var.t1 = r8fVar;
                n45Var.B0.f(25, new r34(21, r8fVar));
                return;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                d4b d4bVar2 = (d4b) this.b;
                d4bVar2.getClass();
                int i4 = mze.a;
                f44 f44Var = ((g45) d4bVar2.c).a.G0;
                fd fdVarP = f44Var.P();
                f44Var.Q(fdVarP, 1019, new z34(fdVarP, (String) this.c, 13));
                return;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                d4b d4bVar3 = (d4b) this.b;
                d4bVar3.getClass();
                int i5 = mze.a;
                f44 f44Var2 = ((g45) d4bVar3.c).a.G0;
                fd fdVarP2 = f44Var2.P();
                f44Var2.Q(fdVarP2, 1030, new z34(fdVarP2, (Exception) this.c, 26));
                return;
            case LangUtils.HASH_SEED /* 17 */:
                v4b v4bVar2 = (v4b) this.b;
                v4bVar2.getClass();
                int i6 = oze.a;
                g44 g44Var = ((h45) v4bVar2.c).a.H0;
                gd gdVarI = g44Var.I();
                g44Var.J(gdVarI, 1030, new no3(gdVarI, (Exception) this.c));
                return;
            case 18:
                v4b v4bVar3 = (v4b) this.b;
                v4bVar3.getClass();
                int i7 = oze.a;
                g44 g44Var2 = ((h45) v4bVar3.c).a.H0;
                gd gdVarI2 = g44Var2.I();
                g44Var2.J(gdVarI2, 1019, new o34(gdVarI2, (String) this.c, 1));
                return;
            case 19:
                ((VideoSource) this.b).lambda$setVideoProcessor$0((VideoFrame) this.c);
                return;
            case 20:
                WatchTogetherListenerManagerImpl.sendActualState$lambda$5((WatchTogetherListenerManagerImpl) this.b, (WatchTogetherListener) this.c);
                return;
            case 21:
                zsf zsfVar = (zsf) this.b;
                b4d b4dVar = (b4d) this.c;
                if (zsfVar.a.a instanceof r0) {
                    b4dVar.cancel(true);
                    return;
                } else {
                    b4dVar.l(zsfVar.o.getForegroundInfoAsync());
                    return;
                }
            case 22:
                ((mtf) this.b).i((ftf) this.c);
                return;
            case 23:
                ((mtf) this.b).a((juf) this.c, false);
                return;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                nuf nufVar = (nuf) this.b;
                ch7 ch7Var2 = (ch7) this.c;
                if (nufVar.F0.a instanceof r0) {
                    ch7Var2.cancel(true);
                    return;
                }
                return;
            case 25:
                super/*android.view.View*/.invalidateDrawable((Drawable) this.c);
                return;
            case 26:
                ((ZoomableDraweeView) ((o5) this.b).c).o((oq6) this.c);
                return;
            case 27:
                ((ZoomableDraweeView) ((o5) this.b).c).n((Throwable) this.c);
                return;
            case 28:
                Object obj = this.c;
                nwf nwfVar = (nwf) this.b;
                nwfVar.getClass();
                try {
                    fhc fhcVar = nwfVar.d.c;
                    if (fhcVar != null) {
                        fhcVar.a(nwfVar.c, (khc) obj);
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    nwfVar.a.reportException("ProtocolInfo", "rtc.command.handle.command.onsuccess", th2);
                    return;
                }
            default:
                Throwable th3 = (Throwable) this.c;
                nwf nwfVar2 = (nwf) this.b;
                nwfVar2.getClass();
                try {
                    rg4 rg4Var = nwfVar2.d.d;
                    if (rg4Var != null) {
                        rg4Var.b(nwfVar2.c, th3);
                        return;
                    }
                    return;
                } catch (Throwable th4) {
                    nwfVar2.a.reportException("ProtocolInfo", "rtc.command.handle.command.onerror", th4);
                    return;
                }
        }
    }
}
