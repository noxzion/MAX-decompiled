package defpackage;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class sb8 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final /* synthetic */ ub8 c;

    public sb8(ub8 ub8Var) {
        this.c = ub8Var;
    }

    public static void a(rb8 rb8Var, int i, Object obj) {
        yb8 yb8Var = rb8Var.a;
        int i2 = 65280 & i;
        fja fjaVar = rb8Var.b;
        if (i2 != 256) {
            if (i2 != 512) {
                if (i2 == 768 && i == 769) {
                    hr1.r(obj);
                    fjaVar.v();
                    return;
                }
                return;
            }
            switch (i) {
                case 513:
                    fjaVar.m();
                    break;
                case 514:
                    fjaVar.o();
                    break;
                case 515:
                    fjaVar.n();
                    break;
            }
        }
        xb8 xb8Var = (i == 264 || i == 262) ? (xb8) ((yia) obj).b : (xb8) obj;
        if (i == 264 || i == 262) {
        }
        if (xb8Var != null) {
            if ((rb8Var.d & 2) == 0 && !xb8Var.h(rb8Var.c)) {
                yb8.c();
                return;
            }
            switch (i) {
                case 257:
                    fjaVar.p();
                    break;
                case 258:
                    fjaVar.r();
                    break;
                case 259:
                    fjaVar.q(xb8Var);
                    break;
                case 260:
                    fjaVar.u(xb8Var);
                    break;
                case 261:
                    fjaVar.getClass();
                    break;
                case 262:
                    fjaVar.s(xb8Var);
                    break;
                case 263:
                    fjaVar.t();
                    break;
                case 264:
                    fjaVar.s(xb8Var);
                    break;
            }
        }
    }

    public final void b(int i, Object obj) {
        obtainMessage(i, obj).sendToTarget();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int iL;
        ArrayList arrayList = this.a;
        int i = message.what;
        Object obj = message.obj;
        ub8 ub8Var = this.c;
        if (i == 259 && ub8Var.f().c.equals(((xb8) obj).c)) {
            ub8Var.n(true);
        }
        ArrayList arrayList2 = this.b;
        if (i == 262) {
            xb8 xb8Var = (xb8) ((yia) obj).b;
            ub8Var.c.r(xb8Var);
            if (ub8Var.p != null && xb8Var.d()) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ub8Var.c.q((xb8) it.next());
                }
                arrayList2.clear();
            }
        } else if (i != 264) {
            switch (i) {
                case 257:
                    ub8Var.c.p((xb8) obj);
                    break;
                case 258:
                    ub8Var.c.q((xb8) obj);
                    break;
                case 259:
                    p8e p8eVar = ub8Var.c;
                    xb8 xb8Var2 = (xb8) obj;
                    p8eVar.getClass();
                    if (xb8Var2.c() != p8eVar && (iL = p8eVar.l(xb8Var2)) >= 0) {
                        p8eVar.w((s8e) p8eVar.G0.get(iL));
                        break;
                    }
                    break;
            }
        } else {
            xb8 xb8Var3 = (xb8) ((yia) obj).b;
            arrayList2.add(xb8Var3);
            ub8Var.c.p(xb8Var3);
            ub8Var.c.r(xb8Var3);
        }
        try {
            int size = ub8Var.f.size();
            while (true) {
                size--;
                if (size < 0) {
                    int size2 = arrayList.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        a((rb8) arrayList.get(i2), i, obj);
                    }
                    arrayList.clear();
                    return;
                }
                ArrayList arrayList3 = ub8Var.f;
                yb8 yb8Var = (yb8) ((WeakReference) arrayList3.get(size)).get();
                if (yb8Var == null) {
                    arrayList3.remove(size);
                } else {
                    arrayList.addAll(yb8Var.b);
                }
            }
        } catch (Throwable th) {
            arrayList.clear();
            throw th;
        }
    }
}
