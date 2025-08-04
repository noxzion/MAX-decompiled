package defpackage;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.Trace;
import android.util.Base64;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InvalidRegistrarException;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class ih5 {
    public static final Object j = new Object();
    public static final yr k = new yr(0);
    public final Context a;
    public final String b;
    public final rh5 c;
    public final l83 d;
    public final v97 g;
    public final jib h;
    public final AtomicBoolean e = new AtomicBoolean(false);
    public final AtomicBoolean f = new AtomicBoolean();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.List] */
    public ih5(Context context, String str, rh5 rh5Var) throws PackageManager.NameNotFoundException {
        ?? arrayList;
        int i = 1;
        int i2 = 0;
        new CopyOnWriteArrayList();
        this.a = context;
        a24.k(str);
        this.b = str;
        this.c = rh5Var;
        sa0 sa0Var = FirebaseInitProvider.a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList arrayList2 = new ArrayList();
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) ComponentDiscoveryService.class), 128);
                if (serviceInfo == null) {
                    Objects.toString(ComponentDiscoveryService.class);
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (bundle == null) {
            arrayList = Collections.emptyList();
        } else {
            arrayList = new ArrayList();
            for (String str2 : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str2)) && str2.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str2.substring(31));
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new h83(i2, (String) it.next()));
        }
        Trace.endSection();
        Trace.beginSection("Runtime");
        xte xteVar = xte.a;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        arrayList3.addAll(arrayList2);
        arrayList3.add(new h83(i, new FirebaseCommonRegistrar()));
        arrayList3.add(new h83(i, new ExecutorsRegistrar()));
        arrayList4.add(t73.b(context, Context.class, new Class[0]));
        arrayList4.add(t73.b(this, ih5.class, new Class[0]));
        arrayList4.add(t73.b(rh5Var, rh5.class, new Class[0]));
        lk9 lk9Var = new lk9();
        if (dze.a(context) && FirebaseInitProvider.b.get()) {
            arrayList4.add(t73.b(sa0Var, sa0.class, new Class[0]));
        }
        xte xteVar2 = xte.a;
        l83 l83Var = new l83();
        l83Var.a = new HashMap();
        l83Var.b = new HashMap();
        l83Var.c = new HashMap();
        l83Var.d = new HashSet();
        l83Var.f = new AtomicReference();
        k05 k05Var = new k05();
        l83Var.e = k05Var;
        l83Var.g = lk9Var;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(t73.b(k05Var, k05.class, c1e.class, cjb.class));
        arrayList5.add(t73.b(l83Var, l83.class, new Class[0]));
        Iterator it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            t73 t73Var = (t73) it2.next();
            if (t73Var != null) {
                arrayList5.add(t73Var);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            arrayList6.add(it3.next());
        }
        ArrayList arrayList7 = new ArrayList();
        synchronized (l83Var) {
            Iterator it4 = arrayList6.iterator();
            while (it4.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((jib) it4.next()).get();
                    if (componentRegistrar != null) {
                        arrayList5.addAll(((lk9) l83Var.g).k(componentRegistrar));
                        it4.remove();
                    }
                } catch (InvalidRegistrarException unused2) {
                    it4.remove();
                }
            }
            Iterator it5 = arrayList5.iterator();
            while (it5.hasNext()) {
                Object[] array = ((t73) it5.next()).b.toArray();
                int length = array.length;
                int i3 = 0;
                while (true) {
                    if (i3 < length) {
                        Object obj = array[i3];
                        if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                            if (((HashSet) l83Var.d).contains(obj.toString())) {
                                it5.remove();
                                break;
                            }
                            ((HashSet) l83Var.d).add(obj.toString());
                        }
                        i3++;
                    }
                }
            }
            if (((HashMap) l83Var.a).isEmpty()) {
                z3d.m(arrayList5);
            } else {
                ArrayList arrayList8 = new ArrayList(((HashMap) l83Var.a).keySet());
                arrayList8.addAll(arrayList5);
                z3d.m(arrayList8);
            }
            Iterator it6 = arrayList5.iterator();
            while (it6.hasNext()) {
                t73 t73Var2 = (t73) it6.next();
                ((HashMap) l83Var.a).put(t73Var2, new v97(new k83(l83Var, i2, t73Var2)));
            }
            arrayList7.addAll(l83Var.t(arrayList5));
            arrayList7.addAll(l83Var.u());
            l83Var.s();
        }
        Iterator it7 = arrayList7.iterator();
        while (it7.hasNext()) {
            ((Runnable) it7.next()).run();
        }
        Boolean bool = (Boolean) ((AtomicReference) l83Var.f).get();
        if (bool != null) {
            l83Var.j((HashMap) l83Var.a, bool.booleanValue());
        }
        this.d = l83Var;
        Trace.endSection();
        this.g = new v97(new k83(this, 2, context));
        this.h = l83Var.c(z74.class);
        fh5 fh5Var = new fh5(this);
        a();
        if (this.e.get()) {
            rd0.X.a.get();
        }
        this.i.add(fh5Var);
        Trace.endSection();
    }

    public static ih5 b() {
        ih5 ih5Var;
        synchronized (j) {
            try {
                ih5Var = (ih5) k.get("[DEFAULT]");
                if (ih5Var == null) {
                    StringBuilder sb = new StringBuilder("Default FirebaseApp is not initialized in this process ");
                    if (am7.g == null) {
                        am7.g = Application.getProcessName();
                    }
                    sb.append(am7.g);
                    sb.append(". Make sure to call FirebaseApp.initializeApp(Context) first.");
                    throw new IllegalStateException(sb.toString());
                }
                ((z74) ih5Var.h.get()).b();
            } catch (Throwable th) {
                throw th;
            }
        }
        return ih5Var;
    }

    public static ih5 e(Context context) {
        synchronized (j) {
            try {
                if (k.containsKey("[DEFAULT]")) {
                    return b();
                }
                rh5 rh5VarA = rh5.a(context);
                if (rh5VarA == null) {
                    return null;
                }
                return f(context, rh5VarA);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static ih5 f(Context context, rh5 rh5Var) {
        ih5 ih5Var;
        AtomicReference atomicReference = gh5.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = gh5.a;
            if (atomicReference2.get() == null) {
                gh5 gh5Var = new gh5();
                while (true) {
                    if (atomicReference2.compareAndSet(null, gh5Var)) {
                        rd0.a(application);
                        rd0 rd0Var = rd0.X;
                        rd0Var.getClass();
                        synchronized (rd0Var) {
                            rd0Var.c.add(gh5Var);
                        }
                        break;
                    }
                    if (atomicReference2.get() != null) {
                        break;
                    }
                }
            }
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (j) {
            yr yrVar = k;
            a24.q("FirebaseApp name [DEFAULT] already exists!", !yrVar.containsKey("[DEFAULT]"));
            a24.p(context, "Application context cannot be null.");
            ih5Var = new ih5(context, "[DEFAULT]", rh5Var);
            yrVar.put("[DEFAULT]", ih5Var);
        }
        ih5Var.d();
        return ih5Var;
    }

    public final void a() {
        a24.q("FirebaseApp was deleted", !this.f.get());
    }

    public final String c() {
        StringBuilder sb = new StringBuilder();
        a();
        byte[] bytes = this.b.getBytes(Charset.defaultCharset());
        sb.append(bytes == null ? null : Base64.encodeToString(bytes, 11));
        sb.append("+");
        a();
        byte[] bytes2 = this.c.b.getBytes(Charset.defaultCharset());
        sb.append(bytes2 != null ? Base64.encodeToString(bytes2, 11) : null);
        return sb.toString();
    }

    public final void d() {
        HashMap map;
        if (!dze.a(this.a)) {
            a();
            Context context = this.a;
            AtomicReference atomicReference = hh5.b;
            if (atomicReference.get() == null) {
                hh5 hh5Var = new hh5(context);
                while (!atomicReference.compareAndSet(null, hh5Var)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(hh5Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                return;
            }
            return;
        }
        a();
        l83 l83Var = this.d;
        a();
        boolean zEquals = "[DEFAULT]".equals(this.b);
        AtomicReference atomicReference2 = (AtomicReference) l83Var.f;
        Boolean boolValueOf = Boolean.valueOf(zEquals);
        while (true) {
            if (atomicReference2.compareAndSet(null, boolValueOf)) {
                synchronized (l83Var) {
                    map = new HashMap((HashMap) l83Var.a);
                }
                l83Var.j(map, zEquals);
                break;
            } else if (atomicReference2.get() != null) {
                break;
            }
        }
        ((z74) this.h.get()).b();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ih5)) {
            return false;
        }
        ih5 ih5Var = (ih5) obj;
        ih5Var.a();
        return this.b.equals(ih5Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        mn mnVar = new mn(this);
        mnVar.r(this.b, "name");
        mnVar.r(this.c, "options");
        return mnVar.toString();
    }
}
