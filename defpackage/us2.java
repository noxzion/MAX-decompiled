package defpackage;

import kotlin.coroutines.Continuation;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes.dex */
public final class us2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ bt2 Z;
    public final /* synthetic */ long w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public us2(int i, bt2 bt2Var, long j, Continuation continuation) {
        super(2, continuation);
        this.Y = i;
        this.Z = bt2Var;
        this.w0 = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((us2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new us2(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        int i;
        tf3 tf3VarK;
        pu3 pu3Var = pu3.a;
        int i2 = this.X;
        jue jueVar = jue.a;
        if (i2 == 0) {
            wx3.H(obj);
            int i3 = xob.oneme_chat_action_add_to_folder;
            bt2 bt2Var = this.Z;
            long j = this.w0;
            int i4 = this.Y;
            if (i4 == i3 || i4 == (i = xob.oneme_chat_action_remove_from_folder)) {
                k77[] k77VarArr = bt2.U0;
                i22 i22Var = (i22) ((aw2) bt2Var.s()).m(j).a.getValue();
                if (i22Var == null) {
                    return jueVar;
                }
                taf.o(bt2Var.L0, new gfa(i22Var.b.a));
            } else if (i4 == i) {
                taf.o(bt2Var.L0, new gfa(j));
            } else if (i4 == xob.oneme_chat_action_delete_channel) {
                k77[] k77VarArr2 = bt2.U0;
                i22 i22Var2 = (i22) ((aw2) bt2Var.s()).m(j).a.getValue();
                if (i22Var2 == null) {
                    return jueVar;
                }
                taf.o(bt2Var.M0, i22Var2.b() ? l22.d(i22Var2) : l22.e(i22Var2));
            } else if (i4 == xob.oneme_chat_action_delete_chat) {
                k77[] k77VarArr3 = bt2.U0;
                i22 i22Var3 = (i22) ((aw2) bt2Var.s()).m(j).a.getValue();
                if (i22Var3 == null) {
                    return jueVar;
                }
                taf.o(bt2Var.M0, i22Var3.J() ? l22.g(i22Var3) : i22Var3.b() ? l22.f(i22Var3) : l22.e(i22Var3));
            } else if (i4 == xob.oneme_chat_action_leave) {
                k77[] k77VarArr4 = bt2.U0;
                i22 i22Var4 = (i22) ((aw2) bt2Var.s()).m(j).a.getValue();
                if (i22Var4 == null) {
                    return jueVar;
                }
                taf.o(bt2Var.M0, i22Var4.b() ? i22Var4.G() ? l22.i(i22Var4) : l22.k(i22Var4) : i22Var4.G() ? l22.h(i22Var4) : l22.j(i22Var4));
            } else if (i4 == xob.oneme_chat_action_close_chat) {
                taf.o(bt2Var.M0, l22.c(j));
            } else if (i4 == xob.oneme_chat_action_close_channel) {
                taf.o(bt2Var.M0, l22.b(j));
            } else if (i4 == xob.oneme_chat_action_block) {
                k77[] k77VarArr5 = bt2.U0;
                i22 i22Var5 = (i22) ((aw2) bt2Var.s()).m(j).a.getValue();
                if ((i22Var5 != null ? i22Var5.k() : null) != null) {
                    taf.o(bt2Var.M0, l22.a(i22Var5));
                }
            } else if (i4 == xob.oneme_chat_action_add_favorite) {
                k77[] k77VarArr6 = bt2.U0;
                vqc vqcVar = (vqc) ((xzc) bt2Var.y0.getValue());
                vqcVar.getClass();
                int iO = (int) vqcVar.o(PmsKey.f62maxfavoritechats, 5);
                int iF = ((aw2) bt2Var.s()).l().F();
                l05 l05Var = bt2Var.M0;
                if (iF < iO) {
                    t52 t52VarL = ((aw2) bt2Var.s()).l();
                    t52VarL.getClass();
                    udd.q("t52", "addToFavorites: " + j);
                    t52VarL.Z(j, System.currentTimeMillis(), true);
                    taf.o(l05Var, new kpc());
                } else {
                    taf.o(l05Var, new med(new jge(cic.a0, cs.g0(new Object[]{new Integer(iO)}))));
                }
            } else if (i4 == xob.oneme_chat_action_remove_favorite) {
                k77[] k77VarArr7 = bt2.U0;
                ((aw2) bt2Var.s()).l().V(j, true);
            } else if (i4 == xob.oneme_chat_action_mark_as_unread) {
                k77[] k77VarArr8 = bt2.U0;
                i22 i22Var6 = (i22) ((aw2) bt2Var.s()).m(j).a.getValue();
                if (i22Var6 == null) {
                    return jueVar;
                }
                m0c m0cVar = (m0c) bt2Var.D0.getValue();
                i22 i22VarY = m0cVar.a().y(i22Var6.b.a);
                if (i22VarY != null) {
                    m0cVar.c(i22VarY);
                }
            } else if (i4 == xob.oneme_chat_action_mark_as_read) {
                k77[] k77VarArr9 = bt2.U0;
                i22 i22Var7 = (i22) ((aw2) bt2Var.s()).m(j).a.getValue();
                if (i22Var7 == null) {
                    return jueVar;
                }
                ((m0c) bt2Var.D0.getValue()).b(i22Var7);
            } else if (i4 == xob.oneme_chat_action_unmute) {
                k77[] k77VarArr10 = bt2.U0;
                ((aw2) bt2Var.s()).l().g0(j);
            } else if (i4 == xob.oneme_chat_action_mute) {
                k77[] k77VarArr11 = bt2.U0;
                i22 i22Var8 = (i22) ((aw2) bt2Var.s()).m(j).a.getValue();
                if (i22Var8 == null) {
                    return jueVar;
                }
                taf.o(bt2Var.M0, l22.l(i22Var8));
            } else if (i4 == xob.oneme_chat_action_select) {
                taf.o(bt2Var.M0, l22.m());
            } else if (i4 == xob.oneme_chat_action_move_rights_and_leave) {
                k77[] k77VarArr12 = bt2.U0;
                i22 i22Var9 = (i22) ((aw2) bt2Var.s()).m(j).a.getValue();
                if (i22Var9 == null) {
                    return jueVar;
                }
                boolean zG = i22Var9.G();
                l05 l05Var2 = bt2Var.L0;
                if (zG) {
                    taf.o(l05Var2, new s69(j));
                } else {
                    zu2.c.getClass();
                    rf0.j(":profile/change-owner?chat_id=" + j + "&leave_chat=true", l05Var2);
                }
            } else {
                int i5 = xob.oneme_confirm_delete;
                long j2 = this.w0;
                if (i4 == i5 || i4 == xob.oneme_confirm_delete_for_all) {
                    y8c.a((y8c) bt2Var.w0.getValue(), j2);
                } else if (i4 == xob.oneme_confirm_leave) {
                    k77[] k77VarArr13 = bt2.U0;
                    ((aw2) bt2Var.s()).l().Q(j);
                } else if (i4 == xob.oneme_confirm_block) {
                    k77[] k77VarArr14 = bt2.U0;
                    i22 i22Var10 = (i22) ((aw2) bt2Var.s()).m(j).a.getValue();
                    if (i22Var10 == null || (tf3VarK = i22Var10.k()) == null) {
                        return jueVar;
                    }
                    ch3 ch3Var = (ch3) bt2Var.E0.getValue();
                    long jN = tf3VarK.n();
                    this.X = 1;
                    ch3Var.a(jN);
                    if (jueVar == pu3Var) {
                        return pu3Var;
                    }
                } else if (i4 == xob.oneme_confirm_mute_1_hour) {
                    int i6 = zp4.o;
                    long jP = mt0.P(1, eq4.HOURS);
                    this.X = 2;
                    bt2.q(bt2Var, j2, jP);
                    if (jueVar == pu3Var) {
                        return pu3Var;
                    }
                } else if (i4 == xob.oneme_confirm_mute_4_hour) {
                    int i7 = zp4.o;
                    long jP2 = mt0.P(4, eq4.HOURS);
                    this.X = 3;
                    bt2.q(bt2Var, j2, jP2);
                    if (jueVar == pu3Var) {
                        return pu3Var;
                    }
                } else if (i4 == xob.oneme_confirm_mute_1_day) {
                    int i8 = zp4.o;
                    long jP3 = mt0.P(1, eq4.DAYS);
                    this.X = 4;
                    bt2.q(bt2Var, j2, jP3);
                    if (jueVar == pu3Var) {
                        return pu3Var;
                    }
                } else if (i4 == xob.oneme_confirm_mute_infinite) {
                    this.X = 5;
                    k77[] k77VarArr15 = bt2.U0;
                    t52 t52VarL2 = ((aw2) bt2Var.s()).l();
                    i22 i22VarB = t52VarL2.B(j);
                    if (i22VarB != null) {
                        t52VarL2.l(-1L, i22VarB);
                        ((gy9) ((pk) t52VarL2.p.get())).r(i22VarB.a);
                    }
                    if (jueVar == pu3Var) {
                        return pu3Var;
                    }
                }
            }
        } else {
            if (i2 != 1 && i2 != 2 && i2 != 3 && i2 != 4 && i2 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
