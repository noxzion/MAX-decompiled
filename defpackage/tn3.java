package defpackage;

import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import java.util.concurrent.ExecutorService;
import one.me.chats.search.ChatsListSearchScreen;

/* loaded from: classes.dex */
public final class tn3 extends ig7 {
    public final /* synthetic */ int X = 0;
    public final Object Y;

    public tn3(sn3 sn3Var) {
        super(new w04(5));
        this.Y = sn3Var;
        A(true);
    }

    @Override // defpackage.f6c
    public long k(int i) {
        switch (this.X) {
            case 0:
                return hr1.t(((un3) C(i)).a);
            default:
                return super.k(i);
        }
    }

    @Override // defpackage.f6c
    public final int l(int i) {
        switch (this.X) {
            case 0:
                int iT = hr1.t(((un3) C(i)).a);
                if (iT != 0) {
                    return (iT == 2 || iT == 3) ? 2 : 1;
                }
                return 0;
            case 1:
                return f2a.t;
            default:
                return ((nrc) C(i)).getL0();
        }
    }

    @Override // defpackage.f6c
    public final void r(b7c b7cVar, int i) {
        CharSequence charSequenceO;
        i22 i22Var;
        tf3 tf3VarK;
        String string;
        String string2;
        int i2 = 24;
        final int i3 = 3;
        boolean z = false;
        z = false;
        z = false;
        final int i4 = 1;
        final int i5 = 2;
        switch (this.X) {
            case 0:
                final un3 un3Var = (un3) C(i);
                if (!(b7cVar instanceof vn3)) {
                    if (!(b7cVar instanceof po3)) {
                        if (b7cVar instanceof bo3) {
                            final bo3 bo3Var = (bo3) b7cVar;
                            final boolean z2 = j() > 1;
                            n2a n2aVar = (n2a) bo3Var.a;
                            int iT = hr1.t(un3Var.a);
                            if (iT != 1) {
                                int[] iArr = bo3.M0;
                                if (iT == 4) {
                                    n2aVar.setTitle(d8.u(n2aVar.getContext(), oz9.c));
                                    n2aVar.setSubtitle(d8.u(n2aVar.getContext(), oz9.i));
                                    float f = 24;
                                    n2aVar.x(gq3.b(n2aVar.getContext(), phc.v1), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                                    n2aVar.V0.setColors(iArr, new float[]{0.0f, 1.0f});
                                } else if (iT == 6) {
                                    n2aVar.setTitle(d8.u(n2aVar.getContext(), oz9.b));
                                    n2aVar.setSubtitle(d8.u(n2aVar.getContext(), oz9.a));
                                    float f2 = 24;
                                    n2aVar.x(gq3.b(n2aVar.getContext(), phc.W0), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density));
                                    n2aVar.V0.setColors(iArr, new float[]{0.0f, 1.0f});
                                }
                            } else {
                                n2aVar.setTitle(d8.u(n2aVar.getContext(), oz9.e));
                                n2aVar.setSubtitle(d8.u(n2aVar.getContext(), oz9.d));
                                float f3 = 24;
                                n2aVar.x(gq3.b(n2aVar.getContext(), phc.b), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f3 * dh4.c().getDisplayMetrics().density));
                                n2aVar.V0.setColors(bo3.L0, new float[]{0.0f, 1.0f});
                            }
                            n2aVar.setCloseButtonVisibility(false);
                            final int i6 = z ? 1 : 0;
                            n2aVar.setBannerClickListener(new View.OnClickListener() { // from class: ao3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    switch (i6) {
                                        case 0:
                                            bo3 bo3Var2 = (bo3) bo3Var;
                                            sn3 sn3Var = bo3Var2.J0;
                                            int i7 = un3Var.a;
                                            sn3Var.w(i7);
                                            bo3Var2.K0.a(xs7.R(i7), 1, z2 ? 1 : 2);
                                            break;
                                        default:
                                            po3 po3Var = (po3) bo3Var;
                                            sn3 sn3Var2 = po3Var.J0;
                                            int i8 = un3Var.a;
                                            sn3Var2.w(i8);
                                            po3Var.K0.a(xs7.R(i8), 2, z2 ? 1 : 2);
                                            break;
                                    }
                                }
                            });
                            n2aVar.setCloseButtonClickListener(new ub(bo3Var, 19, un3Var));
                            break;
                        }
                    } else {
                        final po3 po3Var = (po3) b7cVar;
                        final boolean z3 = j() > 1;
                        m7a m7aVar = (m7a) po3Var.a;
                        int iT2 = hr1.t(un3Var.a);
                        if (iT2 == 2) {
                            m7aVar.setTitle(d8.u(m7aVar.getContext(), oz9.h));
                            m7aVar.setSubtitle(d8.u(m7aVar.getContext(), oz9.g));
                            float f4 = 56;
                            m7aVar.x(gq3.b(m7aVar.getContext(), phc.b), a24.X(dh4.c().getDisplayMetrics().density * f4), a24.X(f4 * dh4.c().getDisplayMetrics().density));
                            m7aVar.V0.setColors(po3.L0, new float[]{0.0f, 1.0f});
                        } else if (iT2 == 3) {
                            m7aVar.setTitle(d8.u(m7aVar.getContext(), oz9.f));
                            m7aVar.setSubtitle(d8.u(m7aVar.getContext(), oz9.i));
                            float f5 = 56;
                            m7aVar.x(gq3.b(m7aVar.getContext(), phc.v1), a24.X(dh4.c().getDisplayMetrics().density * f5), a24.X(f5 * dh4.c().getDisplayMetrics().density));
                            m7aVar.V0.setColors(po3.M0, new float[]{0.0f, 1.0f});
                        }
                        m7aVar.setCloseButtonVisibility(false);
                        m7aVar.setBannerClickListener(new View.OnClickListener() { // from class: ao3
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i4) {
                                    case 0:
                                        bo3 bo3Var2 = (bo3) po3Var;
                                        sn3 sn3Var = bo3Var2.J0;
                                        int i7 = un3Var.a;
                                        sn3Var.w(i7);
                                        bo3Var2.K0.a(xs7.R(i7), 1, z3 ? 1 : 2);
                                        break;
                                    default:
                                        po3 po3Var2 = (po3) po3Var;
                                        sn3 sn3Var2 = po3Var2.J0;
                                        int i8 = un3Var.a;
                                        sn3Var2.w(i8);
                                        po3Var2.K0.a(xs7.R(i8), 2, z3 ? 1 : 2);
                                        break;
                                }
                            }
                        });
                        m7aVar.setCloseButtonClickListener(new ub(po3Var, 20, un3Var));
                        break;
                    }
                }
                break;
            case 1:
                ((x1c) ((y1c) b7cVar).a).setContacts((List) C(i));
                break;
            default:
                nrc nrcVar = (nrc) C(i);
                if (!(nrcVar instanceof rn2)) {
                    if (!(nrcVar instanceof w96)) {
                        if (!(nrcVar instanceof fn3)) {
                            if (!(nrcVar instanceof ba6)) {
                                if (nrcVar instanceof cs8) {
                                    cs8 cs8Var = (cs8) nrcVar;
                                    u16 u16Var = new u16(this) { // from class: wqc
                                        public final /* synthetic */ tn3 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // defpackage.u16
                                        public final Object invoke(Object obj) {
                                            nrc nrcVar2 = (nrc) obj;
                                            switch (i3) {
                                                case 0:
                                                    ((ChatsListSearchScreen) ((yqc) this.b.Y)).n0(nrcVar2);
                                                    break;
                                                case 1:
                                                    ((ChatsListSearchScreen) ((yqc) this.b.Y)).n0(nrcVar2);
                                                    break;
                                                case 2:
                                                    ((ChatsListSearchScreen) ((yqc) this.b.Y)).n0(nrcVar2);
                                                    break;
                                                default:
                                                    ((ChatsListSearchScreen) ((yqc) this.b.Y)).n0(nrcVar2);
                                                    break;
                                            }
                                            return jue.a;
                                        }
                                    };
                                    p32 p32Var = (p32) ((es8) b7cVar).a;
                                    a24.Z(p32Var, 300L, new xv5(u16Var, 15, cs8Var));
                                    if (cs8Var.Y != null) {
                                        p32Var.setTitle(cs8Var.x0);
                                        Uri uri = cs8Var.c;
                                        if (uri == null) {
                                            i22 i22Var2 = cs8Var.Y;
                                            i22Var2.i0();
                                            p32Var.d(i22Var2.B0, Long.valueOf(cs8Var.Y.e()));
                                        } else {
                                            p32Var.setAvatar(uri);
                                        }
                                    }
                                    if (p32Var.a(cs8Var.w0.a.toString())) {
                                        q1b q1bVar = cs8Var.w0;
                                        charSequenceO = udd.O(q1bVar.a, cs8Var.b, q1bVar.b);
                                    } else {
                                        charSequenceO = cs8Var.w0.a;
                                    }
                                    p32Var.setSubtitle(charSequenceO);
                                    w6a w6aVarO = nqc.a.o();
                                    long j = cs8Var.X.b;
                                    i03 i03Var = w6aVarO.c;
                                    p32Var.setTime(xs7.o(w6aVarO.a, i03Var.u(), j, i03Var.m(), true));
                                    i22 i22Var3 = cs8Var.Y;
                                    if ((i22Var3 != null && i22Var3.U()) || ((i22Var = cs8Var.Y) != null && (tf3VarK = i22Var.k()) != null && tf3VarK.u())) {
                                        z = true;
                                    }
                                    p32Var.setVerified(z);
                                    break;
                                }
                            } else {
                                ba6 ba6Var = (ba6) nrcVar;
                                u16 u16Var2 = new u16(this) { // from class: wqc
                                    public final /* synthetic */ tn3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // defpackage.u16
                                    public final Object invoke(Object obj) {
                                        nrc nrcVar2 = (nrc) obj;
                                        switch (i5) {
                                            case 0:
                                                ((ChatsListSearchScreen) ((yqc) this.b.Y)).n0(nrcVar2);
                                                break;
                                            case 1:
                                                ((ChatsListSearchScreen) ((yqc) this.b.Y)).n0(nrcVar2);
                                                break;
                                            case 2:
                                                ((ChatsListSearchScreen) ((yqc) this.b.Y)).n0(nrcVar2);
                                                break;
                                            default:
                                                ((ChatsListSearchScreen) ((yqc) this.b.Y)).n0(nrcVar2);
                                                break;
                                        }
                                        return jue.a;
                                    }
                                };
                                kh3 kh3Var = (kh3) ((ca6) b7cVar).a;
                                a24.Z(kh3Var, 300L, new xv5(u16Var2, i3, ba6Var));
                                q1b q1bVar2 = ba6Var.X;
                                boolean zM = kh3Var.M(q1bVar2.a.toString());
                                List list = ba6Var.b;
                                kh3Var.setName(zM ? udd.O(q1bVar2.a, list, q1bVar2.b) : q1bVar2.a);
                                q1b q1bVar3 = ba6Var.Y;
                                kh3Var.setMessage(kh3Var.L(q1bVar3.a.toString()) ? udd.O(q1bVar3.a, list, q1bVar3.b) : q1bVar3.a);
                                Uri uri2 = ba6Var.x0;
                                if (uri2 == null || (string = uri2.toString()) == null) {
                                    string = Uri.EMPTY.toString();
                                }
                                kh3Var.O(ba6Var.c, ba6Var.o, string);
                                kh3Var.setVerified(ba6Var.w0);
                                break;
                            }
                        } else {
                            fn3 fn3Var = (fn3) nrcVar;
                            u16 u16Var3 = new u16(this) { // from class: wqc
                                public final /* synthetic */ tn3 b;

                                {
                                    this.b = this;
                                }

                                @Override // defpackage.u16
                                public final Object invoke(Object obj) {
                                    nrc nrcVar2 = (nrc) obj;
                                    switch (i4) {
                                        case 0:
                                            ((ChatsListSearchScreen) ((yqc) this.b.Y)).n0(nrcVar2);
                                            break;
                                        case 1:
                                            ((ChatsListSearchScreen) ((yqc) this.b.Y)).n0(nrcVar2);
                                            break;
                                        case 2:
                                            ((ChatsListSearchScreen) ((yqc) this.b.Y)).n0(nrcVar2);
                                            break;
                                        default:
                                            ((ChatsListSearchScreen) ((yqc) this.b.Y)).n0(nrcVar2);
                                            break;
                                    }
                                    return jue.a;
                                }
                            };
                            i26 i26Var = new i26(this) { // from class: xqc
                                public final /* synthetic */ tn3 b;

                                {
                                    this.b = this;
                                }

                                @Override // defpackage.i26
                                public final Object invoke(Object obj, Object obj2) {
                                    nrc nrcVar2 = (nrc) obj;
                                    View view = (View) obj2;
                                    switch (i4) {
                                        case 0:
                                            ((ChatsListSearchScreen) ((yqc) this.b.Y)).o0(nrcVar2, view);
                                            break;
                                        default:
                                            ((ChatsListSearchScreen) ((yqc) this.b.Y)).o0(nrcVar2, view);
                                            break;
                                    }
                                    return jue.a;
                                }
                            };
                            kh3 kh3Var2 = (kh3) ((hn3) b7cVar).a;
                            a24.Z(kh3Var2, 300L, new ub(u16Var3, 18, fn3Var));
                            kh3Var2.setOnLongClickListener(new d32(i26Var, fn3Var, kh3Var2, 5));
                            Uri uri3 = fn3Var.x0;
                            if (uri3 == null || (string2 = uri3.toString()) == null) {
                                string2 = Uri.EMPTY.toString();
                            }
                            kh3Var2.O(fn3Var.c, fn3Var.y0, string2);
                            kh3Var2.setName(fn3Var.o);
                            kh3Var2.setMessage(fn3Var.X);
                            kh3Var2.setVerified(fn3Var.Z);
                            break;
                        }
                    } else {
                        w96 w96Var = (w96) nrcVar;
                        ka kaVar = new ka(this, 28, (w96) nrcVar);
                        vg0 vg0Var = new vg0(i2);
                        p32 p32Var2 = (p32) ((x96) b7cVar).a;
                        a24.Z(p32Var2, 300L, new xv5(kaVar, i4, w96Var));
                        p32Var2.setOnLongClickListener(new d32(vg0Var, w96Var, p32Var2, 9));
                        long j2 = w96Var.c;
                        p32Var2.setId(Long.hashCode(j2));
                        q1b q1bVar4 = w96Var.Y;
                        boolean zB = p32Var2.b(q1bVar4.a.toString());
                        List list2 = w96Var.b;
                        p32Var2.setTitle(zB ? udd.O(q1bVar4.a, list2, q1bVar4.b) : q1bVar4.a);
                        q1b q1bVar5 = w96Var.Z;
                        CharSequence charSequenceO2 = q1bVar5.a;
                        if (p32Var2.a(charSequenceO2.toString())) {
                            charSequenceO2 = udd.O(charSequenceO2, list2, q1bVar5.b);
                        }
                        p32Var2.setSubtitle(charSequenceO2);
                        Uri uri4 = w96Var.X;
                        if (uri4 == null) {
                            p32Var2.d(w96Var.y0, Long.valueOf(j2));
                        } else {
                            p32Var2.setAvatar(uri4);
                        }
                        p32Var2.setTime(w96Var.o);
                        p32Var2.setVerified(w96Var.z0);
                        break;
                    }
                } else {
                    rn2 rn2Var = (rn2) nrcVar;
                    final int i7 = z ? 1 : 0;
                    u16 u16Var4 = new u16(this) { // from class: wqc
                        public final /* synthetic */ tn3 b;

                        {
                            this.b = this;
                        }

                        @Override // defpackage.u16
                        public final Object invoke(Object obj) {
                            nrc nrcVar2 = (nrc) obj;
                            switch (i7) {
                                case 0:
                                    ((ChatsListSearchScreen) ((yqc) this.b.Y)).n0(nrcVar2);
                                    break;
                                case 1:
                                    ((ChatsListSearchScreen) ((yqc) this.b.Y)).n0(nrcVar2);
                                    break;
                                case 2:
                                    ((ChatsListSearchScreen) ((yqc) this.b.Y)).n0(nrcVar2);
                                    break;
                                default:
                                    ((ChatsListSearchScreen) ((yqc) this.b.Y)).n0(nrcVar2);
                                    break;
                            }
                            return jue.a;
                        }
                    };
                    final int i8 = z ? 1 : 0;
                    i26 i26Var2 = new i26(this) { // from class: xqc
                        public final /* synthetic */ tn3 b;

                        {
                            this.b = this;
                        }

                        @Override // defpackage.i26
                        public final Object invoke(Object obj, Object obj2) {
                            nrc nrcVar2 = (nrc) obj;
                            View view = (View) obj2;
                            switch (i8) {
                                case 0:
                                    ((ChatsListSearchScreen) ((yqc) this.b.Y)).o0(nrcVar2, view);
                                    break;
                                default:
                                    ((ChatsListSearchScreen) ((yqc) this.b.Y)).o0(nrcVar2, view);
                                    break;
                            }
                            return jue.a;
                        }
                    };
                    p32 p32Var3 = (p32) ((sn2) b7cVar).a;
                    a24.Z(p32Var3, 300L, new ub(u16Var4, 13, rn2Var));
                    p32Var3.setOnLongClickListener(new d32(i26Var2, rn2Var, p32Var3, i3));
                    int id = p32Var3.getId();
                    p32Var3.setId(Long.hashCode(rn2Var.c));
                    q1b q1bVar6 = rn2Var.B0;
                    p32Var3.setTitle(p32Var3.b(q1bVar6.a.toString()) ? udd.O(q1bVar6.a, rn2Var.b, q1bVar6.b) : q1bVar6.a);
                    p32Var3.setSubtitle(rn2Var.C0);
                    Uri uri5 = rn2Var.z0;
                    if (uri5 == null) {
                        p32Var3.d(rn2Var.I0, Long.valueOf(rn2Var.A0));
                    } else {
                        p32Var3.setAvatar(uri5);
                    }
                    p32Var3.setPinned(rn2Var.o);
                    p32Var3.setMuted(rn2Var.X);
                    p32Var3.setMention(rn2Var.Y);
                    p32Var3.setReaction(rn2Var.Z);
                    p32Var3.setTime(rn2Var.w0);
                    p32Var3.f(rn2Var.x0, id == p32Var3.getId());
                    p32Var3.setStatus(rn2Var.y0);
                    p32Var3.setVerified(rn2Var.J0);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.f6c
    public void s(b7c b7cVar, int i, List list) {
        switch (this.X) {
            case 2:
                r(b7cVar, i);
                break;
            default:
                super.s(b7cVar, i, list);
                break;
        }
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        switch (this.X) {
            case 0:
                sn3 sn3Var = (sn3) this.Y;
                return i != 0 ? (i == 2 || i == 3) ? new po3(viewGroup.getContext(), sn3Var) : new bo3(viewGroup.getContext(), sn3Var) : new vn3(viewGroup.getContext(), sn3Var);
            case 1:
                return new y1c(new x1c(viewGroup.getContext(), (ur2) this.Y));
            default:
                if (i == f2a.l) {
                    return new sn2(new p32(viewGroup.getContext()));
                }
                if (i == f2a.o) {
                    return new x96(new p32(viewGroup.getContext()));
                }
                if (i == f2a.m) {
                    return new hn3(new kh3(viewGroup.getContext(), null));
                }
                if (i == f2a.p) {
                    return new ca6(new kh3(viewGroup.getContext(), null));
                }
                if (i == f2a.r) {
                    return new es8(new p32(viewGroup.getContext()));
                }
                throw new IllegalArgumentException(wn6.h(i, "Unsupported view type: "));
        }
    }

    public tn3(ur2 ur2Var, ExecutorService executorService) {
        super(new qe4(executorService, 4, new w04(7)));
        this.Y = ur2Var;
    }

    public tn3(yqc yqcVar, ExecutorService executorService) {
        super(new qe4(executorService, 4, new w04(8)));
        this.Y = yqcVar;
    }
}
