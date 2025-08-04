package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class sh2 extends ol implements qce, tna {
    public final String A0;
    public long X;
    public final int Y;
    public final List Z;
    public final long o;
    public final ch2 w0;
    public final boolean x0;
    public final int y0;
    public final int z0;

    public sh2(long j, long j2, long j3, int i, List list, ch2 ch2Var, boolean z, int i2, int i3) {
        super(j);
        this.o = j2;
        this.X = j3;
        this.Y = i;
        this.Z = list;
        this.w0 = ch2Var;
        this.x0 = z;
        this.y0 = i2;
        this.z0 = i3;
        this.A0 = sh2.class.getName();
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) throws Throwable {
        i22 i22VarB;
        uh2 uh2Var = (uh2) lbeVar;
        boolean z = !uh2Var.X.isEmpty();
        long j = this.o;
        if (z) {
            ArrayList arrayListK = p().k(j, uh2Var.X);
            if (!arrayListK.isEmpty()) {
                ArrayList arrayList = new ArrayList(q23.H(arrayListK, 10));
                Iterator it = arrayListK.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((vo8) it.next()).b));
                }
                p().c(j, arrayList);
                l().c(new l89(j, arrayList, null));
            }
        }
        if (uh2Var.c != null) {
            m().c0(Collections.singletonList(uh2Var.c));
        }
        if (this.w0 == ch2.ADMIN && this.Y == 1 && (i22VarB = m().B(j)) != null) {
            Iterator it2 = this.Z.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                } else if (!i22VarB.b.R.containsKey(Long.valueOf(((Number) it2.next()).longValue()))) {
                    l().c(new jh0(this.a, new uae("friend.blocks.me", "friend.blocks.me", null)));
                    break;
                }
            }
        }
        l().c(new vh2(this.a, this.Z, this.w0, this.o, this.Y));
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        if (!iu7.F(uaeVar.b)) {
            f();
        }
        l().c(new jh0(this.a, uaeVar));
        if (this.w0 == ch2.MEMBER) {
            l().c(new hr3(uaeVar, this.o, this.Z));
        }
    }

    @Override // defpackage.tna
    public final int e() {
        o62 o62Var;
        m62 m62Var;
        i22 i22VarB = m().B(this.o);
        if (i22VarB == null || (m62Var = (o62Var = i22VarB.b).c) == m62.Y || m62Var == m62.X || m62Var == m62.o) {
            return 3;
        }
        if (this.X == 0) {
            long j = o62Var.a;
            if (j != 0) {
                this.X = j;
            }
        }
        return this.X != 0 ? 1 : 2;
    }

    @Override // defpackage.tna
    public final void f() {
        udd.q(this.A0, "onMaxFailCount");
        int iOrdinal = this.w0.ordinal();
        int i = this.Y;
        List list = this.Z;
        long j = this.o;
        if (iOrdinal == 0) {
            int iT = hr1.t(i);
            if (iT == 0) {
                t52 t52VarM = m();
                i22 i22VarB = t52VarM.B(j);
                if (i22VarB != null) {
                    t52VarM.h(j, false, new d52(1, list));
                    t52VarM.m.c(new mw2(Collections.singletonList(Long.valueOf(i22VarB.a)), false));
                }
            } else {
                if (iT != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                m().d(j, list);
            }
        } else if (iOrdinal == 1) {
            int iT2 = hr1.t(i);
            if (iT2 == 0) {
                t52 t52VarM2 = m();
                i22 i22VarB2 = t52VarM2.B(j);
                if (i22VarB2 != null) {
                    t52VarM2.h(j, false, new d52(2, list));
                    t52VarM2.m.c(new mw2(Collections.singletonList(Long.valueOf(i22VarB2.a)), false));
                }
            } else {
                if (iT2 != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                t52 t52VarM3 = m();
                i22 i22VarB3 = t52VarM3.B(j);
                if (i22VarB3 != null) {
                    t52VarM3.h(j, false, new ph0(t52VarM3, list, this.z0, 2));
                    t52VarM3.m.c(new mw2(Collections.singletonList(Long.valueOf(i22VarB3.a)), false));
                }
            }
        } else if (iOrdinal != 2) {
            throw new NoWhenBranchMatchedException();
        }
        ((gy9) j()).j(this.X);
        t().d(this.a);
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.ChatMembersUpdate chatMembersUpdate = new Tasks.ChatMembersUpdate();
        chatMembersUpdate.requestId = this.a;
        chatMembersUpdate.chatId = this.o;
        chatMembersUpdate.chatServerId = this.X;
        chatMembersUpdate.operation = th2.b(this.Y);
        chatMembersUpdate.userIds = ek8.n(this.Z);
        chatMembersUpdate.chatMemberType = this.w0.a;
        chatMembersUpdate.showHistory = this.x0;
        return gr8.toByteArray(chatMembersUpdate);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.I0;
    }

    @Override // defpackage.tna
    public final int h() {
        return 1000000;
    }

    @Override // defpackage.ol
    public final ibe i() {
        return new dt(this.X, this.Y, this.Z, this.w0, this.x0, this.y0, this.z0);
    }
}
