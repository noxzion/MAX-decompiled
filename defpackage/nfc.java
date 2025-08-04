package defpackage;

import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.ContentInfo;
import android.view.Window;
import android.widget.TextView;
import androidx.camera.camera2.internal.compat.quirk.AeFpsRangeLegacyQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.dash.DashManifestStaleException;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource$CleartextNotPermittedException;
import com.google.android.exoplayer2.upstream.Loader$UnexpectedLoaderException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.webrtc.CameraEnumerationAndroid;
import org.webrtc.CameraVideoCapturer;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.Size;

/* loaded from: classes.dex */
public final class nfc implements gm8, CameraVideoCapturer.CaptureFormatHelper, ek2, d13, up3, cj7, dja, i36, htd {
    public static volatile nfc Y;
    public static nfc c;
    public final /* synthetic */ int a;
    public Object b;
    public static final ofc o = new ofc(0, false, false, 0, 0);
    public static final Object X = new Object();

    public /* synthetic */ nfc(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public static synchronized nfc o() {
        try {
            if (c == null) {
                c = new nfc(0, false);
            }
        } catch (Throwable th) {
            throw th;
        }
        return c;
    }

    public static nfc p() {
        if (Y == null) {
            synchronized (X) {
                try {
                    if (Y == null) {
                        Y = new nfc(1);
                    }
                } finally {
                }
            }
        }
        nfc nfcVar = Y;
        a24.o(nfcVar);
        return nfcVar;
    }

    @Override // defpackage.i36, defpackage.zhd
    public void a(Object obj) {
        switch (this.a) {
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                y5c y5cVar = (y5c) this.b;
                y5cVar.i(y5cVar.T, y5cVar.S);
                break;
            default:
                break;
        }
    }

    @Override // defpackage.dja
    public Object b() {
        return this.b;
    }

    @Override // defpackage.up3
    public xp3 build() {
        return new xp3(new lv1(((ContentInfo.Builder) this.b).build()));
    }

    @Override // defpackage.up3
    public void c(Uri uri) {
        ((ContentInfo.Builder) this.b).setLinkUri(uri);
    }

    @Override // defpackage.dja
    public boolean d() {
        return true;
    }

    @Override // defpackage.i36
    public void e(Throwable th) {
        p7e p7eVar;
        switch (this.a) {
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                y5c y5cVar = (y5c) this.b;
                e07.p("In-progress recording shouldn't be null", y5cVar.q != null);
                if (y5cVar.q.A0) {
                    return;
                }
                Objects.toString(th);
                y5cVar.i(th, y5cVar.C == null ? 8 : 6);
                return;
            default:
                p7e p7eVar2 = (p7e) this.b;
                q7e q7eVar = (q7e) p7eVar2;
                synchronized (q7eVar.a) {
                    try {
                        List list = q7eVar.j;
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                ((xc4) it.next()).b();
                            }
                            q7eVar.j = null;
                        }
                    } finally {
                    }
                }
                q7eVar.t.d();
                s30 s30Var = p7eVar2.b;
                Iterator it2 = s30Var.l().iterator();
                while (it2.hasNext() && (p7eVar = (p7e) it2.next()) != p7eVar2) {
                    q7e q7eVar2 = (q7e) p7eVar;
                    synchronized (q7eVar2.a) {
                        try {
                            List list2 = q7eVar2.j;
                            if (list2 != null) {
                                Iterator it3 = list2.iterator();
                                while (it3.hasNext()) {
                                    ((xc4) it3.next()).b();
                                }
                                q7eVar2.j = null;
                            }
                        } finally {
                        }
                    }
                    q7eVar2.t.d();
                }
                synchronized (s30Var.b) {
                    ((LinkedHashSet) s30Var.X).remove(p7eVar2);
                }
                return;
        }
    }

    @Override // defpackage.gm8
    public void f(pl8 pl8Var, boolean z) {
        cn cnVar;
        pl8 pl8VarK = pl8Var.k();
        int i = 0;
        boolean z2 = pl8VarK != pl8Var;
        if (z2) {
            pl8Var = pl8VarK;
        }
        dn dnVar = (dn) this.b;
        cn[] cnVarArr = dnVar.a1;
        int length = cnVarArr != null ? cnVarArr.length : 0;
        while (true) {
            if (i < length) {
                cnVar = cnVarArr[i];
                if (cnVar != null && cnVar.h == pl8Var) {
                    break;
                } else {
                    i++;
                }
            } else {
                cnVar = null;
                break;
            }
        }
        if (cnVar != null) {
            if (!z2) {
                dnVar.q(cnVar, z);
            } else {
                dnVar.o(cnVar.a, cnVar, pl8VarK);
                dnVar.q(cnVar, true);
            }
        }
    }

    @Override // defpackage.cj7
    public void g(fj7 fj7Var, long j, long j2, boolean z) {
        ((ty3) this.b).r((mja) fj7Var, j, j2);
    }

    @Override // org.webrtc.CameraVideoCapturer.CaptureFormatHelper
    public CameraEnumerationAndroid.CaptureFormat.FramerateRange getClosestSupportedFramerateRange(List list, int i) {
        CameraEnumerationAndroid.CaptureFormat.FramerateRange closestSupportedFramerateRange = super.getClosestSupportedFramerateRange(list, i);
        String strConcat = "available fps ranges are ".concat(o23.c0(list, ", ", null, null, null, 62));
        xwb xwbVar = (xwb) this.b;
        xwbVar.log("CaptureFormatHelper", strConcat);
        xwbVar.log("CaptureFormatHelper", "closest frame rate range for requested " + i + " is " + closestSupportedFramerateRange);
        return closestSupportedFramerateRange;
    }

    @Override // org.webrtc.CameraVideoCapturer.CaptureFormatHelper
    public Size getClosestSupportedSize(List list, int i, int i2) {
        Size closestSupportedSize = super.getClosestSupportedSize(list, i, i2);
        String strConcat = "available frame sizes are ".concat(o23.c0(list, ", ", null, null, null, 62));
        xwb xwbVar = (xwb) this.b;
        xwbVar.log("CaptureFormatHelper", strConcat);
        xwbVar.log("CaptureFormatHelper", "closest frame size range for requested " + i + "x" + i2 + " is " + closestSupportedSize);
        return closestSupportedSize;
    }

    @Override // defpackage.up3
    public void h(ClipData clipData) {
        ((ContentInfo.Builder) this.b).setClip(clipData);
    }

    @Override // defpackage.dja
    public Object i() {
        return this.b;
    }

    @Override // defpackage.d13
    public void j() {
        ((zl3) this.b).getClass();
    }

    public Object k(Long l) {
        return (i22) ((aw2) ((bv2) ((t97) this.b).getValue())).m(l.longValue()).a.getValue();
    }

    @Override // defpackage.d13
    public void l(rcd rcdVar, Throwable th) {
        ((zl3) this.b).getClass();
        Object objB = rcdVar.b();
        m75.m("Fresco", "Finalized without closing: %x %x (type = %s).\nStack:\n%s", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(rcdVar)), objB != null ? objB.getClass().getName() : "<value is null>", th == null ? "" : Log.getStackTraceString(th));
    }

    @Override // defpackage.htd
    public void m(ktd ktdVar) {
        ((fwd) this.b).m(ktdVar);
    }

    public ci4 n(sh4 sh4Var) {
        ((zl3) this.b).getClass();
        int i = sh4Var.a;
        o3e o3eVar = sh4Var.c;
        String str = sh4Var.b;
        gk9 gk9Var = sh4Var.h;
        xq4 xq4Var = new xq4(i, o3eVar, str, gk9Var);
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        return new ci4(xq4Var, sh4Var.g, new p7(sh4Var.f, sh4Var.e, sh4Var.d), sh4Var.i, gk9Var, executorServiceNewSingleThreadExecutor);
    }

    @Override // defpackage.cj7
    public void q(fj7 fj7Var, long j, long j2) {
        mja mjaVar = (mja) fj7Var;
        ty3 ty3Var = (ty3) this.b;
        ty3Var.getClass();
        long j3 = mjaVar.a;
        xz3 xz3Var = mjaVar.b;
        esd esdVar = mjaVar.o;
        xi7 xi7Var = new xi7(j3, xz3Var, esdVar.c, esdVar.o, j, j2, esdVar.b);
        ty3Var.n.getClass();
        ty3Var.q.f(xi7Var, mjaVar.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        dy3 dy3Var = (dy3) mjaVar.Y;
        dy3 dy3Var2 = ty3Var.H;
        int size = dy3Var2 == null ? 0 : dy3Var2.m.size();
        long j4 = dy3Var.b(0).b;
        int i = 0;
        while (i < size && ty3Var.H.b(i).b < j4) {
            i++;
        }
        if (dy3Var.d) {
            if (size - i <= dy3Var.m.size()) {
                long j5 = ty3Var.N;
                if (j5 == -9223372036854775807L || dy3Var.h * 1000 > j5) {
                    ty3Var.M = 0;
                }
            }
            int i2 = ty3Var.M;
            ty3Var.M = i2 + 1;
            if (i2 < ty3Var.n.h(mjaVar.c)) {
                ty3Var.D.postDelayed(ty3Var.v, Math.min((ty3Var.M - 1) * 1000, 5000));
                return;
            } else {
                ty3Var.C = new DashManifestStaleException();
                return;
            }
        }
        ty3Var.H = dy3Var;
        ty3Var.I = dy3Var.d & ty3Var.I;
        ty3Var.J = j - j2;
        ty3Var.K = j;
        synchronized (ty3Var.t) {
            try {
                if (mjaVar.b.a == ty3Var.F) {
                    Uri uri = ty3Var.H.k;
                    if (uri == null) {
                        uri = mjaVar.o.c;
                    }
                    ty3Var.F = uri;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (size != 0) {
            ty3Var.O += i;
            ty3Var.s(true);
            return;
        }
        dy3 dy3Var3 = ty3Var.H;
        if (!dy3Var3.d) {
            ty3Var.s(true);
            return;
        }
        v4b v4bVar = dy3Var3.i;
        if (v4bVar == null) {
            ty3Var.q();
            return;
        }
        String str = (String) v4bVar.b;
        if (mze.a(str, "urn:mpeg:dash:utc:direct:2014") || mze.a(str, "urn:mpeg:dash:utc:direct:2012")) {
            try {
                ty3Var.L = mze.G((String) v4bVar.c) - ty3Var.K;
                ty3Var.s(true);
                return;
            } catch (ParserException e) {
                oyb.b("Failed to resolve time offset.", e);
                ty3Var.s(true);
                return;
            }
        }
        if (mze.a(str, "urn:mpeg:dash:utc:http-iso:2014") || mze.a(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            mja mjaVar2 = new mja(ty3Var.z, Uri.parse((String) v4bVar.c), 5, new ry3());
            ty3Var.q.k(new xi7(mjaVar2.a, mjaVar2.b, ty3Var.A.G(mjaVar2, new za6(ty3Var), 1)), mjaVar2.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
            return;
        }
        if (mze.a(str, "urn:mpeg:dash:utc:http-xsdate:2014") || mze.a(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            mja mjaVar3 = new mja(ty3Var.z, Uri.parse((String) v4bVar.c), 5, new qr4(9));
            ty3Var.q.k(new xi7(mjaVar3.a, mjaVar3.b, ty3Var.A.G(mjaVar3, new za6(ty3Var), 1)), mjaVar3.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        } else if (mze.a(str, "urn:mpeg:dash:utc:ntp:2014") || mze.a(str, "urn:mpeg:dash:utc:ntp:2012")) {
            ty3Var.q();
        } else {
            oyb.b("Failed to resolve time offset.", new IOException("Unsupported UTC timing scheme"));
            ty3Var.s(true);
        }
    }

    public void r(Context context, ServiceConnection serviceConnection) {
        if (!(serviceConnection instanceof l5g)) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.b;
            if (concurrentHashMap.containsKey(serviceConnection)) {
                try {
                    try {
                        context.unbindService((ServiceConnection) concurrentHashMap.get(serviceConnection));
                    } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
                    }
                    return;
                } finally {
                    concurrentHashMap.remove(serviceConnection);
                }
            }
        }
        try {
            context.unbindService(serviceConnection);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused2) {
        }
    }

    public boolean s(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i, Executor executor) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((((Context) suf.a(context).b).getPackageManager().getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (serviceConnection instanceof l5g) {
            if (executor == null) {
                executor = null;
            }
            return executor != null ? context.bindService(intent, i, executor, serviceConnection) : context.bindService(intent, serviceConnection, i);
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.b;
        ServiceConnection serviceConnection2 = (ServiceConnection) concurrentHashMap.putIfAbsent(serviceConnection, serviceConnection);
        if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
            String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction());
        }
        if (executor == null) {
            executor = null;
        }
        try {
            boolean zBindService = executor != null ? context.bindService(intent, i, executor, serviceConnection) : context.bindService(intent, serviceConnection, i);
            if (zBindService) {
                return zBindService;
            }
            concurrentHashMap.remove(serviceConnection, serviceConnection);
            return false;
        } catch (Throwable th) {
            concurrentHashMap.remove(serviceConnection, serviceConnection);
            throw th;
        }
    }

    @Override // defpackage.up3
    public void setExtras(Bundle bundle) {
        ((ContentInfo.Builder) this.b).setExtras(bundle);
    }

    @Override // defpackage.up3
    public void setFlags(int i) {
        ((ContentInfo.Builder) this.b).setFlags(i);
    }

    @Override // defpackage.htd
    public void t(ktd ktdVar) {
        ((fwd) this.b).t(ktdVar);
    }

    @Override // defpackage.gm8
    public boolean x(pl8 pl8Var) {
        Window.Callback callback;
        if (pl8Var != pl8Var.k()) {
            return true;
        }
        dn dnVar = (dn) this.b;
        if (!dnVar.U0 || (callback = dnVar.A0.getCallback()) == null || dnVar.f1) {
            return true;
        }
        callback.onMenuOpened(108, pl8Var);
        return true;
    }

    @Override // defpackage.cj7
    public sz0 y(fj7 fj7Var, long j, long j2, IOException iOException, int i) {
        long jMin;
        mja mjaVar = (mja) fj7Var;
        ty3 ty3Var = (ty3) this.b;
        ty3Var.getClass();
        long j3 = mjaVar.a;
        esd esdVar = mjaVar.o;
        xi7 xi7Var = new xi7(j3, mjaVar.b, esdVar.c, esdVar.o, j, j2, esdVar.b);
        ty3Var.n.getClass();
        if ((iOException instanceof ParserException) || (iOException instanceof FileNotFoundException) || (iOException instanceof HttpDataSource$CleartextNotPermittedException) || (iOException instanceof Loader$UnexpectedLoaderException)) {
            jMin = -9223372036854775807L;
            break;
        }
        int i2 = DataSourceException.b;
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof DataSourceException) && ((DataSourceException) cause).a == 2008) {
                jMin = -9223372036854775807L;
                break;
            }
        }
        jMin = Math.min((i - 1) * 1000, 5000);
        sz0 sz0VarQ = jMin == -9223372036854775807L ? jj7.Y : jj7.q(jMin, false);
        ty3Var.q.i(xi7Var, mjaVar.c, iOException, !sz0VarQ.a());
        return sz0VarQ;
    }

    public /* synthetic */ nfc(int i, boolean z) {
        this.a = i;
    }

    public nfc(int i) {
        this.a = i;
        switch (i) {
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                this.b = new q16(5, 0, (byte) 0);
                break;
            case 25:
                this.b = (ExtraCroppingQuirk) zf4.a.j(ExtraCroppingQuirk.class);
                break;
            case 26:
                this.b = new j06();
                break;
            default:
                this.b = new ConcurrentHashMap();
                break;
        }
    }

    public nfc(xe6 xe6Var) {
        this.a = 2;
        AeFpsRangeLegacyQuirk aeFpsRangeLegacyQuirk = (AeFpsRangeLegacyQuirk) xe6Var.j(AeFpsRangeLegacyQuirk.class);
        if (aeFpsRangeLegacyQuirk == null) {
            this.b = null;
        } else {
            this.b = aeFpsRangeLegacyQuirk.a;
        }
    }

    public nfc(TextView textView) {
        this.a = 15;
        e07.o(textView, "textView cannot be null");
        this.b = new hv4(textView);
    }

    public nfc(ClipData clipData, int i) {
        this.a = 11;
        this.b = p20.k(clipData, i);
    }

    public nfc(xp3 xp3Var) {
        this.a = 11;
        tp3.m();
        ContentInfo contentInfoI = xp3Var.a.i();
        Objects.requireNonNull(contentInfoI);
        this.b = tp3.j(p20.m(contentInfoI));
    }
}
