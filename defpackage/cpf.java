package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import one.me.profileedit.ProfileEditScreen;
import one.me.profileedit.screens.changelink.ProfileChangeLinkScreen;
import one.me.sdk.uikit.common.button.OneMeButton;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class cpf extends jgd {
    public final /* synthetic */ int X;
    public final Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cpf(Object obj, ExecutorService executorService, int i) {
        super(executorService);
        this.X = i;
        this.Y = obj;
    }

    @Override // defpackage.jgd
    /* renamed from: H */
    public void r(chd chdVar, int i) {
        switch (this.X) {
            case 0:
                if (chdVar instanceof apf) {
                    apf apfVar = (apf) chdVar;
                    apfVar.A((pg7) C(i));
                    zof zofVar = (zof) this.Y;
                    p7d p7dVar = new p7d(apfVar, 13, zofVar);
                    View view = apfVar.a;
                    a24.Z(view, 300L, p7dVar);
                    ((n7d) view).setOnSwitchCheckedListener(new ck3(apfVar, 3, zofVar));
                    return;
                }
                if (chdVar instanceof bpf) {
                    bpf bpfVar = (bpf) chdVar;
                    pg7 pg7Var = (pg7) C(i);
                    h87 h87Var = new h87(1, (zof) this.Y, zof.class, "onItemClick", "onItemClick(Lone/me/webapp/model/WebAppsSectionItem;)V", 0, 18);
                    bpfVar.A(pg7Var);
                    a24.Z(bpfVar.a, 300L, new p7d(bpfVar, 14, h87Var));
                    return;
                }
                return;
            case 1:
                mu muVar = this.o;
                int l0 = ((pg7) muVar.f.get(i)).getL0();
                int i2 = o1a.K0;
                ma maVar = (ma) this.Y;
                if (l0 == i2) {
                    la laVar = (la) chdVar;
                    pg7 pg7Var2 = (pg7) C(i);
                    if (pg7Var2 instanceof aze) {
                        laVar.A((aze) pg7Var2);
                        kh3 kh3Var = (kh3) laVar.a;
                        kh3Var.N();
                        kh3Var.Q(laVar.J0, laVar.K0, new ka(maVar, 0, (aze) pg7Var2));
                        return;
                    }
                    return;
                }
                if (((pg7) muVar.f.get(i)).getL0() != o1a.H0) {
                    chdVar.A((pg7) C(i));
                    return;
                }
                ja jaVar = (ja) chdVar;
                pg7 pg7Var3 = (pg7) C(i);
                if (pg7Var3 instanceof bze) {
                    View view2 = jaVar.a;
                    ((n7d) view2).setModelItem((bze) pg7Var3);
                    a24.Z(view2, 300L, new d5(7, maVar));
                    return;
                }
                return;
            case 2:
                J((gq) chdVar, i);
                return;
            case 3:
                if (!(chdVar instanceof n81)) {
                    chdVar.A((pg7) C(i));
                    return;
                }
                n81 n81Var = (n81) chdVar;
                pg7 pg7Var4 = (pg7) C(i);
                if (pg7Var4 instanceof ua1) {
                    n81Var.A(pg7Var4);
                    a24.Z((n7d) n81Var.a, 300L, new ub((c9) this.Y, 3, (ua1) pg7Var4));
                    return;
                }
                return;
            case 4:
                K((xk3) chdVar, i);
                return;
            case 5:
                rv3 rv3Var = (rv3) chdVar;
                qv3 qv3Var = (qv3) ((pg7) C(i));
                gw2 gw2Var = new gw2(6, this);
                rv3Var.A(qv3Var);
                ((LinearLayout) rv3Var.a).setOnClickListener(new ub(gw2Var, 25, qv3Var));
                return;
            case 6:
                int l02 = ((y75) ((pg7) C(i))).getL0();
                int i3 = f2a.u;
                mu muVar2 = this.o;
                if (l02 == i3) {
                    w75 w75Var = (w75) chdVar;
                    y75 y75Var = (y75) muVar2.f.get(i);
                    f fVar = new f(1, (b85) this.Y, b85.class, "onFakeChatItemClick", "onFakeChatItemClick(J)V", 0, 19);
                    zv zvVar = new zv(2, (b85) this.Y, b85.class, "onFakeChatItemLongTap", "onFakeChatItemLongTap(JLandroid/view/View;)V", 0, 18);
                    f fVar2 = new f(1, (b85) this.Y, b85.class, "onFakeChatItemButtonClick", "onFakeChatItemButtonClick(J)V", 0, 20);
                    w75Var.A(y75Var);
                    p32 p32Var = (p32) w75Var.a;
                    a24.Z(p32Var, 300L, new sx0(y75Var, fVar, fVar2, 1));
                    p32Var.setOnLongClickListener(new d32(zvVar, y75Var, w75Var, 6));
                    return;
                }
                if (l02 == f2a.v) {
                    a85 a85Var = (a85) chdVar;
                    y75 y75Var2 = (y75) muVar2.f.get(i);
                    f fVar3 = new f(1, (b85) this.Y, b85.class, "onFakeChatItemClick", "onFakeChatItemClick(J)V", 0, 21);
                    zv zvVar2 = new zv(2, (b85) this.Y, b85.class, "onFakeChatItemLongTap", "onFakeChatItemLongTap(JLandroid/view/View;)V", 0, 19);
                    f fVar4 = new f(1, (b85) this.Y, b85.class, "onFakeChatItemButtonClick", "onFakeChatItemButtonClick(J)V", 0, 22);
                    a85Var.A(y75Var2);
                    kh3 kh3Var2 = (kh3) a85Var.a;
                    a85Var.J0 = fVar3;
                    a85Var.K0 = fVar4;
                    if (y75Var2.Z) {
                        a24.Z(kh3Var2, 300L, new z75(a85Var, y75Var2, 0));
                        kh3Var2.N();
                    } else {
                        a24.Z(kh3Var2, 300L, new z75(a85Var, y75Var2, 1));
                        CharSequence charSequence = y75Var2.Y;
                        if (charSequence == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        kh3Var2.P(charSequence, new zu4(fVar4, 4, y75Var2));
                    }
                    kh3Var2.setOnLongClickListener(new d32(zvVar2, y75Var2, a85Var, 7));
                    return;
                }
                return;
            case 7:
                L((aa6) chdVar, i);
                return;
            case 8:
                M((v07) chdVar, i);
                return;
            case 9:
                N((fi8) chdVar, i);
                return;
            case 10:
                O((w9b) chdVar, i);
                return;
            case 11:
                O((w9b) chdVar, i);
                return;
            default:
                super.r(chdVar, i);
                return;
        }
    }

    public void J(gq gqVar, int i) {
        dq dqVar = (dq) this.o.f.get(i);
        f fVar = new f(1, (mq) this.Y, mq.class, "onAppearanceModeSelected", "onAppearanceModeSelected(Lone/me/appearancesettings/model/AppearanceMode;)V", 0, 1);
        gqVar.A(dqVar);
        a24.Z((eq) gqVar.a, 300L, new fq(fVar, 0, dqVar));
    }

    public void K(xk3 xk3Var, int i) {
        lk3 lk3Var = (lk3) ((pg7) C(i));
        gw2 gw2Var = new gw2(2, this);
        ck3 ck3Var = new ck3(lk3Var, 0, this);
        ka kaVar = new ka(lk3Var, 9, this);
        bk bkVar = new bk(6, this);
        xk3Var.A(lk3Var);
        ub ubVar = new ub(kaVar, 17, lk3Var);
        View view = xk3Var.a;
        a24.Z(view, 300L, ubVar);
        kh3 kh3Var = (kh3) view;
        kh3Var.setOnLongClickListener(new eb1(ck3Var, 2, lk3Var));
        if (!lk3Var.C0 || lk3Var.z0) {
            CharSequence charSequence = lk3Var.Y;
            if (charSequence != null) {
                kh3Var.P(charSequence, new x2(gw2Var, 28, lk3Var));
            } else {
                kh3Var.N();
            }
        } else {
            kh3Var.setCallButtons(new ka(bkVar, 11, lk3Var));
        }
        kh3 kh3Var2 = (kh3) view;
        Boolean bool = lk3Var.B0;
        kh3Var2.setSelectionEnabled(bool != null);
        kh3Var2.setContactSelected(bool != null ? bool.booleanValue() : false);
    }

    public void L(aa6 aa6Var, int i) {
        z96 z96Var = (z96) ((pg7) C(i));
        f fVar = new f(1, (y96) this.Y, y96.class, "onGlobalContactClick", "onGlobalContactClick(Lone/me/contactlist/recyclerview/adapter/search/GlobalContactListItem;)V", 0, 25);
        zv zvVar = new zv(2, (y96) this.Y, y96.class, "onGlobalContactCallClick", "onGlobalContactCallClick(Lone/me/contactlist/recyclerview/adapter/search/GlobalContactListItem;Z)V", 0, 20);
        aa6Var.A(z96Var);
        kh3 kh3Var = (kh3) aa6Var.a;
        a24.Z(kh3Var, 300L, new xv5(fVar, 2, z96Var));
        if (z96Var.w0) {
            kh3Var.setCallButtons(new ka(zvVar, 15, z96Var));
        } else {
            kh3Var.N();
        }
    }

    public void M(v07 v07Var, int i) {
        t07 t07Var = (t07) ((pg7) C(i));
        f fVar = new f(1, (w07) this.Y, w07.class, "onInviteActionClick", "onInviteActionClick(Lone/me/inviteactions/list/InviteActionListItem$Type;)V", 0, 27);
        v07Var.A(t07Var);
        a24.Z(v07Var.a, 300L, new xv5(fVar, 5, t07Var));
    }

    public void N(fi8 fi8Var, int i) {
        zv zvVar;
        ei8 ei8Var = (ei8) ((pg7) C(i));
        if (ei8Var.w0 || ei8Var.x0) {
            zvVar = null;
        } else {
            zvVar = new zv(2, (zi8) this.Y, zi8.class, "onMemberLongClick", "onMemberLongClick(JLandroid/view/View;)V", 0, 25);
        }
        ka kaVar = new ka(ei8Var, 18, this);
        fi8Var.A(ei8Var);
        kh3 kh3Var = (kh3) fi8Var.a;
        a24.Z(kh3Var, 300L, new xv5(kaVar, 13, ei8Var));
        if (zvVar != null) {
            kh3Var.setOnLongClickListener(new eb1(zvVar, 4, ei8Var));
        } else {
            kh3Var.setOnLongClickListener(null);
            kh3Var.setLongClickable(false);
        }
        kh3Var.N();
    }

    public void O(w9b w9bVar, int i) {
        switch (this.X) {
            case 10:
                q8b q8bVar = (q8b) ((pg7) C(i));
                w9bVar.A(q8bVar);
                if (!(q8bVar instanceof cwc)) {
                    if (!(q8bVar instanceof odd)) {
                        if (q8bVar instanceof b7) {
                            r6 r6Var = w9bVar instanceof r6 ? (r6) w9bVar : null;
                            if (r6Var != null) {
                                a24.Z(r6Var.a, 300L, new q6(0, new nya(this, 1, q8bVar)));
                                break;
                            }
                        }
                    } else {
                        rdd rddVar = w9bVar instanceof rdd ? (rdd) w9bVar : null;
                        if (rddVar != null) {
                            final int i2 = 1;
                            rddVar.L0.addTextChangedListener(new ae1(rddVar, 9, new u16(this) { // from class: r5b
                                public final /* synthetic */ cpf b;

                                {
                                    this.b = this;
                                }

                                @Override // defpackage.u16
                                public final Object invoke(Object obj) {
                                    switch (i2) {
                                        case 0:
                                            ((ProfileChangeLinkScreen) ((t5b) this.b.Y)).o0().b.l(((Integer) obj).intValue());
                                            break;
                                        default:
                                            ((ProfileChangeLinkScreen) ((t5b) this.b.Y)).o0().b.k((String) obj);
                                            break;
                                    }
                                    return jue.a;
                                }
                            }));
                            final int i3 = 0;
                            a24.Z(rddVar.P0, 300L, new q6(24, new s16(this) { // from class: s5b
                                public final /* synthetic */ cpf b;

                                {
                                    this.b = this;
                                }

                                @Override // defpackage.s16
                                public final Object invoke() {
                                    switch (i3) {
                                        case 0:
                                            ((ProfileChangeLinkScreen) ((t5b) this.b.Y)).o0().b.a();
                                            break;
                                        case 1:
                                            pz1 pz1VarO0 = ((ProfileChangeLinkScreen) ((t5b) this.b.Y)).o0();
                                            xs7.E(pz1VarO0.a, null, null, new nz1(pz1VarO0, null), 3);
                                            break;
                                        default:
                                            ((ProfileChangeLinkScreen) ((t5b) this.b.Y)).o0().b.e();
                                            break;
                                    }
                                    return jue.a;
                                }
                            }));
                            final int i4 = 1;
                            a24.Z(rddVar.M0, 300L, new q6(25, new s16(this) { // from class: s5b
                                public final /* synthetic */ cpf b;

                                {
                                    this.b = this;
                                }

                                @Override // defpackage.s16
                                public final Object invoke() {
                                    switch (i4) {
                                        case 0:
                                            ((ProfileChangeLinkScreen) ((t5b) this.b.Y)).o0().b.a();
                                            break;
                                        case 1:
                                            pz1 pz1VarO0 = ((ProfileChangeLinkScreen) ((t5b) this.b.Y)).o0();
                                            xs7.E(pz1VarO0.a, null, null, new nz1(pz1VarO0, null), 3);
                                            break;
                                        default:
                                            ((ProfileChangeLinkScreen) ((t5b) this.b.Y)).o0().b.e();
                                            break;
                                    }
                                    return jue.a;
                                }
                            }));
                            final int i5 = 2;
                            a24.Z(rddVar.N0, 300L, new p7d(rddVar, 3, new s16(this) { // from class: s5b
                                public final /* synthetic */ cpf b;

                                {
                                    this.b = this;
                                }

                                @Override // defpackage.s16
                                public final Object invoke() {
                                    switch (i5) {
                                        case 0:
                                            ((ProfileChangeLinkScreen) ((t5b) this.b.Y)).o0().b.a();
                                            break;
                                        case 1:
                                            pz1 pz1VarO0 = ((ProfileChangeLinkScreen) ((t5b) this.b.Y)).o0();
                                            xs7.E(pz1VarO0.a, null, null, new nz1(pz1VarO0, null), 3);
                                            break;
                                        default:
                                            ((ProfileChangeLinkScreen) ((t5b) this.b.Y)).o0().b.e();
                                            break;
                                    }
                                    return jue.a;
                                }
                            }));
                            break;
                        }
                    }
                } else {
                    dwc dwcVar = w9bVar instanceof dwc ? (dwc) w9bVar : null;
                    if (dwcVar != null) {
                        final int i6 = 0;
                        a24.Z(dwcVar.a, 300L, new xv5(dwcVar, 27, new u16(this) { // from class: r5b
                            public final /* synthetic */ cpf b;

                            {
                                this.b = this;
                            }

                            @Override // defpackage.u16
                            public final Object invoke(Object obj) {
                                switch (i6) {
                                    case 0:
                                        ((ProfileChangeLinkScreen) ((t5b) this.b.Y)).o0().b.l(((Integer) obj).intValue());
                                        break;
                                    default:
                                        ((ProfileChangeLinkScreen) ((t5b) this.b.Y)).o0().b.k((String) obj);
                                        break;
                                }
                                return jue.a;
                            }
                        }));
                        break;
                    }
                }
                break;
            default:
                q8b q8bVar2 = (q8b) ((pg7) C(i));
                w9bVar.A(q8bVar2);
                if (!(q8bVar2 instanceof th5)) {
                    if (!(q8bVar2 instanceof j97)) {
                        if (!(q8bVar2 instanceof qi2)) {
                            if (!(q8bVar2 instanceof ve4)) {
                                if (!(q8bVar2 instanceof dv6)) {
                                    if (!(q8bVar2 instanceof ge4)) {
                                        if (!(q8bVar2 instanceof mv1)) {
                                            if (!(q8bVar2 instanceof b7)) {
                                                if (q8bVar2 instanceof op7) {
                                                    qp7 qp7Var = w9bVar instanceof qp7 ? (qp7) w9bVar : null;
                                                    if (qp7Var != null) {
                                                        final int i7 = 3;
                                                        a24.Z(qp7Var.a, 300L, new q6(14, new s16(this) { // from class: t9b
                                                            public final /* synthetic */ cpf b;

                                                            {
                                                                this.b = this;
                                                            }

                                                            @Override // defpackage.s16
                                                            public final Object invoke() {
                                                                switch (i7) {
                                                                    case 0:
                                                                        ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.a(64);
                                                                        break;
                                                                    case 1:
                                                                        ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.a(128);
                                                                        break;
                                                                    case 2:
                                                                        ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.a(256);
                                                                        break;
                                                                    default:
                                                                        ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.a(512);
                                                                        break;
                                                                }
                                                                return jue.a;
                                                            }
                                                        }));
                                                        break;
                                                    }
                                                }
                                            } else {
                                                r6 r6Var2 = w9bVar instanceof r6 ? (r6) w9bVar : null;
                                                if (r6Var2 != null) {
                                                    a24.Z(r6Var2.a, 300L, new q6(0, new nya(this, 5, q8bVar2)));
                                                    break;
                                                }
                                            }
                                        } else {
                                            nv1 nv1Var = w9bVar instanceof nv1 ? (nv1) w9bVar : null;
                                            if (nv1Var != null) {
                                                final int i8 = 2;
                                                a24.Z(nv1Var.J0, 300L, new q6(2, new s16(this) { // from class: t9b
                                                    public final /* synthetic */ cpf b;

                                                    {
                                                        this.b = this;
                                                    }

                                                    @Override // defpackage.s16
                                                    public final Object invoke() {
                                                        switch (i8) {
                                                            case 0:
                                                                ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.a(64);
                                                                break;
                                                            case 1:
                                                                ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.a(128);
                                                                break;
                                                            case 2:
                                                                ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.a(256);
                                                                break;
                                                            default:
                                                                ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.a(512);
                                                                break;
                                                        }
                                                        return jue.a;
                                                    }
                                                }));
                                                break;
                                            }
                                        }
                                    } else {
                                        fe4 fe4Var = w9bVar instanceof fe4 ? (fe4) w9bVar : null;
                                        if (fe4Var != null) {
                                            final int i9 = 1;
                                            a24.Z(fe4Var.a, 300L, new q6(8, new s16(this) { // from class: t9b
                                                public final /* synthetic */ cpf b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override // defpackage.s16
                                                public final Object invoke() {
                                                    switch (i9) {
                                                        case 0:
                                                            ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.a(64);
                                                            break;
                                                        case 1:
                                                            ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.a(128);
                                                            break;
                                                        case 2:
                                                            ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.a(256);
                                                            break;
                                                        default:
                                                            ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.a(512);
                                                            break;
                                                    }
                                                    return jue.a;
                                                }
                                            }));
                                            break;
                                        }
                                    }
                                } else {
                                    ev6 ev6Var = w9bVar instanceof ev6 ? (ev6) w9bVar : null;
                                    if (ev6Var != null) {
                                        final int i10 = 0;
                                        a24.Z(ev6Var.a, 300L, new q6(12, new s16(this) { // from class: t9b
                                            public final /* synthetic */ cpf b;

                                            {
                                                this.b = this;
                                            }

                                            @Override // defpackage.s16
                                            public final Object invoke() {
                                                switch (i10) {
                                                    case 0:
                                                        ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.a(64);
                                                        break;
                                                    case 1:
                                                        ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.a(128);
                                                        break;
                                                    case 2:
                                                        ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.a(256);
                                                        break;
                                                    default:
                                                        ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.a(512);
                                                        break;
                                                }
                                                return jue.a;
                                            }
                                        }));
                                        break;
                                    }
                                }
                            } else {
                                ye4 ye4Var = w9bVar instanceof ye4 ? (ye4) w9bVar : null;
                                if (ye4Var != null) {
                                    final int i11 = 3;
                                    u16 u16Var = new u16(this) { // from class: s9b
                                        public final /* synthetic */ cpf b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // defpackage.u16
                                        public final Object invoke(Object obj) {
                                            String str = (String) obj;
                                            switch (i11) {
                                                case 0:
                                                    ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.m(1, str);
                                                    break;
                                                case 1:
                                                    ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.m(2, str);
                                                    break;
                                                case 2:
                                                    ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.m(131072, str);
                                                    break;
                                                default:
                                                    ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.m(4, str);
                                                    break;
                                            }
                                            return jue.a;
                                        }
                                    };
                                    xe4 xe4Var = (xe4) ye4Var.a;
                                    e12 e12Var = new e12(1, u16Var);
                                    xe4Var.getClass();
                                    xe4Var.x0.addTextChangedListener(new ae1(e12Var, 2, xe4Var));
                                    break;
                                }
                            }
                        } else {
                            ri2 ri2Var = w9bVar instanceof ri2 ? (ri2) w9bVar : null;
                            if (ri2Var != null) {
                                final int i12 = 2;
                                ri2Var.J0.b(new ka(new u16(this) { // from class: s9b
                                    public final /* synthetic */ cpf b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // defpackage.u16
                                    public final Object invoke(Object obj) {
                                        String str = (String) obj;
                                        switch (i12) {
                                            case 0:
                                                ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.m(1, str);
                                                break;
                                            case 1:
                                                ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.m(2, str);
                                                break;
                                            case 2:
                                                ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.m(131072, str);
                                                break;
                                            default:
                                                ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.m(4, str);
                                                break;
                                        }
                                        return jue.a;
                                    }
                                }, 4, ri2Var));
                                break;
                            }
                        }
                    } else {
                        k97 k97Var = w9bVar instanceof k97 ? (k97) w9bVar : null;
                        if (k97Var != null) {
                            final int i13 = 1;
                            k97Var.J0.addTextChangedListener(new ae1(new u16(this) { // from class: s9b
                                public final /* synthetic */ cpf b;

                                {
                                    this.b = this;
                                }

                                @Override // defpackage.u16
                                public final Object invoke(Object obj) {
                                    String str = (String) obj;
                                    switch (i13) {
                                        case 0:
                                            ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.m(1, str);
                                            break;
                                        case 1:
                                            ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.m(2, str);
                                            break;
                                        case 2:
                                            ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.m(131072, str);
                                            break;
                                        default:
                                            ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.m(4, str);
                                            break;
                                    }
                                    return jue.a;
                                }
                            }, 6, k97Var));
                            break;
                        }
                    }
                } else {
                    uh5 uh5Var = w9bVar instanceof uh5 ? (uh5) w9bVar : null;
                    if (uh5Var != null) {
                        final int i14 = 0;
                        uh5Var.J0.addTextChangedListener(new ae1(new u16(this) { // from class: s9b
                            public final /* synthetic */ cpf b;

                            {
                                this.b = this;
                            }

                            @Override // defpackage.u16
                            public final Object invoke(Object obj) {
                                String str = (String) obj;
                                switch (i14) {
                                    case 0:
                                        ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.m(1, str);
                                        break;
                                    case 1:
                                        ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.m(2, str);
                                        break;
                                    case 2:
                                        ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.m(131072, str);
                                        break;
                                    default:
                                        ((ProfileEditScreen) ((u9b) this.b.Y)).m0().b.m(4, str);
                                        break;
                                }
                                return jue.a;
                            }
                        }, 3, uh5Var));
                        break;
                    }
                }
                break;
        }
    }

    @Override // defpackage.jgd, defpackage.f6c
    public int l(int i) {
        switch (this.X) {
            case 5:
                return kca.n;
            case 6:
                return ((y75) ((pg7) C(i))).getL0();
            case 7:
                return ((z96) ((pg7) C(i))).x0;
            case 8:
                return ((t07) ((pg7) C(i))).o;
            case 9:
                return 1;
            case 10:
                return ((q8b) ((pg7) C(i))).getL0();
            case 11:
                return ((q8b) ((pg7) C(i))).getL0();
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return p2c.b;
            case 13:
                return ((pg7) C(i)).getL0();
            default:
                return super.l(i);
        }
    }

    @Override // defpackage.jgd, defpackage.f6c
    public void r(b7c b7cVar, int i) {
        switch (this.X) {
            case 0:
                r((chd) b7cVar, i);
                break;
            case 1:
                r((chd) b7cVar, i);
                break;
            case 2:
                J((gq) b7cVar, i);
                break;
            case 3:
                r((chd) b7cVar, i);
                break;
            case 4:
                K((xk3) b7cVar, i);
                break;
            case 5:
                rv3 rv3Var = (rv3) b7cVar;
                qv3 qv3Var = (qv3) ((pg7) C(i));
                gw2 gw2Var = new gw2(6, this);
                rv3Var.A(qv3Var);
                ((LinearLayout) rv3Var.a).setOnClickListener(new ub(gw2Var, 25, qv3Var));
                break;
            case 6:
                r((chd) b7cVar, i);
                break;
            case 7:
                L((aa6) b7cVar, i);
                break;
            case 8:
                M((v07) b7cVar, i);
                break;
            case 9:
                N((fi8) b7cVar, i);
                break;
            case 10:
                O((w9b) b7cVar, i);
                break;
            case 11:
                O((w9b) b7cVar, i);
                break;
            default:
                super.r(b7cVar, i);
                break;
        }
    }

    @Override // defpackage.f6c
    public void s(b7c b7cVar, int i, List list) {
        switch (this.X) {
            case 2:
                gq gqVar = (gq) b7cVar;
                Object objF0 = o23.f0(list);
                if (objF0 != null) {
                    if (objF0 instanceof cq) {
                        eq eqVar = (eq) gqVar.a;
                        Boolean bool = ((cq) objF0).a;
                        eqVar.setSelected(bool != null ? bool.booleanValue() : false);
                        break;
                    }
                } else {
                    J(gqVar, i);
                    break;
                }
                break;
            case 4:
                xk3 xk3Var = (xk3) b7cVar;
                Object objF02 = o23.f0(list);
                if (objF02 != null) {
                    if (objF02 instanceof kk3) {
                        kh3 kh3Var = (kh3) xk3Var.a;
                        Boolean bool2 = ((kk3) objF02).a;
                        kh3Var.setSelectionEnabled(bool2 != null);
                        kh3Var.setContactSelected(bool2 != null ? bool2.booleanValue() : false);
                        break;
                    }
                } else {
                    K(xk3Var, i);
                    break;
                }
                break;
            case 6:
                chd chdVar = (chd) b7cVar;
                if (!list.isEmpty()) {
                    x75 x75Var = new x75(7);
                    for (Object obj : list) {
                        u2 u2Var = obj instanceof x75 ? (x75) obj : null;
                        if (u2Var != null) {
                            x75Var.M1(u2Var);
                        }
                    }
                    chdVar.B((pg7) this.o.f.get(i), x75Var);
                    break;
                } else {
                    r(chdVar, i);
                    break;
                }
            case 10:
                w9b w9bVar = (w9b) b7cVar;
                if (list.isEmpty()) {
                    O(w9bVar, i);
                }
                for (Object obj2 : list) {
                    if ((obj2 instanceof j9b) && (((j9b) obj2) instanceof i9b)) {
                        rdd rddVar = w9bVar instanceof rdd ? (rdd) w9bVar : null;
                        if (rddVar != null) {
                            rddVar.F(((i9b) obj2).a);
                        }
                    }
                }
                break;
            case 11:
                w9b w9bVar2 = (w9b) b7cVar;
                if (list.isEmpty()) {
                    O(w9bVar2, i);
                }
                for (Object obj3 : list) {
                    if (obj3 instanceof j9b) {
                        j9b j9bVar = (j9b) obj3;
                        if (j9bVar instanceof g9b) {
                            uh5 uh5Var = w9bVar2 instanceof uh5 ? (uh5) w9bVar2 : null;
                            if (uh5Var != null) {
                                uh5Var.F(((g9b) obj3).a);
                            }
                        } else if (j9bVar instanceof h9b) {
                            k97 k97Var = w9bVar2 instanceof k97 ? (k97) w9bVar2 : null;
                            if (k97Var != null) {
                                k97Var.F(((h9b) obj3).a);
                            }
                        } else if (j9bVar instanceof f9b) {
                            ri2 ri2Var = w9bVar2 instanceof ri2 ? (ri2) w9bVar2 : null;
                            if (ri2Var != null) {
                                ri2Var.F(((f9b) obj3).a);
                            }
                        }
                    }
                }
                break;
            case 13:
                chd chdVar2 = (chd) b7cVar;
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (it.next() instanceof jtd) {
                            chdVar2.B((pg7) this.o.f.get(i), o23.V(list));
                            break;
                        }
                    }
                }
                r(chdVar2, i);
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
                Continuation continuation = null;
                if (i != vea.e) {
                    if (i == vea.h) {
                        return new bpf(new n7d(viewGroup.getContext(), null));
                    }
                    if (i == vea.g) {
                        return new apf(new n7d(viewGroup.getContext(), null));
                    }
                    String name = cpf.class.getName();
                    fn6 fn6Var = udd.e;
                    if (fn6Var != null && fn6Var.c()) {
                        fn6Var.d(tn7.Z, name, wn6.h(i, "unknown item viewType: "), null);
                    }
                    return new rx0(new View(viewGroup.getContext()), 20);
                }
                Context context = viewGroup.getContext();
                ViewGroup.LayoutParams n6cVar = new n6c(-1, -2);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setLayoutParams(n6cVar);
                linearLayout.setOrientation(1);
                ImageView imageView = new ImageView(context);
                imageView.setBackground(new ShapeDrawable(new OvalShape()));
                float f = 54;
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                float f2 = 20;
                layoutParams.topMargin = a24.X(dh4.c().getDisplayMetrics().density * f2);
                layoutParams.bottomMargin = a24.X(16 * dh4.c().getDisplayMetrics().density);
                layoutParams.gravity = 1;
                imageView.setLayoutParams(layoutParams);
                me4.o(15, dh4.c().getDisplayMetrics().density, imageView);
                imageView.setImageResource(phc.U1);
                int i2 = 3;
                urd.B(new ac2(i2, continuation, 10), imageView);
                linearLayout.addView(imageView);
                int iX = a24.X(12 * dh4.c().getDisplayMetrics().density);
                TextView textView = new TextView(context);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams2.leftMargin = iX;
                layoutParams2.rightMargin = iX;
                layoutParams2.bottomMargin = iX;
                layoutParams2.gravity = 1;
                textView.setLayoutParams(layoutParams2);
                textView.setGravity(17);
                textView.setText(xea.k);
                nte.i.b(textView, yq4.b);
                urd.B(new y9(i2, continuation, 27), textView);
                linearLayout.addView(textView);
                TextView textView2 = new TextView(context);
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams3.leftMargin = iX;
                layoutParams3.rightMargin = iX;
                layoutParams3.bottomMargin = a24.X(f2 * dh4.c().getDisplayMetrics().density);
                layoutParams3.gravity = 1;
                textView2.setLayoutParams(layoutParams3);
                textView2.setGravity(17);
                textView2.setText(xea.j);
                nte.f.b(textView2, yq4.b);
                urd.B(new y9(i2, continuation, 28), textView2);
                linearLayout.addView(textView2);
                return new rx0(linearLayout, 19);
            case 1:
                if (i == o1a.K0) {
                    return new la(viewGroup.getContext());
                }
                if (i != o1a.H0) {
                    throw new IllegalStateException(("unknown item viewType " + i).toString());
                }
                n7d n7dVar = new n7d(viewGroup.getContext(), null);
                ja jaVar = new ja(n7dVar);
                n7dVar.setThemeDepended(j7d.b);
                return jaVar;
            case 2:
                return new gq(new eq(viewGroup.getContext(), null));
            case 3:
                return new n81(new n7d(viewGroup.getContext(), null));
            case 4:
                return new xk3(new kh3(viewGroup.getContext(), null));
            case 5:
                return new rv3(viewGroup);
            case 6:
                if (i == f2a.u) {
                    return new w75(new p32(viewGroup.getContext()));
                }
                if (i == f2a.v) {
                    return new a85(new kh3(viewGroup.getContext(), null));
                }
                throw new IllegalArgumentException(rf0.f(i, "Unknown viewType '", "'"));
            case 7:
                return new aa6(new kh3(viewGroup.getContext(), null));
            case 8:
                return new v07(new u07(viewGroup.getContext()));
            case 9:
                return new fi8(new kh3(viewGroup.getContext(), null));
            case 10:
                int i3 = 536870911 & i;
                if (jjd.m(i3, 8192)) {
                    return new dwc(viewGroup.getContext());
                }
                if (jjd.m(i3, 8)) {
                    return new axa(viewGroup.getContext(), 2);
                }
                if (jjd.m(i3, 16)) {
                    return new rdd(viewGroup.getContext());
                }
                if (jjd.m(i3, 2048)) {
                    return new axa(viewGroup.getContext(), 1);
                }
                if (!jjd.m(i3, 65536)) {
                    if (jjd.m(i3, LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY)) {
                        return new r6(viewGroup.getContext());
                    }
                    throw new IllegalStateException(("unknown item viewType: " + i).toString());
                }
                TextView textView3 = new TextView(viewGroup.getContext());
                axa axaVar = new axa(textView3);
                textView3.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                textView3.setGravity(17);
                float f3 = 12;
                float f4 = 28;
                textView3.setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f4), a24.X(f3 * dh4.c().getDisplayMetrics().density), a24.X(f4 * dh4.c().getDisplayMetrics().density));
                nte.m.b(textView3, yq4.b);
                return axaVar;
            case 11:
                int i4 = 536870911 & i;
                if (jjd.m(i4, 1)) {
                    return new uh5(viewGroup.getContext());
                }
                if (jjd.m(i4, 2)) {
                    return new k97(viewGroup.getContext());
                }
                if (jjd.m(i4, 131072)) {
                    return new ri2(viewGroup.getContext());
                }
                if (jjd.m(i4, 4)) {
                    xe4 xe4Var = new xe4(viewGroup.getContext());
                    ye4 ye4Var = new ye4(xe4Var);
                    xe4Var.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                    return ye4Var;
                }
                if (jjd.m(i4, 64)) {
                    return new ev6(viewGroup.getContext());
                }
                if (jjd.m(i4, 128)) {
                    return new fe4(viewGroup.getContext());
                }
                if (jjd.m(i4, 256)) {
                    return new nv1(viewGroup.getContext());
                }
                if (!jjd.m(i4, 512)) {
                    if (jjd.m(i4, LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY)) {
                        return new r6(viewGroup.getContext());
                    }
                    if (jjd.m(i4, 2048)) {
                        return new axa(viewGroup.getContext(), 1);
                    }
                    throw new IllegalStateException(("unknown item viewType: " + i).toString());
                }
                OneMeButton oneMeButton = new OneMeButton(viewGroup.getContext(), null);
                qp7 qp7Var = new qp7(oneMeButton);
                oneMeButton.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                oneMeButton.setGravity(17);
                oneMeButton.setSize(v0a.c);
                oneMeButton.setMode(u0a.b);
                oneMeButton.setAppearance(s0a.c);
                oneMeButton.setText(i8a.v0);
                return qp7Var;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return new rx0(new q2c(new e78(0, (es2) this.Y, es2.class, "onClearClick", "onClearClick()V", 0, 8), viewGroup.getContext()), 11);
            default:
                return lhd.o((lhd) this.Y, viewGroup.getContext(), i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cpf(ExecutorService executorService, Object obj, int i) {
        super(executorService);
        this.X = i;
        this.Y = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cpf(ExecutorService executorService, htd htdVar) {
        super(executorService);
        this.X = 13;
        this.Y = new lhd(29, htdVar);
    }
}
