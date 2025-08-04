package defpackage;

import android.media.ResourceBusyException;
import android.media.UnsupportedSchemeException;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager$MissingSchemeDataException;
import androidx.media3.exoplayer.drm.DrmSession$DrmSessionException;
import androidx.media3.exoplayer.drm.UnsupportedDrmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* loaded from: classes.dex */
public final class z64 implements no4 {
    public final UUID b;
    public final hs1 c;
    public final e06 d;
    public final HashMap e;
    public final boolean f;
    public final int[] g;
    public final boolean h;
    public final nu7 i;
    public final mk9 j;
    public final za6 k;
    public final long l;
    public final ArrayList m;
    public final Set n;
    public final Set o;
    public int p;
    public m35 q;
    public v64 r;
    public v64 s;
    public Looper t;
    public Handler u;
    public int v;
    public byte[] w;
    public cza x;
    public volatile fx y;

    public z64(UUID uuid, e06 e06Var, HashMap map, boolean z, int[] iArr, boolean z2, mk9 mk9Var, long j) {
        hs1 hs1Var = nz5.Y;
        uuid.getClass();
        oyb.c("Use C.CLEARKEY_UUID instead", !yu0.b.equals(uuid));
        this.b = uuid;
        this.c = hs1Var;
        this.d = e06Var;
        this.e = map;
        this.f = z;
        this.g = iArr;
        this.h = z2;
        this.j = mk9Var;
        this.i = new nu7(15, false);
        this.k = new za6(this);
        this.v = 0;
        this.m = new ArrayList();
        this.n = gp0.B();
        this.o = gp0.B();
        this.l = j;
    }

    public static boolean f(v64 v64Var) {
        v64Var.p();
        if (v64Var.p != 1) {
            return false;
        }
        DrmSession$DrmSessionException drmSession$DrmSessionExceptionD = v64Var.d();
        drmSession$DrmSessionExceptionD.getClass();
        Throwable cause = drmSession$DrmSessionExceptionD.getCause();
        return (cause instanceof ResourceBusyException) || ct0.y(cause);
    }

    public static ArrayList i(xn4 xn4Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(xn4Var.o);
        for (int i = 0; i < xn4Var.o; i++) {
            vn4 vn4Var = xn4Var.a[i];
            if ((vn4Var.a(uuid) || (yu0.c.equals(uuid) && vn4Var.a(yu0.b))) && (vn4Var.X != null || z)) {
                arrayList.add(vn4Var);
            }
        }
        return arrayList;
    }

    @Override // defpackage.no4
    public final zn4 a(fo4 fo4Var, xu5 xu5Var) {
        k(false);
        oyb.k(this.p > 0);
        oyb.l(this.t);
        return e(this.t, fo4Var, xu5Var, true);
    }

    @Override // defpackage.no4
    public final lo4 b(fo4 fo4Var, xu5 xu5Var) {
        oyb.k(this.p > 0);
        oyb.l(this.t);
        x64 x64Var = new x64(this, fo4Var);
        Handler handler = this.u;
        handler.getClass();
        handler.post(new dr1(x64Var, 20, xu5Var));
        return x64Var;
    }

