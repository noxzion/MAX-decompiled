package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.b;
import com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import one.me.profile.ProfileScreen;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

/* loaded from: classes2.dex */
public final /* synthetic */ class feb implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ProfileScreen b;

    public /* synthetic */ feb(ProfileScreen profileScreen, int i) {
        this.a = i;
        this.b = profileScreen;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        int i = 22;
        int i2 = 8;
        int i3 = 2;
        jue jueVar = jue.a;
        int i4 = 0;
        ProfileScreen profileScreen = this.b;
        int i5 = 1;
        switch (this.a) {
            case 0:
                fm fmVar = (fm) obj;
                k77[] k77VarArr = ProfileScreen.H0;
                feb febVar = new feb(profileScreen, i5);
                n23 n23Var = new n23(fmVar.getContext());
                dm dmVar = new dm(-1, -2);
                dmVar.a = 19;
                n23Var.setLayoutParams(dmVar);
                n23Var.setTitleEnabled(false);
                febVar.invoke(n23Var);
                fmVar.addView(n23Var);
                break;
            case 1:
                n23 n23Var2 = (n23) obj;
                k77[] k77VarArr2 = ProfileScreen.H0;
                qq9 qq9Var = new qq9(profileScreen, 22);
                Toolbar toolbar = new Toolbar(n23Var2.getContext(), null);
                k23 k23Var = new k23(-1, -2);
                k23Var.a = 1;
                toolbar.setLayoutParams(k23Var);
                toolbar.setNavigationIcon((Drawable) null);
                toolbar.u(0, 0);
                qq9Var.invoke(toolbar);
                n23Var2.addView(toolbar);
                qq9 qq9Var2 = new qq9(profileScreen, 23);
                LinearLayout linearLayout = new LinearLayout(n23Var2.getContext());
                linearLayout.setId(j8a.e1);
                k23 k23Var2 = new k23(-1, -2);
                k23Var2.a = 2;
                ((FrameLayout.LayoutParams) k23Var2).bottomMargin = a24.X(16 * dh4.c().getDisplayMetrics().density);
                linearLayout.setLayoutParams(k23Var2);
                linearLayout.setOrientation(1);
                qq9Var2.invoke(linearLayout);
                n23Var2.addView(linearLayout);
                break;
            case 2:
                LinearLayout linearLayout2 = (LinearLayout) obj;
                k77[] k77VarArr3 = ProfileScreen.H0;
                EndlessRecyclerView2 endlessRecyclerView2 = new EndlessRecyclerView2(linearLayout2.getContext(), null, 6);
                endlessRecyclerView2.setId(j8a.k1);
                endlessRecyclerView2.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                endlessRecyclerView2.setItemAnimator(null);
                endlessRecyclerView2.getContext();
                endlessRecyclerView2.setLayoutManager(new LinearLayoutManager());
                endlessRecyclerView2.setOverScrollMode(2);
                b bVar = new b();
                bVar.setMaxRecycledViews(1, 1);
                bVar.setMaxRecycledViews(2, 1);
                bVar.setMaxRecycledViews(128, 1);
                bVar.setMaxRecycledViews(64, 1);
                bVar.setMaxRecycledViews(32768, 1);
                bVar.setMaxRecycledViews(32, 1);
                bVar.setMaxRecycledViews(16, 1);
                bVar.setMaxRecycledViews(8, 1);
                bVar.setMaxRecycledViews(65536, 1);
                bVar.setMaxRecycledViews(4096, 1);
                endlessRecyclerView2.setRecycledViewPool(bVar);
                endlessRecyclerView2.setAdapter(new seb(((x4a) i6b.a.getAccessor().c(x4a.class)).a(), profileScreen));
                endlessRecyclerView2.setClipToPadding(false);
                endlessRecyclerView2.setClipChildren(false);
                endlessRecyclerView2.setPager(new t61(profileScreen, i2));
                ub9 ub9Var = gz6.a;
                ub9 ub9Var2 = new ub9(3);
                ub9Var2.g(1);
                ub9Var2.g(4);
                ub9Var2.g(2);
                endlessRecyclerView2.j(new qtc(km4.y0.r(endlessRecyclerView2), new w48(endlessRecyclerView2, i, ub9Var2), null, 12));
                float f = 12;
                float f2 = 24;
                float f3 = 18;
                float f4 = 6;
                float f5 = 10;
                endlessRecyclerView2.j(new ku7(jjd.r(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), 512, a24.X(dh4.c().getDisplayMetrics().density * f), LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY, a24.X(dh4.c().getDisplayMetrics().density * f), 4096, a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f)), jjd.r(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f3 * dh4.c().getDisplayMetrics().density), 512, 0, LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY, 0, 4096, a24.X(dh4.c().getDisplayMetrics().density * f4), 0), jjd.r(a24.X(8 * dh4.c().getDisplayMetrics().density), 0, a24.X(f4 * dh4.c().getDisplayMetrics().density), 0, 0, 0, 0, 0, 0, 0, a24.X(dh4.c().getDisplayMetrics().density * f5), 4096, a24.X(dh4.c().getDisplayMetrics().density * f5), 512, a24.X(dh4.c().getDisplayMetrics().density * f5), LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY, a24.X(dh4.c().getDisplayMetrics().density * f5), a24.X(f5 * dh4.c().getDisplayMetrics().density)), 1));
                linearLayout2.addView(endlessRecyclerView2);
                View az1Var = new az1(linearLayout2.getContext());
                az1Var.setId(j8a.i1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.rightMargin = a24.X(dh4.c().getDisplayMetrics().density * f);
                layoutParams.leftMargin = a24.X(f * dh4.c().getDisplayMetrics().density);
                layoutParams.bottomMargin = a24.X(f2 * dh4.c().getDisplayMetrics().density);
                layoutParams.topMargin = a24.X(3 * dh4.c().getDisplayMetrics().density);
                az1Var.setLayoutParams(layoutParams);
                az1Var.setOutlineProvider(new eu3(dh4.c().getDisplayMetrics().density * 16.0f));
                urd.B(new ml2(3, null, 1), az1Var);
                linearLayout2.addView(az1Var);
                break;
            default:
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) obj;
                k77[] k77VarArr4 = ProfileScreen.H0;
                feb febVar2 = new feb(profileScreen, i4);
                View fmVar2 = new fm(coordinatorLayout.getContext());
                fmVar2.setId(j8a.c1);
                fmVar2.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                fmVar2.setBackground(null);
                febVar2.invoke(fmVar2);
                coordinatorLayout.addView(fmVar2);
                NestedScrollView nestedScrollView = new NestedScrollView(coordinatorLayout.getContext(), null);
                nt3 nt3Var = new nt3(-1, -1);
                nt3Var.b(new AppBarLayout$ScrollingViewBehavior());
                nestedScrollView.setLayoutParams(nt3Var);
                feb febVar3 = new feb(profileScreen, i3);
                LinearLayout linearLayout3 = new LinearLayout(nestedScrollView.getContext());
                linearLayout3.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                linearLayout3.setOrientation(1);
                febVar3.invoke(linearLayout3);
                nestedScrollView.addView(linearLayout3);
                coordinatorLayout.addView(nestedScrollView);
                break;
        }
        return jueVar;
    }
}
