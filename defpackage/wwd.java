package defpackage;

import one.me.stickerssettings.StickersSettingsScreen;

/* loaded from: classes2.dex */
public final /* synthetic */ class wwd implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ StickersSettingsScreen b;

    public /* synthetic */ wwd(StickersSettingsScreen stickersSettingsScreen, int i) {
        this.a = i;
        this.b = stickersSettingsScreen;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                k77[] k77VarArr = StickersSettingsScreen.Y;
                this.b.getRouter().C();
                break;
            case 1:
                StickersSettingsScreen stickersSettingsScreen = this.b;
                k77[] k77VarArr2 = StickersSettingsScreen.Y;
                gxd gxdVarL0 = stickersSettingsScreen.l0();
                int iG = ((b7c) obj).g();
                String name = gxd.class.getName();
                fn6 fn6Var = udd.e;
                if (fn6Var != null) {
                    gxdVarL0.getClass();
                    if (fn6Var.c()) {
                        fn6Var.d(tn7.X, name, "Move finish. moved:" + gxdVarL0.x0 + ", target:" + gxdVarL0.z0, null);
                    }
                }
                Long l = gxdVarL0.x0;
                Long l2 = gxdVarL0.z0;
                if (l == null || l2 == null || gxdVarL0.y0 == -1 || gxdVarL0.y0 == iG) {
                    gxdVarL0.y0 = -1;
                    gxdVarL0.x0 = null;
                    gxdVarL0.z0 = null;
                } else {
                    gxdVarL0.y0 = -1;
                    gxdVarL0.x0 = null;
                    gxdVarL0.z0 = null;
                    gxdVarL0.A0.o1(gxdVarL0, gxd.F0[0], xs7.D(gxdVarL0.a, ((n3a) gxdVarL0.c).b(), ru3.b, new exd(gxdVarL0, l, l2, null)));
                }
                break;
            case 2:
                dtc dtcVar = (dtc) obj;
                k77[] k77VarArr3 = StickersSettingsScreen.Y;
                gxd gxdVarL02 = this.b.l0();
                gxdVarL02.getClass();
                boolean z = dtcVar instanceof btc;
                l05 l05Var = gxdVarL02.w0;
                if (z) {
                    vwd.c.getClass();
                    rf0.j(":stickers/set?set_id=" + ((btc) dtcVar).a, l05Var);
                } else if (dtcVar instanceof ctc) {
                    taf.o(l05Var, ((ctc) dtcVar).b);
                }
                break;
            case 3:
                dtc dtcVar2 = (dtc) obj;
                k77[] k77VarArr4 = StickersSettingsScreen.Y;
                gxd gxdVarL03 = this.b.l0();
                gxdVarL03.getClass();
                if (dtcVar2 instanceof btc) {
                    lg7 lg7VarC = hwf.c();
                    int i = rca.k;
                    hge hgeVar = new hge(sca.n);
                    Integer numValueOf = Integer.valueOf(phc.Z1);
                    int i2 = j9a.H;
                    lg7VarC.add(new pq3(i, hgeVar, numValueOf, Integer.valueOf(i2), 4));
                    lg7VarC.add(new pq3(rca.l, new hge(sca.o), Integer.valueOf(l9a.z), Integer.valueOf(i2), 4));
                    lg7VarC.add(new pq3(rca.i, new hge(sca.f), Integer.valueOf(phc.u), Integer.valueOf(i2), 4));
                    lg7VarC.add(new pq3(rca.j, new hge(sca.m), Integer.valueOf(phc.x), Integer.valueOf(j9a.F), 4));
                    lg7 lg7VarA = hwf.a(lg7VarC);
                    gxdVarL03.B0 = Long.valueOf(((btc) dtcVar2).a);
                    taf.o(gxdVarL03.Z, new o6d(lg7VarA));
                }
                break;
            default:
                b7c b7cVar = (b7c) obj;
                k77[] k77VarArr5 = StickersSettingsScreen.Y;
                lp.K(b7cVar.a, je6.LONG_PRESS);
                o27 o27Var = this.b.o;
                if (o27Var != null) {
                    o27Var.t(b7cVar);
                }
                break;
        }
        return jue.a;
    }
}
