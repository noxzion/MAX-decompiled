package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class nb9 implements va9, zp {
    public static final long I;
    public static final long J;
    public static final /* synthetic */ int K = 0;
    public boolean A;
    public l68 B;
    public l68 C;
    public z78 D;
    public long E;
    public float F;
    public final grd G;
    public final t0c H;
    public final Context a;
    public final pae b;
    public final mg5 c;
    public final to8 d;
    public final f03 e;
    public final tt0 f;
    public final i4a g;
    public final ContextScope h;
    public final t97 i;
    public final t97 j;
    public volatile qod k;
    public int l;
    public r38 m;
    public za9 n;
    public Handler q;
    public final grd s;
    public final t0c t;
    public final grd u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public final float z;
    public final CopyOnWriteArraySet o = new CopyOnWriteArraySet();
    public final LinkedHashMap p = new LinkedHashMap();
    public final eq6 r = new eq6(16, this);

    static {
        int i = zp4.o;
        eq4 eq4Var = eq4.SECONDS;
        I = mt0.P(1, eq4Var);
        J = mt0.P(3, eq4Var);
    }

    public nb9(Context context, xzc xzcVar, pae paeVar, mg5 mg5Var, to8 to8Var, f03 f03Var, tt0 tt0Var, aq aqVar, i4a i4aVar, ku3 ku3Var, t97 t97Var, t97 t97Var2) {
        this.a = context;
        this.b = paeVar;
        this.c = mg5Var;
        this.d = to8Var;
        this.e = f03Var;
        this.f = tt0Var;
        this.g = i4aVar;
        this.i = t97Var;
        this.j = t97Var2;
        this.h = n1g.a(((n3a) paeVar).c().getImmediate().plus(x87.c()).plus(ku3Var));
        grd grdVarA = hrd.a(-1L);
        this.s = grdVarA;
        this.t = new t0c(grdVarA);
        this.u = hrd.a(-1L);
        this.v = 1;
        this.z = 1.0f;
        this.A = true;
        this.E = -1L;
        this.F = 1.0f;
        kdf kdfVar = (kdf) aqVar;
        kdfVar.i.add(this);
        if (kdfVar.c()) {
            h();
        }
        grd grdVarA2 = hrd.a(Float.valueOf(0.0f));
        this.G = grdVarA2;
        this.H = new t0c(grdVarA2);
    }

    public static final l68 d(nb9 nb9Var, int i) {
        if (i == -1) {
            nb9Var.getClass();
            return null;
        }
        r38 r38Var = nb9Var.m;
        if (r38Var != null) {
            return r38Var.x0().n(i, r38Var.a, 0L).c;
        }
        return null;
    }

    public static final void i(nb9 nb9Var) {
        nb9Var.l = 0;
        xs7.E(nb9Var.h, null, null, new mb9(nb9Var, null), 3);
        if (nb9Var.n == null) {
            za9 za9Var = new za9(nb9Var);
            r38 r38Var = nb9Var.m;
            if (r38Var != null) {
                r38Var.z(za9Var);
            }
            nb9Var.n = za9Var;
        }
        udd.q("nb9", "notifyListeners");
        synchronized (nb9Var.o) {
            Iterator it = nb9Var.o.iterator();
            while (it.hasNext()) {
                ((ya9) it.next()).a(nb9Var.l(), nb9Var.m());
            }
        }
    }

    public static l68 j(String str, String str2, m68 m68Var, String str3, String str4, Bundle bundle) {
        a68 a68Var;
        r58 r58Var = new r58();
        q44 q44Var = new q44();
        List listEmptyList = Collections.emptyList();
        e8c e8cVar = e8c.X;
        x58 x58Var = new x58();
        d68 d68Var = d68.d;
        Uri uri = str == null ? null : Uri.parse(str);
        str2.getClass();
        x78 x78Var = new x78();
        x78Var.b = str3;
        x78Var.a = str4;
        x78Var.H = bundle;
        x78Var.G = Integer.valueOf(m68Var.ordinal());
        z78 z78Var = new z78(x78Var);
        oyb.k(((Uri) q44Var.e) == null || ((UUID) q44Var.d) != null);
        if (uri != null) {
            a68Var = new a68(uri, null, ((UUID) q44Var.d) != null ? new w58(q44Var) : null, null, listEmptyList, null, e8cVar, null, -9223372036854775807L);
        } else {
            a68Var = null;
        }
        return new l68(str2, new v58(r58Var), a68Var, new z58(x58Var), z78Var, d68Var);
    }

    @Override // defpackage.zp
    public final void a() {
        udd.q("nb9", "disconnect: ");
        g();
        this.k = xs7.E(this.h, null, null, new db9(this, null), 3);
    }

    @Override // defpackage.zp
    public final void c() {
        h();
    }

    public final void e(ta9 ta9Var) {
        synchronized (this.o) {
            try {
                ab9 ab9Var = new ab9(ta9Var);
                ya9 ya9Var = (ya9) this.p.put(ta9Var, ab9Var);
                if (ya9Var != null) {
                    this.o.remove(ya9Var);
                }
                this.o.add(ab9Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f() {
        udd.q("nb9", "cancelPositionObserving");
        Handler handler = this.q;
        if (handler != null) {
            handler.removeCallbacks(this.r);
        }
    }

    public final void g() {
        udd.q("nb9", "cancelScheduledConnectionAction");
        qod qodVar = this.k;
        if (qodVar != null) {
            qodVar.cancel((CancellationException) null);
        }
        this.k = null;
    }

    public final void h() {
        g();
        this.k = xs7.E(this.h, null, null, new bb9(this, null), 3);
    }

    public final void k(boolean z) {
        udd.q("nb9", "disconnectNow started");
        Handler handler = this.q;
        if (handler != null) {
            handler.removeCallbacks(this.r);
        }
        this.q = null;
        xs7.E(this.h, null, null, new mb9(this, null), 3);
        if (z) {
            g();
        }
    }

    public final long l() {
        String str;
        Long lH;
        l68 l68Var = this.B;
        if (l68Var == null || (str = l68Var.a) == null || (lH = o0e.H(str)) == null) {
            return -1L;
        }
        return lH.longValue();
    }

    public final m68 m() {
        z78 z78Var;
        Integer num;
        ns7 ns7Var = m68.a;
        l68 l68Var = this.B;
        int iIntValue = (l68Var == null || (z78Var = l68Var.d) == null || (num = z78Var.H) == null) ? -1 : num.intValue();
        ns7Var.getClass();
        return ns7.c(iIntValue);
    }

    public final ua9 n() {
        z78 z78Var = this.D;
        Map map = null;
        if (z78Var == null) {
            return null;
        }
        CharSequence charSequence = z78Var.a;
        if (charSequence == null) {
            charSequence = "";
        }
        Bundle bundle = z78Var.I;
        if (bundle != null) {
            Set<String> setKeySet = bundle.keySet();
            int iS = ju7.S(q23.H(setKeySet, 10));
            if (iS < 16) {
                iS = 16;
            }
            Map linkedHashMap = new LinkedHashMap(iS);
            for (String str : setKeySet) {
                linkedHashMap.put(str, bundle.get(str));
            }
            map = linkedHashMap;
        }
        if (map == null) {
            map = iw4.a;
        }
        return new ua9(z78Var.b, charSequence, map);
    }

    public final long o() {
        return ((Number) this.s.getValue()).longValue();
    }

    public final boolean p(long j) {
        return l() == j;
    }

    public final void q() {
        xs7.E(this.h, null, null, new fb9(this, null), 3);
    }

    public final void r() {
        xs7.E(this.h, null, null, new gb9(this, null), 3);
    }

    public final void s(ta9 ta9Var) {
        synchronized (this.o) {
            ya9 ya9Var = (ya9) this.p.remove(ta9Var);
            if (ya9Var != null) {
                this.o.remove(ya9Var);
            }
        }
    }

    public final void t() {
        xs7.E(this.h, null, null, new lb9(this, null), 3);
    }

    public final void u() {
        udd.q("nb9", "tryToStartPositionObserving");
        f();
        if (this.q == null) {
            this.q = new Handler(Looper.getMainLooper());
        }
        Handler handler = this.q;
        if (handler != null) {
            handler.post(this.r);
        }
    }
}
