package one.me.webview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import defpackage.al;
import defpackage.ap3;
import defpackage.c3d;
import defpackage.e3;
import defpackage.f03;
import defpackage.fea;
import defpackage.g37;
import defpackage.gw2;
import defpackage.hwf;
import defpackage.j85;
import defpackage.k77;
import defpackage.k85;
import defpackage.khb;
import defpackage.l85;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.n3a;
import defpackage.nea;
import defpackage.pae;
import defpackage.pb5;
import defpackage.rf4;
import defpackage.sea;
import defpackage.spf;
import defpackage.sy6;
import defpackage.t97;
import defpackage.vda;
import defpackage.xs7;
import defpackage.xzc;
import defpackage.yea;
import defpackage.zc4;
import defpackage.zea;
import defpackage.zy9;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lone/me/webview/FaqWebViewWidget;", "Lone/me/sdk/arch/Widget;", "<init>", "()V", "webview_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class FaqWebViewWidget extends Widget {
    public static final /* synthetic */ k77[] Z = {new khb(FaqWebViewWidget.class, "webView", "getWebView()Lone/me/sdk/uikit/common/views/OneMeWebView;", 0), c3d.g(m7c.a, FaqWebViewWidget.class, "urlJob", "getUrlJob()Lkotlinx/coroutines/Job;")};
    public final pb5 X;
    public final zc4 Y;
    public final n0c a;
    public final sy6 b;
    public final e3 c;
    public final t97 o;

    public FaqWebViewWidget() {
        super(null, 0, 3, null);
        this.a = viewBinding(yea.a);
        this.b = sy6.d;
        this.c = hwf.t();
        spf spfVar = spf.a;
        this.o = spfVar.getAccessor().d(al.class);
        this.X = new pb5(spfVar.getAccessor().d(rf4.class), spfVar.getAccessor().d(zy9.class), spfVar.getAccessor().d(ap3.class), spfVar.getAccessor().d(f03.class), spfVar.getAccessor().d(xzc.class), spfVar.getAccessor().d(Context.class));
        this.Y = xs7.d(getLifecycleScope(), ((n3a) ((pae) spfVar.getAccessor().c(pae.class))).a(), new j85(2, null), 2);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getB() {
        return this.b;
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LinearLayout linearLayout = new LinearLayout(layoutInflater.getContext());
        linearLayout.setOrientation(1);
        nea neaVar = new nea(linearLayout.getContext(), 6);
        neaVar.setTitle(zea.b);
        neaVar.setForm(fea.a);
        neaVar.setLeftActions(new vda(new gw2(10, this)));
        linearLayout.addView(neaVar);
        sea seaVar = new sea(linearLayout.getContext(), null, 0, 14);
        seaVar.setId(yea.a);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.weight = 1.0f;
        seaVar.setLayoutParams(layoutParams);
        seaVar.getSettings().setJavaScriptEnabled(true);
        seaVar.setWebViewClient(new k85(this));
        linearLayout.addView(seaVar);
        return linearLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        super.onDestroyView(view);
        k77[] k77VarArr = Z;
        k77 k77Var = k77VarArr[1];
        e3 e3Var = this.c;
        g37 g37Var = (g37) e3Var.T0(this, k77Var);
        if (g37Var != null) {
            g37Var.cancel(null);
        }
        e3Var.o1(this, k77VarArr[1], null);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        xs7.E(getViewLifecycleScope(), null, null, new l85(this, null), 3);
    }
}
