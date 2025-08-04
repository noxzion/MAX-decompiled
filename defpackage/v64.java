package defpackage;

import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.exoplayer.drm.DrmSession$DrmSessionException;
import androidx.media3.exoplayer.drm.KeysExpiredException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* loaded from: classes.dex */
public final class v64 implements zn4 {
    public final List a;
    public final m35 b;
    public final nu7 c;
    public final za6 d;
    public final int e;
    public final boolean f;
    public final boolean g;
    public final HashMap h;
    public final au3 i;
    public final mk9 j;
    public final cza k;
    public final e06 l;
    public final UUID m;
    public final Looper n;
    public final fx o;
    public int p;
    public int q;
    public HandlerThread r;
    public r64 s;
    public mw3 t;
    public DrmSession$DrmSessionException u;
    public byte[] v;
    public byte[] w;
    public i35 x;
    public k35 y;

    public v64(UUID uuid, m35 m35Var, nu7 nu7Var, za6 za6Var, List list, int i, boolean z, boolean z2, byte[] bArr, HashMap map, e06 e06Var, Looper looper, mk9 mk9Var, cza czaVar) {
        if (i == 1 || i == 3) {
            bArr.getClass();
        }
        this.m = uuid;
        this.c = nu7Var;
        this.d = za6Var;
        this.b = m35Var;
        this.e = i;
        this.f = z;
        this.g = z2;
        if (bArr != null) {
            this.w = bArr;
            this.a = null;
        } else {
            list.getClass();
            this.a = Collections.unmodifiableList(list);
        }
        this.h = map;
        this.l = e06Var;
        this.i = new au3(1);
        this.j = mk9Var;
        this.k = czaVar;
        this.p = 2;
        this.n = looper;
        this.o = new fx(this, looper, 3);
    }

    @Override // defpackage.zn4
    public final UUID a() {
        p();
        return this.m;
    }

    @Override // defpackage.zn4
    public final boolean b() {
        p();
        return this.f;
    }

    @Override // defpackage.zn4
    public final boolean c(String str) {
        p();
        byte[] bArr = this.v;
        oyb.l(bArr);
        return this.b.e(bArr, str);
    }

