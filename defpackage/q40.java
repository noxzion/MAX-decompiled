package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.a;
import androidx.fragment.app.e;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import one.me.sdk.arch.Widget;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class q40 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int a;
    public Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ q40(int i, Object obj) {
        this.a = i;
        this.c = obj;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }

    private final void d(View view) {
    }

    private final void e(View view) {
    }

    private final void f(View view) {
    }

    private final void g(View view) {
    }

    private final void h(View view) {
    }

    private final void i(View view) {
    }

    private final void j(View view) {
    }

    private final void k(View view) {
    }

    private final void l(View view) {
    }

    private final void m(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        xa4 xa4Var;
        int i = 2;
        int i2 = 5;
        Object obj = this.c;
        switch (this.a) {
            case 0:
                r40 r40Var = (r40) this.b;
                g37 g37Var = r40Var.X0;
                m40 m40Var = (m40) obj;
                if (g37Var == null || !g37Var.isActive()) {
                    r40Var.X0 = ez3.N(new ck5(m40Var.k, new o40(r40Var, null), i2), paf.b(view));
                }
                g37 g37Var2 = r40Var.W0;
                if (g37Var2 == null || !g37Var2.isActive()) {
                    r40Var.W0 = ez3.N(new ck5(m40Var.l, new p40(r40Var, null), i2), paf.b(view));
                    break;
                }
                break;
            case 1:
                ua2 ua2Var = (ua2) this.b;
                g37 g37Var3 = ua2Var.P0;
                if (g37Var3 == null || !g37Var3.isActive()) {
                    ua2Var.P0 = ez3.N(new ck5((zqd) obj, new ta2(ua2Var, null), i2), paf.b(view));
                    break;
                }
                break;
            case 2:
                qe5 qe5Var = (qe5) this.b;
                g37 g37Var4 = qe5Var.J0;
                if (g37Var4 == null || !g37Var4.isActive()) {
                    qe5Var.J0 = ez3.N(new ck5(((pc5) obj).n, new pe5(qe5Var, null), i2), paf.b(view));
                    break;
                }
                break;
            case 3:
                e eVar = (e) this.b;
                a aVar = eVar.c;
                eVar.k();
                ViewGroup viewGroup = (ViewGroup) aVar.Y0.getParent();
                ((jx5) obj).a.K();
                Object tag = viewGroup.getTag(sqb.special_effects_controller_view_tag);
                if (tag instanceof xa4) {
                    xa4Var = (xa4) tag;
                } else {
                    xa4Var = new xa4(viewGroup);
                    viewGroup.setTag(sqb.special_effects_controller_view_tag, xa4Var);
                }
                xa4Var.h();
                break;
            case 4:
                ((View) this.b).removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap = eaf.a;
                r9f.c((View) obj);
                break;
            case 5:
                ((View) this.b).removeOnAttachStateChangeListener(this);
                ng8 ng8Var = (ng8) obj;
                ng8Var.setPadding(ng8Var.getPaddingLeft(), ng8Var.getPaddingTop(), ng8Var.getPaddingRight(), a24.X((nsf.f(null, ng8Var.getRootWindowInsets()).a.f(2).d > 0 ? 2 : 8) * dh4.c().getDisplayMetrics().density));
                break;
            case 6:
                ((View) this.b).removeOnAttachStateChangeListener(this);
                ((b7e) obj).requestApplyInsets();
                break;
            case 8:
                zid zidVar = (zid) this.b;
                g37 g37Var5 = zidVar.J0;
                if (g37Var5 == null || !g37Var5.isActive()) {
                    zidVar.J0 = ez3.N(new ck5(((wid) obj).d, new yid(zidVar, null), i2), paf.b(view));
                    break;
                }
                break;
            case 9:
                bjd bjdVar = (bjd) this.b;
                g37 g37Var6 = bjdVar.R0;
                if (g37Var6 == null || !g37Var6.isActive()) {
                    bjdVar.R0 = ez3.N(new ck5(((wid) obj).d, new ajd(bjdVar, null), i2), paf.b(view));
                    break;
                }
                break;
            case 10:
                kme kmeVar = (kme) this.b;
                if (kmeVar != null) {
                    kmeVar.B((RecyclerView) view);
                }
                this.b = gp0.l((RecyclerView) obj);
                break;
            case 11:
                ha4 ha4Var = oi4.a;
                ContextScope contextScopeA = n1g.a(MainDispatcherLoader.dispatcher);
                this.b = contextScopeA;
                ez3.N(new ck5(new ck5(new ik5(wce.d0, i), new yce(view, null)), new zce((ade) obj, view, null), i2), contextScopeA);
                break;
            case 13:
                ac7 ac7VarB = paf.b(view);
                a6f a6fVar = (a6f) this.b;
                qod qodVar = a6fVar.L0;
                h5f h5fVar = (h5f) obj;
                if (qodVar == null || !qodVar.isActive()) {
                    a6fVar.L0 = ez3.N(new ck5(h5fVar.f, new z5f(a6fVar, null), i2), ac7VarB);
                }
                ac7 ac7VarB2 = paf.b(view);
                qod qodVar2 = a6fVar.K0;
                if (qodVar2 == null || !qodVar2.isActive()) {
                    a6fVar.K0 = ez3.N(new ck5(h5fVar.d, new y5f(a6fVar, null), i2), ac7VarB2);
                    break;
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                break;
            case 7:
                ((View) this.b).removeOnAttachStateChangeListener(this);
                pc7 pc7Var = ((xha) this.c).a;
                if (pc7Var == null) {
                    pc7Var = null;
                }
                pc7Var.d(nb7.ON_DESTROY);
                break;
            case 8:
            case 9:
                break;
            case 10:
                kme kmeVar = (kme) this.b;
                if (kmeVar != null) {
                    kmeVar.B((RecyclerView) view);
                }
                this.b = null;
                break;
            case 11:
                try {
                    ContextScope contextScope = (ContextScope) this.b;
                    if (contextScope != null) {
                        n1g.c(contextScope, null);
                    }
                    this.b = null;
                    break;
                } catch (Throwable unused) {
                    return;
                }
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                ((View) this.b).removeOnAttachStateChangeListener(this);
                m3f m3fVar = (m3f) this.c;
                f9f f9fVar = (f9f) m3fVar.Q();
                if (f9fVar.b != null && f9fVar.getChildCount() > 0) {
                    m3fVar.t();
                    break;
                }
                break;
            case 13:
                break;
            default:
                udd.q(xie.w((Widget) this.b), "lifecycle: postCreateView invoke onViewDetachedFromWindow");
                view.removeOnAttachStateChangeListener(this);
                ((irf) this.c).a = true;
                break;
        }
    }

    public /* synthetic */ q40(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public q40(jx5 jx5Var, e eVar) {
        this.a = 3;
        this.c = jx5Var;
        this.b = eVar;
    }
}
