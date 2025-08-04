package one.me.chats.picker.members;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import defpackage.ck5;
import defpackage.dk8;
import defpackage.dua;
import defpackage.e98;
import defpackage.ek8;
import defpackage.eua;
import defpackage.ez3;
import defpackage.fra;
import defpackage.fua;
import defpackage.gra;
import defpackage.gua;
import defpackage.hj2;
import defpackage.hp0;
import defpackage.hw4;
import defpackage.ibe;
import defpackage.inc;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k77;
import defpackage.khb;
import defpackage.kua;
import defpackage.m7c;
import defpackage.n7c;
import defpackage.nl0;
import defpackage.ob7;
import defpackage.pk8;
import defpackage.rb;
import defpackage.ryd;
import defpackage.s16;
import defpackage.t0c;
import defpackage.t97;
import defpackage.tp2;
import defpackage.ucd;
import defpackage.urd;
import defpackage.w09;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wq9;
import defpackage.wra;
import defpackage.wx3;
import defpackage.x54;
import defpackage.xj6;
import defpackage.yta;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import one.me.chats.picker.members.PickerMembersListWidget;
import one.me.sdk.arch.Widget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0006\u0010\u000e¨\u0006\u000f"}, d2 = {"Lone/me/chats/picker/members/PickerMembersListWidget;", "Lone/me/sdk/arch/Widget;", "Lfra;", "", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "Linc;", "scopeId", "", ApiProtocol.PARAM_CHAT_ID, "", "decorsEnabled", "(Ljava/lang/String;JZLx54;)V", "chats-list_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class PickerMembersListWidget extends Widget implements fra {
    public static final /* synthetic */ k77[] B0;
    public ryd A0;
    public final ExecutorService X;
    public final gra Y;
    public final gra Z;
    public final jr a;
    public final jr b;
    public final t97 c;
    public final t97 o;
    public final nl0 w0;
    public final nl0 x0;
    public ibe y0;
    public xj6 z0;

    static {
        khb khbVar = new khb(PickerMembersListWidget.class, ApiProtocol.PARAM_CHAT_ID, "getChatId()J", 0);
        n7c n7cVar = m7c.a;
        B0 = new k77[]{khbVar, wn6.e(n7cVar, PickerMembersListWidget.class, "decorsEnabled", "getDecorsEnabled()Z", 0), wn6.f(PickerMembersListWidget.class, "recyclerView", "getRecyclerView()Lone/me/sdk/lists/widgets/EndlessRecyclerView2;", 0, n7cVar)};
    }

    public PickerMembersListWidget(String str, long j, boolean z, x54 x54Var) {
        this(jjd.j(new wia(Widget.ARG_SCOPE_ID, new inc(str)), new wia("chat_id", Long.valueOf(j)), new wia("decors_enabled", Boolean.valueOf(z))));
    }

    public final void l0(EndlessRecyclerView2 endlessRecyclerView2) {
        hj2 hj2Var = new hj2(4, new e98(17, this));
        ryd rydVar = new ryd(endlessRecyclerView2, this.Y, hj2Var);
        this.A0 = rydVar;
        endlessRecyclerView2.j(rydVar);
        xj6 xj6Var = new xj6(hj2Var);
        this.z0 = xj6Var;
        endlessRecyclerView2.j(xj6Var);
        urd.B(new rb(rydVar, null, 3), endlessRecyclerView2);
    }

    public final boolean m0() {
        k77 k77Var = B0[1];
        return ((Boolean) this.b.a(this)).booleanValue();
    }

    public final wra n0() {
        return (wra) this.c.getValue();
    }

    public final EndlessRecyclerView2 o0() {
        k77 k77Var = B0[2];
        return (EndlessRecyclerView2) this.x0.getValue();
    }

    @Override // defpackage.rr3
    public final void onContextAvailable(Context context) {
        super.onContextAvailable(context);
        ez3.N(new ck5(n0().y0, new hp0(2, (kua) this.o.getValue(), kua.class, "onSearch", "onSearch(Ljava/lang/String;)V", 4, 27), 5), getLifecycleScope());
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(layoutInflater.getContext());
        frameLayout.addView(o0());
        return frameLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        ibe ibeVar = this.y0;
        if (ibeVar != null) {
            ibeVar.B(o0());
        }
        this.y0 = null;
        this.z0 = null;
        this.A0 = null;
        super.onDestroyView(view);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        ez3.N(new ck5(wx3.e(((kua) this.o.getValue()).Y, getViewLifecycleOwner().R(), ob7.o), new eua(null, this, view), 5), getViewLifecycleScope());
        ez3.N(new ck5(n0().Z, new fua(this, null), 5), getViewLifecycleScope());
        ez3.N(new ck5(n0().y0, new gua(this, null), 5), getViewLifecycleScope());
    }

    @Override // defpackage.fra
    public final void z(long j, yta ytaVar) {
        n0().q(j, ytaVar);
    }

    public PickerMembersListWidget(Bundle bundle) {
        t0c t0cVarD0;
        super(bundle, 0, 2, null);
        this.a = new jr(Long.class, 0L, "chat_id");
        this.b = new jr(Boolean.class, Boolean.TRUE, "decors_enabled");
        Object objE = ek8.E(bundle, Widget.ARG_SCOPE_ID, inc.class);
        if (objE != null) {
            this.c = m40getSharedViewModelcp94BC8(((inc) ((Parcelable) objE)).a, wra.class, null);
            final int i = 0;
            t97 t97VarCreateViewModelLazy = createViewModelLazy(kua.class, new wq9(11, new s16(this) { // from class: cua
                public final /* synthetic */ PickerMembersListWidget b;

                {
                    this.b = this;
                }

                @Override // defpackage.s16
                public final Object invoke() {
                    int i2 = 29;
                    PickerMembersListWidget pickerMembersListWidget = this.b;
                    switch (i) {
                        case 0:
                            k77[] k77VarArr = PickerMembersListWidget.B0;
                            k77 k77Var = PickerMembersListWidget.B0[0];
                            long jLongValue = ((Number) pickerMembersListWidget.a.a(pickerMembersListWidget)).longValue();
                            tp2 tp2Var = tp2.a;
                            return new kua(jLongValue, (dk8) tp2Var.getAccessor().c(dk8.class), (dl8) tp2Var.getAccessor().c(dl8.class), tp2Var.getAccessor().d(bv2.class));
                        case 1:
                            k77[] k77VarArr2 = PickerMembersListWidget.B0;
                            p4a p4aVar = new p4a(pickerMembersListWidget.getContext(), null);
                            p4aVar.setIcon(phc.O0);
                            p4aVar.setTitle(new hge(rhc.d));
                            p4aVar.setSubtitle(new hge(rhc.c));
                            return p4aVar;
                        default:
                            k77[] k77VarArr3 = PickerMembersListWidget.B0;
                            EndlessRecyclerView2 endlessRecyclerView2 = new EndlessRecyclerView2(pickerMembersListWidget.getContext(), null, 6);
                            endlessRecyclerView2.setId(f2a.h0);
                            endlessRecyclerView2.setClipChildren(false);
                            endlessRecyclerView2.setClipToPadding(false);
                            endlessRecyclerView2.setClipToOutline(false);
                            endlessRecyclerView2.setHasFixedSize(true);
                            endlessRecyclerView2.getContext();
                            endlessRecyclerView2.setLayoutManager(new LinearLayoutManager(1, false));
                            endlessRecyclerView2.setAdapter(pickerMembersListWidget.Y);
                            endlessRecyclerView2.j(new tw2(new oy4(endlessRecyclerView2, 2), new ka(endlessRecyclerView2, 25, pickerMembersListWidget), new hd1(i2), new hd1(i2)));
                            endlessRecyclerView2.l(new u24(endlessRecyclerView2));
                            if (pickerMembersListWidget.m0()) {
                                pickerMembersListWidget.l0(endlessRecyclerView2);
                            }
                            pickerMembersListWidget.y0 = gp0.l(endlessRecyclerView2);
                            return endlessRecyclerView2;
                    }
                }
            }));
            this.o = t97VarCreateViewModelLazy;
            ExecutorService executorServiceA = tp2.a.c().a();
            this.X = executorServiceA;
            this.Y = new gra(this, executorServiceA, 0);
            this.Z = new gra(this, executorServiceA, 0);
            final int i2 = 1;
            this.w0 = binding(new s16(this) { // from class: cua
                public final /* synthetic */ PickerMembersListWidget b;

                {
                    this.b = this;
                }

                @Override // defpackage.s16
                public final Object invoke() {
                    int i22 = 29;
                    PickerMembersListWidget pickerMembersListWidget = this.b;
                    switch (i2) {
                        case 0:
                            k77[] k77VarArr = PickerMembersListWidget.B0;
                            k77 k77Var = PickerMembersListWidget.B0[0];
                            long jLongValue = ((Number) pickerMembersListWidget.a.a(pickerMembersListWidget)).longValue();
                            tp2 tp2Var = tp2.a;
                            return new kua(jLongValue, (dk8) tp2Var.getAccessor().c(dk8.class), (dl8) tp2Var.getAccessor().c(dl8.class), tp2Var.getAccessor().d(bv2.class));
                        case 1:
                            k77[] k77VarArr2 = PickerMembersListWidget.B0;
                            p4a p4aVar = new p4a(pickerMembersListWidget.getContext(), null);
                            p4aVar.setIcon(phc.O0);
                            p4aVar.setTitle(new hge(rhc.d));
                            p4aVar.setSubtitle(new hge(rhc.c));
                            return p4aVar;
                        default:
                            k77[] k77VarArr3 = PickerMembersListWidget.B0;
                            EndlessRecyclerView2 endlessRecyclerView2 = new EndlessRecyclerView2(pickerMembersListWidget.getContext(), null, 6);
                            endlessRecyclerView2.setId(f2a.h0);
                            endlessRecyclerView2.setClipChildren(false);
                            endlessRecyclerView2.setClipToPadding(false);
                            endlessRecyclerView2.setClipToOutline(false);
                            endlessRecyclerView2.setHasFixedSize(true);
                            endlessRecyclerView2.getContext();
                            endlessRecyclerView2.setLayoutManager(new LinearLayoutManager(1, false));
                            endlessRecyclerView2.setAdapter(pickerMembersListWidget.Y);
                            endlessRecyclerView2.j(new tw2(new oy4(endlessRecyclerView2, 2), new ka(endlessRecyclerView2, 25, pickerMembersListWidget), new hd1(i22), new hd1(i22)));
                            endlessRecyclerView2.l(new u24(endlessRecyclerView2));
                            if (pickerMembersListWidget.m0()) {
                                pickerMembersListWidget.l0(endlessRecyclerView2);
                            }
                            pickerMembersListWidget.y0 = gp0.l(endlessRecyclerView2);
                            return endlessRecyclerView2;
                    }
                }
            });
            final int i3 = 2;
            this.x0 = binding(new s16(this) { // from class: cua
                public final /* synthetic */ PickerMembersListWidget b;

                {
                    this.b = this;
                }

                @Override // defpackage.s16
                public final Object invoke() {
                    int i22 = 29;
                    PickerMembersListWidget pickerMembersListWidget = this.b;
                    switch (i3) {
                        case 0:
                            k77[] k77VarArr = PickerMembersListWidget.B0;
                            k77 k77Var = PickerMembersListWidget.B0[0];
                            long jLongValue = ((Number) pickerMembersListWidget.a.a(pickerMembersListWidget)).longValue();
                            tp2 tp2Var = tp2.a;
                            return new kua(jLongValue, (dk8) tp2Var.getAccessor().c(dk8.class), (dl8) tp2Var.getAccessor().c(dl8.class), tp2Var.getAccessor().d(bv2.class));
                        case 1:
                            k77[] k77VarArr2 = PickerMembersListWidget.B0;
                            p4a p4aVar = new p4a(pickerMembersListWidget.getContext(), null);
                            p4aVar.setIcon(phc.O0);
                            p4aVar.setTitle(new hge(rhc.d));
                            p4aVar.setSubtitle(new hge(rhc.c));
                            return p4aVar;
                        default:
                            k77[] k77VarArr3 = PickerMembersListWidget.B0;
                            EndlessRecyclerView2 endlessRecyclerView2 = new EndlessRecyclerView2(pickerMembersListWidget.getContext(), null, 6);
                            endlessRecyclerView2.setId(f2a.h0);
                            endlessRecyclerView2.setClipChildren(false);
                            endlessRecyclerView2.setClipToPadding(false);
                            endlessRecyclerView2.setClipToOutline(false);
                            endlessRecyclerView2.setHasFixedSize(true);
                            endlessRecyclerView2.getContext();
                            endlessRecyclerView2.setLayoutManager(new LinearLayoutManager(1, false));
                            endlessRecyclerView2.setAdapter(pickerMembersListWidget.Y);
                            endlessRecyclerView2.j(new tw2(new oy4(endlessRecyclerView2, 2), new ka(endlessRecyclerView2, 25, pickerMembersListWidget), new hd1(i22), new hd1(i22)));
                            endlessRecyclerView2.l(new u24(endlessRecyclerView2));
                            if (pickerMembersListWidget.m0()) {
                                pickerMembersListWidget.l0(endlessRecyclerView2);
                            }
                            pickerMembersListWidget.y0 = gp0.l(endlessRecyclerView2);
                            return endlessRecyclerView2;
                    }
                }
            });
            kua kuaVar = (kua) t97VarCreateViewModelLazy.getValue();
            boolean zR = kuaVar.r();
            dk8 dk8Var = kuaVar.c;
            if (zR) {
                w09 w09Var = new w09(((pk8) dk8Var).k, kuaVar, 5);
                hw4 hw4Var = hw4.a;
                t0cVarD0 = ez3.d0(w09Var, kuaVar.a, ucd.a, hw4Var);
            } else {
                t0cVarD0 = ((pk8) dk8Var).k;
            }
            ez3.N(new ck5(t0cVarD0, new dua(this, null), 5), getLifecycleScope());
            return;
        }
        throw new IllegalArgumentException(wn6.i("No value passed for key arg_key_scope_id of type ", inc.class.getSimpleName(), " in bundle").toString());
    }

    public /* synthetic */ PickerMembersListWidget(String str, long j, boolean z, int i, x54 x54Var) {
        this(str, (i & 2) != 0 ? 0L : j, (i & 4) != 0 ? true : z, null);
    }
}
