package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import one.me.devmenu.threadsviewer.ThreadsStateViewerScreen;
import one.me.sdk.richvector.EnhancedVectorDrawable;
import one.me.sdk.uikit.common.views.OneMeDraweeView;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class mr5 extends jgd {
    public final /* synthetic */ int X;
    public Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mr5(Object obj, ExecutorService executorService, int i) {
        super(executorService);
        this.X = i;
        this.Y = obj;
    }

    @Override // defpackage.jgd
    /* renamed from: H */
    public void r(chd chdVar, int i) {
        switch (this.X) {
            case 0:
                chdVar.A((pg7) C(i));
                break;
            case 1:
            case 6:
            default:
                super.r(chdVar, i);
                break;
            case 2:
                vb vbVar = (vb) chdVar;
                fa faVar = (fa) ((pg7) C(i));
                l lVar = new l(5, this);
                vbVar.A(faVar);
                ((kh3) vbVar.a).setOnClickListener(new ub(lVar, 0, faVar));
                break;
            case 3:
                ((ig0) chdVar).A((yf0) ((pg7) C(i)));
                break;
            case 4:
                K((k32) chdVar, i);
                break;
            case 5:
                L((mo3) chdVar, i);
                break;
            case 7:
                M((jr5) chdVar, i);
                break;
            case 8:
                N((ek6) chdVar, i);
                break;
            case 9:
                O((zh8) chdVar, i);
                break;
            case 10:
                pg7 pg7Var = (pg7) this.o.f.get(i);
                if (pg7Var.getL0() != 2 || !(pg7Var instanceof jj9)) {
                    if (pg7Var.getL0() == 1 && (pg7Var instanceof mi9)) {
                        oi9 oi9Var = (oi9) chdVar;
                        mi9 mi9Var = (mi9) pg7Var;
                        h87 h87Var = new h87(1, (bj9) this.Y, bj9.class, "selectAvatar", "selectAvatar(Lone/me/login/common/avatars/NeuroAvatarModel;)V", 0, 8);
                        oi9Var.A(mi9Var);
                        a24.Z((OneMeDraweeView) oi9Var.a, 300L, new xv5(h87Var, 18, mi9Var));
                        break;
                    }
                } else {
                    ((add) ((kj9) chdVar).a).b.c();
                    break;
                }
                break;
            case 11:
                P((w9b) chdVar, i);
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                Q((w1c) chdVar, i);
                break;
            case 13:
                if (!(chdVar instanceof c6d)) {
                    chdVar.A((pg7) C(i));
                    break;
                } else {
                    c6d c6dVar = (c6d) chdVar;
                    pg7 pg7Var2 = (pg7) C(i);
                    if (pg7Var2 instanceof sn0) {
                        c6dVar.A(pg7Var2);
                        kh3 kh3Var = (kh3) c6dVar.a;
                        Integer numValueOf = Integer.valueOf(uaa.a);
                        u0a u0aVar = u0a.o;
                        sn0 sn0Var = (sn0) pg7Var2;
                        x3a x3aVar = (x3a) this.Y;
                        kh3.S(kh3Var, numValueOf, u0aVar, new nya(x3aVar, 15, sn0Var), 4);
                        a24.Z(kh3Var, 300L, new xv5(x3aVar, 29, sn0Var));
                        break;
                    }
                }
                break;
        }
    }

    public mi9 J(int i) {
        pg7 pg7Var = (pg7) C(i);
        if (pg7Var instanceof mi9) {
            return (mi9) pg7Var;
        }
        return null;
    }

    public void K(k32 k32Var, int i) {
        g32 g32Var = (g32) this.o.f.get(i);
        f fVar = new f(1, (a32) this.Y, a32.class, "onBackgroundSelected", "onBackgroundSelected(Lone/me/appearancesettings/model/ChatBackground;)V", 0, 7);
        View view = k32Var.a;
        j32 j32Var = (j32) view;
        j32Var.setBackgroundPreview(g32Var.o);
        Boolean bool = g32Var.a;
        j32Var.setSelected(bool != null ? bool.booleanValue() : false);
        a24.Z((j32) view, 300L, new ub(fVar, 10, g32Var));
    }

    public void L(mo3 mo3Var, int i) {
        lo3 lo3Var = (lo3) ((pg7) C(i));
        vz0 vz0Var = new vz0(0, (jo3) this.Y, jo3.class, "onButtonClick", "onButtonClick()V", 0, 20);
        mo3Var.A(lo3Var);
        mo3Var.G(lo3Var.b, vz0Var);
    }

    public void M(jr5 jr5Var, int i) {
        xye xyeVar = (xye) ((pg7) C(i));
        wye wyeVar = wye.a;
        wye wyeVar2 = xyeVar.b;
        View view = jr5Var.a;
        if (wyeVar2 == wyeVar) {
            ((TextView) view).setOnClickListener(null);
        } else {
            a24.Z(view, 300L, new hr5((u16) this.Y, xyeVar, 0));
        }
        if (xyeVar.b == wyeVar) {
            ((TextView) view).setEnabled(false);
        }
        mge mgeVar = xyeVar.c;
        mgeVar.getClass();
        ((TextView) view).setText(mgeVar.b(view.getContext().getResources()));
    }

    public void N(ek6 ek6Var, int i) {
        ck6 ck6Var = (ck6) this.o.f.get(i);
        f fVar = new f(1, (ozc) this.Y, ozc.class, "onSelected", "onSelected(Ljava/lang/String;)V", 0, 26);
        View view = ek6Var.a;
        dk6 dk6Var = (dk6) view;
        dk6Var.K0.setText(ck6Var.a);
        Boolean bool = ck6Var.b;
        dk6Var.setSelected(bool != null ? bool.booleanValue() : false);
        a24.Z((dk6) view, 300L, new xv5(fVar, 4, ck6Var));
    }

    public void O(zh8 zh8Var, int i) {
        yh8 yh8Var = (yh8) ((pg7) C(i));
        h87 h87Var = new h87(1, (ai8) this.Y, ai8.class, "onMemberListActionClick", "onMemberListActionClick(I)V", 0, 2);
        zh8Var.A(yh8Var);
        a24.Z(zh8Var.a, 300L, new xv5(h87Var, 12, yh8Var));
    }

    public void P(w9b w9bVar, int i) {
        b7c b7cVar;
        q8b q8bVar = (q8b) ((pg7) C(i));
        w9bVar.A(q8bVar);
        if (q8bVar instanceof xj3) {
            b7cVar = w9bVar instanceof bn3 ? (bn3) w9bVar : null;
            if (b7cVar != null) {
                a24.Z(b7cVar.a, 300L, new eu5(27, this));
                return;
            }
            return;
        }
        if (!(q8bVar instanceof b7)) {
            if (q8bVar instanceof ge4) {
                b7cVar = w9bVar instanceof fe4 ? (fe4) w9bVar : null;
                if (b7cVar != null) {
                    a24.Z(b7cVar.a, 300L, new q6(8, new u5b(1, this)));
                    return;
                }
                return;
            }
            return;
        }
        b7cVar = w9bVar instanceof r6 ? (r6) w9bVar : null;
        if (b7cVar != null) {
            tg9 tg9Var = new tg9(2, (w6b) this.Y, w6b.class, "onChecked", "onChecked(JZ)V", 0, 11);
            h87 h87Var = new h87(1, (w6b) this.Y, w6b.class, "onDisabledClick", "onDisabledClick(J)V", 0, 11);
            View view = b7cVar.a;
            ((n7d) view).setOnSwitchListener(new qe4(tg9Var, 2, h87Var));
            a24.Z(view, 300L, new q6(0, new nya(this, 3, q8bVar)));
        }
    }

    public void Q(w1c w1cVar, int i) {
        t1c t1cVar = (t1c) ((pg7) C(i));
        h87 h87Var = new h87(1, (ur2) this.Y, ur2.class, "onRecentContactClick", "onRecentContactClick(Lone/me/chats/search/models/RecentContactModel;)V", 0, 13);
        w1cVar.A(t1cVar);
        a24.Z(w1cVar.a, 300L, new xv5(h87Var, 25, t1cVar));
    }

    @Override // defpackage.ig7, defpackage.f6c
    public int j() {
        switch (this.X) {
            case 4:
                return this.o.f.size();
            default:
                return super.j();
        }
    }

    @Override // defpackage.jgd, defpackage.f6c
    public int l(int i) {
        switch (this.X) {
            case 1:
                return ((pg7) C(i)).getL0();
            case 2:
            case 3:
            case 4:
            case 8:
            case 9:
            default:
                return super.l(i);
            case 5:
                return ((lo3) ((pg7) C(i))).c;
            case 6:
                return ((pg7) C(i)).getL0();
            case 7:
                return rs5.$EnumSwitchMapping$0[((xye) ((pg7) C(i))).b.ordinal()] == 1 ? d5a.h : d5a.p;
            case 10:
                return ((pg7) this.o.f.get(i)).getL0();
            case 11:
                return ((q8b) ((pg7) C(i))).getL0();
        }
    }

    @Override // defpackage.jgd, defpackage.f6c
    public void r(b7c b7cVar, int i) {
        switch (this.X) {
            case 0:
                r((chd) b7cVar, i);
                break;
            case 1:
            case 6:
            default:
                super.r(b7cVar, i);
                break;
            case 2:
                vb vbVar = (vb) b7cVar;
                fa faVar = (fa) ((pg7) C(i));
                l lVar = new l(5, this);
                vbVar.A(faVar);
                ((kh3) vbVar.a).setOnClickListener(new ub(lVar, 0, faVar));
                break;
            case 3:
                ((ig0) b7cVar).A((yf0) ((pg7) C(i)));
                break;
            case 4:
                K((k32) b7cVar, i);
                break;
            case 5:
                L((mo3) b7cVar, i);
                break;
            case 7:
                M((jr5) b7cVar, i);
                break;
            case 8:
                N((ek6) b7cVar, i);
                break;
            case 9:
                O((zh8) b7cVar, i);
                break;
            case 10:
                r((chd) b7cVar, i);
                break;
            case 11:
                P((w9b) b7cVar, i);
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                Q((w1c) b7cVar, i);
                break;
            case 13:
                r((chd) b7cVar, i);
                break;
        }
    }

    @Override // defpackage.f6c
    public void s(b7c b7cVar, int i, List list) {
        switch (this.X) {
            case 4:
                k32 k32Var = (k32) b7cVar;
                Object objF0 = o23.f0(list);
                if (objF0 != null) {
                    if (objF0 instanceof f32) {
                        j32 j32Var = (j32) k32Var.a;
                        Boolean bool = ((f32) objF0).a;
                        j32Var.setSelected(bool != null ? bool.booleanValue() : false);
                        break;
                    }
                } else {
                    K(k32Var, i);
                    break;
                }
                break;
            case 5:
                mo3 mo3Var = (mo3) b7cVar;
                Object objX = o23.X(list);
                if (objX != null) {
                    if (objX instanceof ko3) {
                        mo3Var.G(((ko3) objX).a, new vz0(0, (jo3) this.Y, jo3.class, "onButtonClick", "onButtonClick()V", 0, 21));
                        break;
                    }
                } else {
                    L(mo3Var, i);
                    break;
                }
                break;
            case 8:
                ek6 ek6Var = (ek6) b7cVar;
                Object objF02 = o23.f0(list);
                if (objF02 != null) {
                    if (objF02 instanceof bk6) {
                        dk6 dk6Var = (dk6) ek6Var.a;
                        Boolean bool2 = ((bk6) objF02).a;
                        dk6Var.setSelected(bool2 != null ? bool2.booleanValue() : false);
                        break;
                    }
                } else {
                    N(ek6Var, i);
                    break;
                }
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                w1c w1cVar = (w1c) b7cVar;
                if (!list.isEmpty()) {
                    for (Object obj : list) {
                        boolean z = obj instanceof p1c;
                        View view = w1cVar.a;
                        if (z) {
                            ((v1c) view).setAvatar(((p1c) obj).f);
                        } else if (obj instanceof o1c) {
                            ((v1c) view).setAbbreviation(new ub0(((o1c) obj).f, w1cVar.X));
                        } else if (obj instanceof q1c) {
                            ((v1c) view).setName(((q1c) obj).f);
                        } else if (obj instanceof s1c) {
                            ((v1c) view).setVerified(((s1c) obj).f);
                        } else if (obj instanceof r1c) {
                            ((v1c) view).setOnline(((r1c) obj).f);
                        }
                    }
                    break;
                } else {
                    Q(w1cVar, i);
                    break;
                }
            default:
                super.s(b7cVar, i, list);
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [lr5] */
    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        zk0 zk0Var;
        s59 s59Var = km4.y0;
        int i2 = 3;
        final int i3 = 0;
        final int i4 = 2;
        final int i5 = 1;
        Continuation continuation = null;
        switch (this.X) {
            case 0:
                int i6 = viewGroup.getContext().getResources().getDisplayMetrics().widthPixels;
                if (i == xob.oneme_folder_widget_view_type) {
                    zk0Var = new zk0(viewGroup.getContext(), new u16(this) { // from class: lr5
                        public final /* synthetic */ mr5 b;

                        {
                            this.b = this;
                        }

                        @Override // defpackage.u16
                        public final Object invoke(Object obj) {
                            rr5 rr5Var = (rr5) obj;
                            switch (i3) {
                                case 0:
                                    vr5 vr5Var = (vr5) this.b.Y;
                                    if (vr5Var != null) {
                                        ((zx1) vr5Var).d(rr5Var);
                                    }
                                    break;
                                case 1:
                                    vr5 vr5Var2 = (vr5) this.b.Y;
                                    if (vr5Var2 != null) {
                                        ((zx1) vr5Var2).d(rr5Var);
                                    }
                                    break;
                                default:
                                    vr5 vr5Var3 = (vr5) this.b.Y;
                                    if (vr5Var3 != null) {
                                        ((zx1) vr5Var3).d(rr5Var);
                                    }
                                    break;
                            }
                            return jue.a;
                        }
                    });
                    View view = zk0Var.a;
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                    float f = 128;
                    layoutParams.width = a24.X(dh4.c().getDisplayMetrics().density * f);
                    layoutParams.height = a24.X(f * dh4.c().getDisplayMetrics().density);
                    view.setLayoutParams(layoutParams);
                } else if (i == xob.oneme_big_folder_widget_view_type) {
                    zk0Var = new zk0(viewGroup.getContext(), (lr5) new u16(this) { // from class: lr5
                        public final /* synthetic */ mr5 b;

                        {
                            this.b = this;
                        }

                        @Override // defpackage.u16
                        public final Object invoke(Object obj) {
                            rr5 rr5Var = (rr5) obj;
                            switch (i5) {
                                case 0:
                                    vr5 vr5Var = (vr5) this.b.Y;
                                    if (vr5Var != null) {
                                        ((zx1) vr5Var).d(rr5Var);
                                    }
                                    break;
                                case 1:
                                    vr5 vr5Var2 = (vr5) this.b.Y;
                                    if (vr5Var2 != null) {
                                        ((zx1) vr5Var2).d(rr5Var);
                                    }
                                    break;
                                default:
                                    vr5 vr5Var3 = (vr5) this.b.Y;
                                    if (vr5Var3 != null) {
                                        ((zx1) vr5Var3).d(rr5Var);
                                    }
                                    break;
                            }
                            return jue.a;
                        }
                    });
                    int iL = rf0.l(12, dh4.c().getDisplayMetrics().density, 2, i6);
                    View view2 = zk0Var.a;
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    if (layoutParams2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                    layoutParams2.width = iL;
                    layoutParams2.height = a24.X(128 * dh4.c().getDisplayMetrics().density);
                    view2.setLayoutParams(layoutParams2);
                } else {
                    if (i != xob.oneme_half_folder_widget_view_type) {
                        throw new IllegalStateException(("Not supported viewType " + i + " for " + mr5.class.getName()).toString());
                    }
                    zk0Var = new zk0(viewGroup.getContext(), new u16(this) { // from class: lr5
                        public final /* synthetic */ mr5 b;

                        {
                            this.b = this;
                        }

                        @Override // defpackage.u16
                        public final Object invoke(Object obj) {
                            rr5 rr5Var = (rr5) obj;
                            switch (i4) {
                                case 0:
                                    vr5 vr5Var = (vr5) this.b.Y;
                                    if (vr5Var != null) {
                                        ((zx1) vr5Var).d(rr5Var);
                                    }
                                    break;
                                case 1:
                                    vr5 vr5Var2 = (vr5) this.b.Y;
                                    if (vr5Var2 != null) {
                                        ((zx1) vr5Var2).d(rr5Var);
                                    }
                                    break;
                                default:
                                    vr5 vr5Var3 = (vr5) this.b.Y;
                                    if (vr5Var3 != null) {
                                        ((zx1) vr5Var3).d(rr5Var);
                                    }
                                    break;
                            }
                            return jue.a;
                        }
                    });
                    int iL2 = (rf0.l(12, dh4.c().getDisplayMetrics().density, 2, i6) - a24.X(8 * dh4.c().getDisplayMetrics().density)) / 2;
                    View view3 = zk0Var.a;
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    if (layoutParams3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                    layoutParams3.width = iL2;
                    layoutParams3.height = a24.X(128 * dh4.c().getDisplayMetrics().density);
                    view3.setLayoutParams(layoutParams3);
                }
                return zk0Var;
            case 1:
                if (i == by9.a) {
                    return new bd1(new s1a(viewGroup.getContext()), new f(1, (n) this.Y, n.class, "onVersionClick", "onVersionClick(Ljava/lang/String;)V", 0, 0));
                }
                throw new IllegalArgumentException("Not supported viewType for AboutAppAdapter");
            case 2:
                return new vb(new kh3(viewGroup.getContext(), null));
            case 3:
                return new ig0(viewGroup.getContext(), (sn3) this.Y);
            case 4:
                return new k32(new j32(viewGroup.getContext()));
            case 5:
                p4a p4aVar = new p4a(viewGroup.getContext(), null);
                mo3 mo3Var = new mo3(p4aVar);
                p4aVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                return mo3Var;
            case 6:
                return i == x5a.q ? new fx1(viewGroup.getContext(), new fs5(6)) : new ht4(viewGroup.getContext(), (u5g) this.Y);
            case 7:
                int i7 = d5a.h;
                wye wyeVar = wye.a;
                wye wyeVar2 = i == i7 ? wyeVar : wye.b;
                Context context = viewGroup.getContext();
                TextView textView = new TextView(context);
                textView.setLayoutParams(new n6c(-1, -2));
                nte.i.b(textView, yq4.b);
                urd.B(new ir5(i2, continuation, i3), textView);
                int iX = a24.X(12 * dh4.c().getDisplayMetrics().density);
                if (wyeVar2 == wyeVar) {
                    textView.setAlpha(0.35f);
                    textView.setEnabled(false);
                    EnhancedVectorDrawable enhancedVectorDrawable = new EnhancedVectorDrawable(context, mnb.ic_check_filled_24);
                    s59Var.n(context).g();
                    xs7.P(enhancedVectorDrawable, "circle_background", -16745729);
                    textView.setCompoundDrawablePadding(iX);
                    ArrayList arrayList = tge.a;
                    textView.setCompoundDrawablesRelativeWithIntrinsicBounds(enhancedVectorDrawable, (Drawable) null, (Drawable) null, (Drawable) null);
                }
                textView.setGravity(16);
                int iX2 = a24.X(18 * dh4.c().getDisplayMetrics().density);
                textView.setPadding(iX, iX2, iX, iX2);
                return new jr5(textView);
            case 8:
                return new ek6(new dk6(viewGroup.getContext()));
            case 9:
                return new zh8(new n7d(viewGroup.getContext(), null));
            case 10:
                if (i == 1) {
                    ki9 ki9Var = new ki9(viewGroup.getContext());
                    float f2 = 64;
                    ki9Var.setLayoutParams(new ViewGroup.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density)));
                    return new oi9(ki9Var);
                }
                if (i != 2) {
                    throw new IllegalStateException(("Such viewType " + i + " is not supported in NeuroAvatarsAdapter").toString());
                }
                add addVar = new add(viewGroup.getContext());
                int iX3 = a24.X(64 * dh4.c().getDisplayMetrics().density);
                addVar.setLayoutParams(new ViewGroup.LayoutParams(iX3, iX3));
                addVar.setOutlineProvider(new eu3(iX3));
                addVar.setBackgroundColor(s59Var.r(viewGroup).b().i);
                urd.B(new ox2(iX3, (Continuation) null), addVar);
                return new kj9(addVar);
            case 11:
                int i8 = 536870911 & i;
                if (jjd.m(i8, LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY)) {
                    return new r6(viewGroup.getContext());
                }
                if (jjd.m(i8, 2048) || jjd.m(i8, 4096)) {
                    return new axa(viewGroup.getContext(), 1);
                }
                if (jjd.m(i8, 32768)) {
                    kh3 kh3Var = new kh3(viewGroup.getContext(), null);
                    bn3 bn3Var = new bn3(kh3Var);
                    urd.B(new o53(i2, continuation, i5), kh3Var);
                    return bn3Var;
                }
                if (jjd.m(i8, 128)) {
                    return new fe4(viewGroup.getContext());
                }
                throw new IllegalStateException(("unknown item viewType: " + i).toString());
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return new w1c(new v1c(viewGroup.getContext()));
            case 13:
                return new c6d(new kh3(viewGroup.getContext(), null));
            default:
                return new rq3(((ThreadsStateViewerScreen) this.Y).getContext());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mr5(Executor executor) {
        super(executor);
        this.X = 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mr5(ExecutorService executorService, Object obj, int i) {
        super(executorService);
        this.X = i;
        this.Y = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mr5(ThreadsStateViewerScreen threadsStateViewerScreen, ExecutorService executorService) {
        super(executorService);
        this.X = 14;
        this.Y = threadsStateViewerScreen;
    }
}
