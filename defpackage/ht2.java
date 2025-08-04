package defpackage;

import kotlin.coroutines.Continuation;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes.dex */
public final class ht2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ fu2 Z;
    public final /* synthetic */ long w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ht2(int i, fu2 fu2Var, long j, Continuation continuation) {
        super(2, continuation);
        this.Y = i;
        this.Z = fu2Var;
        this.w0 = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ht2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ht2(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        int i;
        tf3 tf3VarK;
        int i2 = 1;
        int i3 = 2;
        pu3 pu3Var = pu3.a;
        int i4 = this.X;
        jue jueVar = jue.a;
        if (i4 == 0) {
            wx3.H(obj);
            int i5 = xob.oneme_chat_action_add_to_folder;
            fu2 fu2Var = this.Z;
            long j = this.w0;
            int i6 = this.Y;
            if (i6 == i5 || i6 == (i = xob.oneme_chat_action_remove_from_folder)) {
                i22 i22Var = (i22) ((aw2) fu2.r(fu2Var)).m(j).a.getValue();
                if (i22Var == null) {
                    return jueVar;
                }
                taf.o(fu2Var.Q0, new gfa(i22Var.b.a));
            } else if (i6 == i) {
                taf.o(fu2Var.Q0, new gfa(j));
            } else if (i6 == xob.oneme_chat_action_delete_channel) {
                i22 i22Var2 = (i22) ((aw2) fu2.r(fu2Var)).m(j).a.getValue();
                if (i22Var2 == null) {
                    return jueVar;
                }
                taf.o(fu2Var.R0, i22Var2.b() ? l22.d(i22Var2) : l22.e(i22Var2));
            } else if (i6 == xob.oneme_chat_action_delete_chat) {
                i22 i22Var3 = (i22) ((aw2) fu2.r(fu2Var)).m(j).a.getValue();
                if (i22Var3 == null) {
                    return jueVar;
                }
                taf.o(fu2Var.R0, i22Var3.J() ? l22.g(i22Var3) : i22Var3.b() ? l22.f(i22Var3) : l22.e(i22Var3));
            } else if (i6 == xob.oneme_chat_action_leave) {
                i22 i22Var4 = (i22) ((aw2) fu2.r(fu2Var)).m(j).a.getValue();
                if (i22Var4 == null) {
                    return jueVar;
                }
                taf.o(fu2Var.R0, i22Var4.b() ? i22Var4.G() ? l22.i(i22Var4) : l22.k(i22Var4) : i22Var4.G() ? l22.h(i22Var4) : l22.j(i22Var4));
            } else if (i6 == xob.oneme_chat_action_close_chat) {
                taf.o(fu2Var.R0, l22.c(j));
            } else if (i6 == xob.oneme_chat_action_close_channel) {
                taf.o(fu2Var.R0, l22.b(j));
            } else if (i6 == xob.oneme_chat_action_block) {
                i22 i22Var5 = (i22) ((aw2) fu2.r(fu2Var)).m(j).a.getValue();
                if ((i22Var5 != null ? i22Var5.k() : null) != null) {
                    taf.o(fu2Var.R0, l22.a(i22Var5));
                }
            } else if (i6 == xob.oneme_chat_action_add_favorite) {
                k77[] k77VarArr = fu2.Z0;
                vqc vqcVar = (vqc) ((xzc) fu2Var.x0.getValue());
                vqcVar.getClass();
                int iO = (int) vqcVar.o(PmsKey.f62maxfavoritechats, 5);
                int iF = ((aw2) ((bv2) fu2Var.y0.getValue())).l().F();
                l05 l05Var = fu2Var.R0;
                if (iF < iO) {
                    t52 t52VarT = fu2Var.t();
                    t52VarT.getClass();
                    udd.q("t52", "addToFavorites: " + j);
                    t52VarT.Z(j, System.currentTimeMillis(), true);
                    taf.o(l05Var, new kpc());
                } else {
                    taf.o(l05Var, new med(new jge(cic.a0, cs.g0(new Object[]{new Integer(iO)}))));
                }
            } else if (i6 == xob.oneme_chat_action_remove_favorite) {
                k77[] k77VarArr2 = fu2.Z0;
                fu2Var.t().V(j, true);
            } else if (i6 == xob.oneme_chat_action_mark_as_unread) {
                i22 i22Var6 = (i22) ((aw2) fu2.r(fu2Var)).m(j).a.getValue();
                if (i22Var6 != null) {
                    ((m0c) fu2Var.D0.getValue()).c(i22Var6);
                }
            } else if (i6 == xob.oneme_chat_action_mark_as_read) {
                i22 i22Var7 = (i22) ((aw2) fu2.r(fu2Var)).m(j).a.getValue();
                if (i22Var7 == null) {
                    return jueVar;
                }
                ((m0c) fu2Var.D0.getValue()).b(i22Var7);
            } else if (i6 == xob.oneme_chat_action_unmute) {
                k77[] k77VarArr3 = fu2.Z0;
                fu2Var.t().g0(j);
            } else if (i6 == xob.oneme_chat_action_mute) {
                i22 i22Var8 = (i22) ((aw2) fu2.r(fu2Var)).m(j).a.getValue();
                if (i22Var8 == null) {
                    return jueVar;
                }
                taf.o(fu2Var.R0, l22.l(i22Var8));
            } else if (i6 == xob.oneme_chat_action_select) {
                taf.o(fu2Var.R0, l22.m());
            } else if (i6 == qhc.a) {
                l05 l05Var2 = fu2Var.Q0;
                zu2.c.getClass();
                rf0.j(":complaint?chat_id=" + j, l05Var2);
            } else if (i6 == xob.oneme_chat_action_clear_chat_history) {
                taf.o(fu2Var.R0, new aed(new hge(h2a.g), new ct2(fu2Var, j, i3)));
            } else if (i6 == xob.oneme_chat_action_suspend_bot) {
                k77[] k77VarArr4 = fu2.Z0;
                fu2Var.getClass();
                taf.o(fu2Var.R0, new aed(new hge(h2a.t), new ct2(fu2Var, j, 0)));
            } else if (i6 == xob.oneme_chat_action_suspend_and_delete_bot) {
                k77[] k77VarArr5 = fu2.Z0;
                fu2Var.getClass();
                taf.o(fu2Var.R0, new aed(new hge(h2a.s), new ct2(fu2Var, j, i2)));
            } else if (i6 == xob.oneme_chat_action_move_rights_and_leave) {
                i22 i22Var9 = (i22) ((aw2) fu2.r(fu2Var)).m(j).a.getValue();
                if (i22Var9 == null) {
                    return jueVar;
                }
                boolean zG = i22Var9.G();
                l05 l05Var3 = fu2Var.Q0;
                if (zG) {
                    taf.o(l05Var3, new s69(j));
                } else {
                    zu2.c.getClass();
                    rf0.j(":profile/change-owner?chat_id=" + j + "&leave_chat=true", l05Var3);
                }
            } else {
                int i7 = xob.oneme_confirm_delete;
                long j2 = this.w0;
                if (i6 == i7 || i6 == xob.oneme_confirm_delete_for_all) {
                    k77[] k77VarArr6 = fu2.Z0;
                    y8c.a((y8c) fu2Var.Z.getValue(), j2);
                } else if (i6 == xob.oneme_confirm_leave) {
                    k77[] k77VarArr7 = fu2.Z0;
                    fu2Var.t().Q(j);
                } else if (i6 == xob.oneme_confirm_block) {
                    i22 i22Var10 = (i22) ((aw2) fu2.r(fu2Var)).m(j).a.getValue();
                    if (i22Var10 == null || (tf3VarK = i22Var10.k()) == null) {
                        return jueVar;
                    }
                    taf.o(fu2Var.R0, new aed(new hge(h2a.F), new ka(fu2Var, 7, tf3VarK)));
                    ch3 ch3Var = (ch3) fu2Var.A0.getValue();
                    long jN = tf3VarK.n();
                    this.X = 1;
                    ch3Var.a(jN);
                    if (jueVar == pu3Var) {
                        return pu3Var;
                    }
                } else if (i6 == xob.oneme_confirm_mute_1_hour) {
                    int i8 = zp4.o;
                    long jP = mt0.P(1, eq4.HOURS);
                    this.X = 2;
                    fu2.s(fu2Var, j2, jP);
                    if (jueVar == pu3Var) {
                        return pu3Var;
                    }
                } else if (i6 == xob.oneme_confirm_mute_4_hour) {
                    int i9 = zp4.o;
                    long jP2 = mt0.P(4, eq4.HOURS);
                    this.X = 3;
                    fu2.s(fu2Var, j2, jP2);
                    if (jueVar == pu3Var) {
                        return pu3Var;
                    }
                } else if (i6 == xob.oneme_confirm_mute_1_day) {
                    int i10 = zp4.o;
                    long jP3 = mt0.P(1, eq4.DAYS);
                    this.X = 4;
                    fu2.s(fu2Var, j2, jP3);
                    if (jueVar == pu3Var) {
                        return pu3Var;
                    }
                } else if (i6 == xob.oneme_confirm_mute_infinite) {
                    this.X = 5;
                    k77[] k77VarArr8 = fu2.Z0;
                    t52 t52VarT2 = fu2Var.t();
                    i22 i22VarB = t52VarT2.B(j);
                    if (i22VarB != null) {
                        t52VarT2.l(-1L, i22VarB);
                        ((gy9) ((pk) t52VarT2.p.get())).r(i22VarB.a);
                    }
                    if (jueVar == pu3Var) {
                        return pu3Var;
                    }
                } else if (i6 == xob.oneme_chat_action_clear_saved_messages) {
                    taf.o(fu2Var.R0, new sz2());
                }
            }
        } else {
            if (i4 != 1 && i4 != 2 && i4 != 3 && i4 != 4 && i4 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
