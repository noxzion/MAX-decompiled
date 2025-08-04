package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class pv5 implements mua {
    public final Set a;
    public final lw5 b;
    public final j54 c;
    public final Long d;
    public final boolean e;
    public final Context f;
    public final t97 g;
    public final t97 h;
    public final t97 i;
    public final t97 j;
    public final t97 k;
    public final t97 l;
    public final grd m;
    public final t0c n;
    public List o;
    public final hcd p;
    public final s0c q;
    public final qe4 r;
    public final grd s;
    public final t0c t;
    public final t97 u;
    public final t97 v;
    public ou3 w;
    public boolean x;

    public pv5(Set set, lw5 lw5Var, j54 j54Var, Long l, boolean z, Context context, t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6) {
        this.a = set;
        this.b = lw5Var;
        this.c = j54Var;
        this.d = l;
        this.e = z;
        this.f = context;
        this.g = t97Var;
        this.h = t97Var2;
        this.i = t97Var3;
        this.j = t97Var4;
        this.k = t97Var5;
        this.l = t97Var6;
        grd grdVarA = hrd.a(null);
        this.m = grdVarA;
        this.n = new t0c(grdVarA);
        this.o = hw4.a;
        hcd hcdVarB = icd.b(0, Integer.MAX_VALUE, 2, 1);
        this.p = hcdVarB;
        this.q = new s0c(hcdVarB);
        this.r = new qe4(17);
        grd grdVarA2 = hrd.a(Boolean.TRUE);
        this.s = grdVarA2;
        this.t = new t0c(grdVarA2);
        final int i = 0;
        this.u = ez3.O(3, new s16(this) { // from class: lv5
            public final /* synthetic */ pv5 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        Drawable drawableB = gq3.b(this.b.f, phc.K1);
                        if (drawableB != null) {
                            return drawableB;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    default:
                        Drawable drawableB2 = gq3.b(this.b.f, phc.L1);
                        if (drawableB2 != null) {
                            return drawableB2;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                }
            }
        });
        final int i2 = 1;
        this.v = ez3.O(3, new s16(this) { // from class: lv5
            public final /* synthetic */ pv5 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        Drawable drawableB = gq3.b(this.b.f, phc.K1);
                        if (drawableB != null) {
                            return drawableB;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    default:
                        Drawable drawableB2 = gq3.b(this.b.f, phc.L1);
                        if (drawableB2 != null) {
                            return drawableB2;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                }
            }
        });
        if (!(!set.isEmpty())) {
            throw new IllegalStateException("You must specify messages to forward!".toString());
        }
    }

    @Override // defpackage.mua
    public final void a() {
        this.w = null;
    }

    @Override // defpackage.mua
    public final void b(zta ztaVar) {
        ((AtomicReference) this.c.X).updateAndGet(new zx0(10, ztaVar));
    }

    @Override // defpackage.mua
    public final void c(ou3 ou3Var) {
        this.w = ou3Var;
        xs7.E(ou3Var, ((n3a) ((pae) this.g.getValue())).b(), null, new ov5(this, null), 2);
    }

    @Override // defpackage.mua
    public final void d() {
        ((AtomicReference) this.c.X).updateAndGet(new pb2(8));
    }

    @Override // defpackage.mua
    public final void e(long j) {
        ((AtomicReference) this.c.X).updateAndGet(new axc(j));
    }

    public final void f() {
        t97 t97Var = this.l;
        if (((i03) ((f03) t97Var.getValue())).g.getBoolean("app.onboarding.author_visibility", false)) {
            return;
        }
        this.p.g(tv5.a);
        ((i03) ((f03) t97Var.getValue())).i("app.onboarding.author_visibility", true);
    }

    public final Drawable g() {
        return ((Boolean) this.s.getValue()).booleanValue() ? (Drawable) this.u.getValue() : (Drawable) this.v.getValue();
    }

    public final void h(CharSequence charSequence, Set set, boolean z) {
        Object next;
        if (set.isEmpty() || this.x) {
            return;
        }
        boolean z2 = true;
        this.x = true;
        Object objU = o23.U(set);
        ((Number) objU).longValue();
        if (set.size() != 1) {
            objU = null;
        }
        Long l = (Long) objU;
        if (l != null && !z) {
            this.p.g(new qv5(l, this.a, this.d, this.e, null, 16));
            return;
        }
        if (l != null) {
            Iterator it = ((Set) ((AtomicReference) this.c.X).get()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((zta) next).a == l.longValue()) {
                        break;
                    }
                }
            }
            zta ztaVar = (zta) next;
            if ((ztaVar != null ? ztaVar.b : null) != yta.a && this.d == null) {
                z2 = false;
            }
        }
        boolean z3 = z2;
        ou3 ou3Var = this.w;
        if (ou3Var != null) {
            xs7.D(ou3Var, sk9.a.plus(((n3a) ((pae) this.g.getValue())).a()), ru3.c, new nv5(this, charSequence, set, z3, l, null));
        }
    }
}
