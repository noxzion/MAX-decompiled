package defpackage;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior;
import java.util.Map;
import one.me.login.neuroavatars.NeuroAvatarsScreen;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes2.dex */
public final /* synthetic */ class ui9 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NeuroAvatarsScreen b;

    public /* synthetic */ ui9(NeuroAvatarsScreen neuroAvatarsScreen, int i) {
        this.a = i;
        this.b = neuroAvatarsScreen;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        int i = 4;
        int i2 = 2;
        int i3 = 3;
        jue jueVar = jue.a;
        NeuroAvatarsScreen neuroAvatarsScreen = this.b;
        boolean z = 0;
        byte b = 0;
        byte b2 = 0;
        switch (this.a) {
            case 0:
                mi9 mi9VarJ = neuroAvatarsScreen.M0.J(((Integer) obj).intValue());
                String str = mi9VarJ != null ? (String) ((Map) neuroAvatarsScreen.q0().C0.getValue()).get(Integer.valueOf(mi9VarJ.c)) : null;
                if (str == null) {
                }
                break;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                mr5 mr5Var = neuroAvatarsScreen.M0;
                if (mr5Var.j() > 0) {
                    mi9 mi9VarJ2 = mr5Var.J(iIntValue);
                    z = (mi9VarJ2 == null || !mi9VarJ2.o) ? 0 : 1;
                }
                break;
            case 2:
                n23 n23Var = (n23) obj;
                k77[] k77VarArr = NeuroAvatarsScreen.Q0;
                ui9 ui9Var = new ui9(neuroAvatarsScreen, i3);
                Toolbar toolbar = new Toolbar(n23Var.getContext(), null);
                float f = 52;
                k23 k23Var = new k23(-1, a24.X(dh4.c().getDisplayMetrics().density * f));
                k23Var.a = 1;
                toolbar.setLayoutParams(k23Var);
                toolbar.setNavigationIcon((Drawable) null);
                toolbar.u(0, 0);
                ui9Var.invoke(toolbar);
                n23Var.addView(toolbar);
                ui9 ui9Var2 = new ui9(neuroAvatarsScreen, i);
                LinearLayout linearLayout = new LinearLayout(n23Var.getContext());
                linearLayout.setId(jpb.oneme_login_neuro_avatars_collapsible);
                k23 k23Var2 = new k23(-1, -2);
                k23Var2.a = 2;
                float f2 = 24;
                k23Var2.setMargins(0, me4.c(f, dh4.c().getDisplayMetrics().density, a24.X(dh4.c().getDisplayMetrics().density * f2)), 0, a24.X(f2 * dh4.c().getDisplayMetrics().density));
                linearLayout.setLayoutParams(k23Var2);
                linearLayout.setOrientation(1);
                ui9Var2.invoke(linearLayout);
                n23Var.addView(linearLayout);
                break;
            case 3:
                Toolbar toolbar2 = (Toolbar) obj;
                k77[] k77VarArr2 = NeuroAvatarsScreen.Q0;
                nea neaVar = new nea(toolbar2.getContext(), 6);
                neaVar.setId(jpb.oneme_login_neuro_avatars_toolbar);
                neaVar.setForm(fea.a);
                neaVar.setLeftActions(new vda(new ui9(neuroAvatarsScreen, 5)));
                neaVar.setTitle(neuroAvatarsScreen.q0().x0.a);
                neaVar.setTitleAlpha(0.0f);
                toolbar2.addView(neaVar);
                break;
            case 4:
                LinearLayout linearLayout2 = (LinearLayout) obj;
                k77[] k77VarArr3 = NeuroAvatarsScreen.Q0;
                TextView textView = new TextView(linearLayout2.getContext());
                textView.setId(jpb.oneme_login_neuro_avatars_title);
                nte.c.b(textView, yq4.b);
                textView.setText(neuroAvatarsScreen.q0().x0.a);
                textView.setGravity(1);
                k23 k23Var3 = new k23(-1, -2);
                float f3 = 12;
                k23Var3.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f3), 0, a24.X(dh4.c().getDisplayMetrics().density * f3), 0);
                textView.setLayoutParams(k23Var3);
                urd.B(new y9(3, null, 19), textView);
                linearLayout2.addView(textView);
                TextView textView2 = new TextView(linearLayout2.getContext());
                textView2.setId(jpb.oneme_login_neuro_avatars_description);
                nte.l.b(textView2, yq4.b);
                textView2.setText(neuroAvatarsScreen.q0().x0.b);
                textView2.setGravity(1);
                k23 k23Var4 = new k23(-1, -2);
                k23Var4.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f3 * dh4.c().getDisplayMetrics().density), 0);
                textView2.setLayoutParams(k23Var4);
                urd.B(new y9(3, null, 18), textView2);
                linearLayout2.addView(textView2);
                break;
            case 5:
                k77[] k77VarArr4 = NeuroAvatarsScreen.Q0;
                neuroAvatarsScreen.getRouter().C();
                break;
            case 6:
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) obj;
                k77[] k77VarArr5 = NeuroAvatarsScreen.Q0;
                ui9 ui9Var3 = new ui9(neuroAvatarsScreen, 7);
                View fmVar = new fm(coordinatorLayout.getContext());
                fmVar.setId(jpb.oneme_login_neuro_avatars_appbar);
                fmVar.setLayoutParams(new nt3(-1, -2));
                fmVar.setElevation(0.0f);
                urd.B(new zi9(3, null, 0), fmVar);
                ui9Var3.invoke(fmVar);
                coordinatorLayout.addView(fmVar);
                RecyclerView recyclerView = new RecyclerView(coordinatorLayout.getContext(), null);
                recyclerView.setId(jpb.oneme_login_neuro_avatars_recycler_view);
                nt3 nt3Var = new nt3(-1, -1);
                nt3Var.b(new AppBarLayout$ScrollingViewBehavior());
                recyclerView.setLayoutParams(nt3Var);
                recyclerView.setClipToPadding(false);
                recyclerView.setItemAnimator(null);
                recyclerView.setOverScrollMode(2);
                recyclerView.getContext();
                recyclerView.setLayoutManager(new GridLayoutManager(4));
                mr5 mr5Var2 = neuroAvatarsScreen.M0;
                recyclerView.setAdapter(mr5Var2);
                recyclerView.m(neuroAvatarsScreen.N0);
                l6c hk3Var = new hk3(recyclerView, mr5Var2, new ui9(neuroAvatarsScreen, b == true ? 1 : 0));
                l6c es5Var = new es5(new ui9(neuroAvatarsScreen, i), recyclerView.getContext());
                recyclerView.j(hk3Var);
                recyclerView.j(es5Var);
                recyclerView.j(new vi2(a24.X(16 * dh4.c().getDisplayMetrics().density), a24.X(12 * dh4.c().getDisplayMetrics().density), 4));
                recyclerView.addOnLayoutChangeListener(new zm1(recyclerView, i, neuroAvatarsScreen));
                coordinatorLayout.addView(recyclerView);
                ui9 ui9Var4 = new ui9(neuroAvatarsScreen, 8);
                View frameLayout = new FrameLayout(coordinatorLayout.getContext());
                frameLayout.setId(jpb.oneme_login_neuro_avatars_button_background);
                nt3 nt3Var2 = new nt3(-1, -2);
                nt3Var2.c = 80;
                frameLayout.setLayoutParams(nt3Var2);
                frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, km4.y0.r(frameLayout).d().d.a));
                ek8.g(frameLayout, new sy6(0, new up0(3, 1, false), 1), null);
                ui9Var4.invoke(frameLayout);
                urd.B(new ql2(3, null, 3), frameLayout);
                coordinatorLayout.addView(frameLayout);
                break;
            case 7:
                fm fmVar2 = (fm) obj;
                k77[] k77VarArr6 = NeuroAvatarsScreen.Q0;
                ui9 ui9Var5 = new ui9(neuroAvatarsScreen, i2);
                n23 n23Var2 = new n23(fmVar2.getContext());
                dm dmVar = new dm(-1, -2);
                dmVar.a = 19;
                n23Var2.setLayoutParams(dmVar);
                n23Var2.setTitleEnabled(false);
                ui9Var5.invoke(n23Var2);
                fmVar2.addView(n23Var2);
                mz9 mz9Var = new mz9(fmVar2.getContext());
                mz9Var.setId(jpb.oneme_login_neuro_avatars_avatar);
                float f4 = 96;
                mz9Var.setLayoutParams(new dm(a24.X(dh4.c().getDisplayMetrics().density * f4), a24.X(f4 * dh4.c().getDisplayMetrics().density)));
                fmVar2.setGravity(1);
                mz9Var.setCloseBadgeClickListener(new vi9(neuroAvatarsScreen, b2 == true ? 1 : 0));
                mz9Var.setOnImageLoadedListener(new vi9(neuroAvatarsScreen, i));
                mz9.h(mz9Var, (Drawable) neuroAvatarsScreen.P0.getValue(), null, 30);
                mz9Var.setAvatarShape(dz9.a);
                fmVar2.addView(mz9Var);
                lj9 lj9Var = new lj9(fmVar2.getContext(), null, 0);
                float f5 = 8;
                lj9Var.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f5), 0, a24.X(f5 * dh4.c().getDisplayMetrics().density), 0);
                lj9Var.setId(jpb.oneme_login_neuro_avatars_tabs_shimmer);
                lj9Var.setElevation(0.0f);
                dm dmVar2 = new dm(-1, -2);
                float f6 = 32;
                ((LinearLayout.LayoutParams) dmVar2).topMargin = a24.X(dh4.c().getDisplayMetrics().density * f6);
                lj9Var.setLayoutParams(dmVar2);
                lj9Var.setVisibility(8);
                lj9Var.setTabs(3);
                lj9Var.setOverScrollMode(2);
                fmVar2.addView(lj9Var);
                hda hdaVar = new hda(fmVar2.getContext(), null);
                hdaVar.setId(jpb.oneme_login_neuro_avatars_tabs);
                hdaVar.setTabMode(0);
                hdaVar.setElevation(0.0f);
                dm dmVar3 = new dm(-1, -2);
                ((LinearLayout.LayoutParams) dmVar3).topMargin = a24.X(f6 * dh4.c().getDisplayMetrics().density);
                hdaVar.setLayoutParams(dmVar3);
                hdaVar.setOverScrollMode(2);
                fmVar2.addView(hdaVar);
                break;
            default:
                FrameLayout frameLayout2 = (FrameLayout) obj;
                k77[] k77VarArr7 = NeuroAvatarsScreen.Q0;
                OneMeButton oneMeButton = new OneMeButton(frameLayout2.getContext(), null);
                oneMeButton.setId(jpb.oneme_login_neuro_avatars_continue_btn);
                oneMeButton.setMode(u0a.a);
                oneMeButton.setSize(v0a.c);
                oneMeButton.setAppearance(s0a.o);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                float f7 = 12;
                layoutParams.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f7), 0, a24.X(f7 * dh4.c().getDisplayMetrics().density), a24.X(16 * dh4.c().getDisplayMetrics().density));
                layoutParams.gravity = 48;
                oneMeButton.setLayoutParams(layoutParams);
                oneMeButton.setText(neuroAvatarsScreen.q0().x0.c);
                frameLayout2.addView(oneMeButton);
                break;
        }
        return jueVar;
    }
}
