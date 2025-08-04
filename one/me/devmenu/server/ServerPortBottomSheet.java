package one.me.devmenu.server;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.a24;
import defpackage.cpb;
import defpackage.dh4;
import defpackage.f03;
import defpackage.f1b;
import defpackage.i03;
import defpackage.j9a;
import defpackage.k77;
import defpackage.khb;
import defpackage.km4;
import defpackage.m7c;
import defpackage.mda;
import defpackage.n0c;
import defpackage.nte;
import defpackage.re3;
import defpackage.s0a;
import defpackage.t97;
import defpackage.u0a;
import defpackage.v0a;
import defpackage.vfc;
import defpackage.wn6;
import defpackage.wq9;
import defpackage.xv5;
import defpackage.yq4;
import defpackage.z2;
import kotlin.Metadata;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.uikit.common.button.OneMeButton;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lone/me/devmenu/server/ServerPortBottomSheet;", "Lone/me/sdk/bottomsheet/BottomSheetWidget;", "<init>", "()V", "dev-menu_playGoogleRelease"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class ServerPortBottomSheet extends BottomSheetWidget {
    public static final /* synthetic */ k77[] F0 = {new khb(ServerPortBottomSheet.class, "customInput", "getCustomInput()Lone/me/sdk/uikit/common/views/OneMeTextInput;", 0), wn6.e(m7c.a, ServerPortBottomSheet.class, "customButton", "getCustomButton()Lone/me/sdk/uikit/common/button/OneMeButton;", 0)};
    public final t97 C0;
    public final n0c D0;
    public final n0c E0;

    public ServerPortBottomSheet() {
        super(null, 1, null);
        this.C0 = createViewModelLazy(f1b.class, new wq9(23, new vfc(9)));
        this.D0 = viewBinding(cpb.server_port_input);
        this.E0 = viewBinding(cpb.server_port_custom_btn);
    }

    @Override // one.me.sdk.bottomsheet.BottomSheetWidget
    public final View w0(LayoutInflater layoutInflater, FrameLayout frameLayout) {
        LinearLayout linearLayout = new LinearLayout(layoutInflater.getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(linearLayout.getContext());
        textView.setText("Порт сервера");
        nte.c.b(textView, yq4.b);
        textView.setTextColor(km4.y0.r(textView).getText().e);
        textView.setGravity(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        float f = 12;
        float f2 = 16;
        layoutParams.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f * dh4.c().getDisplayMetrics().density), a24.X(f2 * dh4.c().getDisplayMetrics().density));
        textView.setLayoutParams(layoutParams);
        linearLayout.addView(textView);
        mda mdaVar = new mda(linearLayout.getContext());
        mdaVar.setId(cpb.server_port_input);
        mdaVar.setText(((i03) ((f03) ((f1b) this.C0.getValue()).b.getValue())).C());
        mdaVar.setLayoutParams(new re3(-1, -2));
        mdaVar.setBackgroundColorAttr(Integer.valueOf(j9a.a));
        mdaVar.setHint("Введите кастомный порт");
        mdaVar.setInputType(2);
        EditText editText = mdaVar.a;
        z2 z2Var = new z2(11, this);
        editText.addTextChangedListener(z2Var);
        editText.addTextChangedListener(z2Var);
        linearLayout.addView(mdaVar);
        OneMeButton oneMeButton = new OneMeButton(linearLayout.getContext(), null);
        oneMeButton.setId(cpb.server_port_custom_btn);
        re3 re3Var = new re3(-1, -2);
        ((ViewGroup.MarginLayoutParams) re3Var).topMargin = a24.X(8 * dh4.c().getDisplayMetrics().density);
        oneMeButton.setLayoutParams(re3Var);
        oneMeButton.setAppearance(s0a.o);
        oneMeButton.setSize(v0a.c);
        oneMeButton.setMode(u0a.a);
        oneMeButton.setText("Установить");
        a24.Z(oneMeButton, 300L, new xv5(this, 28, oneMeButton));
        linearLayout.addView(oneMeButton);
        return linearLayout;
    }
}
