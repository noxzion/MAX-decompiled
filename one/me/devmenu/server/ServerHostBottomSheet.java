package one.me.devmenu.server;

import android.annotation.SuppressLint;
import android.transition.AutoTransition;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.a24;
import defpackage.a9a;
import defpackage.ck5;
import defpackage.cpb;
import defpackage.dh4;
import defpackage.ez3;
import defpackage.ff4;
import defpackage.grd;
import defpackage.j9a;
import defpackage.k77;
import defpackage.khb;
import defpackage.kk6;
import defpackage.km4;
import defpackage.m7c;
import defpackage.mda;
import defpackage.mr5;
import defpackage.n0c;
import defpackage.n7c;
import defpackage.nte;
import defpackage.ob7;
import defpackage.ozc;
import defpackage.pzc;
import defpackage.qzc;
import defpackage.re3;
import defpackage.s0a;
import defpackage.s8a;
import defpackage.t97;
import defpackage.u0a;
import defpackage.v0a;
import defpackage.v8a;
import defpackage.vfc;
import defpackage.wfc;
import defpackage.wn6;
import defpackage.wq9;
import defpackage.wx3;
import defpackage.x4a;
import defpackage.yq4;
import defpackage.z2;
import kotlin.Metadata;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.uikit.common.button.OneMeButton;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lone/me/devmenu/server/ServerHostBottomSheet;", "Lone/me/sdk/bottomsheet/BottomSheetWidget;", "<init>", "()V", "dev-menu_playGoogleRelease"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class ServerHostBottomSheet extends BottomSheetWidget {
    public static final /* synthetic */ k77[] K0;
    public final t97 C0;
    public final AutoTransition D0;
    public final mr5 E0;
    public final n0c F0;
    public final n0c G0;
    public final n0c H0;
    public final n0c I0;
    public final n0c J0;

    static {
        khb khbVar = new khb(ServerHostBottomSheet.class, "recyclerView", "getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;", 0);
        n7c n7cVar = m7c.a;
        K0 = new k77[]{khbVar, wn6.e(n7cVar, ServerHostBottomSheet.class, "loaderView", "getLoaderView()Lone/me/sdk/uikit/common/progressbar/OneMeProgressBar;", 0), wn6.f(ServerHostBottomSheet.class, "customContainer", "getCustomContainer()Landroid/widget/LinearLayout;", 0, n7cVar), wn6.f(ServerHostBottomSheet.class, "customInput", "getCustomInput()Lone/me/sdk/uikit/common/views/OneMeTextInput;", 0, n7cVar), wn6.f(ServerHostBottomSheet.class, "customButton", "getCustomButton()Lone/me/sdk/uikit/common/button/OneMeButton;", 0, n7cVar)};
    }

    public ServerHostBottomSheet() {
        super(null, 1, null);
        t97 t97VarCreateViewModelLazy = createViewModelLazy(kk6.class, new wq9(22, new vfc(8)));
        this.C0 = t97VarCreateViewModelLazy;
        this.D0 = new AutoTransition();
        this.E0 = new mr5(new ozc((kk6) t97VarCreateViewModelLazy.getValue()), ((x4a) ff4.a.getAccessor().c(x4a.class)).a(), 8);
        this.F0 = viewBinding(cpb.server_host_recycler);
        this.G0 = viewBinding(cpb.server_host_loader);
        this.H0 = viewBinding(cpb.server_host_container);
        this.I0 = viewBinding(cpb.server_host_input);
        this.J0 = viewBinding(cpb.server_host_custom_btn);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        t97 t97Var = this.C0;
        grd grdVar = ((kk6) t97Var.getValue()).w0;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(grdVar, getViewLifecycleOwner().R(), ob7Var), new pzc(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(((kk6) t97Var.getValue()).x0, getViewLifecycleOwner().R(), ob7Var), new qzc(null, this, view), 5), getViewLifecycleScope());
    }

    @Override // one.me.sdk.bottomsheet.BottomSheetWidget
    public final View w0(LayoutInflater layoutInflater, FrameLayout frameLayout) {
        LinearLayout linearLayout = new LinearLayout(layoutInflater.getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(linearLayout.getContext());
        textView.setText("Адрес сервера");
        nte.c.b(textView, yq4.b);
        textView.setTextColor(km4.y0.r(textView).getText().e);
        textView.setGravity(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        float f = 12;
        float f2 = 16;
        layoutParams.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f * dh4.c().getDisplayMetrics().density), a24.X(f2 * dh4.c().getDisplayMetrics().density));
        textView.setLayoutParams(layoutParams);
        linearLayout.addView(textView);
        RecyclerView recyclerView = new RecyclerView(linearLayout.getContext(), null);
        recyclerView.setId(cpb.server_host_recycler);
        recyclerView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        recyclerView.setAdapter(this.E0);
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        linearLayout.addView(recyclerView);
        a9a a9aVar = new a9a(linearLayout.getContext());
        a9aVar.setId(cpb.server_host_loader);
        linearLayout.setGravity(17);
        a9aVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        a9aVar.setAppearance(s8a.a);
        a9aVar.setSize(v8a.a);
        a9aVar.setVisibility(8);
        linearLayout.addView(a9aVar);
        LinearLayout linearLayout2 = new LinearLayout(linearLayout.getContext());
        linearLayout2.setId(cpb.server_host_container);
        linearLayout2.setOrientation(1);
        linearLayout2.setVisibility(8);
        mda mdaVar = new mda(linearLayout2.getContext());
        mdaVar.setId(cpb.server_host_input);
        mdaVar.setLayoutParams(new re3(-1, -2));
        mdaVar.setBackgroundColorAttr(Integer.valueOf(j9a.a));
        mdaVar.setHint("Введите кастомный адрес");
        EditText editText = mdaVar.a;
        z2 z2Var = new z2(10, this);
        editText.addTextChangedListener(z2Var);
        editText.addTextChangedListener(z2Var);
        linearLayout2.addView(mdaVar);
        OneMeButton oneMeButton = new OneMeButton(linearLayout2.getContext(), null);
        oneMeButton.setId(cpb.server_host_custom_btn);
        re3 re3Var = new re3(-1, -2);
        ((ViewGroup.MarginLayoutParams) re3Var).topMargin = a24.X(8 * dh4.c().getDisplayMetrics().density);
        oneMeButton.setLayoutParams(re3Var);
        oneMeButton.setAppearance(s0a.o);
        oneMeButton.setSize(v0a.c);
        oneMeButton.setMode(u0a.a);
        oneMeButton.setText("Установить");
        a24.Z(oneMeButton, 300L, new wfc(2, this));
        linearLayout2.addView(oneMeButton);
        linearLayout.addView(linearLayout2);
        return linearLayout;
    }
}
