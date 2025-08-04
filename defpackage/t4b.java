package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class t4b implements p15, ju5 {
    public static final String B0 = a24.e0("Processor");
    public final WorkDatabase X;
    public final Context b;
    public final sa3 c;
    public final bee o;
    public final List x0;
    public final HashMap Z = new HashMap();
    public final HashMap Y = new HashMap();
    public final HashSet y0 = new HashSet();
    public final ArrayList z0 = new ArrayList();
    public PowerManager.WakeLock a = null;
    public final Object A0 = new Object();
    public final HashMap w0 = new HashMap();

    public t4b(Context context, sa3 sa3Var, duf dufVar, WorkDatabase workDatabase, List list) {
        this.b = context;
        this.c = sa3Var;
        this.o = dufVar;
        this.X = workDatabase;
        this.x0 = list;
    }

    public static boolean c(String str, nuf nufVar) {
        if (nufVar == null) {
            a24.B().t(B0, "WorkerWrapper could not be found for " + str);
            return false;
        }
        nufVar.G0 = true;
        nufVar.h();
        nufVar.F0.cancel(true);
        if (nufVar.Y == null || !(nufVar.F0.a instanceof r0)) {
            a24.B().t(nuf.H0, "WorkSpec " + nufVar.X + " is already done. Not interrupting.");
        } else {
            nufVar.Y.stop();
        }
        a24.B().t(B0, "WorkerWrapper interrupted for " + str);
        return true;
    }

    public final void a(p15 p15Var) {
        synchronized (this.A0) {
            this.z0.add(p15Var);
        }
    }

    @Override // defpackage.p15
    public final void b(btf btfVar, boolean z) {
        synchronized (this.A0) {
            try {
                nuf nufVar = (nuf) this.Z.get(btfVar.a);
                if (nufVar != null && btfVar.equals(vx3.o(nufVar.X))) {
                    this.Z.remove(btfVar.a);
                }
                a24.B().t(B0, t4b.class.getSimpleName() + " " + btfVar.a + " executed; reschedule = " + z);
                Iterator it = this.z0.iterator();
                while (it.hasNext()) {
                    ((p15) it.next()).b(btfVar, z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean d(String str) {
        boolean z;
        synchronized (this.A0) {
            try {
                z = this.Z.containsKey(str) || this.Y.containsKey(str);
            } finally {
            }
        }
        return z;
    }

    public final void e(p15 p15Var) {
        synchronized (this.A0) {
            this.z0.remove(p15Var);
        }
    }

    public final void f(btf btfVar) {
        ((m30) ((duf) this.o).c).execute(new vr2(this, btfVar));
    }

    public final void g(String str, hu5 hu5Var) {
        synchronized (this.A0) {
            try {
                a24.B().P(B0, "Moving WorkSpec (" + str + ") to the foreground");
                nuf nufVar = (nuf) this.Z.remove(str);
                if (nufVar != null) {
                    if (this.a == null) {
                        PowerManager.WakeLock wakeLockA = lef.a(this.b, "ProcessorForegroundLck");
                        this.a = wakeLockA;
                        wakeLockA.acquire();
                    }
                    this.Y.put(str, nufVar);
                    jq3.b(this.b, b8e.d(this.b, vx3.o(nufVar.X), hu5Var));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean h(nqd nqdVar, w4g w4gVar) {
        btf btfVar = nqdVar.a;
        String str = btfVar.a;
        ArrayList arrayList = new ArrayList();
        ztf ztfVar = (ztf) this.X.p(new xs0(this, arrayList, str, 2));
        if (ztfVar == null) {
            a24.B().k0(B0, "Didn't find WorkSpec for id " + btfVar);
            f(btfVar);
            return false;
        }
        synchronized (this.A0) {
            try {
                if (d(str)) {
                    Set set = (Set) this.w0.get(str);
                    if (((nqd) set.iterator().next()).a.b == btfVar.b) {
                        set.add(nqdVar);
                        a24.B().t(B0, "Work " + btfVar + " is already enqueued for processing");
                    } else {
                        f(btfVar);
                    }
                    return false;
                }
                if (ztfVar.t != btfVar.b) {
                    f(btfVar);
                    return false;
                }
                Context context = this.b;
                sa3 sa3Var = this.c;
                bee beeVar = this.o;
                WorkDatabase workDatabase = this.X;
                km4 km4Var = new km4();
                km4Var.x0 = new w4g(18);
                km4Var.b = context.getApplicationContext();
                km4Var.a = beeVar;
                km4Var.c = this;
                km4Var.o = sa3Var;
                km4Var.X = workDatabase;
                km4Var.Y = ztfVar;
                km4Var.w0 = arrayList;
                km4Var.Z = this.x0;
                if (w4gVar != null) {
                    km4Var.x0 = w4gVar;
                }
                nuf nufVar = new nuf(km4Var);
                b4d b4dVar = nufVar.E0;
                b4dVar.c(new ue3(this, nqdVar.a, b4dVar, 5), (m30) ((duf) this.o).c);
                this.Z.put(str, nufVar);
                HashSet hashSet = new HashSet();
                hashSet.add(nqdVar);
                this.w0.put(str, hashSet);
                ((qm) ((duf) this.o).a).execute(nufVar);
                a24.B().t(B0, t4b.class.getSimpleName() + ": processing " + btfVar);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i() {
        synchronized (this.A0) {
            try {
                if (!(!this.Y.isEmpty())) {
                    Context context = this.b;
                    String str = b8e.y0;
                    Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                    intent.setAction("ACTION_STOP_FOREGROUND");
                    try {
                        this.b.startService(intent);
                    } catch (Throwable th) {
                        a24.B().y(B0, "Unable to stop foreground service", th);
                    }
                    PowerManager.WakeLock wakeLock = this.a;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.a = null;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
