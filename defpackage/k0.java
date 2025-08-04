package defpackage;

import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.fresco.middleware.HasExtraData;
import com.facebook.fresco.ui.common.ControllerListener2;
import com.facebook.fresco.ui.common.ForwardingControllerListener2;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public abstract class k0 implements gn4, ad4, f76 {
    public static final Map v = at6.a("component_tag", "drawee");
    public static final Map w = at6.b(HasExtraData.KEY_ORIGIN, "memory_bitmap", HasExtraData.KEY_ORIGIN_SUBCATEGORY, "shortcut");
    public static final Class x = k0.class;
    public final kn4 a;
    public final bd4 b;
    public final Executor c;
    public uo6 d;
    public g76 e;
    public bs3 f;
    public final ForwardingControllerListener2 g;
    public y66 h;
    public Drawable i;
    public String j;
    public Object k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public String p;
    public g0 q;
    public Object r;
    public boolean s;
    public boolean t;
    public Drawable u;

    public k0(bd4 bd4Var, ExecutorService executorService) {
        this.a = kn4.c ? new kn4() : kn4.b;
        this.g = new ForwardingControllerListener2();
        this.s = true;
        this.t = false;
        this.b = bd4Var;
        this.c = executorService;
        g(null, null);
    }

    public final void a(bs3 bs3Var) {
        bs3Var.getClass();
        bs3 bs3Var2 = this.f;
        if (bs3Var2 instanceof j0) {
            ((j0) bs3Var2).b(bs3Var);
            return;
        }
        if (bs3Var2 == null) {
            this.f = bs3Var;
            return;
        }
        if (n06.w()) {
            n06.g("AbstractDraweeController#createInternal");
        }
        j0 j0Var = new j0();
        j0Var.b(bs3Var2);
        j0Var.b(bs3Var);
        if (n06.w()) {
            n06.m();
        }
        this.f = j0Var;
    }

    public abstract Drawable b(Object obj);

    public final Animatable c() {
        Object obj = this.u;
        if (obj instanceof Animatable) {
            return (Animatable) obj;
        }
        return null;
    }

    public final bs3 d() {
        bs3 bs3Var = this.f;
        return bs3Var == null ? dh0.a : bs3Var;
    }

    public abstract oq6 e(Object obj);

    public final y66 f() {
        y66 y66Var = this.h;
        if (y66Var != null) {
            return y66Var;
        }
        throw new IllegalStateException("mSettableDraweeHierarchy is null; Caller context: " + this.k);
    }

    public final synchronized void g(Object obj, String str) {
        bd4 bd4Var;
        try {
            n06.s();
            this.a.a(jn4.Y);
            if (!this.s && (bd4Var = this.b) != null) {
                bd4Var.b(this);
            }
            this.l = false;
            o();
            this.o = false;
            uo6 uo6Var = this.d;
            if (uo6Var != null) {
                uo6Var.b = false;
                uo6Var.a = 4;
                uo6Var.c = 0;
            }
            g76 g76Var = this.e;
            if (g76Var != null) {
                g76Var.a = null;
                g76Var.c = false;
                g76Var.d = false;
                g76Var.a = this;
            }
            bs3 bs3Var = this.f;
            if (bs3Var instanceof j0) {
                j0 j0Var = (j0) bs3Var;
                synchronized (j0Var) {
                    j0Var.a.clear();
                }
            } else {
                this.f = null;
            }
            y66 y66Var = this.h;
            if (y66Var != null) {
                y66Var.f.o(y66Var.a);
                y66Var.g();
                lfc lfcVar = this.h.d;
                lfcVar.X = null;
                lfcVar.invalidateSelf();
                this.h = null;
            }
            this.i = null;
            if (m75.a.i(2)) {
                m75.f(x, "controller %x %s -> %s: initialize", Integer.valueOf(System.identityHashCode(this)), this.j, str);
            }
            this.j = str;
            this.k = obj;
            n06.s();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean h(String str, g0 g0Var) {
        if (g0Var == null && this.q == null) {
            return true;
        }
        return str.equals(this.j) && g0Var == this.q && this.m;
    }

    public final void i(String str, Throwable th) {
        if (m75.a.i(2)) {
            Integer numValueOf = Integer.valueOf(System.identityHashCode(this));
            String str2 = this.j;
            if (m75.a.i(2)) {
                eo7 eo7Var = m75.a;
                String simpleName = x.getSimpleName();
                String.format(null, "controller %x %s: %s: failure: %s", numValueOf, str2, str, th);
                eo7Var.b(simpleName);
            }
        }
    }

    public final void j(Object obj, String str) {
        if (m75.a.i(2)) {
            Integer numValueOf = Integer.valueOf(System.identityHashCode(this));
            String str2 = this.j;
            String simpleName = obj != null ? obj.getClass().getSimpleName() : "<null>";
            e13 e13Var = (e13) obj;
            int iIdentityHashCode = 0;
            if (e13Var != null && e13Var.m0()) {
                iIdentityHashCode = System.identityHashCode(e13Var.b.b());
            }
            Object[] objArr = {numValueOf, str2, str, simpleName, Integer.valueOf(iIdentityHashCode)};
            if (m75.a.i(2)) {
                eo7 eo7Var = m75.a;
                String simpleName2 = x.getSimpleName();
                String.format(null, "controller %x %s: %s: image: %s %x", objArr);
                eo7Var.b(simpleName2);
            }
        }
    }

    public final ControllerListener2.Extras k(Map map, Map map2, Uri uri) {
        PointF pointF;
        String strValueOf;
        y66 y66Var = this.h;
        if (y66Var instanceof y66) {
            strValueOf = String.valueOf(!(y66Var.e(2) instanceof glc) ? null : y66Var.f(2).X);
            pointF = !(y66Var.e(2) instanceof glc) ? null : y66Var.f(2).Z;
        } else {
            pointF = null;
            strValueOf = null;
        }
        y66 y66Var2 = this.h;
        Rect bounds = y66Var2 == null ? null : y66Var2.d.getBounds();
        Object obj = this.k;
        boolean z = this.t;
        ControllerListener2.Extras extras = new ControllerListener2.Extras();
        if (bounds != null) {
            extras.viewportWidth = bounds.width();
            extras.viewportHeight = bounds.height();
        }
        extras.scaleType = strValueOf;
        if (pointF != null) {
            extras.focusX = Float.valueOf(pointF.x);
            extras.focusY = Float.valueOf(pointF.y);
        }
        extras.callerContext = obj;
        extras.logWithHighSamplingRate = z;
        extras.mainUri = uri;
        extras.datasourceExtras = map;
        extras.imageExtras = map2;
        extras.shortcutExtras = w;
        extras.componentExtras = v;
        extras.imageSourceExtras = null;
        return extras;
    }

    public final void l(String str, g0 g0Var, Throwable th, boolean z) {
        Drawable drawable;
        n06.s();
        if (!h(str, g0Var)) {
            i("ignore_old_datasource @ onFailure", th);
            g0Var.a();
            n06.s();
            return;
        }
        this.a.a(z ? jn4.B0 : jn4.C0);
        ForwardingControllerListener2 forwardingControllerListener2 = this.g;
        if (z) {
            i("final_failed @ onFailure", th);
            this.q = null;
            this.n = true;
            y66 y66Var = this.h;
            if (y66Var != null) {
                if (!this.o || (drawable = this.u) == null) {
                    boolean zQ = q();
                    r75 r75Var = y66Var.e;
                    if (zQ) {
                        r75Var.G0++;
                        y66Var.c();
                        if (r75Var.a(4) != null) {
                            y66Var.b(4);
                        } else {
                            y66Var.b(1);
                        }
                        r75Var.c();
                    } else {
                        r75Var.G0++;
                        y66Var.c();
                        if (r75Var.a(5) != null) {
                            y66Var.b(5);
                        } else {
                            y66Var.b(1);
                        }
                        r75Var.c();
                    }
                } else {
                    y66Var.j(drawable, 1.0f, true);
                }
            }
            ControllerListener2.Extras extrasK = k(g0Var == null ? null : g0Var.a, null, null);
            d().d(this.j, th);
            forwardingControllerListener2.onFailure(this.j, th, extrasK);
        } else {
            i("intermediate_failed @ onFailure", th);
            d().k(this.j, th);
            forwardingControllerListener2.onIntermediateImageFailed(this.j);
        }
        n06.s();
    }

    public final void m(String str, g0 g0Var, Object obj, float f, boolean z, boolean z2, boolean z3) {
        try {
            n06.s();
            if (!h(str, g0Var)) {
                j(obj, "ignore_old_datasource @ onNewResult");
                e13.S((e13) obj);
                g0Var.a();
                n06.s();
                return;
            }
            this.a.a(z ? jn4.z0 : jn4.A0);
            try {
                Drawable drawableB = b(obj);
                Object obj2 = this.r;
                Object obj3 = this.u;
                this.r = obj;
                this.u = drawableB;
                try {
                    if (z) {
                        j(obj, "set_final_result @ onNewResult");
                        this.q = null;
                        f().j(drawableB, 1.0f, z2);
                        oq6 oq6VarE = e(obj);
                        d().a(str, oq6VarE, c());
                        this.g.onFinalImageSet(str, oq6VarE, k(g0Var == null ? null : g0Var.a, oq6VarE == null ? null : oq6VarE.getExtras(), null));
                    } else if (z3) {
                        j(obj, "set_temporary_result @ onNewResult");
                        f().j(drawableB, 1.0f, z2);
                        oq6 oq6VarE2 = e(obj);
                        d().a(str, oq6VarE2, c());
                        this.g.onFinalImageSet(str, oq6VarE2, k(g0Var == null ? null : g0Var.a, oq6VarE2 == null ? null : oq6VarE2.getExtras(), null));
                    } else {
                        j(obj, "set_intermediate_result @ onNewResult");
                        f().j(drawableB, f, z2);
                        oq6 oq6VarE3 = e(obj);
                        d().h(str, oq6VarE3);
                        this.g.onIntermediateImageSet(str, oq6VarE3);
                    }
                    if (obj3 != null && obj3 != drawableB && (obj3 instanceof en4)) {
                        ((en4) obj3).a();
                    }
                    if (obj2 != null && obj2 != obj) {
                        j(obj2, "release_previous_result @ onNewResult");
                        e13.S((e13) obj2);
                    }
                    n06.s();
                } catch (Throwable th) {
                    if (obj3 != null && obj3 != drawableB && (obj3 instanceof en4)) {
                        ((en4) obj3).a();
                    }
                    if (obj2 != null && obj2 != obj) {
                        j(obj2, "release_previous_result @ onNewResult");
                        e13.S((e13) obj2);
                    }
                    throw th;
                }
            } catch (Exception e) {
                j(obj, "drawable_failed @ onNewResult");
                e13.S((e13) obj);
                l(str, g0Var, e, z);
                n06.s();
            }
        } catch (Throwable th2) {
            n06.s();
            throw th2;
        }
    }

    public final void n() {
        this.a.a(jn4.x0);
        uo6 uo6Var = this.d;
        if (uo6Var != null) {
            uo6Var.c = 0;
        }
        g76 g76Var = this.e;
        if (g76Var != null) {
            g76Var.c = false;
            g76Var.d = false;
        }
        y66 y66Var = this.h;
        if (y66Var != null) {
            y66Var.f.o(y66Var.a);
            y66Var.g();
        }
        o();
    }

    public final void o() {
        Map map;
        Map extras;
        boolean z = this.m;
        this.m = false;
        this.n = false;
        g0 g0Var = this.q;
        if (g0Var != null) {
            map = g0Var.a;
            g0Var.a();
            this.q = null;
        } else {
            map = null;
        }
        Object obj = this.u;
        if (obj != null && (obj instanceof en4)) {
            ((en4) obj).a();
        }
        if (this.p != null) {
            this.p = null;
        }
        this.u = null;
        Object obj2 = this.r;
        if (obj2 != null) {
            oq6 oq6VarE = e(obj2);
            extras = oq6VarE == null ? null : oq6VarE.getExtras();
            j(this.r, "release");
            e13.S((e13) this.r);
            this.r = null;
        } else {
            extras = null;
        }
        if (z) {
            d().g(this.j);
            this.g.onRelease(this.j, k(map, extras, null));
        }
    }

    public final void p(g0 g0Var, oq6 oq6Var) {
        d().e(this.k, this.j);
        String str = this.j;
        Object obj = this.k;
        xwa xwaVar = (xwa) this;
        tr6 tr6Var = xwaVar.H;
        tr6 tr6Var2 = xwaVar.I;
        Uri uri = tr6Var != null ? tr6Var.b : null;
        if (uri == null) {
            uri = tr6Var2 != null ? tr6Var2.b : null;
        }
        this.g.onSubmit(str, obj, k(g0Var == null ? null : g0Var.a, oq6Var != null ? oq6Var.getExtras() : null, uri));
    }

    public final boolean q() {
        uo6 uo6Var;
        return this.n && (uo6Var = this.d) != null && uo6Var.b && uo6Var.c < uo6Var.a;
    }

    public final void r() {
        e13 e13Var;
        ov0 ov0Var;
        n06.s();
        xwa xwaVar = (xwa) this;
        n06.s();
        try {
            el8 el8Var = xwaVar.A;
            if (el8Var == null || (ov0Var = xwaVar.B) == null) {
                n06.s();
                e13Var = null;
            } else {
                e13 e13Var2 = el8Var.get(ov0Var);
                if (e13Var2 == null || ((et6) ((b13) e13Var2.e0()).getQualityInfo()).c) {
                    n06.s();
                    e13Var = e13Var2;
                } else {
                    e13Var2.close();
                    n06.s();
                    e13Var = null;
                }
            }
            if (e13Var != null) {
                n06.s();
                this.q = null;
                this.m = true;
                this.n = false;
                this.a.a(jn4.H0);
                p(this.q, e(e13Var));
                synchronized (xwaVar) {
                }
                m(this.j, this.q, e13Var, 1.0f, true, true, true);
                n06.s();
                return;
            }
            this.a.a(jn4.y0);
            this.h.m(0.0f, true);
            this.m = true;
            this.n = false;
            n06.s();
            if (m75.a.i(2)) {
                m75.d(xwa.class, Integer.valueOf(System.identityHashCode(xwaVar)), "controller %x: getDataSource");
            }
            g0 g0Var = (g0) xwaVar.C.get();
            n06.s();
            this.q = g0Var;
            p(g0Var, null);
            if (m75.a.i(2)) {
                m75.f(x, "controller %x %s: submitRequest: dataSource: %x", Integer.valueOf(System.identityHashCode(this)), this.j, Integer.valueOf(System.identityHashCode(this.q)));
            }
            this.q.m(new i0(this, this.j, this.q.f()), this.c);
        } finally {
            n06.s();
        }
    }

    public String toString() {
        jg8 jg8VarX = at7.X(this);
        jg8VarX.g("isAttached", this.l);
        jg8VarX.g("isRequestSubmitted", this.m);
        jg8VarX.g("hasFetchFailed", this.n);
        e13 e13Var = (e13) this.r;
        int iIdentityHashCode = 0;
        if (e13Var != null && e13Var.m0()) {
            iIdentityHashCode = System.identityHashCode(e13Var.b.b());
        }
        jg8VarX.f(iIdentityHashCode, "fetchedImage");
        jg8VarX.h(this.a.a.toString(), "events");
        return jg8VarX.toString();
    }
}
