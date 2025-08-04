package one.me.devmenu.logsviewer;

import android.annotation.SuppressLint;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import defpackage.a24;
import defpackage.c3;
import defpackage.dh4;
import defpackage.ez3;
import defpackage.gz3;
import defpackage.ib7;
import defpackage.js5;
import defpackage.k77;
import defpackage.khb;
import defpackage.km4;
import defpackage.kq7;
import defpackage.li7;
import defpackage.m7c;
import defpackage.nea;
import defpackage.nl0;
import defpackage.nte;
import defpackage.s59;
import defpackage.sy6;
import defpackage.t61;
import defpackage.t97;
import defpackage.v11;
import defpackage.xj6;
import defpackage.yq4;
import defpackage.z2;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lone/me/devmenu/logsviewer/LogsViewerScreen;", "Lone/me/sdk/arch/Widget;", "<init>", "()V", "li7", "tp7", "logsviewer_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class LogsViewerScreen extends Widget {
    public static final /* synthetic */ k77[] Y;
    public static final int Z;
    public final li7 X;
    public final sy6 a;
    public final nl0 b;
    public final t97 c;
    public final li7 o;

    static {
        khb khbVar = new khb(LogsViewerScreen.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0);
        m7c.a.getClass();
        Y = new k77[]{khbVar};
        Z = View.generateViewId();
    }

    public LogsViewerScreen() {
        super(null, 0, 3, null);
        this.a = sy6.d;
        this.b = binding(new gz3(27, this));
        this.c = createViewModelLazy(kq7.class, new js5(12, new ib7(11)));
        this.o = new li7(l0().Y);
        this.X = new li7(l0().w0);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getA() {
        return this.a;
    }

    public final kq7 l0() {
        return (kq7) this.c.getValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LinearLayout linearLayout = new LinearLayout(layoutInflater.getContext());
        linearLayout.setOrientation(1);
        k77 k77Var = Y[0];
        linearLayout.addView((nea) this.b.getValue(), new FrameLayout.LayoutParams(-1, -2));
        EditText editText = new EditText(linearLayout.getContext());
        editText.setSingleLine(true);
        nte.k.b(editText, yq4.b);
        s59 s59Var = km4.y0;
        editText.setTextColor(s59Var.r(editText).getText().e);
        editText.addTextChangedListener(new z2(2, this));
        linearLayout.addView(editText, new LinearLayout.LayoutParams(-1, -2));
        View view = new View(linearLayout.getContext());
        view.setBackgroundColor(s59Var.r(view).h().j);
        linearLayout.addView(view, new LinearLayout.LayoutParams(-1, a24.W(dh4.c().getDisplayMetrics().density * 0.5d)));
        EndlessRecyclerView2 endlessRecyclerView2 = new EndlessRecyclerView2(linearLayout.getContext(), null, 6);
        endlessRecyclerView2.getContext();
        endlessRecyclerView2.setLayoutManager(new LinearLayoutManager(1, false));
        endlessRecyclerView2.setAdapter(this.o);
        endlessRecyclerView2.setThreshold(10);
        endlessRecyclerView2.j(new xj6(new ColorDrawable(-16777216)));
        endlessRecyclerView2.setPager(new t61(this, 3));
        ez3.N(new v11(l0().Y, l0().w0, new c3(endlessRecyclerView2, this, null, 15), 4), getViewLifecycleScope());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        layoutParams.gravity = 112;
        linearLayout.addView(endlessRecyclerView2, layoutParams);
        return linearLayout;
    }
}
