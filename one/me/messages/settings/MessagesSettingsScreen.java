package one.me.messages.settings;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.be8;
import defpackage.ck5;
import defpackage.e98;
import defpackage.ez3;
import defpackage.fea;
import defpackage.g7d;
import defpackage.hp0;
import defpackage.i29;
import defpackage.i7a;
import defpackage.ib7;
import defpackage.ix0;
import defpackage.j7a;
import defpackage.jj7;
import defpackage.js5;
import defpackage.k77;
import defpackage.khb;
import defpackage.km4;
import defpackage.m29;
import defpackage.m7c;
import defpackage.mb1;
import defpackage.n0c;
import defpackage.n29;
import defpackage.nea;
import defpackage.o;
import defpackage.o29;
import defpackage.ob7;
import defpackage.qtc;
import defpackage.rnc;
import defpackage.s16;
import defpackage.sy6;
import defpackage.t97;
import defpackage.urd;
import defpackage.vda;
import defpackage.wx3;
import defpackage.x4a;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lone/me/messages/settings/MessagesSettingsScreen;", "Lone/me/sdk/arch/Widget;", "<init>", "()V", "message-settings_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class MessagesSettingsScreen extends Widget {
    public static final /* synthetic */ k77[] Y;
    public final g7d X;
    public final jj7 a;
    public final sy6 b;
    public final t97 c;
    public final n0c o;

    static {
        khb khbVar = new khb(MessagesSettingsScreen.class, "recycler", "getRecycler()Landroidx/recyclerview/widget/RecyclerView;", 0);
        m7c.a.getClass();
        Y = new k77[]{khbVar};
    }

    public MessagesSettingsScreen() {
        super(null, 0, 3, null);
        this.a = new jj7(new ib7(29), (s16) null, 6);
        this.b = sy6.d;
        t97 t97VarCreateViewModelLazy = createViewModelLazy(o29.class, new js5(28, new m29(0)));
        this.c = t97VarCreateViewModelLazy;
        this.o = viewBinding(i7a.a);
        g7d g7dVar = new g7d(new mb1(17, this), ((x4a) i29.a.getAccessor().c(x4a.class)).a());
        this.X = g7dVar;
        ez3.N(new ck5(((o29) t97VarCreateViewModelLazy.getValue()).o, new hp0(2, g7dVar, g7d.class, "submitList", "submitList(Ljava/util/List;)V", 4, 21), 5), getLifecycleScope());
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getC() {
        return this.b;
    }

    @Override // one.me.sdk.arch.Widget
    public final rnc getScreenDelegate() {
        return this.a;
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = layoutInflater.getContext();
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        nea neaVar = new nea(linearLayout.getContext(), 6);
        neaVar.setId(i7a.b);
        neaVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        neaVar.setTitle(j7a.c);
        neaVar.setForm(fea.a);
        neaVar.setLeftActions(new vda(new e98(6, this)));
        linearLayout.addView(neaVar);
        RecyclerView recyclerView = new RecyclerView(linearLayout.getContext(), null);
        recyclerView.setId(i7a.a);
        recyclerView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setAdapter(this.X);
        recyclerView.j(new qtc(km4.y0.r(recyclerView), new be8(21), null, 12));
        recyclerView.j(new ix0(2));
        linearLayout.addView(recyclerView);
        urd.B(new o(3, null, 6), linearLayout);
        return linearLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        ((RecyclerView) this.o.T0(this, Y[0])).setAdapter(null);
        super.onDestroyView(view);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        ez3.N(new ck5(wx3.e(((o29) this.c.getValue()).X, getViewLifecycleOwner().R(), ob7.o), new n29(null, this), 5), getViewLifecycleScope());
    }
}
