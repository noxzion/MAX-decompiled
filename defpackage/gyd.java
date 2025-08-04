package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class gyd extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ lyd Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gyd(lyd lydVar, Continuation continuation) {
        super(2, continuation);
        this.Y = lydVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        gyd gydVar = (gyd) n((txd) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        gydVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        gyd gydVar = new gyd(this.Y, continuation);
        gydVar.X = obj;
        return gydVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        List list;
        List list2;
        ted tedVar;
        int i;
        grd grdVar;
        wx3.H(obj);
        txd txdVar = (txd) this.X;
        List list3 = txdVar.a;
        if (list3 != null && (list = txdVar.b) != null && (list2 = txdVar.c) != null && (tedVar = txdVar.d) != null) {
            k77[] k77VarArr = lyd.F0;
            lyd lydVar = this.Y;
            lydVar.getClass();
            ArrayList arrayList = new ArrayList();
            boolean z = !list3.isEmpty();
            grd grdVar2 = lydVar.A0;
            hud hudVar = z ? new hud(-9223372036854775807L, new hge(y5a.l), null, Integer.valueOf(phc.d2), lydVar.s(-9223372036854775807L, list3), 1, ((uxd) grdVar2.getValue()).a == 0, false, 132) : null;
            hud hudVar2 = list.isEmpty() ^ true ? new hud(-9223372036854775806L, new hge(y5a.j), null, Integer.valueOf(phc.L), lydVar.s(-9223372036854775806L, list), 2, hudVar == null, false, 132) : null;
            boolean z2 = hudVar == null && hudVar2 == null;
            List list4 = tedVar.a;
            hud hudVar3 = list4.isEmpty() ^ true ? new hud(-9223372036854775805L, new hge(y5a.k), null, Integer.valueOf(w5a.e), lydVar.s(-9223372036854775805L, list4), 3, z2, false, 132) : null;
            List listN0 = o23.n0(tedVar.b, 100);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listN0) {
                xtd xtdVar = (xtd) obj2;
                if (list2.isEmpty()) {
                    grdVar = grdVar2;
                    arrayList2.add(obj2);
                } else {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        grdVar = grdVar2;
                        if (xtdVar.a == ((xtd) it.next()).a) {
                            break;
                        }
                        grdVar2 = grdVar;
                    }
                    grdVar = grdVar2;
                    arrayList2.add(obj2);
                }
                grdVar2 = grdVar;
            }
            grd grdVar3 = grdVar2;
            lg7 lg7VarC = hwf.c();
            lg7VarC.add(h85.a);
            if (hudVar != null) {
                lyd.q(lg7VarC, hudVar, arrayList);
            }
            if (hudVar2 != null) {
                lyd.q(lg7VarC, hudVar2, arrayList);
            }
            if (hudVar3 != null) {
                lyd.q(lg7VarC, hudVar3, arrayList);
            }
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                lyd.q(lg7VarC, lydVar.r((xtd) it2.next(), 4), arrayList);
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                hud hudVarR = lydVar.r((xtd) it3.next(), 5);
                arrayList.add(new ix1(hudVarR.a, hudVarR));
                lg7VarC.add(hudVarR);
            }
            lg7 lg7VarA = hwf.a(lg7VarC);
            udd.q(lyd.class.getName(), "stickers loaded, sets:" + arrayList.size() + ",content:" + lg7VarA.getSize());
            vxd vxdVar = new vxd(arrayList, lg7VarA);
            grd grdVar4 = lydVar.x0;
            grdVar4.m(null, vxdVar);
            long andSet = lydVar.z0.getAndSet(0L);
            if (andSet > 0) {
                Iterator it4 = ((vxd) grdVar4.getValue()).a.iterator();
                int i2 = 0;
                while (true) {
                    if (!it4.hasNext()) {
                        i = 1;
                        i2 = -1;
                        break;
                    }
                    if (((ix1) it4.next()).b.a == andSet) {
                        i = 1;
                        break;
                    }
                    i2++;
                }
                int i3 = i2 - i;
                grdVar3.m(null, new uxd(andSet, 0, i3 < 0 ? 0 : i3, 2));
                lydVar.t(andSet, null);
            }
        }
        return jue.a;
    }
}
