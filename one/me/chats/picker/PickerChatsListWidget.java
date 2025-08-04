package one.me.chats.picker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.b;
import defpackage.a24;
import defpackage.ck5;
import defpackage.dh4;
import defpackage.e98;
import defpackage.ek8;
import defpackage.ez3;
import defpackage.f2a;
import defpackage.gp0;
import defpackage.gra;
import defpackage.hhd;
import defpackage.hq2;
import defpackage.i41;
import defpackage.ibe;
import defpackage.inc;
import defpackage.jjd;
import defpackage.k77;
import defpackage.khb;
import defpackage.lsa;
import defpackage.m7c;
import defpackage.msa;
import defpackage.n0c;
import defpackage.n3a;
import defpackage.nsa;
import defpackage.osa;
import defpackage.oy4;
import defpackage.qk8;
import defpackage.qr3;
import defpackage.qsa;
import defpackage.rsa;
import defpackage.s93;
import defpackage.ssa;
import defpackage.t61;
import defpackage.t93;
import defpackage.t97;
import defpackage.tp2;
import defpackage.tw2;
import defpackage.u09;
import defpackage.u24;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wq9;
import defpackage.x54;
import defpackage.xra;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\n¨\u0006\u000b"}, d2 = {"Lone/me/chats/picker/PickerChatsListWidget;", "Lone/me/sdk/arch/Widget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", "folderId", "Linc;", "scopeId", "(Ljava/lang/String;Ljava/lang/String;Lx54;)V", "chats-list_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class PickerChatsListWidget extends Widget {
    public static final /* synthetic */ k77[] A0;
    public final ExecutorService X;
    public final n0c Y;
    public b Z;
    public final t97 a;
    public final String b;
    public final t97 c;
    public ibe o;
    public final i41 w0;
    public final t93 x0;
    public final gra y0;
    public final gra z0;

    static {
        khb khbVar = new khb(PickerChatsListWidget.class, "recyclerView", "getRecyclerView()Lone/me/sdk/lists/widgets/EndlessRecyclerView2;", 0);
        m7c.a.getClass();
        A0 = new k77[]{khbVar};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerChatsListWidget(Bundle bundle) {
        super(bundle, 0, 2, null);
        int i = 5;
        int i2 = 1;
        Object objE = ek8.E(bundle, "scope.id", inc.class);
        if (objE == null) {
            throw new IllegalArgumentException(wn6.i("No value passed for key scope.id of type ", inc.class.getSimpleName(), " in bundle").toString());
        }
        this.a = m40getSharedViewModelcp94BC8(((inc) ((Parcelable) objE)).a, xra.class, null);
        String string = bundle.getString("folder.id.key");
        if (string == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        this.b = string;
        this.c = createViewModelLazy(lsa.class, new wq9(i, new qk8(26, this)));
        tp2 tp2Var = tp2.a;
        ExecutorService executorServiceA = tp2Var.c().a();
        this.X = executorServiceA;
        this.Y = viewBinding(f2a.k);
        i41 i41Var = new i41(executorServiceA, i2);
        this.w0 = i41Var;
        this.x0 = new t93(new s93(false, 1), i41Var);
        osa osaVar = new osa(this);
        this.y0 = new gra(osaVar, executorServiceA, 0);
        this.z0 = new gra(osaVar, executorServiceA, 0);
        setRetainViewMode(qr3.b);
        o0().b.e();
        ez3.N(ez3.J(new ck5(o0().o, new msa(this, null), 5), ((n3a) tp2Var.d()).c()), getLifecycleScope());
    }

    public static final boolean l0(PickerChatsListWidget pickerChatsListWidget, int i) {
        return i < 0 || i >= pickerChatsListWidget.x0.j() || !hhd.f(pickerChatsListWidget.x0.E(i).first, pickerChatsListWidget.w0);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0048 A[EDGE_INSN: B:20:0x0048->B:16:0x0048 BREAK  A[LOOP:0: B:8:0x0025->B:21:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m0(one.me.chats.picker.PickerChatsListWidget r2, defpackage.wia r3, defpackage.gra r4) {
        /*
            r2.getClass()
            java.lang.Object r3 = r3.a
            java.util.List r3 = (java.util.List) r3
            r4.E(r3)
            android.view.View r3 = r2.getView()
            if (r3 == 0) goto L4c
            one.me.sdk.lists.widgets.EndlessRecyclerView2 r3 = r2.n0()
            t93 r4 = r2.x0
            java.util.List r4 = r4.D()
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L21
            goto L36
        L21:
            java.util.Iterator r4 = r4.iterator()
        L25:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L36
            java.lang.Object r0 = r4.next()
            f6c r0 = (defpackage.f6c) r0
            gra r1 = r2.z0
            if (r0 != r1) goto L25
            goto L48
        L36:
            lsa r2 = r2.o0()
            grd r2 = r2.c
            java.lang.Object r2 = r2.getValue()
            hq2 r2 = (defpackage.hq2) r2
            boolean r2 = r2.b
            if (r2 == 0) goto L48
            r2 = 1
            goto L49
        L48:
            r2 = 0
        L49:
            r3.setRefreshingNext(r2)
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: one.me.chats.picker.PickerChatsListWidget.m0(one.me.chats.picker.PickerChatsListWidget, wia, gra):void");
    }

    public final EndlessRecyclerView2 n0() {
        return (EndlessRecyclerView2) this.Y.T0(this, A0[0]);
    }

    public final lsa o0() {
        return (lsa) this.c.getValue();
    }

    @Override // defpackage.rr3
    public final void onContextAvailable(Context context) {
        super.onContextAvailable(context);
        u09 u09Var = new u09(((xra) this.a.getValue()).E0, 17);
        tp2 tp2Var = tp2.a;
        ez3.N(ez3.J(new ck5(ez3.J(u09Var, ((n3a) tp2Var.d()).a()), new qsa(this, null), 5), ((n3a) tp2Var.d()).c()), getLifecycleScope());
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        EndlessRecyclerView2 endlessRecyclerView2 = new EndlessRecyclerView2(layoutInflater.getContext(), null, 6);
        endlessRecyclerView2.setId(f2a.k);
        endlessRecyclerView2.setClipChildren(false);
        endlessRecyclerView2.setClipToPadding(false);
        endlessRecyclerView2.setClipToOutline(false);
        endlessRecyclerView2.setHasFixedSize(true);
        return endlessRecyclerView2;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        EndlessRecyclerView2 endlessRecyclerView2N0 = n0();
        ibe ibeVar = this.o;
        if (ibeVar != null) {
            ibeVar.B(endlessRecyclerView2N0);
        }
        endlessRecyclerView2N0.setDelegate(null);
        endlessRecyclerView2N0.setPager(null);
        endlessRecyclerView2N0.setAdapter(null);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        t93 t93Var = this.x0;
        gra graVar = this.y0;
        t93Var.C(graVar);
        EndlessRecyclerView2 endlessRecyclerView2N0 = n0();
        endlessRecyclerView2N0.getContext();
        endlessRecyclerView2N0.setLayoutManager(new LinearLayoutManager());
        endlessRecyclerView2N0.setAdapter(t93Var);
        this.o = gp0.l(endlessRecyclerView2N0);
        endlessRecyclerView2N0.setPager(new t61(this, 6));
        endlessRecyclerView2N0.setDelegate(this.w0);
        endlessRecyclerView2N0.setClipToPadding(false);
        float f = 6;
        endlessRecyclerView2N0.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
        endlessRecyclerView2N0.setThreshold(10);
        endlessRecyclerView2N0.setIgnoreRefreshingFlagsForScrollEvent(true);
        b bVar = this.Z;
        if (bVar != null) {
            endlessRecyclerView2N0.setRecycledViewPool(bVar);
        }
        endlessRecyclerView2N0.j(new tw2(new oy4(endlessRecyclerView2N0, 1), new e98(15, this), new nsa(this, 0), new nsa(this, 1)));
        endlessRecyclerView2N0.l(new u24(endlessRecyclerView2N0));
        if (graVar.j() > 0) {
            endlessRecyclerView2N0.measure(View.MeasureSpec.makeMeasureSpec(endlessRecyclerView2N0.getContext().getResources().getDisplayMetrics().widthPixels, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(endlessRecyclerView2N0.getContext().getResources().getDisplayMetrics().heightPixels, Integer.MIN_VALUE));
        }
        n0().setRefreshingNext(((hq2) o0().c.getValue()).b);
        t97 t97Var = this.a;
        ez3.N(new ck5(((xra) t97Var.getValue()).A0, new rsa(this, null), 5), getViewLifecycleScope());
        ez3.N(new ck5(((xra) t97Var.getValue()).E0, new ssa(this, null), 5), getViewLifecycleScope());
    }

    public PickerChatsListWidget(String str, String str2, x54 x54Var) {
        this(jjd.j(new wia("folder.id.key", str), new wia("scope.id", new inc(str2))));
    }
}
