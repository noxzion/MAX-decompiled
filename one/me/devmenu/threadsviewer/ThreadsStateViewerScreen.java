package one.me.devmenu.threadsviewer;

import android.annotation.SuppressLint;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.a24;
import defpackage.ck5;
import defpackage.dh4;
import defpackage.ez3;
import defpackage.k77;
import defpackage.khb;
import defpackage.m7c;
import defpackage.mie;
import defpackage.mr5;
import defpackage.nea;
import defpackage.nie;
import defpackage.nl0;
import defpackage.ob7;
import defpackage.opd;
import defpackage.pie;
import defpackage.q6e;
import defpackage.sy6;
import defpackage.t97;
import defpackage.wx3;
import defpackage.x4a;
import defpackage.xj6;
import defpackage.ypd;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lone/me/devmenu/threadsviewer/ThreadsStateViewerScreen;", "Lone/me/sdk/arch/Widget;", "<init>", "()V", "mr5", "rq3", "threads-viewer_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class ThreadsStateViewerScreen extends Widget {
    public static final /* synthetic */ k77[] X;
    public final sy6 a;
    public final nl0 b;
    public final t97 c;
    public final mr5 o;

    static {
        khb khbVar = new khb(ThreadsStateViewerScreen.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0);
        m7c.a.getClass();
        X = new k77[]{khbVar};
    }

    public ThreadsStateViewerScreen() {
        super(null, 0, 3, null);
        this.a = sy6.d;
        this.b = binding(new q6e(6, this));
        this.c = createViewModelLazy(mie.class, new ypd(8, new opd(21)));
        this.o = new mr5(this, ((x4a) nie.a.getAccessor().c(x4a.class)).a());
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getA() {
        return this.a;
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LinearLayout linearLayout = new LinearLayout(layoutInflater.getContext());
        linearLayout.setOrientation(1);
        k77 k77Var = X[0];
        linearLayout.addView((nea) this.b.getValue(), new FrameLayout.LayoutParams(-1, -2));
        RecyclerView recyclerView = new RecyclerView(linearLayout.getContext(), null);
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        float f = 12;
        recyclerView.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), recyclerView.getPaddingTop(), a24.X(f * dh4.c().getDisplayMetrics().density), recyclerView.getPaddingBottom());
        recyclerView.setAdapter(this.o);
        recyclerView.j(new xj6(new ColorDrawable(-16777216)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 112;
        linearLayout.addView(recyclerView, layoutParams);
        return linearLayout;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        ez3.N(new ck5(wx3.e(((mie) this.c.getValue()).b, getViewLifecycleOwner().R(), ob7.o), new pie(null, this), 5), getViewLifecycleScope());
    }
}
