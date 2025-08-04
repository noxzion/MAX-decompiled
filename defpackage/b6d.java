package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import one.me.settings.SettingsAvatarBottomSheet;

/* loaded from: classes2.dex */
public final class b6d extends LinearLayout implements mhe {
    public final AppCompatTextView a;
    public final AppCompatTextView b;
    public final LinkedHashMap c;

    public b6d(SettingsAvatarBottomSheet settingsAvatarBottomSheet, CharSequence charSequence, CharSequence charSequence2, ArrayList arrayList, Context context) {
        AppCompatTextView appCompatTextView;
        super(context);
        k77[] k77VarArr = SettingsAvatarBottomSheet.G0;
        settingsAvatarBottomSheet.getClass();
        AppCompatTextView appCompatTextView2 = new AppCompatTextView(getContext(), null);
        nte.c.b(appCompatTextView2, yq4.b);
        appCompatTextView2.setText(charSequence);
        appCompatTextView2.setGravity(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        k77 k77Var = SettingsAvatarBottomSheet.G0[1];
        layoutParams.bottomMargin = a24.X((((mge) settingsAvatarBottomSheet.D0.a(settingsAvatarBottomSheet)) == null ? 16 : 12) * dh4.c().getDisplayMetrics().density);
        addView(appCompatTextView2, layoutParams);
        this.a = appCompatTextView2;
        if (charSequence2 != null) {
            appCompatTextView = new AppCompatTextView(getContext(), null);
            nte.m.b(appCompatTextView, yq4.b);
            appCompatTextView.setText(charSequence2);
            appCompatTextView.setGravity(17);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.gravity = 17;
            layoutParams2.bottomMargin = a24.X(16 * dh4.c().getDisplayMetrics().density);
            addView(appCompatTextView, layoutParams2);
        } else {
            appCompatTextView = null;
        }
        this.b = appCompatTextView;
        int iS = ju7.S(q23.H(arrayList, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iS >= 16 ? iS : 16);
        for (Object obj : arrayList) {
            a6d a6dVar = (a6d) obj;
            int i = a6dVar.a;
            CharSequence charSequenceA = a6dVar.b.a(getContext());
            AppCompatTextView appCompatTextView3 = new AppCompatTextView(getContext(), null);
            nte.A.b(appCompatTextView3, yq4.b);
            appCompatTextView3.setText(charSequenceA);
            appCompatTextView3.setGravity(17);
            a24.Z(appCompatTextView3, 300L, new wfc(settingsAvatarBottomSheet, i));
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams3.gravity = 17;
            float f = 15;
            layoutParams3.topMargin = a24.X(dh4.c().getDisplayMetrics().density * f);
            layoutParams3.bottomMargin = a24.X(f * dh4.c().getDisplayMetrics().density);
            addView(appCompatTextView3, layoutParams3);
            linkedHashMap.put(appCompatTextView3, obj);
        }
        this.c = linkedHashMap;
        setOrientation(1);
        setGravity(17);
        onThemeChanged(km4.y0.r(this));
    }

    public final Map<TextView, a6d> getButtonViews() {
        return this.c;
    }

    public final TextView getDescriptionView() {
        return this.b;
    }

    public final TextView getTitleView() {
        return this.a;
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        int i;
        this.a.setTextColor(pdaVar.getText().e);
        AppCompatTextView appCompatTextView = this.b;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(pdaVar.getText().f);
        }
        for (Map.Entry entry : this.c.entrySet()) {
            TextView textView = (TextView) entry.getKey();
            int iT = hr1.t(((a6d) entry.getValue()).c);
            if (iT == 0) {
                i = -16745729;
            } else {
                if (iT != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                i = pdaVar.getText().g;
            }
            textView.setTextColor(i);
        }
    }
}
