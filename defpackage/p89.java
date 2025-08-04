package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;
import ru.ok.tamtam.nano.Tasks;
import ru.ok.tamtam.nano.b;

/* loaded from: classes2.dex */
public final class p89 extends ol implements qce, tna {
    public static final /* synthetic */ int C0 = 0;
    public final String A0;
    public final String B0;
    public final long X;
    public final long Y;
    public final long Z;
    public final long o;
    public final ls8 w0;
    public final List x0;
    public final List y0;
    public final boolean z0;

    public p89(long j, long j2, long j3, long j4, long j5, String str, String str2, ls8 ls8Var, List list, List list2, boolean z) {
        super(j);
        this.o = j2;
        this.X = j3;
        this.Y = j4;
        this.Z = j5;
        this.w0 = ls8Var;
        this.x0 = list;
        this.y0 = list2;
        this.z0 = z;
        this.A0 = str == null ? "" : str;
        this.B0 = str2 != null ? str2 : "";
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        ym8 ym8Var;
        q89 q89Var = (q89) lbeVar;
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        to8 to8VarD = plVar.d();
        long j = this.X;
        vo8 vo8VarQ = to8VarD.q(j);
        if (vo8VarQ != null) {
            if (vo8VarQ.z0 == ls8.DELETED || (ym8Var = q89Var.c) == null) {
                return;
            }
            pl plVar2 = this.c;
            if (plVar2 == null) {
                plVar2 = null;
            }
            to8 to8VarD2 = plVar2.d();
            ((OneMeRoomDatabase) ((hz3) to8VarD2.a).c.a.m()).p(new wdc(1, new cp(to8VarD2, ym8Var, vo8VarQ, this, 3)));
            pl plVar3 = this.c;
            if (plVar3 == null) {
                plVar3 = null;
            }
            t52 t52VarC = plVar3.c();
            long j2 = this.o;
            i22 i22VarB = t52VarC.B(j2);
            if (vo8VarQ.Y0.b() && i22VarB != null && i22VarB.b.j == j) {
                pl plVar4 = this.c;
                if (plVar4 == null) {
                    plVar4 = null;
                }
                plVar4.c().v(j2);
            }
            pl plVar5 = this.c;
            (plVar5 != null ? plVar5 : null).b().c(new ove(this.o, vo8VarQ.b, 0));
        }
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        vo8 vo8VarQ = plVar.d().q(this.X);
        if (vo8VarQ != null) {
            if (vo8VarQ.z0 == ls8.DELETED) {
                return;
            }
            String str = uaeVar.b;
            if (!iu7.F(str)) {
                if ("attachment.not.ready".equals(str)) {
                    pl plVar2 = this.c;
                    if (plVar2 == null) {
                        plVar2 = null;
                    }
                    ((w10) plVar2.B.getValue()).b(vo8VarQ);
                } else {
                    f();
                    pl plVar3 = this.c;
                    if (plVar3 == null) {
                        plVar3 = null;
                    }
                    plVar3.b().c(new jh0(this.a, uaeVar));
                }
            }
            pl plVar4 = this.c;
            (plVar4 != null ? plVar4 : null).b().c(new ove(this.o, vo8VarQ.b, 0));
        }
    }