    @Override // defpackage.no4
    public final void c(Looper looper, cza czaVar) {
        synchronized (this) {
            try {
                Looper looper2 = this.t;
                if (looper2 == null) {
                    this.t = looper;
                    this.u = new Handler(looper);
                } else {
                    oyb.k(looper2 == looper);
                    this.u.getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.x = czaVar;
    }

    @Override // defpackage.no4
    public final int d(xu5 xu5Var) {
        String str;
        k(false);
        m35 m35Var = this.q;
        m35Var.getClass();
        int iL = m35Var.l();
        xn4 xn4Var = xu5Var.r;
        if (xn4Var == null) {
            int iG = c49.g(xu5Var.n);
            int i = 0;
            while (true) {
                int[] iArr = this.g;
                if (i >= iArr.length) {
                    i = -1;
                    break;
                }
                if (iArr[i] == iG) {
                    break;
                }
                i++;
            }
            if (i != -1) {
                return iL;
            }
            return 0;
        }
        if (this.w != null) {
            return iL;
        }
        UUID uuid = this.b;
        if (!i(xn4Var, uuid, true).isEmpty()) {
            str = xn4Var.c;
            if (str == null && !"cenc".equals(str)) {
                if ("cbcs".equals(str)) {
                    if (oze.a >= 25) {
                        return iL;
                    }
                } else if (!"cbc1".equals(str) && !"cens".equals(str)) {
                    return iL;
                }
            }
        } else if (xn4Var.o == 1 && xn4Var.a[0].a(yu0.b)) {
            ez3.j0("DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
            str = xn4Var.c;
            return str == null ? iL : iL;
        }
        return 1;
    }

    public final zn4 e(Looper looper, fo4 fo4Var, xu5 xu5Var, boolean z) {
        ArrayList arrayListI;
        if (this.y == null) {
            this.y = new fx(this, looper, 5);
        }
        xn4 xn4Var = xu5Var.r;
        int i = 0;
        v64 v64VarH = null;
        if (xn4Var == null) {
            int iG = c49.g(xu5Var.n);
            m35 m35Var = this.q;
            m35Var.getClass();
            if (m35Var.l() == 2 && jz5.c) {
                return null;
            }
            int[] iArr = this.g;
            while (true) {
                if (i >= iArr.length) {
                    i = -1;
                    break;
                }
                if (iArr[i] == iG) {
                    break;
                }
                i++;
            }
            if (i == -1 || m35Var.l() == 1) {
                return null;
            }
            v64 v64Var = this.r;
            if (v64Var == null) {
                po5 po5Var = ws6.b;
                v64 v64VarH2 = h(e8c.X, true, null, z);
                this.m.add(v64VarH2);
                this.r = v64VarH2;
            } else {
                v64Var.g(null);
            }
            return this.r;
        }
        if (this.w == null) {
            arrayListI = i(xn4Var, this.b, false);
            if (arrayListI.isEmpty()) {
                DefaultDrmSessionManager$MissingSchemeDataException defaultDrmSessionManager$MissingSchemeDataException = new DefaultDrmSessionManager$MissingSchemeDataException("Media does not support uuid: " + this.b);
                ez3.B("DRM error", defaultDrmSessionManager$MissingSchemeDataException);
                if (fo4Var != null) {
                    fo4Var.e(defaultDrmSessionManager$MissingSchemeDataException);
                }
                return new a05(new DrmSession$DrmSessionException(defaultDrmSessionManager$MissingSchemeDataException, 6003));
            }
        } else {
            arrayListI = null;
        }
        if (this.f) {
            Iterator it = this.m.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                v64 v64Var2 = (v64) it.next();
                if (oze.a(v64Var2.a, arrayListI)) {
                    v64VarH = v64Var2;
                    break;
                }
            }
        } else {
            v64VarH = this.s;
        }
        if (v64VarH == null) {
            v64VarH = h(arrayListI, false, fo4Var, z);
            if (!this.f) {
                this.s = v64VarH;
            }
            this.m.add(v64VarH);
        } else {
            v64VarH.g(fo4Var);
        }
        return v64VarH;
    }

    public final v64 g(List list, boolean z, fo4 fo4Var) {
        this.q.getClass();
        boolean z2 = this.h | z;
        m35 m35Var = this.q;
        int i = this.v;
        byte[] bArr = this.w;
        Looper looper = this.t;
        looper.getClass();
        cza czaVar = this.x;
        czaVar.getClass();
        v64 v64Var = new v64(this.b, m35Var, this.i, this.k, list, i, z2, z, bArr, this.e, this.d, looper, this.j, czaVar);
        v64Var.g(fo4Var);
        if (this.l != -9223372036854775807L) {
            v64Var.g(null);
        }
        return v64Var;
    }

    public final v64 h(List list, boolean z, fo4 fo4Var, boolean z2) {
        v64 v64VarG = g(list, z, fo4Var);
        boolean zF = f(v64VarG);
        long j = this.l;
        Set set = this.o;
        if (zF && !set.isEmpty()) {
            rue it = gt6.j(set).iterator();
            while (it.hasNext()) {
                ((zn4) it.next()).f(null);
            }
            v64VarG.f(fo4Var);
            if (j != -9223372036854775807L) {
                v64VarG.f(null);
            }
            v64VarG = g(list, z, fo4Var);
        }
        if (!f(v64VarG) || !z2) {
            return v64VarG;
        }
        Set set2 = this.n;
        if (set2.isEmpty()) {
            return v64VarG;
        }
        rue it2 = gt6.j(set2).iterator();
        while (it2.hasNext()) {
            ((x64) it2.next()).release();
        }
        if (!set.isEmpty()) {
            rue it3 = gt6.j(set).iterator();
            while (it3.hasNext()) {
                ((zn4) it3.next()).f(null);
            }
        }
        v64VarG.f(fo4Var);
        if (j != -9223372036854775807L) {
            v64VarG.f(null);
        }
        return g(list, z, fo4Var);
    }

    public final void j() {
        if (this.q != null && this.p == 0 && this.m.isEmpty() && this.n.isEmpty()) {
            m35 m35Var = this.q;
            m35Var.getClass();
            m35Var.release();
            this.q = null;
        }
    }

    public final void k(boolean z) {
        if (z && this.t == null) {
            ez3.k0("DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = this.t;
        looper.getClass();
        if (threadCurrentThread != looper.getThread()) {
            ez3.k0("DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.t.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // defpackage.no4
    public final void prepare() throws UnsupportedDrmException {
        m35 oa2Var;
        k(true);
        int i = this.p;
        this.p = i + 1;
        if (i != 0) {
            return;
        }
        if (this.q == null) {
            UUID uuid = this.b;
            getClass();
            try {
                try {
                    oa2Var = new nz5(uuid, 1);
                } catch (UnsupportedSchemeException e) {
                    throw new UnsupportedDrmException(e);
                } catch (Exception e2) {
                    throw new UnsupportedDrmException(e2);
                }
            } catch (UnsupportedDrmException unused) {
                ez3.A("Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                oa2Var = new oa2();
            }
            this.q = oa2Var;
            oa2Var.o(new mv4(11, this));
            return;
        }
        if (this.l == -9223372036854775807L) {
            return;
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.m;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((v64) arrayList.get(i2)).g(null);
            i2++;
        }
    }

    @Override // defpackage.no4
    public final void release() {
        k(true);
        int i = this.p - 1;
        this.p = i;
        if (i != 0) {
            return;
        }
        if (this.l != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.m);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((v64) arrayList.get(i2)).f(null);
            }
        }
        rue it = gt6.j(this.n).iterator();
        while (it.hasNext()) {
            ((x64) it.next()).release();
        }
        j();
    }
}