    @Override // defpackage.zn4
    public final DrmSession$DrmSessionException d() {
        p();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override // defpackage.zn4
    public final mw3 e() {
        p();
        return this.t;
    }

    @Override // defpackage.zn4
    public final void f(fo4 fo4Var) {
        p();
        int i = this.q;
        if (i <= 0) {
            ez3.A("release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = 0;
            fx fxVar = this.o;
            int i3 = oze.a;
            fxVar.removeCallbacksAndMessages(null);
            r64 r64Var = this.s;
            synchronized (r64Var) {
                r64Var.removeCallbacksAndMessages(null);
                r64Var.b = true;
            }
            this.s = null;
            this.r.quit();
            this.r = null;
            this.t = null;
            this.u = null;
            this.x = null;
            this.y = null;
            byte[] bArr = this.v;
            if (bArr != null) {
                this.b.h(bArr);
                this.v = null;
            }
        }
        if (fo4Var != null) {
            au3 au3Var = this.i;
            synchronized (au3Var.b) {
                try {
                    Integer num = (Integer) au3Var.c.get(fo4Var);
                    if (num != null) {
                        ArrayList arrayList = new ArrayList(au3Var.X);
                        arrayList.remove(fo4Var);
                        au3Var.X = Collections.unmodifiableList(arrayList);
                        if (num.intValue() == 1) {
                            au3Var.c.remove(fo4Var);
                            HashSet hashSet = new HashSet(au3Var.o);
                            hashSet.remove(fo4Var);
                            au3Var.o = Collections.unmodifiableSet(hashSet);
                        } else {
                            au3Var.c.put(fo4Var, Integer.valueOf(num.intValue() - 1));
                        }
                    }
                } finally {
                }
            }
            if (this.i.a(fo4Var) == 0) {
                fo4Var.f();
            }
        }
        za6 za6Var = this.d;
        int i4 = this.q;
        z64 z64Var = (z64) za6Var.a;
        if (i4 == 1 && z64Var.p > 0 && z64Var.l != -9223372036854775807L) {
            z64Var.o.add(this);
            Handler handler = z64Var.u;
            handler.getClass();
            handler.postAtTime(new ds1(26, this), this, SystemClock.uptimeMillis() + z64Var.l);
        } else if (i4 == 0) {
            z64Var.m.remove(this);
            if (z64Var.r == this) {
                z64Var.r = null;
            }
            if (z64Var.s == this) {
                z64Var.s = null;
            }
            nu7 nu7Var = z64Var.i;
            HashSet hashSet2 = (HashSet) nu7Var.a;
            hashSet2.remove(this);
            if (((v64) nu7Var.b) == this) {
                nu7Var.b = null;
                if (!hashSet2.isEmpty()) {
                    v64 v64Var = (v64) hashSet2.iterator().next();
                    nu7Var.b = v64Var;
                    k35 k35VarMo28b = v64Var.b.mo28b();
                    v64Var.y = k35VarMo28b;
                    r64 r64Var2 = v64Var.s;
                    int i5 = oze.a;
                    k35VarMo28b.getClass();
                    r64Var2.getClass();
                    r64Var2.obtainMessage(1, new t64(yi7.b.getAndIncrement(), true, SystemClock.elapsedRealtime(), k35VarMo28b)).sendToTarget();
                }
            }
            if (z64Var.l != -9223372036854775807L) {
                Handler handler2 = z64Var.u;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                z64Var.o.remove(this);
            }
        }
        z64Var.j();
    }

    @Override // defpackage.zn4
    public final void g(fo4 fo4Var) {
        p();
        if (this.q < 0) {
            ez3.A("Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (fo4Var != null) {
            au3 au3Var = this.i;
            synchronized (au3Var.b) {
                try {
                    ArrayList arrayList = new ArrayList(au3Var.X);
                    arrayList.add(fo4Var);
                    au3Var.X = Collections.unmodifiableList(arrayList);
                    Integer num = (Integer) au3Var.c.get(fo4Var);
                    if (num == null) {
                        HashSet hashSet = new HashSet(au3Var.o);
                        hashSet.add(fo4Var);
                        au3Var.o = Collections.unmodifiableSet(hashSet);
                    }
                    au3Var.c.put(fo4Var, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
                } finally {
                }
            }
        }
        int i = this.q + 1;
        this.q = i;
        if (i == 1) {
            oyb.k(this.p == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new r64(this, this.r.getLooper(), 1);
            if (l()) {
                h(true);
            }
        } else if (fo4Var != null && i() && this.i.a(fo4Var) == 1) {
            fo4Var.d(this.p);
        }
        z64 z64Var = (z64) this.d.a;
        if (z64Var.l != -9223372036854775807L) {
            z64Var.o.remove(this);
            Handler handler = z64Var.u;
            handler.getClass();
            handler.removeCallbacksAndMessages(this);
        }
    }

    @Override // defpackage.zn4
    public final int getState() {
        p();
        return this.p;
    }

    public final void h(boolean z) {
        Pair pair;
        String str;
        long jMin;
        Set set;
        if (this.g) {
            return;
        }
        byte[] bArr = this.v;
        int i = oze.a;
        int i2 = this.e;
        if (i2 != 0 && i2 != 1) {
            if (i2 == 2) {
                if (this.w == null || o()) {
                    m(2, bArr, z);
                    return;
                }
                return;
            }
            if (i2 != 3) {
                return;
            }
            this.w.getClass();
            this.v.getClass();
            m(3, this.w, z);
            return;
        }
        if (this.w == null) {
            m(1, bArr, z);
            return;
        }
        if (this.p == 4 || o()) {
            if (yu0.d.equals(this.m)) {
                Map mapN = n();
                if (mapN == null) {
                    pair = null;
                } else {
                    long j = -9223372036854775807L;
                    try {
                        str = (String) mapN.get("LicenseDurationRemaining");
                    } catch (NumberFormatException unused) {
                    }
                    long j2 = str != null ? Long.parseLong(str) : -9223372036854775807L;
                    Long lValueOf = Long.valueOf(j2);
                    try {
                        String str2 = (String) mapN.get("PlaybackDurationRemaining");
                        if (str2 != null) {
                            j = Long.parseLong(str2);
                        }
                    } catch (NumberFormatException unused2) {
                    }
                    pair = new Pair(lValueOf, Long.valueOf(j));
                }
                pair.getClass();
                jMin = Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
            } else {
                jMin = Long.MAX_VALUE;
            }
            if (this.e == 0 && jMin <= 60) {
                ez3.v("Offline license has expired or will expire soon. Remaining seconds: " + jMin);
                m(2, bArr, z);
                return;
            }
            if (jMin <= 0) {
                j(new KeysExpiredException(), 2);
                return;
            }
            this.p = 4;
            au3 au3Var = this.i;
            synchronized (au3Var.b) {
                set = au3Var.o;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((fo4) it.next()).c();
            }
        }
    }

    public final boolean i() {
        int i = this.p;
        return i == 3 || i == 4;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(java.lang.Throwable r6, int r7) {
        /*
            r5 = this;
            androidx.media3.exoplayer.drm.DrmSession$DrmSessionException r0 = new androidx.media3.exoplayer.drm.DrmSession$DrmSessionException
            int r1 = defpackage.oze.a
            r2 = 21
            r3 = 1
            if (r1 < r2) goto L14
            boolean r2 = defpackage.qo4.a(r6)
            if (r2 == 0) goto L14
            int r7 = defpackage.qo4.b(r6)
            goto L5f
        L14:
            r2 = 23
            r4 = 6006(0x1776, float:8.416E-42)
            if (r1 < r2) goto L22
            boolean r1 = defpackage.so4.a(r6)
            if (r1 == 0) goto L22
        L20:
            r7 = r4
            goto L5f
        L22:
            boolean r1 = r6 instanceof android.media.NotProvisionedException
            r2 = 6002(0x1772, float:8.41E-42)
            if (r1 != 0) goto L57
            boolean r1 = defpackage.ct0.x(r6)
            if (r1 == 0) goto L2f
            goto L57
        L2f:
            boolean r1 = r6 instanceof android.media.DeniedByServerException
            if (r1 == 0) goto L36
            r7 = 6007(0x1777, float:8.418E-42)
            goto L5f
        L36:
            boolean r1 = r6 instanceof androidx.media3.exoplayer.drm.UnsupportedDrmException
            if (r1 == 0) goto L3d
            r7 = 6001(0x1771, float:8.409E-42)
            goto L5f
        L3d:
            boolean r1 = r6 instanceof androidx.media3.exoplayer.drm.DefaultDrmSessionManager$MissingSchemeDataException
            if (r1 == 0) goto L44
            r7 = 6003(0x1773, float:8.412E-42)
            goto L5f
        L44:
            boolean r1 = r6 instanceof androidx.media3.exoplayer.drm.KeysExpiredException
            if (r1 == 0) goto L4b
            r7 = 6008(0x1778, float:8.419E-42)
            goto L5f
        L4b:
            if (r7 != r3) goto L4e
            goto L20
        L4e:
            r1 = 2
            if (r7 != r1) goto L54
            r7 = 6004(0x1774, float:8.413E-42)
            goto L5f
        L54:
            r1 = 3
            if (r7 != r1) goto L59
        L57:
            r7 = r2
            goto L5f
        L59:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            r5.<init>()
            throw r5
        L5f:
            r0.<init>(r6, r7)
            r5.u = r0
            java.lang.String r7 = "DRM session error"
            defpackage.ez3.B(r7, r6)
            boolean r7 = r6 instanceof java.lang.Exception
            if (r7 == 0) goto L8f
            au3 r7 = r5.i
            java.lang.Object r0 = r7.b
            monitor-enter(r0)
            java.util.Set r7 = r7.o     // Catch: java.lang.Throwable -> L8c
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8c
            java.util.Iterator r7 = r7.iterator()
        L79:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto La3
            java.lang.Object r0 = r7.next()
            fo4 r0 = (defpackage.fo4) r0
            r1 = r6
            java.lang.Exception r1 = (java.lang.Exception) r1
            r0.e(r1)
            goto L79
        L8c:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8c
            throw r5
        L8f:
            boolean r7 = r6 instanceof java.lang.Error
            if (r7 == 0) goto Lab
            boolean r7 = defpackage.ct0.y(r6)
            if (r7 != 0) goto La3
            boolean r7 = defpackage.ct0.x(r6)
            if (r7 == 0) goto La0
            goto La3
        La0:
            java.lang.Error r6 = (java.lang.Error) r6
            throw r6
        La3:
            int r6 = r5.p
            r7 = 4
            if (r6 == r7) goto Laa
            r5.p = r3
        Laa:
            return
        Lab:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r7 = "Unexpected Throwable subclass"
            r5.<init>(r7, r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v64.j(java.lang.Throwable, int):void");
    }

    public final void k(Throwable th, boolean z) {
        if ((th instanceof NotProvisionedException) || ct0.x(th)) {
            this.c.z(this);
        } else {
            j(th, z ? 1 : 2);
        }
    }

    public final boolean l() {
        Set set;
        if (i()) {
            return true;
        }
        try {
            try {
                byte[] bArrD = this.b.d();
                this.v = bArrD;
                this.b.w(bArrD, this.k);
                this.t = this.b.mo29c(this.v);
                this.p = 3;
                au3 au3Var = this.i;
                synchronized (au3Var.b) {
                    set = au3Var.o;
                }
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    ((fo4) it.next()).d(3);
                }
                this.v.getClass();
                return true;
            } catch (Exception | NoSuchMethodError e) {
                if (ct0.x(e)) {
                    this.c.z(this);
                    return false;
                }
                j(e, 1);
                return false;
            }
        } catch (NotProvisionedException unused) {
            this.c.z(this);
            return false;
        }
    }

    public final void m(int i, byte[] bArr, boolean z) {
        try {
            i35 i35VarMo30k = this.b.mo30k(bArr, this.a, i, this.h);
            this.x = i35VarMo30k;
            r64 r64Var = this.s;
            int i2 = oze.a;
            i35VarMo30k.getClass();
            r64Var.getClass();
            r64Var.obtainMessage(2, new t64(yi7.b.getAndIncrement(), z, SystemClock.elapsedRealtime(), i35VarMo30k)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            k(e, true);
        }
    }

    public final Map n() {
        p();
        byte[] bArr = this.v;
        if (bArr == null) {
            return null;
        }
        return this.b.a(bArr);
    }

    public final boolean o() {
        try {
            this.b.g(this.v, this.w);
            return true;
        } catch (Exception | NoSuchMethodError e) {
            j(e, 1);
            return false;
        }
    }

    public final void p() {
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = this.n;
        if (threadCurrentThread != looper.getThread()) {
            ez3.k0("DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
