package one.me.chats.picker.contacts;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.c3;
import defpackage.cic;
import defpackage.ck5;
import defpackage.ek8;
import defpackage.ez3;
import defpackage.fra;
import defpackage.gra;
import defpackage.hj2;
import defpackage.hp0;
import defpackage.ibe;
import defpackage.inc;
import defpackage.jjd;
import defpackage.jrf;
import defpackage.k77;
import defpackage.khb;
import defpackage.m7c;
import defpackage.mr5;
import defpackage.nl0;
import defpackage.nta;
import defpackage.ob7;
import defpackage.pta;
import defpackage.qga;
import defpackage.qna;
import defpackage.rb;
import defpackage.rta;
import defpackage.ryd;
import defpackage.s16;
import defpackage.s93;
import defpackage.sn3;
import defpackage.sta;
import defpackage.t93;
import defpackage.t97;
import defpackage.tp2;
import defpackage.urd;
import defpackage.v11;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wq9;
import defpackage.wra;
import defpackage.wta;
import defpackage.wx3;
import defpackage.x54;
import defpackage.xf0;
import defpackage.xj6;
import defpackage.yta;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import one.me.chats.picker.contacts.PickerContactsListWidget;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0011\b\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000b¨\u0006\f"}, d2 = {"Lone/me/chats/picker/contacts/PickerContactsListWidget;", "Lone/me/sdk/arch/Widget;", "Lfra;", "", "Lsn3;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "Linc;", "scopeId", "(Ljava/lang/String;Lx54;)V", "chats-list_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class PickerContactsListWidget extends Widget implements fra, sn3 {
    public static final /* synthetic */ k77[] C0;
    public xj6 A0;
    public ryd B0;
    public final gra X;
    public final gra Y;
    public final mr5 Z;
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final ExecutorService o;
    public final t93 w0;
    public final nl0 x0;
    public final nl0 y0;
    public ibe z0;

    static {
        khb khbVar = new khb(PickerContactsListWidget.class, "recyclerView", "getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;", 0);
        m7c.a.getClass();
        C0 = new k77[]{khbVar};
    }

    public PickerContactsListWidget(String str, x54 x54Var) {
        this(jjd.j(new wia(Widget.ARG_SCOPE_ID, new inc(str))));
    }

    public final void l0(RecyclerView recyclerView) {
        hj2 hj2Var = new hj2(4, new nta(this, 0));
        ryd rydVar = new ryd(recyclerView, this.w0, hj2Var);
        this.B0 = rydVar;
        recyclerView.j(rydVar);
        xj6 xj6Var = new xj6(hj2Var);
        this.A0 = xj6Var;
        recyclerView.j(xj6Var);
        urd.B(new rb(rydVar, null, 2), recyclerView);
    }

    public final wra m0() {
        return (wra) this.a.getValue();
    }

    public final RecyclerView n0() {
        k77 k77Var = C0[0];
        return (RecyclerView) this.y0.getValue();
    }

    @Override // defpackage.rr3
    public final void onContextAvailable(Context context) {
        super.onContextAvailable(context);
        ez3.N(new ck5(m0().y0, new hp0(2, (wta) this.b.getValue(), wta.class, "onSearch", "onSearch(Ljava/lang/String;)V", 4, 26), 5), getLifecycleScope());
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(layoutInflater.getContext());
        frameLayout.addView(n0());
        return frameLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        ibe ibeVar = this.z0;
        if (ibeVar != null) {
            ibeVar.B(n0());
        }
        this.z0 = null;
        this.A0 = null;
        this.B0 = null;
        super.onDestroyView(view);
    }

    @Override // defpackage.rr3
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i == 156) {
            qna qnaVar = (qna) this.c.getValue();
            jrf jrfVar = new jrf(this, 1);
            String[] strArr2 = qna.e;
            int i2 = cic.O1;
            int i3 = cic.U1;
            qnaVar.getClass();
            qna.k(jrfVar, strArr, iArr, strArr2, i2, i3);
        }
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        ez3.N(new ck5(wx3.e(((wta) this.b.getValue()).o, getViewLifecycleOwner().R(), ob7.o), new pta(null, this, view), 5), getViewLifecycleScope());
        ez3.N(new ck5(m0().Z, new rta(this, null), 5), getViewLifecycleScope());
        ez3.N(new ck5(m0().y0, new sta(this, null), 5), getViewLifecycleScope());
    }

    @Override // defpackage.sn3
    public final void t() {
        ((qna) this.c.getValue()).f(new jrf(this, 1), qna.e, 156);
    }

    @Override // defpackage.sn3
    public final void w(int i) {
        t();
    }

    @Override // defpackage.fra
    public final void z(long j, yta ytaVar) {
        m0().q(j, ytaVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerContactsListWidget(Bundle bundle) {
        super(bundle, 0, 2, null);
        final int i = 1;
        final int i2 = 0;
        Continuation continuation = null;
        Object objE = ek8.E(bundle, Widget.ARG_SCOPE_ID, inc.class);
        if (objE != null) {
            this.a = m40getSharedViewModelcp94BC8(((inc) ((Parcelable) objE)).a, wra.class, null);
            t97 t97VarCreateViewModelLazy = createViewModelLazy(wta.class, new wq9(9, new qga(11)));
            this.b = t97VarCreateViewModelLazy;
            t97 t97VarCreateViewModelLazy2 = createViewModelLazy(xf0.class, new wq9(10, new qga(12)));
            tp2 tp2Var = tp2.a;
            this.c = tp2Var.getAccessor().d(qna.class);
            ExecutorService executorServiceA = tp2Var.c().a();
            this.o = executorServiceA;
            gra graVar = new gra(this, executorServiceA, 48);
            this.X = graVar;
            this.Y = new gra(this, executorServiceA, 48);
            mr5 mr5Var = new mr5(this, executorServiceA, 3);
            this.Z = mr5Var;
            this.w0 = new t93(new s93(false, 1), mr5Var, graVar);
            this.x0 = binding(new s16(this) { // from class: ota
                public final /* synthetic */ PickerContactsListWidget b;

                {
                    this.b = this;
                }

                @Override // defpackage.s16
                public final Object invoke() {
                    PickerContactsListWidget pickerContactsListWidget = this.b;
                    int i3 = 1;
                    switch (i2) {
                        case 0:
                            k77[] k77VarArr = PickerContactsListWidget.C0;
                            p4a p4aVar = new p4a(pickerContactsListWidget.getContext(), null);
                            p4aVar.setIcon(phc.O0);
                            p4aVar.setTitle(new hge(rhc.d));
                            p4aVar.setSubtitle(new hge(rhc.c));
                            return p4aVar;
                        default:
                            k77[] k77VarArr2 = PickerContactsListWidget.C0;
                            RecyclerView recyclerView = new RecyclerView(pickerContactsListWidget.getContext(), null);
                            recyclerView.setId(f2a.h0);
                            recyclerView.setClipChildren(false);
                            recyclerView.setClipToPadding(false);
                            recyclerView.setClipToOutline(false);
                            recyclerView.setItemAnimator(null);
                            recyclerView.setHasFixedSize(true);
                            recyclerView.getContext();
                            recyclerView.setLayoutManager(new LinearLayoutManager(1, false));
                            recyclerView.setAdapter(pickerContactsListWidget.w0);
                            recyclerView.j(new tw2(new vs5(recyclerView, i3), new nta(pickerContactsListWidget, 2), new qq9(18), new nta(pickerContactsListWidget, i3)));
                            pickerContactsListWidget.l0(recyclerView);
                            pickerContactsListWidget.z0 = gp0.l(recyclerView);
                            return recyclerView;
                    }
                }
            });
            this.y0 = binding(new s16(this) { // from class: ota
                public final /* synthetic */ PickerContactsListWidget b;

                {
                    this.b = this;
                }

                @Override // defpackage.s16
                public final Object invoke() {
                    PickerContactsListWidget pickerContactsListWidget = this.b;
                    int i3 = 1;
                    switch (i) {
                        case 0:
                            k77[] k77VarArr = PickerContactsListWidget.C0;
                            p4a p4aVar = new p4a(pickerContactsListWidget.getContext(), null);
                            p4aVar.setIcon(phc.O0);
                            p4aVar.setTitle(new hge(rhc.d));
                            p4aVar.setSubtitle(new hge(rhc.c));
                            return p4aVar;
                        default:
                            k77[] k77VarArr2 = PickerContactsListWidget.C0;
                            RecyclerView recyclerView = new RecyclerView(pickerContactsListWidget.getContext(), null);
                            recyclerView.setId(f2a.h0);
                            recyclerView.setClipChildren(false);
                            recyclerView.setClipToPadding(false);
                            recyclerView.setClipToOutline(false);
                            recyclerView.setItemAnimator(null);
                            recyclerView.setHasFixedSize(true);
                            recyclerView.getContext();
                            recyclerView.setLayoutManager(new LinearLayoutManager(1, false));
                            recyclerView.setAdapter(pickerContactsListWidget.w0);
                            recyclerView.j(new tw2(new vs5(recyclerView, i3), new nta(pickerContactsListWidget, 2), new qq9(18), new nta(pickerContactsListWidget, i3)));
                            pickerContactsListWidget.l0(recyclerView);
                            pickerContactsListWidget.z0 = gp0.l(recyclerView);
                            return recyclerView;
                    }
                }
            });
            ez3.N(new v11(((wta) t97VarCreateViewModelLazy.getValue()).b, ((xf0) t97VarCreateViewModelLazy2.getValue()).w0, new c3(this, continuation, 24), 4), getLifecycleScope());
            return;
        }
        throw new IllegalArgumentException(wn6.i("No value passed for key arg_key_scope_id of type ", inc.class.getSimpleName(), " in bundle").toString());
    }
}
