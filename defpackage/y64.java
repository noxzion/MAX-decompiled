package defpackage;

import android.media.ResourceBusyException;
import android.media.UnsupportedSchemeException;
import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager$MissingSchemeDataException;
import com.google.android.exoplayer2.drm.DrmSession$DrmSessionException;
import com.google.android.exoplayer2.drm.UnsupportedDrmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* loaded from: classes.dex */
public final class y64 implements mo4 {
    public final UUID b;
    public final hs1 c;
    public final e06 d;
    public final HashMap e;
    public final boolean f;
    public final int[] g;
    public final boolean h;
    public final qe4 i;
    public final lk9 j;
    public final ea6 k;
    public final long l;
    public final ArrayList m;
    public final Set n;
    public final Set o;
    public int p;
    public l35 q;
    public u64 r;
    public u64 s;
    public Looper t;
    public Handler u;
    public int v;
    public byte[] w;
    public bza x;
    public volatile fx y;

    public y64(UUID uuid, e06 e06Var, HashMap map, boolean z, int[] iArr, boolean z2, lk9 lk9Var, long j) {
        hs1 hs1Var = nz5.X;
        uuid.getClass();
        swb.d("Use C.CLEARKEY_UUID instead", !vu0.b.equals(uuid));
        this.b = uuid;
        this.c = hs1Var;
        this.d = e06Var;
        this.e = map;
        this.f = z;
        this.g = iArr;
        this.h = z2;
        this.j = lk9Var;
        this.i = new qe4(15);
        this.k = new ea6(12, this);
        this.v = 0;
        this.m = new ArrayList();
        this.n = gp0.B();
        this.o = gp0.B();
        this.l = j;
    }

    public static boolean f(u64 u64Var) {
        if (u64Var.o == 1) {
            if (mze.a < 19) {
                return true;
            }
            DrmSession$DrmSessionException drmSession$DrmSessionExceptionD = u64Var.d();
            drmSession$DrmSessionExceptionD.getClass();
            if (drmSession$DrmSessionExceptionD.getCause() instanceof ResourceBusyException) {
                return true;
            }
        }
        return false;
    }

    public static ArrayList i(wn4 wn4Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(wn4Var.o);
        for (int i = 0; i < wn4Var.o; i++) {
            un4 un4Var = wn4Var.a[i];
            if ((un4Var.a(uuid) || (vu0.c.equals(uuid) && un4Var.a(vu0.b))) && (un4Var.X != null || z)) {
                arrayList.add(un4Var);
            }
        }
        return arrayList;
    }

    @Override // defpackage.mo4
    public final yn4 a(eo4 eo4Var, vu5 vu5Var) {
        swb.h(this.p > 0);
        swb.i(this.t);
        return e(this.t, eo4Var, vu5Var, true);
    }

