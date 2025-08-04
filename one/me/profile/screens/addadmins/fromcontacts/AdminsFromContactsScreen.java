package one.me.profile.screens.addadmins.fromcontacts;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.bc;
import defpackage.c6;
import defpackage.cc;
import defpackage.ck5;
import defpackage.ek8;
import defpackage.ez3;
import defpackage.gp0;
import defpackage.hj2;
import defpackage.i6b;
import defpackage.inc;
import defpackage.j8a;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k77;
import defpackage.khb;
import defpackage.kme;
import defpackage.l;
import defpackage.lb;
import defpackage.lj8;
import defpackage.m7c;
import defpackage.mr5;
import defpackage.n0c;
import defpackage.n7c;
import defpackage.ob7;
import defpackage.rb;
import defpackage.rhc;
import defpackage.ryd;
import defpackage.s;
import defpackage.sb;
import defpackage.t97;
import defpackage.tb;
import defpackage.urd;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wx3;
import defpackage.x4a;
import defpackage.x54;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;
import one.me.sdk.uikit.common.views.EmptySearchView;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0005\u0010\u000b¨\u0006\f"}, d2 = {"Lone/me/profile/screens/addadmins/fromcontacts/AdminsFromContactsScreen;", "Lone/me/sdk/arch/Widget;", "Llb;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "Linc;", "scopeId", "", ApiProtocol.PARAM_CHAT_ID, "(Ljava/lang/String;JLx54;)V", "profile_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class AdminsFromContactsScreen extends Widget implements lb {
    public static final /* synthetic */ k77[] y0;
    public final n0c X;
    public kme Y;
    public ryd Z;
    public final jr a;
    public final t97 b;
    public final t97 c;
    public final n0c o;
    public final ExecutorService w0;
    public final mr5 x0;

    static {
        khb khbVar = new khb(AdminsFromContactsScreen.class, ApiProtocol.PARAM_CHAT_ID, "getChatId()J", 0);
        n7c n7cVar = m7c.a;
        y0 = new k77[]{khbVar, wn6.e(n7cVar, AdminsFromContactsScreen.class, "recyclerView", "getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;", 0), wn6.f(AdminsFromContactsScreen.class, "emptySearchView", "getEmptySearchView()Lone/me/sdk/uikit/common/views/EmptySearchView;", 0, n7cVar)};
    }

    public AdminsFromContactsScreen(String str, long j, x54 x54Var) {
        this(jjd.j(new wia("arg_scope_id", new inc(str)), new wia("profile:add_admins_from_contacts:chat_id", Long.valueOf(j))));
    }

    public final void l0(RecyclerView recyclerView) {
        ryd rydVar = new ryd(recyclerView, this.x0, new hj2(4, new l(6, this)));
        this.Z = rydVar;
        recyclerView.j(rydVar);
        urd.B(new rb(rydVar, null, 0), recyclerView);
    }

    public final RecyclerView m0() {
        return (RecyclerView) this.o.T0(this, y0[1]);
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        RecyclerView recyclerView = new RecyclerView(frameLayout.getContext(), null);
        recyclerView.setId(j8a.b);
        recyclerView.setItemAnimator(null);
        recyclerView.setAdapter(this.x0);
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setClipToPadding(false);
        this.Y = gp0.l(recyclerView);
        l0(recyclerView);
        frameLayout.addView(recyclerView);
        EmptySearchView emptySearchView = new EmptySearchView(frameLayout.getContext(), null);
        emptySearchView.setId(j8a.a);
        emptySearchView.setGravity(17);
        emptySearchView.setTitle(rhc.c0);
        emptySearchView.setDescription(rhc.b0);
        emptySearchView.setIsButtonVisible(false);
        frameLayout.addView(emptySearchView);
        return frameLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        kme kmeVar = this.Y;
        if (kmeVar != null) {
            kmeVar.B(m0());
        }
        this.Y = null;
        this.Z = null;
        super.onDestroyView(view);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        bc bcVar = ((cc) this.c.getValue()).w0;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(bcVar, getViewLifecycleOwner().R(), ob7Var), new sb(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(((lj8) this.b.getValue()).y0, getViewLifecycleOwner().R(), ob7Var), new tb(null, this), 5), getViewLifecycleScope());
    }

    public AdminsFromContactsScreen(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = new jr(Long.class, "profile:add_admins_from_contacts:chat_id");
        Object objE = ek8.E(bundle, "arg_scope_id", inc.class);
        if (objE != null) {
            this.b = m40getSharedViewModelcp94BC8(((inc) ((Parcelable) objE)).a, lj8.class, null);
            this.c = createViewModelLazy(cc.class, new s(4, new c6(4, this)));
            this.o = viewBinding(j8a.b);
            this.X = viewBinding(j8a.a);
            ExecutorService executorServiceA = ((x4a) i6b.a.getAccessor().c(x4a.class)).a();
            this.w0 = executorServiceA;
            this.x0 = new mr5(this, executorServiceA, 2);
            return;
        }
        throw new IllegalArgumentException(wn6.i("No value passed for key arg_scope_id of type ", inc.class.getSimpleName(), " in bundle").toString());
    }
}
