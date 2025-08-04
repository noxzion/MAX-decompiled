package defpackage;

import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.drm.DrmSession$DrmSessionException;
import com.google.android.exoplayer2.drm.KeysExpiredException;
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
public final class u64 implements yn4 {
    public final List a;
    public final l35 b;
    public final qe4 c;
    public final ea6 d;
    public final int e;
    public final boolean f;
    public final boolean g;
    public final HashMap h;
    public final au3 i;
    public final lk9 j;
    public final bza k;
    public final e06 l;
    public final UUID m;
    public final fx n;
    public int o;
    public int p;
    public HandlerThread q;
    public r64 r;
    public lw3 s;
    public DrmSession$DrmSessionException t;
    public byte[] u;
    public byte[] v;
    public h35 w;
    public j35 x;

    public u64(UUID uuid, l35 l35Var, qe4 qe4Var, ea6 ea6Var, List list, int i, boolean z, boolean z2, byte[] bArr, HashMap map, e06 e06Var, Looper looper, lk9 lk9Var, bza bzaVar) {
        if (i == 1 || i == 3) {
            bArr.getClass();
        }
        this.m = uuid;
        this.c = qe4Var;
        this.d = ea6Var;
        this.b = l35Var;
        this.e = i;
        this.f = z;
        this.g = z2;
        if (bArr != null) {
            this.v = bArr;
            this.a = null;
        } else {
            list.getClass();
            this.a = Collections.unmodifiableList(list);
        }
        this.h = map;
        this.l = e06Var;
        this.i = new au3(0);
        this.j = lk9Var;
        this.k = bzaVar;
        this.o = 2;
        this.n = new fx(this, looper, 2);
    }

    @Override // defpackage.yn4
    public final UUID a() {
        return this.m;
    }

    @Override // defpackage.yn4
    public final boolean b() {
        return this.f;
    }

    @Override // defpackage.yn4
    public final boolean c(String str) {
        byte[] bArr = this.u;
        swb.i(bArr);
        return this.b.e(bArr, str);
    }

    @Override // defpackage.yn4
    public final DrmSession$DrmSessionException d() {
        if (this.o == 1) {
            return this.t;
        }
        return null;
    }

    @Override // defpackage.yn4
    public final lw3 e() {
        return this.s;
    }

