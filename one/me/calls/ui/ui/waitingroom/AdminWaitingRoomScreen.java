package one.me.calls.ui.ui.waitingroom;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.a06;
import defpackage.a24;
import defpackage.bf3;
import defpackage.bh1;
import defpackage.ck5;
import defpackage.cpf;
import defpackage.dh4;
import defpackage.dk9;
import defpackage.ez3;
import defpackage.fea;
import defpackage.hge;
import defpackage.hr1;
import defpackage.hw9;
import defpackage.k77;
import defpackage.khb;
import defpackage.l;
import defpackage.m;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.n1a;
import defpackage.n7c;
import defpackage.nea;
import defpackage.o1a;
import defpackage.oa;
import defpackage.p4a;
import defpackage.pa;
import defpackage.qda;
import defpackage.r1a;
import defpackage.s;
import defpackage.s0a;
import defpackage.sa;
import defpackage.sy6;
import defpackage.t97;
import defpackage.u0a;
import defpackage.v0a;
import defpackage.vda;
import defpackage.wn6;
import defpackage.x4a;
import kotlin.Metadata;
import one.me.calls.ui.ui.waitingroom.AdminWaitingRoomScreen;
import one.me.sdk.arch.Widget;
import one.me.sdk.uikit.common.button.OneMeButton;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lone/me/calls/ui/ui/waitingroom/AdminWaitingRoomScreen;", "Lone/me/sdk/arch/Widget;", "Ldk9;", "<init>", "()V", "calls-ui_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class AdminWaitingRoomScreen extends Widget implements dk9 {
    public static final /* synthetic */ k77[] w0;
    public final n0c X;
    public final n0c Y;
    public final cpf Z;
    public final t97 a;
    public final n0c b;
    public final n0c c;
    public final n0c o;

    static {
        khb khbVar = new khb(AdminWaitingRoomScreen.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0);
        n7c n7cVar = m7c.a;
        w0 = new k77[]{khbVar, wn6.e(n7cVar, AdminWaitingRoomScreen.class, "recycler", "getRecycler()Landroidx/recyclerview/widget/RecyclerView;", 0), wn6.f(AdminWaitingRoomScreen.class, "applyAllButton", "getApplyAllButton()Lone/me/sdk/uikit/common/button/OneMeButton;", 0, n7cVar), wn6.f(AdminWaitingRoomScreen.class, "rejectAllButton", "getRejectAllButton()Lone/me/sdk/uikit/common/button/OneMeButton;", 0, n7cVar), wn6.f(AdminWaitingRoomScreen.class, "emptyView", "getEmptyView()Lone/me/sdk/uikit/common/emptyview/OneMeEmptyView;", 0, n7cVar)};
    }

    public AdminWaitingRoomScreen() {
        super(null, 0, 3, null);
        this.a = createViewModelLazy(sa.class, new s(3, new m(3)));
        this.b = viewBinding(o1a.J0);
        this.c = viewBinding(o1a.G0);
        this.o = viewBinding(o1a.E0);
        this.X = viewBinding(o1a.I0);
        this.Y = viewBinding(o1a.F0);
        this.Z = new cpf(new pa(this), ((x4a) bh1.a.getAccessor().c(x4a.class)).a(), 1);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig */
    public final sy6 getA() {
        sy6 sy6Var = sy6.c;
        return sy6.d;
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ConstraintLayout constraintLayout = new ConstraintLayout(layoutInflater.getContext());
        qda qdaVar = qda.a;
        constraintLayout.setBackgroundColor(-15263716);
        nea neaVar = new nea(getContext(), 6);
        neaVar.setId(o1a.J0);
        neaVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        neaVar.setCustomTheme(qdaVar);
        neaVar.setTitle(r1a.O0);
        neaVar.setSubtitle(r1a.V1);
        neaVar.setForm(fea.a);
        neaVar.setLeftActions(new vda(new l(4, this)));
        RecyclerView recyclerView = new RecyclerView(getContext(), null);
        recyclerView.setId(o1a.G0);
        recyclerView.setLayoutParams(new LinearLayout.LayoutParams(-1, 0));
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setAdapter(this.Z);
        recyclerView.setItemAnimator(null);
        OneMeButton oneMeButton = new OneMeButton(getContext(), null);
        oneMeButton.setId(o1a.E0);
        oneMeButton.setCustomTheme(qdaVar);
        v0a v0aVar = v0a.c;
        oneMeButton.setSize(v0aVar);
        oneMeButton.setMode(u0a.a);
        oneMeButton.setAppearance(s0a.o);
        oneMeButton.setText(r1a.J0);
        final int i = 0;
        a24.Z(oneMeButton, 300L, new View.OnClickListener(this) { // from class: na
            public final /* synthetic */ AdminWaitingRoomScreen b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AdminWaitingRoomScreen adminWaitingRoomScreen = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = AdminWaitingRoomScreen.w0;
                        ((sa) adminWaitingRoomScreen.a.getValue()).q(true);
                        break;
                    case 1:
                        k77[] k77VarArr2 = AdminWaitingRoomScreen.w0;
                        ((sa) adminWaitingRoomScreen.a.getValue()).q(false);
                        break;
                    default:
                        k77[] k77VarArr3 = AdminWaitingRoomScreen.w0;
                        adminWaitingRoomScreen.getRouter().B(adminWaitingRoomScreen);
                        break;
                }
            }
        });
        oneMeButton.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        OneMeButton oneMeButton2 = new OneMeButton(getContext(), null);
        oneMeButton2.setId(o1a.I0);
        oneMeButton2.setCustomTheme(qdaVar);
        oneMeButton2.setSize(v0aVar);
        oneMeButton2.setMode(u0a.b);
        oneMeButton2.setAppearance(s0a.c);
        oneMeButton2.setText(r1a.N0);
        final int i2 = 1;
        a24.Z(oneMeButton2, 300L, new View.OnClickListener(this) { // from class: na
            public final /* synthetic */ AdminWaitingRoomScreen b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AdminWaitingRoomScreen adminWaitingRoomScreen = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = AdminWaitingRoomScreen.w0;
                        ((sa) adminWaitingRoomScreen.a.getValue()).q(true);
                        break;
                    case 1:
                        k77[] k77VarArr2 = AdminWaitingRoomScreen.w0;
                        ((sa) adminWaitingRoomScreen.a.getValue()).q(false);
                        break;
                    default:
                        k77[] k77VarArr3 = AdminWaitingRoomScreen.w0;
                        adminWaitingRoomScreen.getRouter().B(adminWaitingRoomScreen);
                        break;
                }
            }
        });
        oneMeButton2.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        p4a p4aVar = new p4a(getContext(), null);
        p4aVar.setId(o1a.F0);
        p4aVar.setIcon(n1a.G0);
        p4aVar.setTitle(new hge(r1a.M0));
        p4aVar.setSubtitle(new hge(r1a.L0));
        final int i3 = 2;
        p4aVar.x(p4aVar.getContext().getString(r1a.K0), new View.OnClickListener(this) { // from class: na
            public final /* synthetic */ AdminWaitingRoomScreen b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AdminWaitingRoomScreen adminWaitingRoomScreen = this.b;
                switch (i3) {
                    case 0:
                        k77[] k77VarArr = AdminWaitingRoomScreen.w0;
                        ((sa) adminWaitingRoomScreen.a.getValue()).q(true);
                        break;
                    case 1:
                        k77[] k77VarArr2 = AdminWaitingRoomScreen.w0;
                        ((sa) adminWaitingRoomScreen.a.getValue()).q(false);
                        break;
                    default:
                        k77[] k77VarArr3 = AdminWaitingRoomScreen.w0;
                        adminWaitingRoomScreen.getRouter().B(adminWaitingRoomScreen);
                        break;
                }
            }
        });
        p4aVar.setCustomTheme(qdaVar);
        p4aVar.setLayoutParams(new ViewGroup.LayoutParams(-1, 0));
        p4aVar.setVisibility(8);
        constraintLayout.addView(neaVar);
        constraintLayout.addView(p4aVar);
        constraintLayout.addView(recyclerView);
        constraintLayout.addView(oneMeButton);
        constraintLayout.addView(oneMeButton2);
        bf3 bf3VarP = a06.p(constraintLayout);
        int id = neaVar.getId();
        bf3VarP.d(id, 6, 0, 6);
        bf3VarP.d(id, 3, 0, 3);
        bf3VarP.d(id, 7, 0, 7);
        int id2 = recyclerView.getId();
        bf3VarP.d(id2, 3, neaVar.getId(), 4);
        bf3VarP.d(id2, 6, 0, 6);
        bf3VarP.d(id2, 7, 0, 7);
        bf3VarP.d(id2, 4, oneMeButton.getId(), 3);
        int id3 = p4aVar.getId();
        bf3VarP.d(id3, 3, neaVar.getId(), 4);
        bf3VarP.d(id3, 6, 0, 6);
        bf3VarP.d(id3, 7, 0, 7);
        bf3VarP.d(id3, 4, 0, 4);
        int id4 = oneMeButton.getId();
        bf3VarP.d(id4, 6, oneMeButton2.getId(), 6);
        float f = 12;
        new hw9(bf3VarP, 6, id4, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f));
        bf3VarP.d(id4, 7, oneMeButton2.getId(), 7);
        new hw9(bf3VarP, 7, id4, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f));
        bf3VarP.d(id4, 4, oneMeButton2.getId(), 3);
        new hw9(bf3VarP, 4, id4, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f));
        int id5 = oneMeButton2.getId();
        bf3VarP.d(id5, 6, 0, 6);
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 6, id5, 4));
        bf3VarP.d(id5, 7, 0, 7);
        hr1.q(f, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP, 7, id5, 4));
        bf3VarP.d(id5, 4, 0, 4);
        new hw9(bf3VarP, 4, id5, 4).e(a24.X(f * dh4.c().getDisplayMetrics().density));
        bf3VarP.a(constraintLayout);
        return constraintLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        ((RecyclerView) this.c.T0(this, w0[1])).setAdapter(null);
        super.onDestroyView(view);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        ez3.N(new ck5(((sa) this.a.getValue()).X, new oa(this, null), 5), getLifecycleScope());
    }
}
