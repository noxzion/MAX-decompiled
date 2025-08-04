package defpackage;

import android.os.StatFs;
import android.os.SystemClock;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes.dex */
public final class ci4 implements cd5 {
    public static final long n = TimeUnit.HOURS.toMillis(2);
    public static final long o = TimeUnit.MINUTES.toMillis(30);
    public final long a;
    public final long b;
    public long c;
    public final HashSet d;
    public long e;
    public final sqd f;
    public final bi4 g;
    public final gk9 h;
    public final gk9 i;
    public final boolean j;
    public final xu0 k;
    public final om3 l;
    public final Object m = new Object();

    public ci4(xq4 xq4Var, gk9 gk9Var, p7 p7Var, hk9 hk9Var, gk9 gk9Var2, ExecutorService executorService) {
        sqd sqdVar;
        this.a = p7Var.b;
        long j = p7Var.c;
        this.b = j;
        this.c = j;
        sqd sqdVar2 = sqd.h;
        synchronized (sqd.class) {
            try {
                if (sqd.h == null) {
                    sqd.h = new sqd();
                }
                sqdVar = sqd.h;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f = sqdVar;
        this.g = xq4Var;
        this.h = gk9Var;
        this.e = -1L;
        this.i = gk9Var2;
        xu0 xu0Var = new xu0();
        xu0Var.a = false;
        xu0Var.b = -1L;
        xu0Var.c = -1L;
        this.k = xu0Var;
        this.l = om3.X;
        this.j = false;
        this.d = new HashSet();
        new CountDownLatch(0);
    }

    public final void a() {
        synchronized (this.m) {
            try {
                this.g.e();
                this.d.clear();
            } catch (IOException | NullPointerException e) {
                gk9 gk9Var = this.i;
                e.getMessage();
                gk9Var.getClass();
            }
            xu0 xu0Var = this.k;
            synchronized (xu0Var) {
                xu0Var.a = false;
                xu0Var.c = -1L;
                xu0Var.b = -1L;
            }
        }
    }

    public final void b(long j) throws IOException {
        bi4 bi4Var = this.g;
        try {
            ArrayList arrayListD = d(bi4Var.d());
            xu0 xu0Var = this.k;
            long jA = xu0Var.a() - j;
            Iterator it = arrayListD.iterator();
            int i = 0;
            long j2 = 0;
            while (it.hasNext()) {
                j64 j64Var = (j64) it.next();
                if (j2 > jA) {
                    break;
                }
                long jC = bi4Var.c(j64Var);
                this.d.remove(j64Var.a);
                if (jC > 0) {
                    i++;
                    j2 += jC;
                    za6.S().U();
                }
            }
            xu0Var.b(-j2, -i);
            bi4Var.b();
        } catch (IOException e) {
            e.getMessage();
            this.i.getClass();
            throw e;
        }
    }

    public final bd5 c(ov0 ov0Var) {
        bd5 bd5VarA;
        za6 za6VarS = za6.S();
        try {
            synchronized (this.m) {
                try {
                    ArrayList arrayListD = hhd.D(ov0Var);
                    String str = null;
                    bd5VarA = null;
                    for (int i = 0; i < arrayListD.size() && (bd5VarA = this.g.a(ov0Var, (str = (String) arrayListD.get(i)))) == null; i++) {
                    }
                    if (bd5VarA == null) {
                        this.d.remove(str);
                    } else {
                        str.getClass();
                        this.d.add(str);
                    }
                } finally {
                }
            }
            return bd5VarA;
        } catch (IOException unused) {
            this.i.getClass();
            return null;
        } finally {
            za6VarS.U();
        }
    }

    public final ArrayList d(Collection collection) {
        this.l.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() + n;
        ArrayList arrayList = new ArrayList(collection.size());
        ArrayList arrayList2 = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            j64 j64Var = (j64) it.next();
            if (j64Var.a() > jCurrentTimeMillis) {
                arrayList.add(j64Var);
            } else {
                arrayList2.add(j64Var);
            }
        }
        this.h.getClass();
        Collections.sort(arrayList2, new zo4(23));
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0067 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.bd5 e(defpackage.ov0 r11, defpackage.j9 r12) {
        /*
            r10 = this;
            za6 r0 = defpackage.za6.S()
            java.lang.Object r1 = r10.m
            monitor-enter(r1)
            java.lang.String r2 = r11.c()     // Catch: java.lang.Throwable -> Lb5 java.io.UnsupportedEncodingException -> Lbe
            java.lang.String r3 = "UTF-8"
            java.nio.charset.Charset r3 = java.nio.charset.Charset.forName(r3)     // Catch: java.lang.Throwable -> Lb5 java.io.UnsupportedEncodingException -> Lbe
            byte[] r2 = r2.getBytes(r3)     // Catch: java.lang.Throwable -> Lb5 java.io.UnsupportedEncodingException -> Lbe
            java.lang.String r3 = "SHA-1"
            java.security.MessageDigest r3 = java.security.MessageDigest.getInstance(r3)     // Catch: java.lang.Throwable -> Lb5 java.security.NoSuchAlgorithmException -> Lb7 java.io.UnsupportedEncodingException -> Lbe
            int r4 = r2.length     // Catch: java.lang.Throwable -> Lb5 java.security.NoSuchAlgorithmException -> Lb7 java.io.UnsupportedEncodingException -> Lbe
            r5 = 0
            r3.update(r2, r5, r4)     // Catch: java.lang.Throwable -> Lb5 java.security.NoSuchAlgorithmException -> Lb7 java.io.UnsupportedEncodingException -> Lbe
            byte[] r2 = r3.digest()     // Catch: java.lang.Throwable -> Lb5 java.security.NoSuchAlgorithmException -> Lb7 java.io.UnsupportedEncodingException -> Lbe
            r3 = 11
            java.lang.String r2 = android.util.Base64.encodeToString(r2, r3)     // Catch: java.lang.Throwable -> Lb5 java.security.NoSuchAlgorithmException -> Lb7 java.io.UnsupportedEncodingException -> Lbe
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb5
            jg8 r11 = r10.g(r2, r11)     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L74
            r1 = 1
            r11.D(r12)     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r12 = r10.m     // Catch: java.lang.Throwable -> L7a
            monitor-enter(r12)     // Catch: java.lang.Throwable -> L7a
            bd5 r3 = r11.k()     // Catch: java.lang.Throwable -> L7c
            java.util.HashSet r4 = r10.d     // Catch: java.lang.Throwable -> L7c
            r4.add(r2)     // Catch: java.lang.Throwable -> L7c
            xu0 r2 = r10.k     // Catch: java.lang.Throwable -> L7c
            java.io.File r4 = r3.a     // Catch: java.lang.Throwable -> L7c
            long r6 = r4.length()     // Catch: java.lang.Throwable -> L7c
            r8 = 1
            r2.b(r6, r8)     // Catch: java.lang.Throwable -> L7c
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L7c
            java.io.File r12 = r3.a     // Catch: java.lang.Throwable -> L7a
            r12.length()     // Catch: java.lang.Throwable -> L7a
            xu0 r10 = r10.k     // Catch: java.lang.Throwable -> L7a
            r10.a()     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r10 = r11.c     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L74
            java.io.File r10 = (java.io.File) r10     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L74
            boolean r11 = r10.exists()     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L74
            if (r11 == 0) goto L67
            boolean r10 = r10.delete()     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L74
            if (r10 == 0) goto L68
        L67:
            r5 = r1
        L68:
            if (r5 != 0) goto L76
            java.lang.Class<ci4> r10 = defpackage.ci4.class
            java.lang.String r11 = "Failed to delete temp file"
            defpackage.m75.a(r10, r11)     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L74
            goto L76
        L72:
            r10 = move-exception
            goto Lb1
        L74:
            r10 = move-exception
            goto L9a
        L76:
            r0.U()
            return r3
        L7a:
            r10 = move-exception
            goto L7f
        L7c:
            r10 = move-exception
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L7c
            throw r10     // Catch: java.lang.Throwable -> L7a
        L7f:
            java.lang.Object r11 = r11.c     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L74
            java.io.File r11 = (java.io.File) r11     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L74
            boolean r12 = r11.exists()     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L74
            if (r12 == 0) goto L8f
            boolean r11 = r11.delete()     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L74
            if (r11 == 0) goto L90
        L8f:
            r5 = r1
        L90:
            if (r5 != 0) goto L99
            java.lang.Class<ci4> r11 = defpackage.ci4.class
            java.lang.String r12 = "Failed to delete temp file"
            defpackage.m75.a(r11, r12)     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L74
        L99:
            throw r10     // Catch: java.lang.Throwable -> L72 java.io.IOException -> L74
        L9a:
            java.lang.Class<ci4> r11 = defpackage.ci4.class
            java.lang.String r12 = "Failed inserting a file into the cache"
            eo7 r1 = defpackage.m75.a     // Catch: java.lang.Throwable -> L72
            r2 = 6
            boolean r1 = r1.i(r2)     // Catch: java.lang.Throwable -> L72
            if (r1 == 0) goto Lb0
            eo7 r1 = defpackage.m75.a     // Catch: java.lang.Throwable -> L72
            java.lang.String r11 = r11.getSimpleName()     // Catch: java.lang.Throwable -> L72
            r1.e(r11, r12, r10)     // Catch: java.lang.Throwable -> L72
        Lb0:
            throw r10     // Catch: java.lang.Throwable -> L72
        Lb1:
            r0.U()
            throw r10
        Lb5:
            r10 = move-exception
            goto Lc5
        Lb7:
            r10 = move-exception
            java.lang.RuntimeException r11 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> Lb5 java.io.UnsupportedEncodingException -> Lbe
            r11.<init>(r10)     // Catch: java.lang.Throwable -> Lb5 java.io.UnsupportedEncodingException -> Lbe
            throw r11     // Catch: java.lang.Throwable -> Lb5 java.io.UnsupportedEncodingException -> Lbe
        Lbe:
            r10 = move-exception
            java.lang.RuntimeException r11 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> Lb5
            r11.<init>(r10)     // Catch: java.lang.Throwable -> Lb5
            throw r11     // Catch: java.lang.Throwable -> Lb5
        Lc5:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb5
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci4.e(ov0, j9):bd5");
    }

    public final boolean f() {
        boolean z;
        long j;
        boolean z2;
        this.l.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        xu0 xu0Var = this.k;
        synchronized (xu0Var) {
            z = xu0Var.a;
        }
        long jMax = -1;
        if (z) {
            long j2 = this.e;
            if (j2 != -1 && jCurrentTimeMillis - j2 <= o) {
                return false;
            }
        }
        this.l.getClass();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long j3 = n + jCurrentTimeMillis2;
        HashSet hashSet = (this.j && this.d.isEmpty()) ? this.d : this.j ? new HashSet() : null;
        try {
            boolean z3 = false;
            int i = 0;
            long j4 = 0;
            for (j64 j64Var : this.g.d()) {
                int i2 = i + 1;
                boolean z4 = z3;
                if (j64Var.c < 0) {
                    j64Var.c = j64Var.b.a.length();
                }
                j4 += j64Var.c;
                if (j64Var.a() > j3) {
                    if (j64Var.c < 0) {
                        j64Var.c = j64Var.b.a.length();
                    }
                    jMax = Math.max(j64Var.a() - jCurrentTimeMillis2, jMax);
                    z3 = true;
                } else {
                    if (this.j) {
                        hashSet.getClass();
                        hashSet.add(j64Var.a);
                    }
                    z3 = z4;
                }
                i = i2;
            }
            if (z3) {
                this.i.getClass();
            }
            xu0 xu0Var2 = this.k;
            synchronized (xu0Var2) {
                j = xu0Var2.c;
            }
            long j5 = i;
            if (j == j5 && this.k.a() == j4) {
                z2 = true;
            } else {
                if (this.j && this.d != hashSet) {
                    hashSet.getClass();
                    this.d.clear();
                    this.d.addAll(hashSet);
                }
                xu0 xu0Var3 = this.k;
                synchronized (xu0Var3) {
                    xu0Var3.c = j5;
                    xu0Var3.b = j4;
                    z2 = true;
                    xu0Var3.a = true;
                }
            }
            this.e = jCurrentTimeMillis2;
            return z2;
        } catch (IOException e) {
            gk9 gk9Var = this.i;
            e.getMessage();
            gk9Var.getClass();
            return false;
        }
    }

    public final jg8 g(String str, ov0 ov0Var) {
        synchronized (this.m) {
            boolean zF = f();
            h();
            long jA = this.k.a();
            if (jA > this.c && !zF) {
                xu0 xu0Var = this.k;
                synchronized (xu0Var) {
                    xu0Var.a = false;
                    xu0Var.c = -1L;
                    xu0Var.b = -1L;
                }
                f();
            }
            long j = this.c;
            if (jA > j) {
                b((j * 9) / 10);
            }
        }
        return this.g.f(ov0Var, str);
    }

    public final void h() {
        char c = this.g.isExternal() ? (char) 2 : (char) 1;
        sqd sqdVar = this.f;
        long jA = this.b - this.k.a();
        sqdVar.a();
        sqdVar.a();
        ReentrantLock reentrantLock = sqdVar.f;
        if (reentrantLock.tryLock()) {
            try {
                if (SystemClock.uptimeMillis() - sqdVar.e > sqd.i) {
                    sqdVar.a = sqd.b(sqdVar.a, sqdVar.b);
                    sqdVar.c = sqd.b(sqdVar.c, sqdVar.d);
                    sqdVar.e = SystemClock.uptimeMillis();
                }
            } finally {
                reentrantLock.unlock();
            }
        }
        StatFs statFs = c == 1 ? sqdVar.a : sqdVar.c;
        long availableBlocksLong = statFs != null ? statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong() : 0L;
        if (availableBlocksLong <= 0 || availableBlocksLong < jA) {
            this.c = this.a;
        } else {
            this.c = this.b;
        }
    }
}
