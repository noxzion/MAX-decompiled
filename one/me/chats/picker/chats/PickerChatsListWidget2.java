package one.me.chats.picker.chats;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.b;
import defpackage.a24;
import defpackage.ck5;
import defpackage.dh4;
import defpackage.ek8;
import defpackage.ez3;
import defpackage.gp0;
import defpackage.gra;
import defpackage.grd;
import defpackage.hc9;
import defpackage.hhd;
import defpackage.hp0;
import defpackage.i41;
import defpackage.ibe;
import defpackage.inc;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k6c;
import defpackage.k77;
import defpackage.khb;
import defpackage.ksa;
import defpackage.m4b;
import defpackage.m7c;
import defpackage.nl0;
import defpackage.ob7;
import defpackage.q72;
import defpackage.s93;
import defpackage.t0c;
import defpackage.t61;
import defpackage.t93;
import defpackage.t97;
import defpackage.tp2;
import defpackage.tsa;
import defpackage.tw2;
import defpackage.u16;
import defpackage.u24;
import defpackage.vsa;
import defpackage.w84;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wq9;
import defpackage.wra;
import defpackage.wsa;
import defpackage.wx3;
import defpackage.x54;
import defpackage.xsa;
import defpackage.ysa;
import defpackage.zsa;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006BO\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010¢\u0006\u0004\b\u0005\u0010\u0013¨\u0006\u0014"}, d2 = {"Lone/me/chats/picker/chats/PickerChatsListWidget2;", "Lone/me/sdk/arch/Widget;", "", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", "folderId", "Linc;", "scopeId", "Lq72;", "filter", "", "isFakeChatsEnabled", "isInMultiSelect", "Lkotlin/Function1;", "Ljue;", "onMultiSelectToggled", "(Ljava/lang/String;Ljava/lang/String;Lq72;ZZLu16;Lx54;)V", "chats-list_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class PickerChatsListWidget2 extends Widget {
    public static final /* synthetic */ k77[] G0 = {new khb(PickerChatsListWidget2.class, "itemsFilter", "getItemsFilter()Lone/me/chats/list/loader/ChatFilterEnum;", 0), m4b.g(m7c.a, PickerChatsListWidget2.class, "isFakeChatsEnabled", "isFakeChatsEnabled()Z", 0), new hc9(PickerChatsListWidget2.class, "isInMultiSelect", "isInMultiSelect()Z"), new khb(PickerChatsListWidget2.class, "recyclerView", "getRecyclerView()Lone/me/sdk/lists/widgets/EndlessRecyclerView2;", 0)};
    public final t93 A0;
    public final gra B0;
    public final gra C0;
    public final nl0 D0;
    public final nl0 E0;
    public final t97 F0;
    public final jr X;
    public final u16 Y;
    public final t97 Z;
    public final t97 a;
    public final String b;
    public final jr c;
    public final jr o;
    public ibe w0;
    public final ExecutorService x0;
    public b y0;
    public final i41 z0;

    public PickerChatsListWidget2(String str, String str2, q72 q72Var, boolean z, boolean z2, u16 u16Var, x54 x54Var) {
        this(jjd.j(new wia("folder.id.key", str), new wia("scope.id", new inc(str2)), new wia("picker.filter", q72Var), new wia("folder.fake.enabled", Boolean.valueOf(z)), new wia("is_in_multiselect", Boolean.valueOf(z2))));
        this.Y = u16Var;
    }

    public static final boolean l0(PickerChatsListWidget2 pickerChatsListWidget2, int i) {
        return i < 0 || i >= pickerChatsListWidget2.A0.j() || !hhd.f(pickerChatsListWidget2.A0.E(i).first, pickerChatsListWidget2.z0);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0036 A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean m0(one.me.chats.picker.chats.PickerChatsListWidget2 r3) {
        /*
            t93 r0 = r3.A0
            java.util.List r0 = r0.D()
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Ld
            goto L22
        Ld:
            java.util.Iterator r0 = r0.iterator()
        L11:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L22
            java.lang.Object r1 = r0.next()
            f6c r1 = (defpackage.f6c) r1
            gra r2 = r3.C0
            if (r1 != r2) goto L11
            goto L38
        L22:
            ksa r3 = r3.p0()
            t0c r3 = r3.E0
            zqd r3 = r3.a
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L38
            r3 = 1
            goto L39
        L38:
            r3 = 0
        L39:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: one.me.chats.picker.chats.PickerChatsListWidget2.m0(one.me.chats.picker.chats.PickerChatsListWidget2):boolean");
    }

    public final wra n0() {
        return (wra) this.a.getValue();
    }

    public final EndlessRecyclerView2 o0() {
        k77 k77Var = G0[3];
        return (EndlessRecyclerView2) this.E0.getValue();
    }

    @Override // defpackage.rr3
    public final void onAttach(View view) {
        super.onAttach(view);
        grd grdVar = p0().H0;
        grdVar.m(null, Long.valueOf(((Number) grdVar.getValue()).longValue() + 1));
    }

    @Override // defpackage.rr3
    public final void onContextAvailable(Context context) {
        super.onContextAvailable(context);
        if (hhd.f(this.b, "all.chat.folder")) {
            ez3.N(new ck5(n0().y0, new hp0(2, p0(), ksa.class, "search", "search$chats_list_release(Ljava/lang/String;)V", 4, 25), 5), getLifecycleScope());
        }
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (!hhd.f(this.b, "all.chat.folder")) {
            return o0();
        }
        FrameLayout frameLayout = new FrameLayout(layoutInflater.getContext());
        frameLayout.addView(o0());
        return frameLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        EndlessRecyclerView2 endlessRecyclerView2O0 = o0();
        ibe ibeVar = this.w0;
        if (ibeVar != null) {
            ibeVar.B(endlessRecyclerView2O0);
        }
        endlessRecyclerView2O0.setDelegate(null);
        endlessRecyclerView2O0.setPager(null);
        endlessRecyclerView2O0.setAdapter(null);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        t93 t93Var = this.A0;
        gra graVar = this.B0;
        t93Var.C(graVar);
        EndlessRecyclerView2 endlessRecyclerView2O0 = o0();
        endlessRecyclerView2O0.getContext();
        endlessRecyclerView2O0.setLayoutManager(new LinearLayoutManager());
        endlessRecyclerView2O0.setAdapter(t93Var);
        this.w0 = gp0.l(endlessRecyclerView2O0);
        endlessRecyclerView2O0.setPager(new t61(this, 7));
        endlessRecyclerView2O0.setDelegate(this.z0);
        endlessRecyclerView2O0.setClipToPadding(false);
        float f = 6;
        endlessRecyclerView2O0.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
        endlessRecyclerView2O0.setThreshold(10);
        endlessRecyclerView2O0.setIgnoreRefreshingFlagsForScrollEvent(true);
        b bVar = this.y0;
        if (bVar != null) {
            endlessRecyclerView2O0.setRecycledViewPool(bVar);
        }
        endlessRecyclerView2O0.setItemAnimator(null);
        k6c itemAnimator = endlessRecyclerView2O0.getItemAnimator();
        w84 w84Var = itemAnimator instanceof w84 ? (w84) itemAnimator : null;
        if (w84Var != null) {
            w84Var.g = false;
        }
        k77 k77Var = G0[2];
        boolean zBooleanValue = ((Boolean) this.X.a(this)).booleanValue();
        t97 t97Var = this.F0;
        if (zBooleanValue) {
            endlessRecyclerView2O0.j((tw2) t97Var.getValue());
        } else {
            endlessRecyclerView2O0.p0((tw2) t97Var.getValue());
        }
        endlessRecyclerView2O0.l(new u24(endlessRecyclerView2O0));
        if (graVar.j() > 0) {
            endlessRecyclerView2O0.measure(View.MeasureSpec.makeMeasureSpec(endlessRecyclerView2O0.getContext().getResources().getDisplayMetrics().widthPixels, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(endlessRecyclerView2O0.getContext().getResources().getDisplayMetrics().heightPixels, Integer.MIN_VALUE));
            k6c itemAnimator2 = endlessRecyclerView2O0.getItemAnimator();
            if (itemAnimator2 != null) {
                itemAnimator2.e();
            }
        }
        o0().setRefreshingNext(((Boolean) p0().E0.a.getValue()).booleanValue());
        t0c t0cVar = p0().C0;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(t0cVar, getViewLifecycleOwner().R(), ob7Var), new wsa(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(p0().G0, getViewLifecycleOwner().R(), ob7Var), new xsa(null, this, view), 5), getViewLifecycleScope());
        ez3.N(new ck5(n0().Z, new ysa(null, this), 5), getViewLifecycleScope());
        if (hhd.f(this.b, "all.chat.folder")) {
            ez3.N(new ck5(n0().y0, new zsa(null, this), 5), getViewLifecycleScope());
        }
    }

    public final ksa p0() {
        return (ksa) this.Z.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerChatsListWidget2(Bundle bundle) {
        super(bundle, 0, 2, null);
        int i = 3;
        int i2 = 1;
        int i3 = 0;
        int i4 = 2;
        Object objE = ek8.E(bundle, "scope.id", inc.class);
        if (objE != null) {
            this.a = m40getSharedViewModelcp94BC8(((inc) ((Parcelable) objE)).a, wra.class, null);
            String string = bundle.getString("folder.id.key");
            if (string != null) {
                this.b = string;
                this.c = new jr(q72.class, "picker.filter");
                this.o = new jr(Boolean.class, "folder.fake.enabled");
                this.X = new jr(Boolean.class, Boolean.TRUE, "is_in_multiselect");
                this.Z = createViewModelLazy(ksa.class, new wq9(6, new tsa(this, i3)));
                ExecutorService executorServiceA = tp2.a.c().a();
                this.x0 = executorServiceA;
                i41 i41Var = new i41(executorServiceA, i2);
                this.z0 = i41Var;
                this.A0 = new t93(new s93(false, 1), i41Var);
                vsa vsaVar = new vsa(this);
                this.B0 = new gra(vsaVar, executorServiceA, 0);
                this.C0 = new gra(vsaVar, executorServiceA, 0);
                this.D0 = binding(new tsa(this, i2));
                this.E0 = binding(new tsa(this, i4));
                this.F0 = ez3.O(3, new tsa(this, i));
                p0().c.e();
                return;
            }
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        throw new IllegalArgumentException(wn6.i("No value passed for key scope.id of type ", inc.class.getSimpleName(), " in bundle").toString());
    }

    public /* synthetic */ PickerChatsListWidget2(String str, String str2, q72 q72Var, boolean z, boolean z2, u16 u16Var, int i, x54 x54Var) {
        this(str, str2, (i & 4) != 0 ? q72.a : q72Var, (i & 8) != 0 ? true : z, (i & 16) != 0 ? true : z2, (i & 32) != 0 ? null : u16Var, null);
    }
}
