package one.me.chats.picker.chats;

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
import defpackage.ata;
import defpackage.c3d;
import defpackage.ck5;
import defpackage.ez3;
import defpackage.f2a;
import defpackage.hda;
import defpackage.hta;
import defpackage.inc;
import defpackage.jjd;
import defpackage.jr;
import defpackage.jta;
import defpackage.k77;
import defpackage.khb;
import defpackage.kra;
import defpackage.kre;
import defpackage.m7c;
import defpackage.nl0;
import defpackage.ox3;
import defpackage.p75;
import defpackage.q72;
import defpackage.qga;
import defpackage.qq9;
import defpackage.qs5;
import defpackage.re3;
import defpackage.s16;
import defpackage.ss8;
import defpackage.sy6;
import defpackage.t97;
import defpackage.ty1;
import defpackage.u09;
import defpackage.u16;
import defpackage.vg0;
import defpackage.wia;
import defpackage.wq9;
import defpackage.wra;
import defpackage.x54;
import kotlin.Metadata;
import one.me.chats.picker.chats.PickerChatsTabWidget2;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B=\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, d2 = {"Lone/me/chats/picker/chats/PickerChatsTabWidget2;", "Lone/me/sdk/arch/Widget;", "", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "Linc;", "scopeId", "", "isInMultiSelect", "Lkotlin/Function1;", "Ljue;", "onMultiSelectToggled", "Lq72;", "filter", "(Ljava/lang/String;ZLu16;Lq72;Lx54;)V", "chats-list_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class PickerChatsTabWidget2 extends Widget {
    public static final /* synthetic */ k77[] C0 = {new khb(PickerChatsTabWidget2.class, "sharedScopeId", "getSharedScopeId-IluPPks()Ljava/lang/String;", 0), c3d.g(m7c.a, PickerChatsTabWidget2.class, "isInMultiSelect", "isInMultiSelect()Z"), new khb(PickerChatsTabWidget2.class, "itemsFilter", "getItemsFilter()Lone/me/chats/list/loader/ChatFilterEnum;", 0), new khb(PickerChatsTabWidget2.class, "foldersTabs", "getFoldersTabs()Lone/me/common/tablayout/OneMeTabLayout;", 0), new khb(PickerChatsTabWidget2.class, "foldersViewPager", "getFoldersViewPager()Landroidx/viewpager2/widget/ViewPager2;", 0)};
    public final qs5 A0;
    public final kre B0;
    public final u16 X;
    public final nl0 Y;
    public final nl0 Z;
    public final jr a;
    public final jr b;
    public final jr c;
    public final sy6 o;
    public final t97 w0;
    public ox3 x0;
    public final a30 y0;
    public final int z0;

    public PickerChatsTabWidget2(String str, boolean z, u16 u16Var, q72 q72Var, x54 x54Var) {
        this(jjd.j(new wia("scope.id", new inc(str)), new wia("is_in_multiselect", Boolean.valueOf(z)), new wia("picker.filter", q72Var)));
        this.X = u16Var;
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getO() {
        return this.o;
    }

    public final hda l0() {
        k77 k77Var = C0[3];
        return (hda) this.Y.getValue();
    }

    public final ViewPager2 m0() {
        k77 k77Var = C0[4];
        return (ViewPager2) this.Z.getValue();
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
        ox3 ox3Var = this.x0;
        if (ox3Var != null) {
            ox3Var.c();
        }
        this.x0 = null;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        ViewPager2 viewPager2M0 = m0();
        qs5 qs5Var = this.A0;
        viewPager2M0.setAdapter(qs5Var);
        m0().setOffscreenPageLimit(this.z0);
        ox3 ox3VarB = this.y0.b(l0(), m0(), new qq9(17), new vg0(21));
        ox3VarB.a();
        this.x0 = ox3VarB;
        View childAt = m0().getChildAt(0);
        RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
        if (recyclerView != null) {
            recyclerView.setItemAnimator(null);
        }
        if (qs5Var.D0.size() > 0) {
            m0().e(0, false);
            m0().measure(View.MeasureSpec.makeMeasureSpec(getContext().getResources().getDisplayMetrics().widthPixels, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getContext().getResources().getDisplayMetrics().heightPixels, Integer.MIN_VALUE));
        }
        ez3.N(new ck5(ez3.z(new u09(((wra) this.w0.getValue()).y0, 19)), new jta(this, null), 5), getViewLifecycleScope());
    }

    public PickerChatsTabWidget2(Bundle bundle) {
        super(bundle, 0, 2, null);
        jr jrVar = new jr(inc.class, "scope.id");
        this.a = jrVar;
        this.b = new jr(Boolean.class, Boolean.TRUE, "is_in_multiselect");
        this.c = new jr(q72.class, "picker.filter");
        this.o = sy6.c;
        final int i = 0;
        this.Y = binding(new s16(this) { // from class: gta
            public final /* synthetic */ PickerChatsTabWidget2 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                PickerChatsTabWidget2 pickerChatsTabWidget2 = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = PickerChatsTabWidget2.C0;
                        hda hdaVar = new hda(pickerChatsTabWidget2.getContext(), null);
                        hdaVar.setId(f2a.e);
                        hdaVar.setTabMode(0);
                        return hdaVar;
                    default:
                        k77[] k77VarArr2 = PickerChatsTabWidget2.C0;
                        ViewPager2 viewPager2 = new ViewPager2(pickerChatsTabWidget2.getContext());
                        viewPager2.setId(f2a.d);
                        swb.r(viewPager2);
                        return viewPager2;
                }
            }
        });
        final int i2 = 1;
        this.Z = binding(new s16(this) { // from class: gta
            public final /* synthetic */ PickerChatsTabWidget2 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                PickerChatsTabWidget2 pickerChatsTabWidget2 = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = PickerChatsTabWidget2.C0;
                        hda hdaVar = new hda(pickerChatsTabWidget2.getContext(), null);
                        hdaVar.setId(f2a.e);
                        hdaVar.setTabMode(0);
                        return hdaVar;
                    default:
                        k77[] k77VarArr2 = PickerChatsTabWidget2.C0;
                        ViewPager2 viewPager2 = new ViewPager2(pickerChatsTabWidget2.getContext());
                        viewPager2.setId(f2a.d);
                        swb.r(viewPager2);
                        return viewPager2;
                }
            }
        });
        k77 k77Var = C0[0];
        this.w0 = m40getSharedViewModelcp94BC8(((inc) jrVar.a(this)).a, wra.class, null);
        t97 t97VarCreateViewModelLazy = createViewModelLazy(ata.class, new wq9(8, new qga(10)));
        this.y0 = new a30(null, 6);
        this.z0 = 3;
        b bVar = new b();
        bVar.setMaxRecycledViews(kra.a, 30);
        this.A0 = new qs5(this, bVar, new ss8(18, this));
        kre kreVar = new kre();
        kreVar.T(new ty1());
        kreVar.T(new p75());
        kreVar.W(0);
        kreVar.J(150L);
        this.B0 = kreVar;
        ez3.N(new ck5(((ata) t97VarCreateViewModelLazy.getValue()).b, new hta(this, null), 5), getLifecycleScope());
    }

    public /* synthetic */ PickerChatsTabWidget2(String str, boolean z, u16 u16Var, q72 q72Var, int i, x54 x54Var) {
        this(str, (i & 2) != 0 ? true : z, (i & 4) != 0 ? null : u16Var, (i & 8) != 0 ? q72.a : q72Var, null);
    }
}
