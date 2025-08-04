package defpackage;

import android.animation.ValueAnimator;
import android.os.Bundle;
import android.os.IBinder;
import android.support.v4.os.ResultReceiver;
import android.view.MenuItem;
import android.view.View;
import androidx.work.impl.WorkDatabase;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public final class kuf implements Runnable {
    public final Object X;
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;
    public final Object o;

    public /* synthetic */ kuf(int i, Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.o = obj3;
        this.X = obj4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        ztf ztfVarL;
        Object obj = this.X;
        Object obj2 = this.c;
        Object obj3 = this.b;
        Object obj4 = this.o;
        switch (this.a) {
            case 0:
                c0d c0dVar = (c0d) obj3;
                udd.p("luf", "set beans for task = %s", c0dVar);
                c0dVar.a = (d0d) ((t97) obj4).getValue();
                try {
                    udd.p("luf", "start processing task = %s", c0dVar);
                    c0dVar.x();
                    udd.p("luf", "finished processing task = %s", c0dVar);
                    return;
                } catch (Exception e) {
                    udd.s("luf", "exception = " + e.getMessage() + ", task = " + c0dVar, e);
                    r4a r4aVar = (r4a) ((g15) obj);
                    r4aVar.c(e, true);
                    c0dVar.w();
                    if (c0dVar instanceof tna) {
                        tna tnaVar = (tna) c0dVar;
                        t97 t97Var = (t97) obj2;
                        ((jee) t97Var.getValue()).c(tnaVar.getId());
                        zde zdeVarJ = ((jee) t97Var.getValue()).j(tnaVar.getId());
                        if (zdeVarJ == null || zdeVarJ.c < 10) {
                            return;
                        }
                        try {
                            tnaVar.f();
                        } catch (Throwable th) {
                            r4aVar.c(new HandledException("TaskRunnable: failed to execute onMaxFailCount method for task " + tnaVar.getId() + " type " + tnaVar.getType(), th), true);
                        }
                        ((jee) t97Var.getValue()).d(tnaVar.getId());
                        udd.q("luf", "remove task because it cause too many exceptions: ".concat(kuf.class.getName()));
                        return;
                    }
                    return;
                }
            case 1:
                cx1 cx1Var = (cx1) obj3;
                if (cx1Var != null) {
                    za6 za6Var = (za6) obj;
                    ((dx1) za6Var.a).P0 = true;
                    cx1Var.b.c(false);
                    ((dx1) za6Var.a).P0 = false;
                }
                MenuItem menuItem = (MenuItem) obj2;
                if (menuItem.isEnabled() && menuItem.hasSubMenu()) {
                    ((pl8) obj4).q(menuItem, null, 4);
                    return;
                }
                return;
            case 2:
                if (((AtomicBoolean) obj3).compareAndSet(false, true)) {
                    ((n83) obj2).d();
                    m73 m73Var = (m73) obj;
                    v63 v63Var = m73Var.X;
                    if (v63Var != null) {
                        v63Var.i(new mb1(5, this));
                        return;
                    } else {
                        ((g73) obj4).onError(new TimeoutException(i15.e(m73Var.b, m73Var.c)));
                        return;
                    }
                }
                return;
            case 3:
                x3a x3aVar = (x3a) obj;
                l18 l18Var = (l18) ((wd8) x3aVar.b).X.get(((v18) ((u18) obj3)).a.getBinder());
                if (l18Var == null) {
                    return;
                }
                wd8 wd8Var = (wd8) x3aVar.b;
                wd8Var.getClass();
                HashMap map = l18Var.f;
                String str = (String) obj2;
                IBinder iBinder = (IBinder) obj4;
                try {
                    if (iBinder == null) {
                        map.remove(str);
                    } else {
                        List list = (List) map.get(str);
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                if (iBinder == ((yia) it.next()).a) {
                                    it.remove();
                                }
                            }
                            if (list.size() == 0) {
                                map.remove(str);
                            }
                        }
                    }
                    return;
                } finally {
                    wd8Var.Y = null;
                }
            case 4:
                x3a x3aVar2 = (x3a) obj;
                l18 l18Var2 = (l18) ((wd8) x3aVar2.b).X.get(((v18) ((u18) obj3)).a.getBinder());
                Bundle bundle = (Bundle) obj2;
                if (l18Var2 == null) {
                    Objects.toString(bundle);
                    return;
                }
                ((wd8) x3aVar2.b).Y = l18Var2;
                if (bundle == null) {
                    Bundle bundle2 = Bundle.EMPTY;
                }
                ((ResultReceiver) obj4).send(-1, null);
                return;
            case 5:
                yv1 yv1Var = (yv1) obj2;
                try {
                    xs7.M(((hu3) obj3).minusKey(cqc.c), new cec((aec) obj4, (zv1) yv1Var, (dec) ((i26) obj), null));
                    return;
                } catch (Throwable th2) {
                    yv1Var.cancel(th2);
                    return;
                }
            case 6:
                wrf.h((View) obj3, (asf) obj2, (s5c) obj4);
                ((ValueAnimator) obj).start();
                return;
            default:
                b4d b4dVar = (b4d) obj4;
                UUID uuid = (UUID) obj3;
                String string = uuid.toString();
                a24 a24VarB = a24.B();
                String str2 = ttf.c;
                StringBuilder sb = new StringBuilder("Updating progress for ");
                sb.append(uuid);
                sb.append(" (");
                zy3 zy3Var = (zy3) obj2;
                sb.append(zy3Var);
                sb.append(")");
                a24VarB.t(str2, sb.toString());
                ttf ttfVar = (ttf) obj;
                WorkDatabase workDatabase = ttfVar.a;
                WorkDatabase workDatabase2 = ttfVar.a;
                workDatabase.c();
                try {
                    ztfVarL = workDatabase2.y().l(string);
                } finally {
                    try {
                        return;
                    } finally {
                    }
                }
                if (ztfVarL == null) {
                    throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                }
                if (ztfVarL.b == ctf.b) {
                    ptf ptfVar = new ptf(string, zy3Var);
                    stf stfVarX = workDatabase2.x();
                    aec aecVar = (aec) stfVarX.a;
                    aecVar.b();
                    aecVar.c();
                    try {
                        ((qtf) stfVarX.b).C(ptfVar);
                        aecVar.r();
                        aecVar.l();
                    } catch (Throwable th3) {
                        aecVar.l();
                        throw th3;
                    }
                } else {
                    a24.B().k0(str2, "Ignoring setProgressAsync(...). WorkSpec (" + string + ") is not in a RUNNING state.");
                }
                b4dVar.j(null);
                workDatabase2.r();
                return;
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return "WorkerService.TaskRunnable{" + ((c0d) this.b) + '}';
            default:
                return super.toString();
        }
    }

    public /* synthetic */ kuf(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.a = i;
        this.X = obj;
        this.b = obj2;
        this.c = obj3;
        this.o = obj4;
    }

    public kuf(c0d c0dVar, t97 t97Var, g15 g15Var, t97 t97Var2) {
        this.a = 0;
        this.b = c0dVar;
        this.c = t97Var;
        this.X = g15Var;
        this.o = t97Var2;
    }

    public kuf(x3a x3aVar, v18 v18Var, String str, Bundle bundle, ResultReceiver resultReceiver) {
        this.a = 4;
        this.X = x3aVar;
        this.b = v18Var;
        this.c = bundle;
        this.o = resultReceiver;
    }
}
