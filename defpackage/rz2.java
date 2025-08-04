package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import one.me.chats.search.ChatsListSearchScreen;
import one.me.chats.search.views.ClearRecentSearchBottomSheet;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes.dex */
public final class rz2 extends LinearLayout implements mhe {
    public final AppCompatTextView a;
    public final OneMeButton b;
    public final OneMeButton c;

    public rz2(FrameLayout frameLayout, final ClearRecentSearchBottomSheet clearRecentSearchBottomSheet, Context context) {
        super(context);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null);
        appCompatTextView.setId(View.generateViewId());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = a24.X(16 * dh4.c().getDisplayMetrics().density);
        appCompatTextView.setLayoutParams(layoutParams);
        appCompatTextView.setGravity(17);
        appCompatTextView.setText(appCompatTextView.getContext().getString(h2a.w));
        nte.c.b(appCompatTextView, yq4.b);
        appCompatTextView.setTextColor(km4.y0.r(appCompatTextView).getText().e);
        this.a = appCompatTextView;
        OneMeButton oneMeButton = new OneMeButton(getContext(), null);
        oneMeButton.setId(View.generateViewId());
        oneMeButton.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        v0a v0aVar = v0a.c;
        oneMeButton.setSize(v0aVar);
        u0a u0aVar = u0a.o;
        oneMeButton.setMode(u0aVar);
        oneMeButton.setAppearance(s0a.b);
        oneMeButton.setText(h2a.v);
        final int i = 0;
        a24.Z(oneMeButton, 300L, new View.OnClickListener() { // from class: qz2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        ClearRecentSearchBottomSheet clearRecentSearchBottomSheet2 = clearRecentSearchBottomSheet;
                        clearRecentSearchBottomSheet2.r0(true);
                        Object targetController = clearRecentSearchBottomSheet2.getTargetController();
                        pz2 pz2Var = targetController instanceof pz2 ? (pz2) targetController : null;
                        if (pz2Var != null) {
                            bt2 bt2VarM0 = ((ChatsListSearchScreen) pz2Var).m0();
                            qod qodVar = bt2VarM0.S0;
                            if (qodVar == null || !qodVar.isActive()) {
                                bt2VarM0.S0 = xs7.E(bt2VarM0.a, bt2VarM0.P0, null, new ks2(bt2VarM0, null), 2);
                                break;
                            }
                        }
                        break;
                    default:
                        clearRecentSearchBottomSheet.r0(true);
                        break;
                }
            }
        });
        this.b = oneMeButton;
        OneMeButton oneMeButton2 = new OneMeButton(getContext(), null);
        oneMeButton2.setId(View.generateViewId());
        oneMeButton2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        oneMeButton2.setSize(v0aVar);
        oneMeButton2.setMode(u0aVar);
        oneMeButton2.setAppearance(s0a.o);
        oneMeButton2.setText(h2a.u);
        final int i2 = 1;
        a24.Z(oneMeButton2, 300L, new View.OnClickListener() { // from class: qz2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        ClearRecentSearchBottomSheet clearRecentSearchBottomSheet2 = clearRecentSearchBottomSheet;
                        clearRecentSearchBottomSheet2.r0(true);
                        Object targetController = clearRecentSearchBottomSheet2.getTargetController();
                        pz2 pz2Var = targetController instanceof pz2 ? (pz2) targetController : null;
                        if (pz2Var != null) {
                            bt2 bt2VarM0 = ((ChatsListSearchScreen) pz2Var).m0();
                            qod qodVar = bt2VarM0.S0;
                            if (qodVar == null || !qodVar.isActive()) {
                                bt2VarM0.S0 = xs7.E(bt2VarM0.a, bt2VarM0.P0, null, new ks2(bt2VarM0, null), 2);
                                break;
                            }
                        }
                        break;
                    default:
                        clearRecentSearchBottomSheet.r0(true);
                        break;
                }
            }
        });
        this.c = oneMeButton2;
        setOrientation(1);
        addView(appCompatTextView);
        addView(oneMeButton);
        addView(oneMeButton2);
        float f = 12;
        frameLayout.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(26 * dh4.c().getDisplayMetrics().density), a24.X(f * dh4.c().getDisplayMetrics().density), 0);
    }

    public final OneMeButton getCancel() {
        return this.c;
    }

    public final OneMeButton getConfirm() {
        return this.b;
    }

    public final AppCompatTextView getTitle() {
        return this.a;
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        this.a.setTextColor(pdaVar.getText().e);
        this.b.e();
        this.c.e();
    }
}
