package defpackage;

import android.graphics.Bitmap;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.media.MediaCodec;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.MenuItem;
import android.view.Surface;
import android.view.View;
import android.view.WindowInsetsController;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.a;
import androidx.fragment.app.c;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.exoplayer.video.VideoSink$VideoSinkException;
import androidx.media3.transformer.ExportException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import one.me.calllist.ui.page.CallHistoryPageScreen;
import one.me.chatmedia.viewer.ChatMediaViewerScreen;
import one.me.chatmedia.viewer.photo.GifViewerWidget;
import one.me.keyboardmedia.stickers.KeyboardStickersWidget;
import ru.ok.android.api.http.NoHttpApiEndpointException;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class mod implements nl8, uw9, s60, hq6, of3, rl6, yc9, lwa, i8, rpa, h36, p8f, l4f, ta9, fwd, i36 {
    public final /* synthetic */ int a;
    public Object b;

    public /* synthetic */ mod(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    private final void E(Throwable th) {
    }

    public static mod y(et1 et1Var) {
        DynamicRangeProfiles dynamicRangeProfilesH;
        int i = Build.VERSION.SDK_INT;
        mod modVar = null;
        if (i >= 33 && (dynamicRangeProfilesH = f4.h(et1Var.a(CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES))) != null) {
            e07.p("DynamicRangeProfiles can only be converted to DynamicRangesCompat on API 33 or higher.", i >= 33);
            modVar = new mod(14, new er4(dynamicRangeProfilesH));
        }
        return modVar == null ? fr4.a : modVar;
    }

    public synchronized ax4 A(ngd ngdVar) {
        ax4 ax4VarA = (ax4) ((HashMap) this.b).get(ngdVar);
        if (ax4VarA != null) {
            synchronized (ax4VarA) {
                if (!ax4.m0(ax4VarA)) {
                    ((HashMap) this.b).remove(ngdVar);
                    m75.j(mod.class, "Found closed reference %d for key %s (%d)", Integer.valueOf(System.identityHashCode(ax4VarA)), ngdVar.a, Integer.valueOf(System.identityHashCode(ngdVar)));
                    return null;
                }
                ax4VarA = ax4.a(ax4VarA);
            }
        }
        return ax4VarA;
    }

    public lhd B() {
        qe4 qe4Var = (qe4) this.b;
        qe4Var.getClass();
        try {
            x3g x3gVar = (x3g) qe4Var.b;
            Parcel parcelR = x3gVar.R(x3gVar.G0(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = u1g.a;
            CameraPosition cameraPositionCreateFromParcel = parcelR.readInt() == 0 ? null : creator.createFromParcel(parcelR);
            parcelR.recycle();
            return new lhd(7, cameraPositionCreateFromParcel);
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public int C() {
        qe4 qe4Var = (qe4) this.b;
        qe4Var.getClass();
        try {
            x3g x3gVar = (x3g) qe4Var.b;
            Parcel parcelR = x3gVar.R(x3gVar.G0(), 15);
            int i = parcelR.readInt();
            parcelR.recycle();
            if (i == 0) {
                return 0;
            }
            if (i == 1) {
                return 1;
            }
            int i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    i2 = 4;
                    if (i != 4) {
                        throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Unknown google map type = %d", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1)));
                    }
                }
            }
            return i2;
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public synchronized void D() {
        m75.d(mod.class, Integer.valueOf(((HashMap) this.b).size()), "Count = %d");
    }

    @Override // defpackage.l4f
    public void F(long j) {
        if (j == 0) {
            ((pqe) this.b).K0 = true;
        }
        ((pqe) this.b).J0 = j;
    }

    public void G() {
        long j;
        ty3 ty3Var = (ty3) this.b;
        synchronized (bm3.X) {
            try {
                j = bm3.Y ? bm3.Z : -9223372036854775807L;
            } catch (Throwable th) {
                throw th;
            }
        }
        ty3Var.L = j;
        ty3Var.s(true);
    }

    @Override // defpackage.ta9
    public void H() {
        ((s16) this.b).invoke();
    }

    @Override // defpackage.ta9
    public void I() {
        ((s16) this.b).invoke();
    }

    @Override // defpackage.l4f
    public void J() {
        pqe pqeVar = (pqe) this.b;
        pqeVar.G0 = true;
        pqeVar.b();
    }

    @Override // defpackage.ta9
    public void K() {
        ((s16) this.b).invoke();
    }

    @Override // defpackage.l4f
    public void L() {
        ((pqe) this.b).Y.execute(new eq6(14, this));
    }

    @Override // defpackage.uw9
    public nsf M(View view, nsf nsfVar) {
        fm fmVar = (fm) this.b;
        fmVar.getClass();
        WeakHashMap weakHashMap = eaf.a;
        nsf nsfVar2 = fmVar.getFitsSystemWindows() ? nsfVar : null;
        if (!Objects.equals(fmVar.y0, nsfVar2)) {
            fmVar.y0 = nsfVar2;
            fmVar.setWillNotDraw(!(fmVar.N0 != null && fmVar.getTopInset() > 0));
            fmVar.requestLayout();
        }
        return nsfVar;
    }

    @Override // defpackage.ta9
    public void N() {
        ((s16) this.b).invoke();
    }

    public void O(long j, boolean z) {
        final int i = 0;
        kk9 kk9Var = CallHistoryPageScreen.y0;
        w61 w61VarO0 = ((CallHistoryPageScreen) this.b).o0();
        final wg6 wg6VarQ = w61VarO0.q(j);
        if (wg6VarQ != null) {
            boolean z2 = wg6VarQ instanceof ug6;
            gq1 gq1Var = gq1.HISTORY;
            t97 t97Var = w61VarO0.x0;
            we1 we1Var = w61VarO0.c;
            if (z2) {
                we1Var.l(((ug6) wg6VarQ).a, z, new u61(wg6VarQ, z, i));
                ((iq1) t97Var.getValue()).e(gq1Var, z);
                return;
            }
            if (wg6VarQ instanceof sg6) {
                sg6 sg6Var = (sg6) wg6VarQ;
                if (sg6Var.c) {
                    we1Var.j(sg6Var.e, true, z, false, new s16() { // from class: v61
                        @Override // defpackage.s16
                        public final Object invoke() {
                            switch (i) {
                                case 0:
                                    j61.c.P1().b(":call-join-link?link=".concat(((sg6) wg6VarQ).e), null);
                                    break;
                                default:
                                    j61.c.P1().b(":call-join-link?link=".concat(((tg6) wg6VarQ).a), null);
                                    break;
                            }
                            return jue.a;
                        }
                    });
                    iq1 iq1Var = (iq1) t97Var.getValue();
                    String strValueOf = String.valueOf(j);
                    iq1Var.getClass();
                    iq1.c(iq1Var, "GROUP_CALL_JOIN", strValueOf, null, null, null, null, true, 52);
                    return;
                }
            }
            if (wg6VarQ instanceof tg6) {
                final int i2 = 1;
                we1Var.j(((tg6) wg6VarQ).a, true, z, false, new s16() { // from class: v61
                    @Override // defpackage.s16
                    public final Object invoke() {
                        switch (i2) {
                            case 0:
                                j61.c.P1().b(":call-join-link?link=".concat(((sg6) wg6VarQ).e), null);
                                break;
                            default:
                                j61.c.P1().b(":call-join-link?link=".concat(((tg6) wg6VarQ).a), null);
                                break;
                        }
                        return jue.a;
                    }
                });
                ((iq1) t97Var.getValue()).e(gq1Var, z);
            }
        }
    }

    public synchronized void P(ov0 ov0Var, ax4 ax4Var) {
        ov0Var.getClass();
        if (!ax4.m0(ax4Var)) {
            throw new IllegalArgumentException();
        }
        ax4.d((ax4) ((HashMap) this.b).put(ov0Var, ax4.a(ax4Var)));
        D();
    }

    public synchronized void Q(ov0 ov0Var, ax4 ax4Var) {
        ov0Var.getClass();
        ax4Var.getClass();
        if (!ax4.m0(ax4Var)) {
            throw new IllegalArgumentException();
        }
        ax4 ax4Var2 = (ax4) ((HashMap) this.b).get(ov0Var);
        if (ax4Var2 == null) {
            return;
        }
        e13 e13VarO = e13.o(ax4Var2.a);
        e13 e13VarO2 = e13.o(ax4Var.a);
        if (e13VarO != null && e13VarO2 != null) {
            try {
                if (e13VarO.e0() == e13VarO2.e0()) {
                    ((HashMap) this.b).remove(ov0Var);
                    e13.S(e13VarO2);
                    e13.S(e13VarO);
                    ax4.d(ax4Var2);
                    D();
                }
            } finally {
                e13.S(e13VarO2);
                e13.S(e13VarO);
                ax4.d(ax4Var2);
            }
        }
    }

    public void R(boolean z) {
        qe4 qe4Var = (qe4) this.b;
        qe4Var.getClass();
        try {
            x3g x3gVar = (x3g) qe4Var.b;
            Parcel parcelG0 = x3gVar.G0();
            int i = u1g.a;
            parcelG0.writeInt(z ? 1 : 0);
            x3gVar.H0(parcelG0, 22);
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public int S(xu5 xu5Var) {
        String str = xu5Var.n;
        return (str == null || !c49.i(str)) ? qi0.b(0, 0, 0, 0) : oze.K(xu5Var.n) ? qi0.b(4, 0, 0, 0) : qi0.b(1, 0, 0, 0);
    }

    @Override // defpackage.h36
    public void a(Object obj) {
        xu5 xu5Var;
        switch (this.a) {
            case 18:
                Bitmap bitmap = (Bitmap) obj;
                ((sp6) this.b).h = 50;
                uu5 uu5Var = new uu5();
                uu5Var.t = bitmap.getHeight();
                uu5Var.s = bitmap.getWidth();
                uu5Var.m = c49.l("image/raw");
                uu5Var.z = z23.i;
                xu5 xu5Var2 = new xu5(uu5Var);
                if (((sp6) this.b).a && oze.a >= 34 && bitmap.hasGainmap()) {
                    uu5 uu5VarA = xu5Var2.a();
                    uu5VarA.m = c49.l("image/jpeg_r");
                    xu5Var = new xu5(uu5VarA);
                } else {
                    xu5Var = xu5Var2;
                }
                try {
                    ((sp6) this.b).d.g(2, xu5Var2);
                    ((sp6) this.b).e.submit(new px4(this, bitmap, xu5Var, 8));
                    break;
                } catch (RuntimeException e) {
                    ((sp6) this.b).d.d(ExportException.a(e, 1000));
                    return;
                }
                break;
            default:
                ((Runnable) this.b).run();
                break;
        }
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        switch (this.a) {
            case 8:
                np2 np2Var = (np2) obj;
                wy1 wy1Var = (wy1) this.b;
                wy1Var.getClass();
                if (np2Var.c != null) {
                    wy1Var.b().W(wy1Var.o, z52.b);
                    d0d d0dVar = wy1Var.a;
                    if (d0dVar == null) {
                        d0dVar = null;
                    }
                    bv2 bv2Var = (bv2) d0dVar.J.getValue();
                    ((aw2) bv2Var).l().c0(Collections.singletonList(np2Var.c));
                }
                tt0 tt0VarT = wy1Var.t();
                long j = wy1Var.b;
                tt0VarT.c(new op2(j));
                wy1Var.s().d(j);
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                Throwable th = (Throwable) obj;
                u16 u16Var = ((p14) this.b).c;
                if (u16Var != null) {
                    u16Var.invoke(th);
                    break;
                }
                break;
            default:
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    ((uc5) ((zs8) this.b).c.getValue()).d((ys8) it.next());
                }
                break;
        }
    }

    @Override // defpackage.lwa
    public void b() {
        ((v75) this.b).c(50L);
    }

    @Override // defpackage.l4f
    public void c(VideoFrameProcessingException videoFrameProcessingException) {
        pqe pqeVar = (pqe) this.b;
        pqeVar.getClass();
        pqeVar.Y.execute(new zo5(pqeVar, 29, videoFrameProcessingException));
    }

    @Override // defpackage.yc9
    public void close() {
        ((yc9) this.b).close();
    }

    @Override // defpackage.nl8
    public boolean d(pl8 pl8Var, MenuItem menuItem) {
        boolean z;
        boolean zOnMenuItemClick;
        l7 l7Var = ((ActionMenuView) this.b).D0;
        if (l7Var == null) {
            return false;
        }
        Toolbar toolbar = (Toolbar) ((c9) l7Var).b;
        Iterator it = ((CopyOnWriteArrayList) toolbar.Y0.b).iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (((mx5) it.next()).a.p(menuItem)) {
                z = true;
                break;
            }
        }
        if (z) {
            zOnMenuItemClick = true;
        } else {
            tle tleVar = toolbar.a1;
            zOnMenuItemClick = tleVar != null ? tleVar.onMenuItemClick(menuItem) : false;
        }
        return zOnMenuItemClick;
    }

    @Override // defpackage.h36
    public void e(Throwable th) {
        switch (this.a) {
            case 18:
                ((sp6) this.b).d.d(ExportException.a(th, 2000));
                break;
        }
    }

    @Override // defpackage.fwd
    public void f(hud hudVar) {
        k87 k87Var = ((xud) this.b).Y;
        k87Var.getClass();
        k77[] k77VarArr = KeyboardStickersWidget.x0;
        lyd lydVarN0 = k87Var.a.n0();
        qod qodVarD = xs7.D(lydVarN0.a, ((n3a) lydVarN0.b).b(), ru3.b, new iyd(lydVarN0, hudVar, null));
        lydVarN0.D0.o1(lydVarN0, lyd.F0[1], qodVarD);
    }

    @Override // defpackage.rpa
    public void g() {
        k77[] k77VarArr = GifViewerWidget.y0;
        GifViewerWidget gifViewerWidget = (GifViewerWidget) this.b;
        gifViewerWidget.q0().B(gifViewerWidget.m0(), gifViewerWidget.l0());
    }

    @Override // defpackage.yc9
    public void h(x29 x29Var) {
        ((yc9) this.b).h(x29Var);
    }

    @Override // defpackage.rpa
    public void i() {
        k77[] k77VarArr = GifViewerWidget.y0;
        Object targetController = ((GifViewerWidget) this.b).getTargetController();
        tpa tpaVar = targetController instanceof tpa ? (tpa) targetController : null;
        if (tpaVar != null) {
            ((ChatMediaViewerScreen) tpaVar).E0(false);
        }
    }

    @Override // defpackage.yc9
    public void j(oz5 oz5Var, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ((yc9) this.b).j(oz5Var, byteBuffer, bufferInfo);
    }

    @Override // defpackage.p8f
    public void k(VideoSink$VideoSinkException videoSink$VideoSinkException) {
        k38 k38Var = (k38) this.b;
        k38Var.O1 = k38Var.g(videoSink$VideoSinkException, videoSink$VideoSinkException.a, false, 7001);
    }

    @Override // defpackage.p8f
    public void l() {
        ((k38) this.b).L0(0, 1);
    }

    @Override // defpackage.fwd
    public void m(ktd ktdVar) {
        ((xud) this.b).Y.a(ktdVar);
    }

    @Override // defpackage.ta9
    public void n() {
        ((s16) this.b).invoke();
    }

    @Override // defpackage.l4f
    public void o(int i, int i2) {
        ((pqe) this.b).Y.execute(new as0(this, i, i2, 2));
    }

    @Override // defpackage.p8f
    public void onFirstFrameRendered() {
        k38 k38Var = (k38) this.b;
        oyb.l(k38Var.h2);
        Surface surface = k38Var.h2;
        v4b v4bVar = k38Var.W1;
        Handler handler = (Handler) v4bVar.b;
        if (handler != null) {
            handler.post(new v82(v4bVar, surface, SystemClock.elapsedRealtime(), 8));
        }
        k38Var.k2 = true;
    }

    @Override // defpackage.rpa
    public void p() {
        k77[] k77VarArr = GifViewerWidget.y0;
        GifViewerWidget gifViewerWidget = (GifViewerWidget) this.b;
        gifViewerWidget.q0().z(gifViewerWidget.m0(), gifViewerWidget.l0());
    }

    @Override // defpackage.ta9
    public void q() {
        ((s16) this.b).invoke();
    }

    @Override // defpackage.nl8
    public void r(pl8 pl8Var) {
        nl8 nl8Var = ((ActionMenuView) this.b).y0;
        if (nl8Var != null) {
            nl8Var.r(pl8Var);
        }
    }

    @Override // defpackage.yc9
    public oz5 s(xu5 xu5Var) {
        return ((yc9) this.b).s(xu5Var);
    }

    @Override // defpackage.fwd
    public void t(ktd ktdVar) {
        u68 u68Var = (u68) ((xud) this.b).Y.a.b.getValue();
        u68Var.getClass();
        r68 r68Var = new r68(ktdVar.a);
        l05 l05Var = u68Var.X;
        taf.o(l05Var, r68Var);
        taf.o(l05Var, q68.a);
    }

    @Override // defpackage.rl6
    public Uri u(String str) {
        str.getClass();
        if (str.equals("api")) {
            return ((t55) this.b).f().a();
        }
        throw new NoHttpApiEndpointException(str);
    }

    public c9 v(dv7 dv7Var) {
        f1g d1gVar;
        cv7 cv7Var = dv7Var.a;
        qe4 qe4Var = (qe4) this.b;
        qe4Var.getClass();
        try {
            a24.p(cv7Var, "MarkerOptions must not be null.");
            x3g x3gVar = (x3g) qe4Var.b;
            Parcel parcelG0 = x3gVar.G0();
            u1g.b(parcelG0, cv7Var);
            Parcel parcelR = x3gVar.R(parcelG0, 11);
            IBinder strongBinder = parcelR.readStrongBinder();
            int i = e1g.d;
            Object icVar = null;
            if (strongBinder == null) {
                d1gVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                d1gVar = iInterfaceQueryLocalInterface instanceof f1g ? (f1g) iInterfaceQueryLocalInterface : new d1g(strongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", 3);
            }
            parcelR.recycle();
            if (d1gVar != null) {
                icVar = cv7Var.F0 == 1 ? new ic(d1gVar) : new xu7(d1gVar);
            }
            return new c9(14, icVar);
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    @Override // defpackage.i8
    public void w(Object obj) {
        h8 h8Var = (h8) obj;
        c cVar = (c) this.b;
        qx5 qx5Var = (qx5) cVar.F.pollFirst();
        if (qx5Var == null) {
            return;
        }
        a aVarC = cVar.c.c(qx5Var.a);
        if (aVarC == null) {
            return;
        }
        aVarC.t0(qx5Var.b, h8Var.a, h8Var.b);
    }

    public void x() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(((HashMap) this.b).values());
            ((HashMap) this.b).clear();
        }
        for (int i = 0; i < arrayList.size(); i++) {
            ax4 ax4Var = (ax4) arrayList.get(i);
            if (ax4Var != null) {
                ax4Var.close();
            }
        }
    }

    @Override // defpackage.ta9
    public void z() {
        ((s16) this.b).invoke();
    }

    public mod(un6 un6Var) {
        this.a = 7;
        a24.o(un6Var);
        this.b = un6Var;
    }

    public mod(int i) {
        this.a = i;
        switch (i) {
            case 4:
                this.b = new ak0(1);
                break;
            case 29:
                this.b = new SparseArray();
                break;
        }
    }

    public mod(View view) {
        this.a = 26;
        if (Build.VERSION.SDK_INT >= 30) {
            mld mldVar = new mld(28, view);
            mldVar.c = view;
            this.b = mldVar;
            return;
        }
        this.b = new lhd(28, view);
    }

    public mod(WindowInsetsController windowInsetsController) {
        this.a = 26;
        mld mldVar = new mld(28, null);
        mldVar.o = windowInsetsController;
        this.b = mldVar;
    }
}