    @Override // defpackage.yn4
    public final void f(eo4 eo4Var) {
        int i = this.p;
        if (i <= 0) {
            return;
        }
        int i2 = i - 1;
        this.p = i2;
        if (i2 == 0) {
            this.o = 0;
            fx fxVar = this.n;
            int i3 = mze.a;
            fxVar.removeCallbacksAndMessages(null);
            r64 r64Var = this.r;
            synchronized (r64Var) {
                r64Var.removeCallbacksAndMessages(null);
                r64Var.b = true;
            }
            this.r = null;
            this.q.quit();
            this.q = null;
            this.s = null;
            this.t = null;
            this.w = null;
            this.x = null;
            byte[] bArr = this.u;
            if (bArr != null) {
                this.b.h(bArr);
                this.u = null;
            }
        }
        if (eo4Var != null) {
            au3 au3Var = this.i;
            synchronized (au3Var.b) {
                try {
                    Integer num = (Integer) au3Var.c.get(eo4Var);
                    if (num != null) {
                        ArrayList arrayList = new ArrayList(au3Var.X);
                        arrayList.remove(eo4Var);
                        au3Var.X = Collections.unmodifiableList(arrayList);
                        if (num.intValue() == 1) {
                            au3Var.c.remove(eo4Var);
                            HashSet hashSet = new HashSet(au3Var.o);
                            hashSet.remove(eo4Var);
                            au3Var.o = Collections.unmodifiableSet(hashSet);
                        } else {
                            au3Var.c.put(eo4Var, Integer.valueOf(num.intValue() - 1));
                        }
                    }
                } finally {
                }
            }
            if (this.i.a(eo4Var) == 0) {
                eo4Var.f();
            }
        }
        ea6 ea6Var = this.d;
        int i4 = this.p;
        y64 y64Var = (y64) ea6Var.b;
        if (i4 == 1 && y64Var.p > 0 && y64Var.l != -9223372036854775807L) {
            y64Var.o.add(this);
            Handler handler = y64Var.u;
            handler.getClass();
            handler.postAtTime(new ds1(25, this), this, SystemClock.uptimeMillis() + y64Var.l);
        } else if (i4 == 0) {
            y64Var.m.remove(this);
            if (y64Var.r == this) {
                y64Var.r = null;
            }
            if (y64Var.s == this) {
                y64Var.s = null;
            }
            qe4 qe4Var = y64Var.i;
            HashSet hashSet2 = (HashSet) qe4Var.b;
            hashSet2.remove(this);
            if (((u64) qe4Var.c) == this) {
                qe4Var.c = null;
                if (!hashSet2.isEmpty()) {
                    u64 u64Var = (u64) hashSet2.iterator().next();
                    qe4Var.c = u64Var;
                    j35 j35VarB = u64Var.b.b();
                    u64Var.x = j35VarB;
                    r64 r64Var2 = u64Var.r;
                    int i5 = mze.a;
                    j35VarB.getClass();
                    r64Var2.getClass();
                    r64Var2.obtainMessage(0, new s64(xi7.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), j35VarB)).sendToTarget();
                }
            }
            if (y64Var.l != -9223372036854775807L) {
                Handler handler2 = y64Var.u;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                y64Var.o.remove(this);
            }
        }
        y64Var.j();
    }

    @Override // defpackage.yn4
    public final void g(eo4 eo4Var) {
        if (this.p < 0) {
            this.p = 0;
        }
        if (eo4Var != null) {
            au3 au3Var = this.i;
            synchronized (au3Var.b) {
                try {
                    ArrayList arrayList = new ArrayList(au3Var.X);
                    arrayList.add(eo4Var);
                    au3Var.X = Collections.unmodifiableList(arrayList);
                    Integer num = (Integer) au3Var.c.get(eo4Var);
                    if (num == null) {
                        HashSet hashSet = new HashSet(au3Var.o);
                        hashSet.add(eo4Var);
                        au3Var.o = Collections.unmodifiableSet(hashSet);
                    }
                    au3Var.c.put(eo4Var, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
                } finally {
                }
            }
        }
        int i = this.p + 1;
        this.p = i;
        if (i == 1) {
            swb.h(this.o == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.q = handlerThread;
            handlerThread.start();
            this.r = new r64(this, this.q.getLooper(), 0);
            if (l()) {
                h(true);
            }
        } else if (eo4Var != null && i() && this.i.a(eo4Var) == 1) {
            eo4Var.d(this.o);
        }
        y64 y64Var = (y64) this.d.b;
        if (y64Var.l != -9223372036854775807L) {
            y64Var.o.remove(this);
            Handler handler = y64Var.u;
            handler.getClass();
            handler.removeCallbacksAndMessages(this);
        }
    }

    @Override // defpackage.yn4
    public final int getState() {
        return this.o;
    }

    public final void h(boolean z) {
        Pair pair;
        String str;
        long jMin;
        Set set;
        if (this.g) {
            return;
        }
        byte[] bArr = this.u;
        int i = mze.a;
        int i2 = this.e;
        if (i2 != 0 && i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    return;
                }
                this.v.getClass();
                this.u.getClass();
                m(3, this.v, z);
                return;
            }
            byte[] bArr2 = this.v;
            if (bArr2 != null) {
                try {
                    this.b.g(bArr, bArr2);
                } catch (Exception e) {
                    j(e, 1);
                    return;
                }
            }
            m(2, bArr, z);
            return;
        }
        byte[] bArr3 = this.v;
        if (bArr3 == null) {
            m(1, bArr, z);
            return;
        }
        if (this.o != 4) {
            try {
                this.b.g(bArr, bArr3);
            } catch (Exception e2) {
                j(e2, 1);
                return;
            }
        }
        if (vu0.d.equals(this.m)) {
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
            m(2, bArr, z);
            return;
        }
        if (jMin <= 0) {
            j(new KeysExpiredException(), 2);
            return;
        }
        this.o = 4;
        au3 au3Var = this.i;
        synchronized (au3Var.b) {
            set = au3Var.o;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((eo4) it.next()).c();
        }
    }

    public final boolean i() {
        int i = this.o;
        return i == 3 || i == 4;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(java.lang.Exception r8, int r9) {
        /*
            r7 = this;
            com.google.android.exoplayer2.drm.DrmSession$DrmSessionException r0 = new com.google.android.exoplayer2.drm.DrmSession$DrmSessionException
            int r1 = defpackage.mze.a
            r2 = 21
            r3 = 1
            if (r1 < r2) goto L14
            boolean r2 = defpackage.po4.a(r8)
            if (r2 == 0) goto L14
            int r9 = defpackage.po4.b(r8)
            goto L5d
        L14:
            r2 = 23
            r4 = 6006(0x1776, float:8.416E-42)
            if (r1 < r2) goto L22
            boolean r2 = defpackage.ro4.a(r8)
            if (r2 == 0) goto L22
        L20:
            r9 = r4
            goto L5d
        L22:
            r2 = 6002(0x1772, float:8.41E-42)
            r5 = 18
            if (r1 < r5) goto L30
            boolean r6 = defpackage.oo4.b(r8)
            if (r6 == 0) goto L30
        L2e:
            r9 = r2
            goto L5d
        L30:
            if (r1 < r5) goto L3b
            boolean r1 = defpackage.oo4.a(r8)
            if (r1 == 0) goto L3b
            r9 = 6007(0x1777, float:8.418E-42)
            goto L5d
        L3b:
            boolean r1 = r8 instanceof com.google.android.exoplayer2.drm.UnsupportedDrmException
            if (r1 == 0) goto L42
            r9 = 6001(0x1771, float:8.409E-42)
            goto L5d
        L42:
            boolean r1 = r8 instanceof com.google.android.exoplayer2.drm.DefaultDrmSessionManager$MissingSchemeDataException
            if (r1 == 0) goto L49
            r9 = 6003(0x1773, float:8.412E-42)
            goto L5d
        L49:
            boolean r1 = r8 instanceof com.google.android.exoplayer2.drm.KeysExpiredException
            if (r1 == 0) goto L50
            r9 = 6008(0x1778, float:8.419E-42)
            goto L5d
        L50:
            if (r9 != r3) goto L53
            goto L20
        L53:
            r1 = 2
            if (r9 != r1) goto L59
            r9 = 6004(0x1774, float:8.413E-42)
            goto L5d
        L59:
            r1 = 3
            if (r9 != r1) goto L8e
            goto L2e
        L5d:
            r0.<init>(r8, r9)
            r7.t = r0
            java.lang.String r9 = "DRM session error"
            defpackage.oyb.b(r9, r8)
            au3 r9 = r7.i
            java.lang.Object r0 = r9.b
            monitor-enter(r0)
            java.util.Set r9 = r9.o     // Catch: java.lang.Throwable -> L8b
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8b
            java.util.Iterator r9 = r9.iterator()
        L73:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L83
            java.lang.Object r0 = r9.next()
            eo4 r0 = (defpackage.eo4) r0
            r0.e(r8)
            goto L73
        L83:
            int r8 = r7.o
            r9 = 4
            if (r8 == r9) goto L8a
            r7.o = r3
        L8a:
            return
        L8b:
            r7 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8b
            throw r7
        L8e:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            r7.<init>()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u64.j(java.lang.Exception, int):void");
    }

    public final void k(Exception exc, boolean z) {
        if (!(exc instanceof NotProvisionedException)) {
            j(exc, z ? 1 : 2);
            return;
        }
        qe4 qe4Var = this.c;
        ((HashSet) qe4Var.b).add(this);
        if (((u64) qe4Var.c) != null) {
            return;
        }
        qe4Var.c = this;
        j35 j35VarB = this.b.b();
        this.x = j35VarB;
        r64 r64Var = this.r;
        int i = mze.a;
        j35VarB.getClass();
        r64Var.getClass();
        r64Var.obtainMessage(0, new s64(xi7.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), j35VarB)).sendToTarget();
    }

    public final boolean l() {
        Set set;
        if (i()) {
            return true;
        }
        try {
            byte[] bArrD = this.b.d();
            this.u = bArrD;
            this.b.p(bArrD, this.k);
            this.s = this.b.c(this.u);
            this.o = 3;
            au3 au3Var = this.i;
            synchronized (au3Var.b) {
                set = au3Var.o;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((eo4) it.next()).d(3);
            }
            this.u.getClass();
            return true;
        } catch (NotProvisionedException unused) {
            qe4 qe4Var = this.c;
            ((HashSet) qe4Var.b).add(this);
            if (((u64) qe4Var.c) == null) {
                qe4Var.c = this;
                j35 j35VarB = this.b.b();
                this.x = j35VarB;
                r64 r64Var = this.r;
                int i = mze.a;
                j35VarB.getClass();
                r64Var.getClass();
                r64Var.obtainMessage(0, new s64(xi7.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), j35VarB)).sendToTarget();
            }
            return false;
        } catch (Exception e) {
            j(e, 1);
            return false;
        }
    }

    public final void m(int i, byte[] bArr, boolean z) {
        try {
            h35 h35VarK = this.b.k(bArr, this.a, i, this.h);
            this.w = h35VarK;
            r64 r64Var = this.r;
            int i2 = mze.a;
            h35VarK.getClass();
            r64Var.getClass();
            r64Var.obtainMessage(1, new s64(xi7.h.getAndIncrement(), z, SystemClock.elapsedRealtime(), h35VarK)).sendToTarget();
        } catch (Exception e) {
            k(e, true);
        }
    }

    public final Map n() {
        byte[] bArr = this.u;
        if (bArr == null) {
            return null;
        }
        return this.b.a(bArr);
    }
}
