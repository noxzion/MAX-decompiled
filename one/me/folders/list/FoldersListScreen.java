package one.me.folders.list;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.a34;
import defpackage.as5;
import defpackage.ck5;
import defpackage.d5a;
import defpackage.ds5;
import defpackage.ep5;
import defpackage.er5;
import defpackage.es5;
import defpackage.ez3;
import defpackage.f;
import defpackage.f5a;
import defpackage.fea;
import defpackage.fs5;
import defpackage.gs5;
import defpackage.gw2;
import defpackage.h27;
import defpackage.hs5;
import defpackage.iq;
import defpackage.j27;
import defpackage.jj7;
import defpackage.jjd;
import defpackage.js5;
import defpackage.k77;
import defpackage.khb;
import defpackage.km4;
import defpackage.ku7;
import defpackage.l05;
import defpackage.lc3;
import defpackage.ls5;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.n3a;
import defpackage.nea;
import defpackage.o;
import defpackage.o27;
import defpackage.ob7;
import defpackage.os5;
import defpackage.ps0;
import defpackage.rnc;
import defpackage.s16;
import defpackage.s59;
import defpackage.sy6;
import defpackage.t97;
import defpackage.taf;
import defpackage.tq3;
import defpackage.urd;
import defpackage.vda;
import defpackage.wx3;
import defpackage.x4a;
import defpackage.xs7;
import defpackage.xye;
import defpackage.za6;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lone/me/folders/list/FoldersListScreen;", "Lone/me/sdk/arch/Widget;", "Lh27;", "Llc3;", "Ltq3;", "<init>", "()V", "folders_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class FoldersListScreen extends Widget implements h27, lc3, tq3 {
    public static final /* synthetic */ k77[] Z;
    public final ds5 X;
    public final n0c Y;
    public final jj7 a;
    public final sy6 b;
    public final t97 c;
    public final o27 o;

    static {
        khb khbVar = new khb(FoldersListScreen.class, "foldersRecycler", "getFoldersRecycler()Landroidx/recyclerview/widget/RecyclerView;", 0);
        m7c.a.getClass();
        Z = new k77[]{khbVar};
    }

    public FoldersListScreen() {
        super(null, 0, 3, 0 == true ? 1 : 0);
        this.a = new jj7(new fs5(0), (s16) null, 6);
        this.b = sy6.d;
        this.c = createViewModelLazy(os5.class, new js5(0, new fs5(1)));
        this.o = new o27(new j27(this));
        this.X = new ds5(((x4a) as5.a.getAccessor().c(x4a.class)).a(), new f(1, this, FoldersListScreen.class, "onFolderClick", "onFolderClick(Lone/me/folders/list/adapter/UserFolderListItem;)V", 0, 23), new ps0(3, this, FoldersListScreen.class, "onActionMenuClick", "onActionMenuClick(Landroid/view/View;Lone/me/folders/list/adapter/UserFolderListItem;I)V", 0, 2), new za6(this));
        this.Y = viewBinding(d5a.m);
    }

    @Override // defpackage.h27
    public final void V(int i, int i2) {
        this.X.V(i, i2);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getC() {
        return this.b;
    }

    @Override // one.me.sdk.arch.Widget
    public final rnc getScreenDelegate() {
        return this.a;
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        if (i == d5a.c) {
            os5 os5VarL0 = l0();
            xs7.E(os5VarL0.a, ((n3a) os5VarL0.c).a(), null, new ls5(os5VarL0, null), 2);
        }
    }

    public final os5 l0() {
        return (os5) this.c.getValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        nea neaVar = new nea(getContext(), 6);
        neaVar.setId(d5a.o);
        neaVar.setForm(fea.a);
        neaVar.setTitle(f5a.c);
        neaVar.setLeftActions(new vda(new gw2(14, this)));
        RecyclerView recyclerView = new RecyclerView(getContext(), null);
        recyclerView.setId(d5a.m);
        recyclerView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        recyclerView.setItemAnimator(null);
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setAdapter(this.X);
        this.o.i(recyclerView);
        recyclerView.j(new iq(6));
        s59 s59Var = km4.y0;
        s59Var.r(recyclerView);
        recyclerView.j(new ku7(2));
        recyclerView.j(new es5((Context) as5.a.getAccessor().c(Context.class)));
        recyclerView.j(new es5(s59Var.r(recyclerView)));
        LinearLayout linearLayout = new LinearLayout(viewGroup.getContext());
        linearLayout.setId(d5a.n);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        linearLayout.setOrientation(1);
        linearLayout.addView(neaVar);
        linearLayout.addView(recyclerView);
        urd.B(new o(3, null, 4), linearLayout);
        return linearLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        super.onDestroyView(view);
        this.o.i(null);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        l05 l05Var = l0().Z;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(l05Var, getViewLifecycleOwner().R(), ob7Var), new gs5(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(l0().Y, getViewLifecycleOwner().R(), ob7Var), new hs5(null, this), 5), getViewLifecycleScope());
    }

    @Override // defpackage.tq3
    public final void y(int i, Bundle bundle) {
        xye xyeVar;
        ep5 ep5Var;
        CharSequence charSequence;
        ep5 ep5Var2;
        String str;
        if (i != d5a.j) {
            if (i != d5a.k || (xyeVar = l0().x0) == null || (ep5Var = xyeVar.a) == null || (charSequence = ep5Var.b) == null) {
                return;
            }
            jjd.P(charSequence, this);
            return;
        }
        os5 os5VarL0 = l0();
        xye xyeVar2 = os5VarL0.x0;
        if (xyeVar2 == null || (ep5Var2 = xyeVar2.a) == null || (str = ep5Var2.a) == null) {
            return;
        }
        er5.c.getClass();
        taf.o(os5VarL0.Z, new a34(":settings/folder/edit?id=".concat(str)));
    }
}
