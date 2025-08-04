package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class yb8 {
    public static final boolean c = Log.isLoggable("MediaRouter", 3);
    public static ub8 d;
    public final Context a;
    public final ArrayList b = new ArrayList();

    public yb8(Context context) {
        this.a = context;
    }

    public static void b() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("The media router service must only be accessed on the application's main thread.");
        }
    }

    public static ub8 c() {
        ub8 ub8Var = d;
        if (ub8Var == null) {
            return null;
        }
        if (!ub8Var.b) {
            ub8Var.b = true;
            int i = Build.VERSION.SDK_INT;
            Context context = ub8Var.a;
            if (i >= 30) {
                int i2 = xf8.b;
                Intent intent = new Intent(context, (Class<?>) xf8.class);
                intent.setPackage(context.getPackageName());
                ub8Var.d = context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0;
            } else {
                ub8Var.d = false;
            }
            if (ub8Var.d) {
                ub8Var.e = new ea8(context, new za6(ub8Var));
            } else {
                ub8Var.e = null;
            }
            ub8Var.c = new p8e(context, ub8Var);
            ub8Var.o = new zb8(new vp6(13, ub8Var));
            ub8Var.a(ub8Var.c);
            ea8 ea8Var = ub8Var.e;
            if (ea8Var != null) {
                ub8Var.a(ea8Var);
            }
            ur3 ur3Var = new ur3(context, ub8Var);
            if (!ur3Var.a) {
                ur3Var.a = true;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
                intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
                intentFilter.addDataScheme("package");
                Handler handler = (Handler) ur3Var.d;
                ((Context) ur3Var.b).registerReceiver((an) ur3Var.g, intentFilter, null, handler);
                handler.post((vp6) ur3Var.h);
            }
        }
        return d;
    }

    public static yb8 d(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        b();
        if (d == null) {
            d = new ub8(context.getApplicationContext());
        }
        ArrayList arrayList = d.f;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                yb8 yb8Var = new yb8(context);
                arrayList.add(new WeakReference(yb8Var));
                return yb8Var;
            }
            yb8 yb8Var2 = (yb8) ((WeakReference) arrayList.get(size)).get();
            if (yb8Var2 == null) {
                arrayList.remove(size);
            } else if (yb8Var2.a == context) {
                return yb8Var2;
            }
        }
    }

    public static boolean e(qb8 qb8Var) {
        if (qb8Var == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        b();
        ub8 ub8VarC = c();
        ub8VarC.getClass();
        if (qb8Var.c()) {
            return false;
        }
        if (!ub8VarC.n) {
            ArrayList arrayList = ub8VarC.g;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                xb8 xb8Var = (xb8) arrayList.get(i);
                if (xb8Var.d() || !xb8Var.h(qb8Var)) {
                }
            }
            return false;
        }
        return true;
    }

    public static void g(int i) {
        if (i < 0 || i > 3) {
            throw new IllegalArgumentException("Unsupported reason to unselect route");
        }
        b();
        ub8 ub8VarC = c();
        xb8 xb8VarC = ub8VarC.c();
        if (ub8VarC.f() != xb8VarC) {
            ub8VarC.h(xb8VarC, i);
        }
    }

    public final void a(qb8 qb8Var, fja fjaVar, int i) {
        rb8 rb8Var;
        qb8 qb8Var2;
        if (qb8Var == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (fjaVar == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        b();
        if (c) {
            qb8Var.toString();
            fjaVar.toString();
            Integer.toHexString(i);
        }
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (((rb8) arrayList.get(i2)).b == fjaVar) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            rb8Var = new rb8(this, fjaVar);
            arrayList.add(rb8Var);
        } else {
            rb8Var = (rb8) arrayList.get(i2);
        }
        boolean z2 = true;
        if (i != rb8Var.d) {
            rb8Var.d = i;
            z = true;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if ((i & 1) != 0) {
            z = true;
        }
        rb8Var.e = jElapsedRealtime;
        qb8 qb8Var3 = rb8Var.c;
        qb8Var3.a();
        qb8Var.a();
        if (qb8Var3.b.containsAll(qb8Var.b)) {
            z2 = z;
        } else {
            qb8 qb8Var4 = rb8Var.c;
            if (qb8Var4 == null) {
                throw new IllegalArgumentException("selector must not be null");
            }
            qb8Var4.a();
            ArrayList<String> arrayList2 = !qb8Var4.b.isEmpty() ? new ArrayList<>(qb8Var4.b) : null;
            ArrayList arrayListB = qb8Var.b();
            if (!arrayListB.isEmpty()) {
                Iterator it = arrayListB.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (str == null) {
                        throw new IllegalArgumentException("category must not be null");
                    }
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>();
                    }
                    if (!arrayList2.contains(str)) {
                        arrayList2.add(str);
                    }
                }
            }
            if (arrayList2 == null) {
                qb8Var2 = qb8.c;
            } else {
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList2);
                qb8Var2 = new qb8(arrayList2, bundle);
            }
            rb8Var.c = qb8Var2;
        }
        if (z2) {
            c().j();
        }
    }

    public final void f(fja fjaVar) {
        if (fjaVar == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        b();
        if (c) {
            fjaVar.toString();
        }
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (((rb8) arrayList.get(i)).b == fjaVar) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            arrayList.remove(i);
            c().j();
        }
    }
}
