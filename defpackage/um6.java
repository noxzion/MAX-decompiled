package defpackage;

import android.os.Looper;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* loaded from: classes.dex */
public final class um6 extends ki0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ um6(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.ki0
    public final void a() {
        boolean zRemove;
        ArrayList arrayList;
        ji0 ji0Var;
        ArrayList arrayListL;
        ArrayList arrayListJ;
        ax4 ax4Var;
        switch (this.a) {
            case 0:
                if (((Future) this.b).cancel(false)) {
                    afc afcVar = (afc) this.c;
                    ((rh9) afcVar.b).getClass();
                    zb5 zb5Var = (zb5) afcVar.a;
                    zb5Var.a().k(zb5Var.b, "NetworkFetchProducer");
                    zb5Var.a.c();
                    return;
                }
                return;
            case 1:
                synchronized (((oa9) this.c)) {
                    try {
                        zRemove = ((oa9) this.c).b.remove((Pair) this.b);
                        arrayList = null;
                        if (!zRemove) {
                            ji0Var = null;
                            arrayListL = null;
                        } else if (((oa9) this.c).b.isEmpty()) {
                            ji0Var = ((oa9) this.c).f;
                            arrayListL = null;
                        } else {
                            ArrayList arrayListK = ((oa9) this.c).k();
                            arrayListL = ((oa9) this.c).l();
                            arrayListJ = ((oa9) this.c).j();
                            ji0Var = null;
                            arrayList = arrayListK;
                        }
                        arrayListJ = arrayListL;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                ji0.c(arrayList);
                ji0.d(arrayListL);
                ji0.b(arrayListJ);
                if (ji0Var != null) {
                    if (!((oa9) this.c).h.c || ji0Var.g()) {
                        ji0Var.e();
                    } else {
                        ji0.d(ji0Var.i(u3b.a));
                    }
                }
                if (zRemove) {
                    ((ah0) ((Pair) this.b).first).c();
                    return;
                }
                return;
            case 2:
                fbc fbcVar = (fbc) this.c;
                w37 w37Var = fbcVar.g;
                synchronized (w37Var) {
                    ax4Var = w37Var.e;
                    w37Var.e = null;
                    w37Var.f = 0;
                }
                ax4.d(ax4Var);
                fbcVar.f = true;
                ((ah0) this.b).c();
                return;
            case 3:
                Looper looperMyLooper = Looper.myLooper();
                Looper mainLooper = Looper.getMainLooper();
                y0c y0cVar = (y0c) this.b;
                if (looperMyLooper != mainLooper) {
                    y0cVar.d();
                    return;
                }
                ExecutorService executorService = ((gbe) this.c).z0;
                Objects.requireNonNull(y0cVar);
                executorService.execute(new pzb(26, y0cVar));
                return;
            default:
                mrd mrdVar = (mrd) this.b;
                mrdVar.a();
                ((v4b) ((bie) this.c).c).n((ik7) mrdVar);
                return;
        }
    }

    @Override // defpackage.ki0
    public void b() {
        switch (this.a) {
            case 1:
                ji0.b(((oa9) this.c).j());
                break;
            case 2:
                fbc fbcVar = (fbc) this.c;
                if (((ji0) fbcVar.e).f()) {
                    fbcVar.g.c();
                    break;
                }
                break;
        }
    }

    @Override // defpackage.ki0
    public void c() {
        switch (this.a) {
            case 1:
                ji0.c(((oa9) this.c).k());
                break;
        }
    }

    @Override // defpackage.ki0
    public void d() {
        switch (this.a) {
            case 1:
                ji0.d(((oa9) this.c).l());
                break;
        }
    }

    public /* synthetic */ um6(Object obj, Object obj2, boolean z, int i) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }
}
