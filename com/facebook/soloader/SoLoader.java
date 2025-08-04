package com.facebook.soloader;

import android.content.Context;
import android.os.Bundle;
import android.os.StrictMode;
import android.os.Trace;
import android.text.TextUtils;
import defpackage.c55;
import defpackage.eld;
import defpackage.fr;
import defpackage.gld;
import defpackage.hld;
import defpackage.ild;
import defpackage.je0;
import defpackage.kjd;
import defpackage.me4;
import defpackage.nxc;
import defpackage.o8e;
import defpackage.og0;
import defpackage.oh4;
import defpackage.qe4;
import defpackage.smc;
import defpackage.t7e;
import defpackage.uue;
import defpackage.xhd;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes.dex */
public class SoLoader {
    public static nxc b;
    public static int l;
    public static final ReentrantReadWriteLock c = new ReentrantReadWriteLock();
    public static Context d = null;
    public static volatile ild[] e = null;
    public static final AtomicInteger f = new AtomicInteger(0);
    public static qe4 g = null;
    public static final HashSet h = new HashSet();
    public static final HashMap i = new HashMap();
    public static final Set j = Collections.newSetFromMap(new ConcurrentHashMap());
    public static boolean k = true;
    public static int m = 0;
    public static final boolean a = true;

    public static void a(Context context, ArrayList arrayList) throws IOException {
        if ((l & 8) != 0) {
            File fileF = uue.f(context, "lib-main");
            try {
                if (fileF.exists()) {
                    t7e.b(fileF);
                    return;
                }
                return;
            } catch (Throwable unused) {
                fileF.getCanonicalPath();
                return;
            }
        }
        File file = new File(context.getApplicationInfo().sourceDir);
        ArrayList arrayList2 = new ArrayList();
        je0 je0Var = new je0(context, file, "lib-main");
        arrayList2.add(je0Var);
        je0Var.toString();
        if (context.getApplicationInfo().splitSourceDirs != null) {
            String[] strArr = context.getApplicationInfo().splitSourceDirs;
            int length = strArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                File file2 = new File(strArr[i2]);
                StringBuilder sb = new StringBuilder("lib-");
                int i4 = i3 + 1;
                sb.append(i3);
                je0 je0Var2 = new je0(context, file2, sb.toString());
                je0Var2.toString();
                a aVar = new a(je0Var2, je0Var2, false);
                try {
                    boolean z = aVar.o().length != 0;
                    aVar.close();
                    if (z) {
                        arrayList2.add(je0Var2);
                    }
                    i2++;
                    i3 = i4;
                } catch (Throwable th) {
                    try {
                        aVar.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        }
        arrayList.addAll(0, arrayList2);
    }

    public static void b(ArrayList arrayList) {
        String strI = SysUtil$MarshmallowSysdeps.is64Bit() ? "/system/lib64:/vendor/lib64" : "/system/lib:/vendor/lib";
        String str = System.getenv("LD_LIBRARY_PATH");
        if (str != null && !str.equals("")) {
            strI = me4.i(str, ":", strI);
        }
        Iterator it = new HashSet(Arrays.asList(strI.split(":"))).iterator();
        while (it.hasNext()) {
            arrayList.add(new oh4(new File((String) it.next()), 2));
        }
    }

    public static void c(String str, int i2, StrictMode.ThreadPolicy threadPolicy) {
        boolean z;
        ReentrantReadWriteLock reentrantReadWriteLock = c;
        reentrantReadWriteLock.readLock().lock();
        try {
            if (e == null) {
                throw new UnsatisfiedLinkError("SoLoader not initialized, couldn't find DSO to load: " + str);
            }
            reentrantReadWriteLock.readLock().unlock();
            if (threadPolicy == null) {
                threadPolicy = StrictMode.allowThreadDiskReads();
                z = true;
            } else {
                z = false;
            }
            if (a) {
                Api18TraceUtils.a("SoLoader.loadLibrary[", str, "]");
            }
            try {
                reentrantReadWriteLock.readLock().lock();
                try {
                    try {
                        for (ild ildVar : e) {
                            if (ildVar.c(str, i2, threadPolicy) != 0) {
                                if (z) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                        }
                        throw gld.a(str, d, e);
                    } catch (IOException e2) {
                        hld hldVar = new hld(str, e2.toString());
                        hldVar.initCause(e2);
                        throw hldVar;
                    }
                } finally {
                }
            } finally {
                if (a) {
                    Trace.endSection();
                }
                if (z) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
            }
        } finally {
        }
    }

    public static synchronized og0 d() {
        qe4 qe4Var;
        qe4Var = g;
        return qe4Var == null ? null : qe4Var.w();
    }

    public static void e() {
        if (e != null) {
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = c;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (e != null) {
                reentrantReadWriteLock.writeLock().unlock();
            } else {
                e = new ild[0];
                reentrantReadWriteLock.writeLock().unlock();
            }
        } catch (Throwable th) {
            c.writeLock().unlock();
            throw th;
        }
    }

    public static synchronized void f(Context context) {
        if (context != null) {
            try {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext == null) {
                    String str = context.getApplicationInfo().nativeLibraryDir;
                } else {
                    context = applicationContext;
                }
                d = context;
                g = new qe4(context);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (b != null) {
            return;
        }
        b = new nxc(14);
    }

    public static void g(Context context, int i2) {
        ReentrantReadWriteLock.WriteLock writeLock;
        int i3;
        int i4;
        if (e != null) {
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = c;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (e != null) {
                return;
            }
            l = i2;
            ArrayList arrayList = new ArrayList();
            if ((i2 & 512) != 0) {
                o8e o8eVar = new o8e();
                o8eVar.toString();
                arrayList.add(0, o8eVar);
            } else {
                b(arrayList);
                if (context != null) {
                    if ((i2 & 1) != 0) {
                        int i5 = m;
                        if (i5 != 1) {
                            if (i5 != 2 && i5 != 3) {
                                throw new RuntimeException("Unsupported app type, we should not reach here");
                            }
                            i4 = 1;
                        } else {
                            i4 = 0;
                        }
                        fr frVar = new fr(d, i4);
                        frVar.toString();
                        arrayList.add(0, frVar);
                        arrayList.add(0, new c55(context, "lib-main"));
                    } else {
                        if (m == 2 || (context.getApplicationInfo().flags & 268435456) == 0) {
                            b bVar = new b(context);
                            bVar.toString();
                            if (!bVar.c.isEmpty()) {
                                arrayList.add(0, bVar);
                            }
                        }
                        int i6 = m;
                        if (i6 != 1) {
                            if (i6 != 2 && i6 != 3) {
                                throw new RuntimeException("Unsupported app type, we should not reach here");
                            }
                            i3 = 1;
                        } else {
                            i3 = 0;
                        }
                        fr frVar2 = new fr(d, i3);
                        frVar2.toString();
                        arrayList.add(0, frVar2);
                        a(context, arrayList);
                    }
                }
            }
            ild[] ildVarArr = (ild[]) arrayList.toArray(new ild[arrayList.size()]);
            reentrantReadWriteLock.writeLock().lock();
            try {
                int i7 = l;
                int i8 = (i7 & 2) == 0 ? 0 : 1;
                if ((i7 & 256) != 0) {
                    i8 |= 4;
                }
                reentrantReadWriteLock.writeLock().unlock();
                int length = ildVarArr.length;
                while (true) {
                    int i9 = length - 1;
                    if (length <= 0) {
                        e = ildVarArr;
                        f.getAndIncrement();
                        int length2 = e.length;
                        reentrantReadWriteLock = c;
                        return;
                    }
                    Objects.toString(ildVarArr[i9]);
                    boolean z = a;
                    if (z) {
                        Api18TraceUtils.a("SoLoader", "_", ildVarArr[i9].getClass().getSimpleName());
                    }
                    ildVarArr[i9].d(i8);
                    if (z) {
                        Trace.endSection();
                    }
                    length = i9;
                }
            } finally {
                reentrantReadWriteLock.writeLock().unlock();
            }
        } catch (Throwable th) {
            reentrantReadWriteLock = c;
            throw th;
        }
    }

    public static boolean h() {
        if (e != null) {
            return true;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = c;
        reentrantReadWriteLock.readLock().lock();
        try {
            boolean z = e != null;
            reentrantReadWriteLock.readLock().unlock();
            return z;
        } catch (Throwable th) {
            c.readLock().unlock();
            throw th;
        }
    }

    public static boolean i(String str, String str2, int i2, StrictMode.ThreadPolicy threadPolicy) {
        Object obj;
        if (!TextUtils.isEmpty(str2) && j.contains(str2)) {
            return false;
        }
        synchronized (SoLoader.class) {
            try {
                HashSet hashSet = h;
                if (hashSet.contains(str)) {
                    return false;
                }
                HashMap map = i;
                if (map.containsKey(str)) {
                    obj = map.get(str);
                } else {
                    Object obj2 = new Object();
                    map.put(str, obj2);
                    obj = obj2;
                }
                ReentrantReadWriteLock reentrantReadWriteLock = c;
                reentrantReadWriteLock.readLock().lock();
                try {
                    synchronized (obj) {
                        synchronized (SoLoader.class) {
                            if (hashSet.contains(str)) {
                                reentrantReadWriteLock.readLock().unlock();
                                return false;
                            }
                            try {
                                c(str, i2, threadPolicy);
                                synchronized (SoLoader.class) {
                                    hashSet.add(str);
                                }
                                if ((i2 & 16) == 0 && !TextUtils.isEmpty(str2)) {
                                    j.contains(str2);
                                }
                                reentrantReadWriteLock.readLock().unlock();
                                return true;
                            } catch (UnsatisfiedLinkError e2) {
                                String message = e2.getMessage();
                                if (message == null || !message.contains("unexpected e_machine:")) {
                                    throw e2;
                                }
                                eld eldVar = new eld("APK was built for a different platform. Supported ABIs: " + Arrays.toString(SysUtil$MarshmallowSysdeps.getSupportedAbis()) + " error: " + message.substring(message.lastIndexOf("unexpected e_machine:")));
                                eldVar.initCause(e2);
                                throw eldVar;
                            }
                        }
                    }
                } catch (Throwable th) {
                    c.readLock().unlock();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void init(Context context, int i2) throws IOException {
        Bundle bundle;
        if (h()) {
            return;
        }
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        try {
            try {
                bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            } catch (Throwable th) {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                throw th;
            }
        } catch (Exception unused) {
            bundle = null;
        }
        boolean z = false;
        boolean z2 = true;
        boolean z3 = bundle == null || bundle.getBoolean("com.facebook.soloader.enabled", true);
        k = z3;
        if (z3) {
            int i3 = m;
            if (i3 == 0) {
                if (context != null) {
                    int i4 = context.getApplicationInfo().flags;
                    i3 = (i4 & 1) == 0 ? 1 : (128 & i4) != 0 ? 3 : 2;
                }
            }
            m = i3;
            if ((i2 & 128) == 0) {
                if (i3 != 2) {
                    if (context != null && (context.getApplicationInfo().flags & 268435456) == 0) {
                        z = true;
                    }
                    z2 = z;
                }
                if (z2) {
                    i2 |= 8;
                }
            }
            f(context);
            g(context, i2);
            kjd.A(new xhd());
        } else {
            e();
            kjd.A(new smc(17));
        }
        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
    }
}
