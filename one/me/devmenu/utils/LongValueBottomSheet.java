package one.me.devmenu.utils;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.a24;
import defpackage.dh4;
import defpackage.dpb;
import defpackage.j9a;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k77;
import defpackage.khb;
import defpackage.km4;
import defpackage.m7c;
import defpackage.mda;
import defpackage.n0c;
import defpackage.n7c;
import defpackage.nte;
import defpackage.s0a;
import defpackage.s59;
import defpackage.u0a;
import defpackage.v0a;
import defpackage.wia;
import defpackage.wn6;
import defpackage.x54;
import defpackage.xv5;
import defpackage.yq4;
import defpackage.z2;
import kotlin.Metadata;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.uikit.common.button.OneMeButton;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B)\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u0004\u0010\f¨\u0006\u000e"}, d2 = {"Lone/me/devmenu/utils/LongValueBottomSheet;", "Lone/me/sdk/bottomsheet/BottomSheetWidget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", "initialValue", "buttonId", "", "", "descriptions", "(JJ[Ljava/lang/String;)V", "vq7", "dev-menu_playGoogleRelease"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class LongValueBottomSheet extends BottomSheetWidget {
    public static final /* synthetic */ k77[] H0;
    public final jr C0;
    public final jr D0;
    public final jr E0;
    public final n0c F0;
    public final n0c G0;

    static {
        khb khbVar = new khb(LongValueBottomSheet.class, "initialValue", "getInitialValue()J", 0);
        n7c n7cVar = m7c.a;
        H0 = new k77[]{khbVar, wn6.e(n7cVar, LongValueBottomSheet.class, "buttonId", "getButtonId()J", 0), wn6.f(LongValueBottomSheet.class, "descriptions", "getDescriptions()[Ljava/lang/String;", 0, n7cVar), wn6.f(LongValueBottomSheet.class, "customInput", "getCustomInput()Lone/me/sdk/uikit/common/views/OneMeTextInput;", 0, n7cVar), wn6.f(LongValueBottomSheet.class, "customButton", "getCustomButton()Lone/me/sdk/uikit/common/button/OneMeButton;", 0, n7cVar)};
    }

    public LongValueBottomSheet(Bundle bundle) {
        super(bundle);
        this.C0 = new jr(Long.class, "arg:value");
        this.D0 = new jr(Long.class, "arg:button_id");
        this.E0 = new jr(String[].class, "arg:descriptions");
        this.F0 = viewBinding(dpb.long_bottom_sheet_input);
        this.G0 = viewBinding(dpb.long_bottom_sheet_button);
    }

    @Override // one.me.sdk.bottomsheet.BottomSheetWidget
    public final View w0(LayoutInflater layoutInflater, FrameLayout frameLayout) {
        LinearLayout linearLayout = new LinearLayout(layoutInflater.getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(linearLayout.getContext());
        textView.setText("Значение рубильника");
        nte.c.b(textView, yq4.b);
        s59 s59Var = km4.y0;
        textView.setTextColor(s59Var.r(textView).getText().e);
        textView.setGravity(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        float f = 12;
        float f2 = 16;
        layoutParams.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f2 * dh4.c().getDisplayMetrics().density));
        textView.setLayoutParams(layoutParams);
        linearLayout.addView(textView);
        mda mdaVar = new mda(linearLayout.getContext());
        mdaVar.setId(dpb.long_bottom_sheet_input);
        k77[] k77VarArr = H0;
        k77 k77Var = k77VarArr[0];
        mdaVar.setText(String.valueOf(((Number) this.C0.a(this)).longValue()));
        mdaVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        mdaVar.setBackgroundColorAttr(Integer.valueOf(j9a.a));
        mdaVar.setHint("Введите кастомное значение");
        mdaVar.setInputType(2);
        EditText editText = mdaVar.a;
        z2 z2Var = new z2(3, this);
        editText.addTextChangedListener(z2Var);
        editText.addTextChangedListener(z2Var);
        linearLayout.addView(mdaVar);
        k77 k77Var2 = k77VarArr[2];
        for (String str : (String[]) this.E0.a(this)) {
            TextView textView2 = new TextView(linearLayout.getContext());
            textView2.setText(str);
            nte.l.b(textView2, yq4.b);
            textView2.setTextColor(s59Var.r(textView2).getText().e);
            textView2.setGravity(8388611);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            float f3 = 8;
            layoutParams2.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f3 * dh4.c().getDisplayMetrics().density));
            textView2.setLayoutParams(layoutParams2);
            linearLayout.addView(textView2);
        }
        OneMeButton oneMeButton = new OneMeButton(linearLayout.getContext(), null);
        oneMeButton.setId(dpb.long_bottom_sheet_button);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = a24.X(8 * dh4.c().getDisplayMetrics().density);
        oneMeButton.setLayoutParams(layoutParams3);
        oneMeButton.setAppearance(s0a.o);
        oneMeButton.setSize(v0a.c);
        oneMeButton.setMode(u0a.a);
        oneMeButton.setText("Установить");
        a24.Z(oneMeButton, 300L, new xv5(this, 7, oneMeButton));
        linearLayout.addView(oneMeButton);
        return linearLayout;
    }

    public /* synthetic */ LongValueBottomSheet(long j, long j2, String[] strArr, int i, x54 x54Var) {
        this(j, j2, (i & 4) != 0 ? new String[0] : strArr);
    }

    public LongValueBottomSheet(long j, long j2, String[] strArr) {
        this(jjd.j(new wia("arg:value", Long.valueOf(j)), new wia("arg:button_id", Long.valueOf(j2)), new wia("arg:descriptions", strArr)));
    }
}
