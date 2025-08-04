package defpackage;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.fresco.ui.common.ControllerListener2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public abstract class n0 {
    public static final l0 m = new l0();
    public static final NullPointerException n = new NullPointerException("No image request was specified!");
    public static final AtomicLong o = new AtomicLong();
    public final Context a;
    public final Set b;
    public final Set c;
    public o3e g;
    public boolean k;
    public Object d = null;
    public Object e = null;
    public Object f = null;
    public bs3 h = null;
    public boolean i = false;
    public boolean j = false;
    public gn4 l = null;

    public n0(Context context, Set set, Set set2) {
        this.a = context;
        this.b = set;
        this.c = set2;
    }

    public final xwa a() {
        xwa xwaVar;
        Object obj;
        if (!(this.g == null || (this.e == null && this.f == null))) {
            throw new IllegalStateException("Cannot specify DataSourceSupplier with other ImageRequests! Use one or the other.");
        }
        if (this.e == null && (obj = this.f) != null) {
            this.e = obj;
            this.f = null;
        }
        n06.s();
        ywa ywaVar = (ywa) this;
        n06.s();
        try {
            gn4 gn4Var = ywaVar.l;
            String strValueOf = String.valueOf(o.getAndIncrement());
            if (gn4Var instanceof xwa) {
                xwaVar = (xwa) gn4Var;
            } else {
                kv2 kv2Var = ywaVar.q;
                xwa xwaVar2 = new xwa((Resources) kv2Var.a, (bd4) kv2Var.b, (h54) ((wm4) kv2Var.c), (ExecutorService) ((Executor) kv2Var.o), (qe4) ((el8) kv2Var.X), (zy) kv2Var.Y);
                o3e o3eVar = (o3e) kv2Var.Z;
                if (o3eVar != null) {
                    xwaVar2.D = ((Boolean) o3eVar.get()).booleanValue();
                }
                xwaVar = xwaVar2;
            }
            o3e o3eVarB = ywaVar.b(xwaVar, strValueOf);
            tr6 tr6Var = (tr6) ywaVar.e;
            m54 m54Var = ywaVar.p.h;
            zm0 zm0VarR = (m54Var == null || tr6Var == null) ? null : tr6Var.q != null ? m54Var.r(tr6Var, ywaVar.d) : m54Var.l(tr6Var, ywaVar.d);
            Object obj2 = ywaVar.d;
            xwaVar.getClass();
            n06.s();
            xwaVar.g(obj2, strValueOf);
            xwaVar.s = false;
            xwaVar.t = false;
            xwaVar.C = o3eVarB;
            xwaVar.v(null);
            xwaVar.B = zm0VarR;
            xwaVar.E = null;
            xwaVar.v(null);
            n06.s();
            xwaVar.t(ywaVar.r, ywaVar);
            n06.s();
            xwaVar.t = false;
            xwaVar.o = this.k;
            xwaVar.p = null;
            boolean z = this.i;
            if (z) {
                if (xwaVar.d == null) {
                    uo6 uo6Var = new uo6();
                    uo6Var.b = false;
                    uo6Var.a = 4;
                    uo6Var.c = 0;
                    xwaVar.d = uo6Var;
                }
                xwaVar.d.b = z;
                if (xwaVar.e == null) {
                    g76 g76Var = new g76(this.a);
                    xwaVar.e = g76Var;
                    g76Var.a = xwaVar;
                }
            }
            Set set = this.b;
            if (set != null) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    xwaVar.a((bs3) it.next());
                }
            }
            Set set2 = this.c;
            if (set2 != null) {
                Iterator it2 = set2.iterator();
                while (it2.hasNext()) {
                    xwaVar.g.addListener((ControllerListener2) it2.next());
                }
            }
            bs3 bs3Var = this.h;
            if (bs3Var != null) {
                xwaVar.a(bs3Var);
            }
            if (this.j) {
                xwaVar.a(m);
            }
            n06.s();
            return xwaVar;
        } catch (Throwable th) {
            n06.s();
            throw th;
        }
    }

    public final o3e b(xwa xwaVar, String str) {
        o3e o3eVar = this.g;
        if (o3eVar != null) {
            return o3eVar;
        }
        Object obj = this.e;
        o3e m0Var = obj != null ? new m0(this, xwaVar, str, obj, this.d, 1) : null;
        if (m0Var != null && this.f != null) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(m0Var);
            arrayList.add(new m0(this, xwaVar, str, this.f, this.d, 1));
            m0Var = new nv6(arrayList, false);
        }
        return m0Var == null ? new uz3() : m0Var;
    }
}
