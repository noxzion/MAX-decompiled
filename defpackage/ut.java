package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public final class ut extends ol implements qce {
    public final long X;
    public final int Y;
    public final /* synthetic */ int o = 0;

    public ut(int i, long j, long j2) {
        super(j);
        this.Y = i;
        this.X = j2;
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        switch (this.o) {
            case 0:
                vt vtVar = (vt) lbeVar;
                pl plVar = this.c;
                if (plVar == null) {
                    plVar = null;
                }
                xt xtVar = (xt) plVar.s.getValue();
                int i = this.Y;
                xtVar.getClass();
                if (i == 0) {
                    i = 2;
                }
                ArrayList arrayList = new ArrayList();
                List listEmptyList = Collections.emptyList();
                if (!vtVar.o.isEmpty()) {
                    List<vsc> list = vtVar.o;
                    zpc zpcVar = xtVar.f;
                    ArrayList arrayList2 = new ArrayList();
                    for (vsc vscVar : list) {
                        bqc bqcVar = vscVar.a;
                        if (bqcVar == bqc.Z) {
                            arrayList2.add(new dwd(vscVar.b, vscVar.d));
                        } else if (bqcVar == bqc.w0) {
                            arrayList2.add(new oud(vscVar.g, vscVar.b, vscVar.e));
                        } else if (bqcVar == bqc.x0) {
                            ArrayList arrayListK = fu7.k(vscVar.k);
                            arrayListK.addAll(fu7.p(vscVar.l, zpcVar));
                            arrayList2.add(new w2c(vscVar.b, arrayListK));
                        } else {
                            udd.s("fu7", "Unknown section " + vscVar, null);
                        }
                    }
                    zsd zsdVar = xtVar.a;
                    zsdVar.getClass();
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        wsc wscVar = (wsc) it.next();
                        int iT = hr1.t(wscVar.a);
                        if (iT == 1) {
                            arrayList3.addAll(zsdVar.c(((dwd) wscVar).c));
                        } else if (iT == 3) {
                            arrayList3.addAll(zsdVar.c((List) new au9(new au9(new ps9(ms9.j(((w2c) wscVar).c), new xsd(8), 1), new mb1(13, utd.class), 3), new xsd(9), 3).v().e()));
                        }
                    }
                    arrayList.addAll(arrayList3);
                    listEmptyList = arrayList2;
                }
                if (!listEmptyList.isEmpty()) {
                    zsd zsdVar2 = xtVar.a;
                    synchronized (zsdVar2) {
                        zsdVar2.h(listEmptyList);
                        zsdVar2.g(listEmptyList);
                        tic.a(new usd(zsdVar2, 0), zsdVar2.h, null, new xsd(2), null);
                    }
                }
                if (i == 2) {
                    ((j2b) xtVar.b).a.k("user.stickersLastSync", Long.valueOf(vtVar.c));
                } else if (i == 5 || i == 4) {
                    udd.p("xt", "onAssetsUpdate: set favorites sync=%d", Long.valueOf(vtVar.c));
                    ((j2b) xtVar.b).a.k("user.favoritesLastSync", Long.valueOf(vtVar.c));
                    l95 l95Var = xtVar.d;
                    List<vsc> list2 = vtVar.o;
                    l95Var.getClass();
                    for (vsc vscVar2 : list2) {
                        if ("FAVORITE_STICKER_SETS".equals(vscVar2.b)) {
                            long j = vscVar2.g;
                            Long lValueOf = Long.valueOf(j);
                            long j2 = vscVar2.j;
                            Long lValueOf2 = Long.valueOf(j2);
                            List list3 = vscVar2.e;
                            udd.p("l95", "onAssetsUpdate: sets=%s, marker=%d, updateTime=%d", list3, lValueOf, lValueOf2);
                            l95Var.g(j2);
                            f73 f73VarK = new w63(l95Var.b(), 2, new d52(9, list3)).k((qmc) l95Var.o.getValue());
                            pn1 pn1Var = new pn1(new g95(2), 0, new d74(1));
                            f73VarK.i(pn1Var);
                            l95Var.x0.a(pn1Var);
                            if (j != 0) {
                                l95Var.c(j);
                            }
                        }
                    }
                    fa5 fa5Var = xtVar.e;
                    List<vsc> list4 = vtVar.o;
                    fa5Var.getClass();
                    for (vsc vscVar3 : list4) {
                        if ("FAVORITE_STICKERS".equals(vscVar3.b)) {
                            long j3 = vscVar3.g;
                            Long lValueOf3 = Long.valueOf(j3);
                            long j4 = vscVar3.j;
                            Long lValueOf4 = Long.valueOf(j4);
                            List list5 = vscVar3.d;
                            udd.p("fa5", "onAssetsUpdate: stickers=%s, marker=%d, updateTime=%d", list5, lValueOf3, lValueOf4);
                            fa5Var.f(j4);
                            f73 f73VarK2 = new w63(((a95) fa5Var.a.get()).a(), 2, new d52(6, list5)).k((qmc) fa5Var.c.get());
                            pn1 pn1Var2 = new pn1(new d52(15, list5), 0, new b95(2, list5));
                            f73VarK2.i(pn1Var2);
                            fa5Var.h.a(pn1Var2);
                            if (j3 != 0) {
                                fa5Var.b(j3);
                            }
                        }
                    }
                } else if (i == 10) {
                    gj gjVar = xtVar.g;
                    List list6 = vtVar.o;
                    Map map = vtVar.w0;
                    ((lqc) gjVar.c).k("user.reactionsLastSync", Long.valueOf(vtVar.c));
                    gjVar.l.o1(gjVar, gj.p[1], xs7.E(gjVar.j, null, ru3.b, new zi(gjVar, list6, map, null), 1));
                }
                if (!vtVar.X.isEmpty()) {
                    for (Map.Entry entry : vtVar.X.entrySet()) {
                        zsd zsdVar3 = xtVar.a;
                        Long l = (Long) entry.getKey();
                        l.getClass();
                        osd osdVar = (osd) zsdVar3.a.get(l);
                        if (osdVar == null || osdVar.X < ((Long) entry.getValue()).longValue()) {
                            arrayList.add((Long) entry.getKey());
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    ek8.U(arrayList);
                    Iterator it2 = ek8.Z(arrayList).iterator();
                    while (it2.hasNext()) {
                        xtVar.c.c(2, (List) it2.next());
                    }
                }
                Map map2 = vtVar.Y;
                if (!map2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    List list7 = (List) xtVar.d.w0.A();
                    if (ek8.J(list7)) {
                        arrayList4.addAll(map2.keySet());
                    } else {
                        for (Map.Entry entry2 : map2.entrySet()) {
                            Long l2 = (Long) entry2.getKey();
                            Iterator it3 = list7.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    xtd xtdVar = (xtd) it3.next();
                                    if (xtdVar.a == l2.longValue()) {
                                        if (xtdVar.f >= ((Long) entry2.getValue()).longValue()) {
                                            break;
                                        }
                                    }
                                } else {
                                    arrayList4.add(l2);
                                }
                            }
                        }
                    }
                    if (!arrayList4.isEmpty()) {
                        xtVar.c.c(3, arrayList4);
                    }
                }
                pl plVar2 = this.c;
                (plVar2 != null ? plVar2 : null).b().c(new wt(this.a, 0));
                return;
            default:
                qm3 qm3Var = (qm3) lbeVar;
                l().c(new rm3(this.a, qm3Var.c, qm3Var.o, qm3Var.X));
                return;
        }
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        switch (this.o) {
            case 0:
                pl plVar = this.c;
                if (plVar == null) {
                    plVar = null;
                }
                plVar.b().c(new jh0(this.a, uaeVar));
                break;
            default:
                if (uaeVar instanceof lae) {
                    l().c(new jh0(this.a, uaeVar));
                    break;
                }
                break;
        }
    }

    @Override // defpackage.ol
    public final ibe i() {
        switch (this.o) {
            case 0:
                return new dt(this.Y, this.X, 0L, 0L);
            default:
                return new pn2(this.X, this.Y);
        }
    }

    public ut(long j, long j2, int i) {
        super(j);
        this.X = j2;
        this.Y = i;
    }
}