    @Override // defpackage.mo4
    public final int b(vu5 vu5Var) {
        String str;
        l35 l35Var = this.q;
        l35Var.getClass();
        int iL = l35Var.l();
        wn4 wn4Var = vu5Var.D0;
        if (wn4Var == null) {
            int iG = b49.g(vu5Var.A0);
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
        if (!i(wn4Var, uuid, true).isEmpty()) {
            str = wn4Var.c;
            if (str == null && !"cenc".equals(str)) {
                if ("cbcs".equals(str)) {
                    if (mze.a >= 25) {
                        return iL;
                    }
                } else if (!"cbc1".equals(str) && !"cens".equals(str)) {
                    return iL;
                }
            }
        } else if (wn4Var.o == 1 && wn4Var.a[0].a(vu0.b)) {
            new StringBuilder(String.valueOf(uuid).length() + 72);
            str = wn4Var.c;
            return str == null ? iL : iL;
        }
        return 1;
    }

    @Override // defpackage.mo4
    public final void c(Looper looper, bza bzaVar) {
        synchronized (this) {
            try {
                Looper looper2 = this.t;
                if (looper2 == null) {
                    this.t = looper;
                    this.u = new Handler(looper);
                } else {
                    swb.h(looper2 == looper);
                    this.u.getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.x = bzaVar;
    }

    @Override // defpackage.mo4
    public final ko4 d(eo4 eo4Var, vu5 vu5Var) {
        swb.h(this.p > 0);
        swb.i(this.t);
        w64 w64Var = new w64(this, eo4Var);
        Handler handler = this.u;
        handler.getClass();
        handler.post(new dr1(w64Var, 19, vu5Var));
        return w64Var;
    }

    public final yn4 e(Looper looper, eo4 eo4Var, vu5 vu5Var, boolean z) {
        ArrayList arrayListI;
        if (this.y == null) {
            this.y = new fx(this, looper, 4);
        }
        wn4 wn4Var = vu5Var.D0;
        int i = 0;
        u64 u64VarH = null;
        if (wn4Var == null) {
            int iG = b49.g(vu5Var.A0);
            l35 l35Var = this.q;
            l35Var.getClass();
            if (l35Var.l() == 2 && iz5.d) {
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
            if (i == -1 || l35Var.l() == 1) {
                return null;
            }
            u64 u64Var = this.r;
            if (u64Var == null) {
                po5 po5Var = ws6.b;
                u64 u64VarH2 = h(e8c.X, true, null, z);
                this.m.add(u64VarH2);
                this.r = u64VarH2;
            } else {
                u64Var.g(null);
            }
            return this.r;
        }
        if (this.w == null) {
            arrayListI = i(wn4Var, this.b, false);
            if (arrayListI.isEmpty()) {
                String strValueOf = String.valueOf(this.b);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 29);
                sb.append("Media does not support uuid: ");
                sb.append(strValueOf);
                DefaultDrmSessionManager$MissingSchemeDataException defaultDrmSessionManager$MissingSchemeDataException = new DefaultDrmSessionManager$MissingSchemeDataException(sb.toString());
                oyb.b("DRM error", defaultDrmSessionManager$MissingSchemeDataException);
                if (eo4Var != null) {
                    eo4Var.e(defaultDrmSessionManager$MissingSchemeDataException);
                }
                return new zz4(new DrmSession$DrmSessionException(defaultDrmSessionManager$MissingSchemeDataException, 6003));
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
                u64 u64Var2 = (u64) it.next();
                if (mze.a(u64Var2.a, arrayListI)) {
                    u64VarH = u64Var2;
                    break;
                }
            }
        } else {
            u64VarH = this.s;
        }
        if (u64VarH == null) {
            u64VarH = h(arrayListI, false, eo4Var, z);
            if (!this.f) {
                this.s = u64VarH;
            }
            this.m.add(u64VarH);
        } else {
            u64VarH.g(eo4Var);
        }
        return u64VarH;
    }

    public final u64 g(List list, boolean z, eo4 eo4Var) {
        this.q.getClass();
        boolean z2 = this.h | z;
        l35 l35Var = this.q;
        int i = this.v;
        byte[] bArr = this.w;
        Looper looper = this.t;
        looper.getClass();
        bza bzaVar = this.x;
        bzaVar.getClass();
        u64 u64Var = new u64(this.b, l35Var, this.i, this.k, list, i, z2, z, bArr, this.e, this.d, looper, this.j, bzaVar);
        u64Var.g(eo4Var);
        if (this.l != -9223372036854775807L) {
            u64Var.g(null);
        }
        return u64Var;
    }

    public final u64 h(List list, boolean z, eo4 eo4Var, boolean z2) {
        u64 u64VarG = g(list, z, eo4Var);
        boolean zF = f(u64VarG);
        long j = this.l;
        Set set = this.o;
        if (zF && !set.isEmpty()) {
            rue it = gt6.j(set).iterator();
            while (it.hasNext()) {
                ((yn4) it.next()).f(null);
            }
            u64VarG.f(eo4Var);
            if (j != -9223372036854775807L) {
                u64VarG.f(null);
            }
            u64VarG = g(list, z, eo4Var);
        }
        if (!f(u64VarG) || !z2) {
            return u64VarG;
        }
        Set set2 = this.n;
        if (set2.isEmpty()) {
            return u64VarG;
        }
        rue it2 = gt6.j(set2).iterator();
        while (it2.hasNext()) {
            ((w64) it2.next()).release();
        }
        if (!set.isEmpty()) {
            rue it3 = gt6.j(set).iterator();
            while (it3.hasNext()) {
                ((yn4) it3.next()).f(null);
            }
        }
        u64VarG.f(eo4Var);
        if (j != -9223372036854775807L) {
            u64VarG.f(null);
        }
        return g(list, z, eo4Var);
    }

    public final void j() {
        if (this.q != null && this.p == 0 && this.m.isEmpty() && this.n.isEmpty()) {
            l35 l35Var = this.q;
            l35Var.getClass();
            l35Var.release();
            this.q = null;
        }
    }

    @Override // defpackage.mo4
    public final void prepare() throws UnsupportedDrmException {
        l35 g02Var;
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
                    try {
                        g02Var = new nz5(uuid, 0);
                    } catch (UnsupportedSchemeException e) {
                        throw new UnsupportedDrmException(e);
                    }
                } catch (Exception e2) {
                    throw new UnsupportedDrmException(e2);
                }
            } catch (UnsupportedDrmException unused) {
                new StringBuilder(String.valueOf(uuid).length() + 53);
                g02Var = new g02(10);
            }
            this.q = g02Var;
            g02Var.n(new lv1(13, this));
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
            ((u64) arrayList.get(i2)).g(null);
            i2++;
        }
    }

    @Override // defpackage.mo4
    public final void release() {
        int i = this.p - 1;
        this.p = i;
        if (i != 0) {
            return;
        }
        if (this.l != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.m);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((u64) arrayList.get(i2)).f(null);
            }
        }
        rue it = gt6.j(this.n).iterator();
        while (it.hasNext()) {
            ((w64) it.next()).release();
        }
        j();
    }
}
