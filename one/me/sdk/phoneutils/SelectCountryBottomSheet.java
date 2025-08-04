package one.me.sdk.phoneutils;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.a24;
import defpackage.dh4;
import defpackage.hwf;
import defpackage.jg7;
import defpackage.jv3;
import defpackage.km4;
import defpackage.lg7;
import defpackage.nte;
import defpackage.rhc;
import defpackage.u3a;
import defpackage.v3a;
import defpackage.xv5;
import defpackage.yq4;
import java.util.ListIterator;
import kotlin.Metadata;
import one.me.sdk.bottomsheet.BottomSheetWidget;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lone/me/sdk/phoneutils/SelectCountryBottomSheet;", "Lone/me/sdk/bottomsheet/BottomSheetWidget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "phone-utils_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class SelectCountryBottomSheet extends BottomSheetWidget {
    public static final /* synthetic */ int C0 = 0;

    public SelectCountryBottomSheet(Bundle bundle) {
        super(bundle);
    }

    @Override // one.me.sdk.bottomsheet.BottomSheetWidget
    public final View w0(LayoutInflater layoutInflater, FrameLayout frameLayout) {
        LinearLayout linearLayout = new LinearLayout(layoutInflater.getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(linearLayout.getContext());
        textView.setId(View.generateViewId());
        textView.setText(rhc.a0);
        nte.c.b(textView, yq4.b);
        textView.setTextColor(km4.y0.r(textView).getText().e);
        textView.setGravity(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        float f = 12;
        float f2 = 16;
        layoutParams.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f * dh4.c().getDisplayMetrics().density), a24.X(f2 * dh4.c().getDisplayMetrics().density));
        textView.setLayoutParams(layoutParams);
        linearLayout.addView(textView);
        boolean z = getArgs().getBoolean("is_narnia_available");
        v3a v3aVar = u3a.a;
        lg7 lg7VarC = hwf.c();
        lg7VarC.add(u3a.b);
        lg7VarC.add(u3a.a);
        if (z) {
            lg7VarC.add((v3a) u3a.c.getValue());
        }
        ListIterator listIterator = hwf.a(lg7VarC).listIterator(0);
        while (true) {
            jg7 jg7Var = (jg7) listIterator;
            if (!jg7Var.hasNext()) {
                return linearLayout;
            }
            v3a v3aVar2 = (v3a) jg7Var.next();
            jv3 jv3Var = new jv3(linearLayout.getContext());
            jv3Var.setCountryInfo(v3aVar2);
            a24.Z(jv3Var, 300L, new xv5(this, 26, v3aVar2));
            linearLayout.addView(jv3Var);
        }
    }
}
