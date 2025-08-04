package defpackage;

import android.media.browse.MediaBrowser;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.service.media.MediaBrowserService;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicReference;
import one.me.calls.ui.view.mode.grid.CallGridLayoutManager;
import one.me.chatmedia.viewer.ChatMediaViewerScreen;
import one.me.chatmedia.viewer.video.VideoViewerWidget;
import org.webrtc.audio.JavaAudioDeviceModule;

/* loaded from: classes2.dex */
public final class e3 implements pu, h67, o51, yj1, uw9, p0c, dj7, sj4, au, of3, om7, JavaAudioDeviceModule.AudioRecordSampleHook, m9f, oye {
    public static e3 b;
    public Object a;

    public /* synthetic */ e3(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.dj7
    public void E(gj7 gj7Var, long j, long j2) {
        nja njaVar = (nja) gj7Var;
        uy3 uy3Var = (uy3) this.a;
        uy3Var.getClass();
        long j3 = njaVar.a;
        Uri uri = njaVar.o.c;
        yi7 yi7Var = new yi7(j2);
        uy3Var.m.getClass();
        uy3Var.q.z(yi7Var, njaVar.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        uy3Var.L = ((Long) njaVar.Y).longValue() - j;
        uy3Var.y(true);
    }

    @Override // defpackage.pu
    public jue J(long j, List list) {
        ((a73) ((z63) this.a)).makeCompleting$kotlinx_coroutines_core(list);
        return jue.a;
    }

    @Override // defpackage.uw9
    public nsf M(View view, nsf nsfVar) {
        n23 n23Var = (n23) this.a;
        n23Var.getClass();
        WeakHashMap weakHashMap = eaf.a;
        nsf nsfVar2 = n23Var.getFitsSystemWindows() ? nsfVar : null;
        if (!Objects.equals(n23Var.S0, nsfVar2)) {
            n23Var.S0 = nsfVar2;
            n23Var.requestLayout();
        }
        return nsfVar.a.c();
    }

    @Override // defpackage.n0c
    public Object T0(Object obj, k77 k77Var) {
        return (g37) ((AtomicReference) this.a).get();
    }

    @Override // defpackage.dj7
    public sz0 U(gj7 gj7Var, long j, long j2, IOException iOException, int i) {
        nja njaVar = (nja) gj7Var;
        uy3 uy3Var = (uy3) this.a;
        uy3Var.getClass();
        long j3 = njaVar.a;
        Uri uri = njaVar.o.c;
        uy3Var.q.C(new yi7(j2), njaVar.c, iOException, true);
        uy3Var.m.getClass();
        uy3Var.x(iOException);
        return ul7.X;
    }

    public e13 a(int i) {
        return ((rm0) ((te) this.a).b).v(i);
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        zz6 zz6Var = (zz6) this.a;
        zz6Var.d.f(zz6Var);
        zz6Var.l.compareAndSet(true, false);
    }

    @Override // defpackage.au
    public ch7 apply(Object obj) {
        return ct0.w(((t26) this.a).apply(obj));
    }

    @Override // defpackage.sj4
    public void b() {
        ygd ygdVar = (ygd) ((vj4) this.a).e;
        ygdVar.getClass();
        k77[] k77VarArr = VideoViewerWidget.y0;
        i9f i9fVarN0 = ((VideoViewerWidget) ygdVar.a).n0();
        if (i9fVarN0 != null) {
            ((ChatMediaViewerScreen) i9fVarN0).E0(true);
        }
    }

    @Override // defpackage.sj4
    public void c(int i) {
        vj4.a((vj4) this.a, false, i * 10);
    }

    @Override // defpackage.m9f
    public int d(View view) {
        n6c n6cVar = (n6c) view.getLayoutParams();
        ((a) this.a).getClass();
        return a.B(view) - ((ViewGroup.MarginLayoutParams) n6cVar).leftMargin;
    }

    public void e(String str) {
        udd.n(((f3) this.a).e, str);
    }

    public void f(Object obj) {
        boolean z = obj instanceof List;
        ArrayList arrayList = null;
        MediaBrowserService.Result result = (MediaBrowserService.Result) this.a;
        if (!z) {
            if (!(obj instanceof Parcel)) {
                result.sendResult(null);
                return;
            }
            Parcel parcel = (Parcel) obj;
            parcel.setDataPosition(0);
            result.sendResult(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
            parcel.recycle();
            return;
        }
        List<Parcel> list = (List) obj;
        if (list != null) {
            arrayList = new ArrayList(list.size());
            for (Parcel parcel2 : list) {
                parcel2.setDataPosition(0);
                arrayList.add((MediaBrowser.MediaItem) MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel2));
                parcel2.recycle();
            }
        }
        result.sendResult(arrayList);
    }

    public vn1 g(Object obj) {
        gt0.i();
        return hwf.f(new w48(this, 16, obj));
    }

    @Override // defpackage.o51
    public int h() {
        return ((CallGridLayoutManager) this.a).M.getResources().getDisplayMetrics().heightPixels;
    }

    @Override // defpackage.m9f
    public int i() {
        return ((a) this.a).J();
    }

    @Override // defpackage.om7
    public void j() {
        try {
            ((of3) this.a).accept(Boolean.TRUE);
        } catch (Throwable th) {
            udd.s("mm7", "checkLocationSettingsAndPermissions", th);
        }
    }

    @Override // defpackage.om7
    public void k(Exception exc) {
        try {
            ((of3) this.a).accept(Boolean.FALSE);
        } catch (Throwable th) {
            udd.s("mm7", "checkLocationSettingsAndPermissions", th);
        }
    }

    @Override // defpackage.m9f
    public int l() {
        a aVar = (a) this.a;
        return aVar.n - aVar.K();
    }

    @Override // defpackage.m9f
    public View m(int i) {
        return ((a) this.a).v(i);
    }

    @Override // defpackage.m9f
    public int n(View view) {
        n6c n6cVar = (n6c) view.getLayoutParams();
        ((a) this.a).getClass();
        return a.E(view) + ((ViewGroup.MarginLayoutParams) n6cVar).rightMargin;
    }

    @Override // defpackage.q55
    public ob9 o() {
        return (fc9) this.a;
    }

    @Override // defpackage.p0c
    public void o1(Object obj, k77 k77Var, Object obj2) {
        g37 g37Var = (g37) ((AtomicReference) this.a).accumulateAndGet((g37) obj2, new lu3());
        if (g37Var != null) {
            g37Var.start();
        }
    }

    @Override // org.webrtc.audio.JavaAudioDeviceModule.AudioRecordSampleHook
    public void onWebRtcAudioRecordSamplesReady(int i, int i2, int i3, byte[] bArr, int i4, int i5) {
        gia eiaVar;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (i == 2) {
            eiaVar = new eia(i5 >> 1, i4, 0, bArr);
        } else if (i == 3) {
            eiaVar = new eia(i5, i4, 1, bArr);
        } else {
            if (i != 4) {
                throw new IllegalArgumentException(rf0.f(i, "Audio format ", " is not supported. Please, use PCM 8 bit / 16 bit / float"));
            }
            eiaVar = new fia(bArr, i4, i5);
        }
        Iterator it = ((CopyOnWriteArraySet) this.a).iterator();
        while (it.hasNext()) {
            mwf mwfVar = (mwf) it.next();
            if (mwfVar.c < jElapsedRealtime) {
                mwfVar.c = mwfVar.b + jElapsedRealtime;
                mwfVar.a.onSample(i, i2, i3, eiaVar);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0063  */
    @Override // defpackage.h67
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object parse(defpackage.m67 r8) {
        /*
            r7 = this;
            java.lang.Object r7 = r7.a
            il[] r7 = (defpackage.il[]) r7
            int r0 = r7.length
            nu7[] r0 = new defpackage.nu7[r0]
            r8.u()
            int r1 = r7.length
            r2 = 0
        Lc:
            if (r2 >= r1) goto L74
            r3 = r7[r2]
            r8.s()
            java.lang.String r4 = r8.T()
            int r5 = r4.hashCode()
            r6 = 3548(0xddc, float:4.972E-42)
            if (r5 == r6) goto L45
            r6 = 3135262(0x2fd71e, float:4.393438E-39)
            if (r5 == r6) goto L25
            goto L63
        L25:
            java.lang.String r5 = "fail"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L2e
            goto L63
        L2e:
            yk r4 = r3.b
            h67 r4 = r4.getFailParser()
            java.lang.Object r4 = r4.parse(r8)
            ru.ok.android.api.core.ApiInvocationException r4 = (ru.ok.android.api.core.ApiInvocationException) r4
            nu7 r4 = new nu7
            jl r5 = new jl
            r5.<init>()
            r4.<init>(r3, r5)
            goto L6c
        L45:
            java.lang.String r5 = "ok"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L63
            zw2 r4 = new zw2
            r4.<init>(r8)
            yk r5 = r3.b
            h67 r5 = r5.getOkParser()
            java.lang.Object r4 = r5.parse(r4)
            nu7 r5 = new nu7
            r5.<init>(r3, r4)
            r4 = r5
            goto L6c
        L63:
            r8.z()
            nu7 r4 = new nu7
            r5 = 0
            r4.<init>(r3, r5)
        L6c:
            r8.q()
            r0[r2] = r4
            int r2 = r2 + 1
            goto Lc
        L74:
            r8.t()
            xj0 r7 = new xj0
            r7.<init>(r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e3.parse(m67):java.lang.Object");
    }

    @Override // defpackage.oye
    public pye r() {
        return new ozd(hga.a((fc9) this.a));
    }

    @Override // defpackage.dj7
    public void x(gj7 gj7Var, long j, long j2, boolean z) {
        ((uy3) this.a).w((nja) gj7Var, j, j2);
    }

    public e3(int i) {
        switch (i) {
            case 23:
                this.a = new v2b(1);
                break;
            case 27:
                this.a = new Object();
                new Handler(Looper.getMainLooper(), new ald(0, this));
                break;
            default:
                this.a = new CopyOnWriteArraySet();
                break;
        }
    }

    public e3(fc9 fc9Var) {
        Object objH;
        this.a = fc9Var;
        Object objH2 = null;
        try {
            objH = fc9Var.h(gde.d0);
        } catch (IllegalArgumentException unused) {
            objH = null;
        }
        Class cls = (Class) objH;
        if (cls != null && !cls.equals(nzd.class)) {
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
        ((fc9) this.a).j(pye.s0, rye.X);
        z80 z80Var = gde.d0;
        fc9 fc9Var2 = (fc9) this.a;
        fc9Var2.j(z80Var, nzd.class);
        try {
            objH2 = fc9Var2.h(gde.c0);
        } catch (IllegalArgumentException unused2) {
        }
        if (objH2 == null) {
            fc9Var2.j(gde.c0, nzd.class.getCanonicalName() + "-" + UUID.randomUUID());
        }
    }
}
