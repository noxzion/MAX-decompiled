package one.me.chats.picker;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b;
import androidx.viewpager2.widget.ViewPager2;
import defpackage.a30;
import defpackage.bta;
import defpackage.ck5;
import defpackage.dta;
import defpackage.ez3;
import defpackage.f2a;
import defpackage.fta;
import defpackage.hda;
import defpackage.inc;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k77;
import defpackage.khb;
import defpackage.kra;
import defpackage.kre;
import defpackage.m7c;
import defpackage.n7c;
import defpackage.nl0;
import defpackage.ox3;
import defpackage.p75;
import defpackage.qga;
import defpackage.qq9;
import defpackage.qr3;
import defpackage.qs5;
import defpackage.re3;
import defpackage.s16;
import defpackage.ss8;
import defpackage.sy6;
import defpackage.t97;
import defpackage.ty1;
import defpackage.u09;
import defpackage.vg0;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wq9;
import defpackage.x54;
import defpackage.xra;
import kotlin.Metadata;
import one.me.chats.picker.PickerChatsTabWidget;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\b¨\u0006\t"}, d2 = {"Lone/me/chats/picker/PickerChatsTabWidget;", "Lone/me/sdk/arch/Widget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "Linc;", "scopeId", "(Ljava/lang/String;Lx54;)V", "chats-list_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class PickerChatsTabWidget extends Widget {
    public static final /* synthetic */ k77[] z0;
    public final t97 X;
    public ox3 Y;
    public final a30 Z;
    public final jr a;
    public final sy6 b;
    public final nl0 c;
    public final nl0 o;
    public final int w0;
    public final qs5 x0;
    public final kre y0;

    static {
        khb khbVar = new khb(PickerChatsTabWidget.class, "sharedScopeId", "getSharedScopeId-IluPPks()Ljava/lang/String;", 0);
        n7c n7cVar = m7c.a;
        z0 = new k77[]{khbVar, wn6.e(n7cVar, PickerChatsTabWidget.class, "foldersTabs", "getFoldersTabs()Lone/me/common/tablayout/OneMeTabLayout;", 0), wn6.f(PickerChatsTabWidget.class, "foldersViewPager", "getFoldersViewPager()Landroidx/viewpager2/widget/ViewPager2;", 0, n7cVar)};
    }

    public PickerChatsTabWidget(String str, x54 x54Var) {
        this(jjd.j(new wia("scope.id", new inc(str))));
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getB() {
        return this.b;
    }

    public final hda l0() {
        k77 k77Var = z0[1];
        return (hda) this.c.getValue();
    }

    public final ViewPager2 m0() {
        k77 k77Var = z0[2];
        return (ViewPager2) this.o.getValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ConstraintLayout constraintLayout = new ConstraintLayout(layoutInflater.getContext());
        hda hdaVarL0 = l0();
        re3 re3Var = new re3(0, -2);
        re3Var.i = 0;
        re3Var.e = 0;
        re3Var.h = 0;
        constraintLayout.addView(hdaVarL0, re3Var);
        ViewPager2 viewPager2M0 = m0();
        re3 re3Var2 = new re3(0, 0);
        re3Var2.j = f2a.e;
        re3Var2.l = 0;
        re3Var2.e = 0;
        re3Var2.h = 0;
        constraintLayout.addView(viewPager2M0, re3Var2);
        return constraintLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        ox3 ox3Var = this.Y;
        if (ox3Var != null) {
            ox3Var.c();
        }
        this.Y = null;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        ViewPager2 viewPager2M0 = m0();
        qs5 qs5Var = this.x0;
        viewPager2M0.setAdapter(qs5Var);
        m0().setOffscreenPageLimit(this.w0);
        ox3 ox3VarB = this.Z.b(l0(), m0(), new qq9(16), new vg0(20));
        ox3VarB.a();
        this.Y = ox3VarB;
        View childAt = m0().getChildAt(0);
        RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
        if (recyclerView != null) {
            recyclerView.setItemAnimator(null);
        }
        if (qs5Var.D0.size() > 0) {
            m0().e(0, false);
            m0().measure(View.MeasureSpec.makeMeasureSpec(getContext().getResources().getDisplayMetrics().widthPixels, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getContext().getResources().getDisplayMetrics().heightPixels, Integer.MIN_VALUE));
        }
        ez3.N(new ck5(ez3.z(new u09(((xra) this.X.getValue()).E0, 18)), new fta(this, null), 5), getViewLifecycleScope());
    }

    public PickerChatsTabWidget(Bundle bundle) {
        super(bundle, 0, 2, null);
        jr jrVar = new jr(inc.class, "scope.id");
        this.a = jrVar;
        this.b = sy6.c;
        final int i = 0;
        this.c = binding(new s16(this) { // from class: cta
            public final /* synthetic */ PickerChatsTabWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                PickerChatsTabWidget pickerChatsTabWidget = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = PickerChatsTabWidget.z0;
                        hda hdaVar = new hda(pickerChatsTabWidget.getContext(), null);
                        hdaVar.setId(f2a.e);
                        hdaVar.setTabMode(0);
                        return hdaVar;
                    default:
                        k77[] k77VarArr2 = PickerChatsTabWidget.z0;
                        ViewPager2 viewPager2 = new ViewPager2(pickerChatsTabWidget.getContext());
                        viewPager2.setId(f2a.d);
                        swb.r(viewPager2);
                        return viewPager2;
                }
            }
        });
        final int i2 = 1;
        this.o = binding(new s16(this) { // from class: cta
            public final /* synthetic */ PickerChatsTabWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                PickerChatsTabWidget pickerChatsTabWidget = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = PickerChatsTabWidget.z0;
                        hda hdaVar = new hda(pickerChatsTabWidget.getContext(), null);
                        hdaVar.setId(f2a.e);
                        hdaVar.setTabMode(0);
                        return hdaVar;
                    default:
                        k77[] k77VarArr2 = PickerChatsTabWidget.z0;
                        ViewPager2 viewPager2 = new ViewPager2(pickerChatsTabWidget.getContext());
                        viewPager2.setId(f2a.d);
                        swb.r(viewPager2);
                        return viewPager2;
                }
            }
        });
        k77 k77Var = z0[0];
        this.X = m40getSharedViewModelcp94BC8(((inc) jrVar.a(this)).a, xra.class, null);
        t97 t97VarCreateViewModelLazy = createViewModelLazy(bta.class, new wq9(7, new qga(9)));
        this.Z = new a30(null, 6);
        this.w0 = 3;
        b bVar = new b();
        bVar.setMaxRecycledViews(kra.a, 30);
        this.x0 = new qs5(this, bVar, new ss8(17, this));
        kre kreVar = new kre();
        kreVar.T(new ty1());
        kreVar.T(new p75());
        kreVar.W(0);
        kreVar.J(150L);
        this.y0 = kreVar;
        setRetainViewMode(qr3.b);
        ez3.N(new ck5(((bta) t97VarCreateViewModelLazy.getValue()).b, new dta(this, null), 5), getLifecycleScope());
    }
}
