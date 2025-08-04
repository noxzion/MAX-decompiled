package one.me.calls.ui.ui.call.panels;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.a01;
import defpackage.bh1;
import defpackage.ck5;
import defpackage.ct0;
import defpackage.ez3;
import defpackage.hw4;
import defpackage.i41;
import defpackage.inc;
import defpackage.iq;
import defpackage.jjd;
import defpackage.ju3;
import defpackage.ks3;
import defpackage.ms3;
import defpackage.n3a;
import defpackage.ni4;
import defpackage.ob7;
import defpackage.pae;
import defpackage.r15;
import defpackage.r41;
import defpackage.s;
import defpackage.s41;
import defpackage.t41;
import defpackage.t97;
import defpackage.u41;
import defpackage.uob;
import defpackage.v41;
import defpackage.wia;
import defpackage.wx3;
import defpackage.x54;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\n\u000bB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\t¨\u0006\f"}, d2 = {"Lone/me/calls/ui/ui/call/panels/CallEventsWidget;", "Lone/me/sdk/arch/Widget;", "Lms3;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "Linc;", "scopeId", "(Ljava/lang/String;Lx54;)V", "kg1", "u41", "calls-ui_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class CallEventsWidget extends Widget implements ms3 {
    public static final /* synthetic */ int X = 0;
    public final i41 a;
    public final t97 b;
    public final ArrayList c;
    public final u41 o;

    public CallEventsWidget(String str, x54 x54Var) {
        this(jjd.j(new wia(Widget.ARG_SCOPE_ID, new inc(str))));
    }

    @Override // defpackage.ms3
    public final List H(ks3 ks3Var, ks3 ks3Var2) {
        View view = getView();
        return view != null ? Collections.singletonList(ct0.r(view, ks3Var2.d)) : hw4.a;
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RecyclerView recyclerView = new RecyclerView(getContext(), null);
        recyclerView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        recyclerView.setId(uob.call_events_recyclerview);
        recyclerView.setAdapter(this.a);
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(1, true));
        recyclerView.j(new iq(1));
        u41 u41Var = this.o;
        u41Var.a = recyclerView;
        recyclerView.setItemAnimator(new t41(u41Var));
        recyclerView.addOnLayoutChangeListener(new s41(0, this));
        return recyclerView;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        super.onDestroyView(view);
        this.c.clear();
        this.o.a = null;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        ez3.N(new ck5(wx3.e(((r41) this.b.getValue()).X, getViewLifecycleOwner().R(), ob7.o), new v41(null, this), 5), getViewLifecycleScope());
    }

    public CallEventsWidget(Bundle bundle) {
        Executor executorN;
        super(bundle, 0, 2, null);
        ju3 ju3VarA = ((n3a) ((pae) bh1.a.getAccessor().c(pae.class))).a();
        r15 r15Var = ju3VarA instanceof r15 ? (r15) ju3VarA : null;
        this.a = new i41((r15Var == null || (executorN = r15Var.n()) == null) ? new ni4(ju3VarA) : executorN, 0);
        this.b = createViewModelLazy(r41.class, new s(8, new a01(8)));
        this.c = new ArrayList();
        this.o = new u41();
    }
}
