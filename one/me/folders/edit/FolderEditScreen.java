package one.me.folders.edit;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.a24;
import defpackage.aq5;
import defpackage.as5;
import defpackage.bm3;
import defpackage.ck5;
import defpackage.d5;
import defpackage.d5a;
import defpackage.dh4;
import defpackage.e87;
import defpackage.ez3;
import defpackage.f5a;
import defpackage.fea;
import defpackage.gr5;
import defpackage.gz3;
import defpackage.hp0;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k77;
import defpackage.khb;
import defpackage.km4;
import defpackage.lc3;
import defpackage.lq5;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.n3a;
import defpackage.n7c;
import defpackage.nea;
import defpackage.np5;
import defpackage.op5;
import defpackage.pf0;
import defpackage.qtc;
import defpackage.r34;
import defpackage.re3;
import defpackage.rh2;
import defpackage.rq5;
import defpackage.s0a;
import defpackage.sy6;
import defpackage.t97;
import defpackage.taf;
import defpackage.u0a;
import defpackage.urd;
import defpackage.v0a;
import defpackage.vda;
import defpackage.vp5;
import defpackage.wia;
import defpackage.wn6;
import defpackage.x4a;
import defpackage.yp5;
import defpackage.zp5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import one.me.sdk.arch.Widget;
import one.me.sdk.uikit.common.button.OneMeButton;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000bB\t\b\u0016¢\u0006\u0004\b\u0007\u0010\f¨\u0006\r"}, d2 = {"Lone/me/folders/edit/FolderEditScreen;", "Lone/me/sdk/arch/Widget;", "Llc3;", "Lnp5;", "Lgr5;", "", "folderId", "<init>", "(Ljava/lang/String;)V", "", "serverChatId", "(J)V", "()V", "folders_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class FolderEditScreen extends Widget implements lc3, np5, gr5 {
    public static final /* synthetic */ k77[] w0;
    public final op5 X;
    public final n0c Y;
    public final n0c Z;
    public final sy6 a;
    public final jr b;
    public final jr c;
    public final t97 o;

    static {
        khb khbVar = new khb(FolderEditScreen.class, "folderId", "getFolderId()Ljava/lang/String;", 0);
        n7c n7cVar = m7c.a;
        w0 = new k77[]{khbVar, wn6.e(n7cVar, FolderEditScreen.class, "serverChatId", "getServerChatId()J", 0), wn6.f(FolderEditScreen.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0, n7cVar), wn6.f(FolderEditScreen.class, "createButton", "getCreateButton()Lone/me/sdk/uikit/common/button/OneMeButton;", 0, n7cVar)};
    }

    public FolderEditScreen(String str) {
        this(jjd.j(new wia("key_folder_id", str)));
    }

    public static final nea l0(FolderEditScreen folderEditScreen) {
        folderEditScreen.getClass();
        return (nea) folderEditScreen.Y.T0(folderEditScreen, w0[2]);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getO() {
        return this.a;
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        rq5 rq5VarM0 = m0();
        rq5VarM0.getClass();
        if (i == d5a.d) {
            rq5VarM0.u();
        } else {
            if (i != d5a.c || rq5VarM0.b == null) {
                return;
            }
            taf.n(rq5VarM0, ((n3a) rq5VarM0.o).b(), null, new lq5(rq5VarM0, null), 2);
        }
    }

    public final rq5 m0() {
        return (rq5) this.o.getValue();
    }

    public final void n0() {
        int i = e87.a;
        if (e87.b(e87.c)) {
            bm3.p(this);
        }
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        nea neaVar = new nea(getContext(), 6);
        neaVar.setId(d5a.g);
        neaVar.setForm(fea.a);
        neaVar.setLeftActions(new vda(new yp5(this, 0)));
        RecyclerView recyclerView = new RecyclerView(getContext(), null);
        recyclerView.setId(d5a.e);
        recyclerView.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -1));
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setClipToPadding(false);
        recyclerView.setClipChildren(false);
        recyclerView.setAdapter(this.X);
        recyclerView.setItemAnimator(null);
        r34 r34Var = new r34(28, this);
        recyclerView.j(new qtc(km4.y0.r(recyclerView), r34Var, null, 12));
        recyclerView.j(new vp5(r34Var));
        OneMeButton oneMeButton = new OneMeButton(getContext(), null);
        oneMeButton.setId(d5a.d);
        oneMeButton.setEnabled(false);
        oneMeButton.setAppearance(s0a.o);
        oneMeButton.setSize(v0a.c);
        oneMeButton.setMode(u0a.a);
        oneMeButton.setText(f5a.h);
        a24.Z(oneMeButton, 300L, new d5(28, this));
        ConstraintLayout constraintLayout = new ConstraintLayout(getContext());
        constraintLayout.setId(d5a.f);
        re3 re3Var = new re3(0, -2);
        re3Var.i = 0;
        re3Var.e = 0;
        re3Var.h = 0;
        constraintLayout.addView(neaVar, re3Var);
        re3 re3Var2 = new re3(0, 0);
        re3Var2.j = neaVar.getId();
        re3Var2.e = 0;
        re3Var2.h = 0;
        re3Var2.l = 0;
        constraintLayout.addView(recyclerView, re3Var2);
        re3 re3Var3 = new re3(0, -2);
        re3Var3.e = 0;
        re3Var3.h = 0;
        re3Var3.l = 0;
        float f = 12;
        re3Var3.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), 0, a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
        constraintLayout.addView(oneMeButton, re3Var3);
        urd.B(new pf0(3, (Continuation) null, 6), constraintLayout);
        return constraintLayout;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        ez3.N(new ck5(m0().B0, new zp5(this, null), 5), getViewLifecycleScope());
        ez3.N(new ck5(m0().y0, new aq5(this, null), 5), getViewLifecycleScope());
    }

    public FolderEditScreen(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = sy6.d;
        this.b = new jr(String.class, "key_folder_id");
        this.c = new jr(Long.class, 0L, "key_server_chat_id");
        this.o = createViewModelLazy(rq5.class, new rh2(29, new gz3(12, this)));
        op5 op5Var = new op5(((x4a) as5.a.getAccessor().c(x4a.class)).a(), this);
        this.X = op5Var;
        this.Y = viewBinding(d5a.g);
        this.Z = viewBinding(d5a.d);
        ez3.N(new ck5(m0().A0, new hp0(2, op5Var, op5.class, "submitList", "submitList(Ljava/util/List;)V", 4, 16), 5), getLifecycleScope());
    }

    public FolderEditScreen(long j) {
        this(jjd.j(new wia("key_server_chat_id", Long.valueOf(j))));
    }

    public FolderEditScreen() {
        this((Bundle) null);
    }
}
