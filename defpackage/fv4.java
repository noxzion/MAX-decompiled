package defpackage;

import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class fv4 extends jgd {
    public final /* synthetic */ int X = 0;
    public u16 Y;
    public final Object Z;

    public fv4(ku2 ku2Var, ExecutorService executorService) {
        super(executorService);
        this.Z = ku2Var;
    }

    @Override // defpackage.jgd
    /* renamed from: H */
    public /* bridge */ /* synthetic */ void r(chd chdVar, int i) {
        switch (this.X) {
            case 2:
                J((pp2) chdVar, i);
                break;
            default:
                super.r(chdVar, i);
                break;
        }
    }

    public void J(pp2 pp2Var, int i) {
        pi2 pi2Var = (pi2) this.o.f.get(i);
        f fVar = new f(1, (ku2) this.Z, ku2.class, "onChatItemClick", "onChatItemClick(J)V", 0, 14);
        zv zvVar = new zv(2, (ku2) this.Z, ku2.class, "onChatItemLongTap", "onChatItemLongTap(JLandroid/view/View;)V", 0, 8);
        pp2Var.A(pi2Var);
        p32 p32Var = (p32) pp2Var.a;
        a24.Z(p32Var, 300L, new ub(fVar, 15, pi2Var));
        p32Var.setOnLongClickListener(new d32(zvVar, pi2Var, pp2Var, 4));
    }

    @Override // defpackage.jgd, defpackage.f6c
    public /* bridge */ /* synthetic */ void r(b7c b7cVar, int i) {
        switch (this.X) {
            case 2:
                J((pp2) b7cVar, i);
                break;
            default:
                super.r(b7cVar, i);
                break;
        }
    }

    @Override // defpackage.f6c
    public final void s(b7c b7cVar, int i, List list) {
        switch (this.X) {
            case 0:
                ev4 ev4Var = (ev4) b7cVar;
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (it.next() instanceof gud) {
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : list) {
                                if (obj instanceof gx1) {
                                    arrayList.add(obj);
                                }
                            }
                            gx1 gx1Var = (gx1) o23.f0(arrayList);
                            if (gx1Var != null) {
                                ev4Var.F(gx1Var.a);
                                return;
                            } else {
                                r(ev4Var, i);
                                return;
                            }
                        }
                    }
                }
                r(ev4Var, i);
                return;
            case 1:
                sud sudVar = (sud) b7cVar;
                if (!list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (it2.next() instanceof gud) {
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj2 : list) {
                                if (obj2 instanceof gud) {
                                    arrayList2.add(obj2);
                                }
                            }
                            gud gudVar = (gud) o23.X(arrayList2);
                            if (gudVar == null) {
                                r(sudVar, i);
                                return;
                            } else if (gudVar instanceof eud) {
                                sudVar.G(((eud) gudVar).a);
                                return;
                            } else {
                                if (!(gudVar instanceof fud)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                sudVar.F(((fud) gudVar).a);
                                return;
                            }
                        }
                    }
                }
                r(sudVar, i);
                return;
            default:
                pp2 pp2Var = (pp2) b7cVar;
                u16 u16Var = this.Y;
                mu muVar = this.o;
                if (u16Var != null) {
                    u16Var.invoke(Long.valueOf(((pi2) muVar.f.get(i)).a));
                }
                if (!(!list.isEmpty())) {
                    J(pp2Var, i);
                    return;
                }
                ni2 ni2Var = new ni2(7);
                for (Object obj3 : list) {
                    ni2 ni2Var2 = obj3 instanceof ni2 ? (ni2) obj3 : null;
                    if (ni2Var2 != null) {
                        ni2Var.M1(ni2Var2);
                    }
                }
                pp2Var.B((pi2) muVar.f.get(i), ni2Var);
                return;
        }
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        switch (this.X) {
            case 0:
                return new ev4(viewGroup.getContext(), (ShapeDrawable) this.Z, (gw2) this.Y);
            case 1:
                return new sud(viewGroup.getContext(), (ShapeDrawable) this.Z, (gw2) this.Y);
            default:
                return new pp2(new p32(viewGroup.getContext()));
        }
    }

    public fv4(ExecutorService executorService, gw2 gw2Var, byte b) {
        super(executorService);
        this.Y = gw2Var;
        this.Z = new ShapeDrawable(new OvalShape());
    }

    public fv4(ExecutorService executorService, gw2 gw2Var) {
        super(executorService);
        this.Y = gw2Var;
        this.Z = new ShapeDrawable(new OvalShape());
    }
}