    @Override // defpackage.tna
    public final int e() {
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        to8 to8VarD = plVar.d();
        long j = this.X;
        vo8 vo8VarQ = to8VarD.q(j);
        pl plVar2 = this.c;
        if (plVar2 == null) {
            plVar2 = null;
        }
        t52 t52VarC = plVar2.c();
        long j2 = this.o;
        i22 i22VarB = t52VarC.B(j2);
        pl plVar3 = this.c;
        if (plVar3 == null) {
            plVar3 = null;
        }
        jee jeeVarE = plVar3.e();
        una unaVar = una.y0;
        long j3 = this.a;
        Iterator it = jeeVarE.h(j3, unaVar).iterator();
        while (it.hasNext()) {
            p89 p89Var = (p89) ((zde) it.next()).f;
            if (p89Var.o == j2 && p89Var.X == j) {
                udd.q("p89", "onPreExecute: later edit task found, REMOVE");
                return 3;
            }
        }
        if (vo8VarQ != null) {
            if (vo8VarQ.z0 != ls8.DELETED && i22VarB != null && (i22VarB.A() || i22VarB.O())) {
                long j4 = this.Z;
                if (j4 == 0) {
                    udd.q("p89", "onPreExecute: message serverId == 0, REMOVE");
                    return 3;
                }
                jj7 jj7Var = vo8VarQ.D0;
                String str = "onPreExecute: attaches not ready, SKIP";
                boolean z = this.z0;
                if (z && vo8VarQ.l(j10.c)) {
                    List<o10> list = jj7Var != null ? (List) jj7Var.a : null;
                    if (list == null) {
                        list = hw4.a;
                    }
                    for (o10 o10Var : list) {
                        if (o10Var.f()) {
                            a10 a10Var = o10Var.b;
                            String str2 = str;
                            if (a10Var.w0 != 0 && r1g.p(a10Var.Z)) {
                                pl plVar4 = this.c;
                                if (plVar4 == null) {
                                    plVar4 = null;
                                }
                                if (plVar4.e().j(j3).c > 20) {
                                    udd.q("p89", "onPreExecute: taskDb.failsCount > 20, REMOVE");
                                    f();
                                    return 3;
                                }
                                pl plVar5 = this.c;
                                if (plVar5 == null) {
                                    plVar5 = null;
                                }
                                ((gy9) plVar5.a()).E(this.Y, Collections.singletonList(Long.valueOf(j4)));
                                pl plVar6 = this.c;
                                (plVar6 != null ? plVar6 : null).e().c(j3);
                                udd.q("p89", str2);
                                return 2;
                            }
                            str = str2;
                        }
                    }
                }
                String str3 = str;
                if (z) {
                    if (!((!vo8VarQ.o() && vo8VarQ.m()) ? w10.a(jj7Var) : true)) {
                        udd.q("p89", str3);
                        return 2;
                    }
                }
                return 1;
            }
        }
        udd.q("p89", "onPreExecute: message or chat not found, REMOVE");
        return 3;
    }

    @Override // defpackage.tna
    public final void f() {
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        plVar.e().d(this.a);
        pl plVar2 = this.c;
        if (plVar2 == null) {
            plVar2 = null;
        }
        vo8 vo8VarQ = plVar2.d().q(this.X);
        if (vo8VarQ != null) {
            pl plVar3 = this.c;
            if (plVar3 == null) {
                plVar3 = null;
            }
            plVar3.d().x(vo8VarQ, bp8.Y);
            pl plVar4 = this.c;
            ((wr4) (plVar4 != null ? plVar4 : null).D.getValue()).a(this.X, this.o, this.B0, this.y0, this.w0, this.x0, this.z0);
        }
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.MsgEdit msgEdit = new Tasks.MsgEdit();
        msgEdit.requestId = this.a;
        msgEdit.chatId = this.o;
        msgEdit.messageId = this.X;
        msgEdit.chatServerId = this.Y;
        msgEdit.messageServerId = this.Z;
        msgEdit.text = this.A0;
        msgEdit.oldText = this.B0;
        msgEdit.oldStatus = this.w0.a;
        msgEdit.editAttaches = this.z0;
        List list = this.x0;
        if (list != null) {
            p10 p10Var = new p10();
            p10Var.a = list;
            msgEdit.oldAttaches = b.f(p10Var.c());
        }
        List list2 = this.y0;
        if (list2 != null) {
            msgEdit.oldElements = gp8.c(list2);
        }
        return gr8.toByteArray(msgEdit);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.y0;
    }

    @Override // defpackage.tna
    public final int h() {
        return 1000000;
    }

    @Override // defpackage.ol
    public final ibe i() {
        zy zyVar;
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        i22 i22VarB = plVar.c().B(this.o);
        pl plVar2 = this.c;
        if (plVar2 == null) {
            plVar2 = null;
        }
        vo8 vo8VarQ = plVar2.d().q(this.X);
        if (i22VarB == null || vo8VarQ == null) {
            return null;
        }
        if (this.z0) {
            zy zyVarF = fu7.f(vo8VarQ.D0);
            if (zyVarF == null) {
                zyVarF = new zy();
            }
            zyVar = zyVarF;
        } else {
            zyVar = null;
        }
        List list = vo8VarQ.V0;
        return new pn2(i22VarB.b.a, this.Z, this.A0, zyVar, list != null ? fu7.v(list) : null, vo8VarQ.X0);
    }
}
