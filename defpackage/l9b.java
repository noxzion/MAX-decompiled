package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior;
import one.me.profileedit.ProfileEditScreen;

/* loaded from: classes2.dex */
public final /* synthetic */ class l9b implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ProfileEditScreen b;

    public /* synthetic */ l9b(ProfileEditScreen profileEditScreen, int i) {
        this.a = i;
        this.b = profileEditScreen;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        int i = 19;
        int i2 = 2;
        int i3 = 0;
        jue jueVar = jue.a;
        ProfileEditScreen profileEditScreen = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = ProfileEditScreen.C0;
                ex9 onBackPressedDispatcher = profileEditScreen.getOnBackPressedDispatcher();
                if (onBackPressedDispatcher != null) {
                    onBackPressedDispatcher.d();
                    break;
                }
                break;
            case 1:
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) obj;
                k77[] k77VarArr2 = ProfileEditScreen.C0;
                fm fmVar = new fm(coordinatorLayout.getContext());
                fmVar.setId(f8a.U);
                fmVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                fmVar.setBackground(null);
                fmVar.setLiftOnScroll(true);
                fmVar.setStateListAnimator(null);
                k77[] k77VarArr3 = ProfileEditScreen.C0;
                l9b l9bVar = new l9b(profileEditScreen, i2);
                n23 n23Var = new n23(fmVar.getContext());
                n23Var.setId(View.generateViewId());
                dm dmVar = new dm(-1, -2);
                dmVar.a = 19;
                n23Var.setLayoutParams(dmVar);
                n23Var.setTitleEnabled(false);
                l9bVar.invoke(n23Var);
                fmVar.addView(n23Var);
                coordinatorLayout.addView(fmVar);
                RecyclerView recyclerView = new RecyclerView(coordinatorLayout.getContext(), null);
                recyclerView.setId(f8a.r0);
                nt3 nt3Var = new nt3(-1, -1);
                nt3Var.b(new AppBarLayout$ScrollingViewBehavior());
                recyclerView.setLayoutParams(nt3Var);
                recyclerView.getContext();
                recyclerView.setLayoutManager(new LinearLayoutManager());
                recyclerView.setClipToPadding(false);
                recyclerView.setClipChildren(false);
                recyclerView.setAdapter(profileEditScreen.X);
                recyclerView.setItemAnimator(null);
                int[] iArr = {2048, 128, 1, 2, 512, 131072};
                ub9 ub9Var = gz6.a;
                ub9 ub9Var2 = new ub9(6);
                for (int i4 = 0; i4 < 6; i4++) {
                    ub9Var2.g(iArr[i4]);
                }
                recyclerView.j(new qtc(km4.y0.r(recyclerView), new w48(profileEditScreen, i, ub9Var2), null, 12));
                recyclerView.j(new ku7(0));
                coordinatorLayout.addView(recyclerView);
                break;
            case 2:
                n23 n23Var2 = (n23) obj;
                k77[] k77VarArr4 = ProfileEditScreen.C0;
                l9b l9bVar2 = new l9b(profileEditScreen, 3);
                Toolbar toolbar = new Toolbar(n23Var2.getContext(), null);
                toolbar.setId(View.generateViewId());
                k23 k23Var = new k23(-1, -2);
                k23Var.a = 1;
                toolbar.setLayoutParams(k23Var);
                toolbar.setNavigationIcon((Drawable) null);
                toolbar.u(0, 0);
                l9bVar2.invoke(toolbar);
                n23Var2.addView(toolbar);
                l9b l9bVar3 = new l9b(profileEditScreen, 4);
                LinearLayout linearLayout = new LinearLayout(n23Var2.getContext());
                linearLayout.setId(f8a.b0);
                k23 k23Var2 = new k23(-1, -2);
                k23Var2.a = 2;
                ((FrameLayout.LayoutParams) k23Var2).bottomMargin = a24.X(16 * dh4.c().getDisplayMetrics().density);
                linearLayout.setLayoutParams(k23Var2);
                linearLayout.setOrientation(1);
                l9bVar3.invoke(linearLayout);
                n23Var2.addView(linearLayout);
                break;
            case 3:
                Toolbar toolbar2 = (Toolbar) obj;
                k77[] k77VarArr5 = ProfileEditScreen.C0;
                nea neaVar = new nea(toolbar2.getContext(), 6);
                neaVar.setId(f8a.q0);
                neaVar.setForm(fea.a);
                neaVar.setLeftActions(new vda(new l9b(profileEditScreen, i3)));
                neaVar.setRightActions(yda.a);
                toolbar2.addView(neaVar);
                break;
            case 4:
                LinearLayout linearLayout2 = (LinearLayout) obj;
                k77[] k77VarArr6 = ProfileEditScreen.C0;
                mz9 mz9Var = new mz9(linearLayout2.getContext());
                mz9Var.setId(f8a.V);
                float f = 96;
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                layoutParams.gravity = 1;
                layoutParams.topMargin = a24.X(6 * dh4.c().getDisplayMetrics().density);
                mz9Var.setLayoutParams(layoutParams);
                mz9Var.setAddBadgeVisibility(false);
                a24.Z(mz9Var, 300L, new m9b(profileEditScreen, i3));
                linearLayout2.addView(mz9Var);
                break;
            default:
                k77[] k77VarArr7 = ProfileEditScreen.C0;
                profileEditScreen.m0().u();
                break;
        }
        return jueVar;
    }
}
