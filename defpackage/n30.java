package defpackage;

import android.view.View;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import one.me.calls.impl.service.CallServiceImpl;
import org.webrtc.HardwareVideoEncoder;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.SurfaceTextureHelper;
import org.webrtc.VpxDecoderWrapper;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class n30 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n30(int i, int i2, Object obj) {
        this.a = i2;
        this.c = obj;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list;
        ScheduledFuture scheduledFuture;
        hx4 hx4Var;
        hu1 hu1VarC;
        switch (this.a) {
            case 0:
                p30 p30Var = (p30) ((o30) this.c).c;
                p30Var.getClass();
                int i = this.b;
                if (i == -3 || i == -2) {
                    if (i != -2) {
                        j20 j20Var = (j20) p30Var.i;
                        if (!(j20Var != null && j20Var.a == 1)) {
                            p30Var.c(3);
                            return;
                        }
                    }
                    g45 g45Var = (g45) p30Var.h;
                    if (g45Var != null) {
                        m45 m45Var = g45Var.a;
                        boolean zU = m45Var.u();
                        m45Var.p2(0, zU ? 2 : 1, zU);
                    }
                    p30Var.c(2);
                    return;
                }
                if (i == -1) {
                    g45 g45Var2 = (g45) p30Var.h;
                    if (g45Var2 != null) {
                        m45 m45Var2 = g45Var2.a;
                        boolean zU2 = m45Var2.u();
                        m45Var2.p2(-1, zU2 ? 2 : 1, zU2);
                    }
                    p30Var.a();
                    return;
                }
                if (i != 1) {
                    return;
                }
                p30Var.c(1);
                g45 g45Var3 = (g45) p30Var.h;
                if (g45Var3 != null) {
                    m45 m45Var3 = g45Var3.a;
                    m45Var3.p2(1, 1, m45Var3.u());
                    return;
                }
                return;
            case 1:
                p30 p30Var2 = (p30) ((o30) this.c).c;
                p30Var2.getClass();
                int i2 = this.b;
                if (i2 == -3 || i2 == -2) {
                    if (i2 != -2) {
                        k20 k20Var = (k20) p30Var2.i;
                        if (!(k20Var != null && k20Var.a == 1)) {
                            p30Var2.c(4);
                            return;
                        }
                    }
                    h45 h45Var = (h45) p30Var2.h;
                    if (h45Var != null) {
                        n45 n45Var = h45Var.a;
                        n45Var.s2(0, 1, n45Var.u());
                    }
                    p30Var2.c(3);
                    return;
                }
                if (i2 == -1) {
                    h45 h45Var2 = (h45) p30Var2.h;
                    if (h45Var2 != null) {
                        n45 n45Var2 = h45Var2.a;
                        n45Var2.s2(-1, 2, n45Var2.u());
                    }
                    p30Var2.a();
                    p30Var2.c(1);
                    return;
                }
                if (i2 != 1) {
                    us8.l(i2, "Unknown focus change type: ");
                    return;
                }
                p30Var2.c(2);
                h45 h45Var3 = (h45) p30Var2.h;
                if (h45Var3 != null) {
                    n45 n45Var3 = h45Var3.a;
                    n45Var3.s2(1, 1, n45Var3.u());
                    return;
                }
                return;
            case 2:
                ls0 ls0Var = (ls0) this.c;
                int i3 = ls0Var.l;
                int i4 = this.b;
                if (i3 == i4) {
                    return;
                }
                int i5 = ls0Var.h;
                ls0Var.l = (i4 / i5) * i5;
                return;
            case 3:
                dj1 dj1Var = CallServiceImpl.w0;
                CallServiceImpl callServiceImpl = (CallServiceImpl) this.c;
                if (((ep1) ((so1) callServiceImpl.b.getValue())).p()) {
                    return;
                }
                a0d.a(callServiceImpl, 1);
                callServiceImpl.stopSelfResult(this.b);
                return;
            case 4:
                ((ps1) this.c).a(this.b);
                return;
            case 5:
                ((st1) this.c).b = this.b;
                return;
            case 6:
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.c;
                int i6 = this.b;
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    q7e q7eVar = (q7e) ((p7e) it.next());
                    if (i6 == 5) {
                        synchronized (q7eVar.o) {
                            try {
                                if (q7eVar.l() && (list = q7eVar.p) != null) {
                                    Iterator it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        ((xc4) it2.next()).a();
                                    }
                                }
                            } finally {
                            }
                        }
                    } else {
                        q7eVar.getClass();
                    }
                }
                return;
            case 7:
                r24 r24Var = (r24) this.c;
                r24Var.getClass();
                VpxDecoderWrapper.DecoderKind decoderKind = VpxDecoderWrapper.DecoderKind.values()[hr1.t(this.b)];
                VpxDecoderWrapper vpxDecoderWrapper = r24Var.a;
                vpxDecoderWrapper.init(decoderKind);
                vpxDecoderWrapper.setFrameHandler(r24Var);
                vpxDecoderWrapper.setErrorCallback(r24Var);
                vpxDecoderWrapper.setDesiredFps(10);
                return;
            case 8:
                vx4 vx4Var = (vx4) this.c;
                boolean z = vx4Var.j;
                xx4 xx4Var = vx4Var.k;
                if (z) {
                    String str = xx4Var.a;
                    return;
                }
                switch (hr1.t(xx4Var.D)) {
                    case 0:
                    case 7:
                    case 8:
                        return;
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        xx4Var.k.offer(Integer.valueOf(this.b));
                        xx4Var.c();
                        return;
                    default:
                        throw new IllegalStateException("Unknown state: ".concat(me4.r(xx4Var.D)));
                }
            case 9:
                ((ty4) this.c).P0(this.b + 1);
                return;
            case 10:
                ((HardwareVideoEncoder) this.c).lambda$deliverEncodedImage$0(this.b);
                return;
            case 11:
                ((o48) this.c).j.remove(Integer.valueOf(this.b));
                return;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                ((jq8) this.c).h(this.b);
                return;
            case 13:
                y5c y5cVar = (y5c) this.c;
                int i7 = y5cVar.g0;
                int i8 = this.b;
                y5cVar.g0 = i8;
                if (i7 != i8) {
                    if (i8 != 3) {
                        if (i8 != 2 || (scheduledFuture = y5cVar.Y) == null || !scheduledFuture.cancel(false) || (hx4Var = y5cVar.F) == null) {
                            return;
                        }
                        y5c.r(hx4Var);
                        return;
                    }
                    if (y5cVar.B != null) {
                        y5cVar.Z = true;
                        na0 na0Var = y5cVar.q;
                        if (na0Var == null || na0Var.A0) {
                            return;
                        }
                        y5cVar.s(na0Var, 4, null);
                        return;
                    }
                    ug4 ug4Var = y5cVar.e0;
                    if (ug4Var != null) {
                        if (!ug4Var.b) {
                            ug4Var.b = true;
                            ScheduledFuture scheduledFuture2 = (ScheduledFuture) ug4Var.f;
                            if (scheduledFuture2 != null) {
                                scheduledFuture2.cancel(false);
                                ug4Var.f = null;
                            }
                        }
                        y5cVar.e0 = null;
                    }
                    y5cVar.v(false);
                    return;
                }
                return;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                ((vx3) this.c).D(this.b);
                return;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                tfc tfcVar = (tfc) this.c;
                if (tfcVar.c.get()) {
                    st1 st1Var = (st1) tfcVar.a.b;
                    kp6 kp6Var = st1Var.e;
                    int i9 = this.b;
                    if (kp6Var.B(i9) && (hu1VarC = kp6Var.c()) != null) {
                        kp6Var.p.a = kp6Var.h(hu1VarC, false);
                    }
                    bq6 bq6Var = st1Var.d;
                    int iK = bq6Var.k();
                    if (bq6Var.B(i9) && bq6Var.t != null) {
                        bq6Var.t = am7.o(Math.abs(z3d.O(i9) - z3d.O(iK)), bq6Var.t);
                    }
                    h2f h2fVar = st1Var.f;
                    if (h2fVar.B(i9)) {
                        h2fVar.P();
                        return;
                    }
                    return;
                }
                return;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.c;
                View view = (View) sideSheetBehavior.p.get();
                if (view != null) {
                    sideSheetBehavior.A(this.b, view, false);
                    return;
                }
                return;
            default:
                ((SurfaceTextureHelper) this.c).lambda$setFrameRotation$4(this.b);
                return;
        }
    }
}
