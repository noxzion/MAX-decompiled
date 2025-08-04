package one.me.folders.pickerfolders;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.a24;
import defpackage.as5;
import defpackage.ck5;
import defpackage.d5a;
import defpackage.dh4;
import defpackage.ez3;
import defpackage.f;
import defpackage.f5a;
import defpackage.fea;
import defpackage.ft5;
import defpackage.iq;
import defpackage.jjd;
import defpackage.jr;
import defpackage.js5;
import defpackage.k77;
import defpackage.khb;
import defpackage.m7c;
import defpackage.mr5;
import defpackage.n0c;
import defpackage.n7c;
import defpackage.nea;
import defpackage.nl0;
import defpackage.ob7;
import defpackage.re3;
import defpackage.s0a;
import defpackage.s16;
import defpackage.sy6;
import defpackage.t0c;
import defpackage.t97;
import defpackage.tw2;
import defpackage.u0a;
import defpackage.u16;
import defpackage.u24;
import defpackage.urd;
import defpackage.us5;
import defpackage.v0a;
import defpackage.vda;
import defpackage.vs5;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wx3;
import defpackage.x4a;
import defpackage.xs5;
import defpackage.ys5;
import defpackage.z9;
import defpackage.zs5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import one.me.folders.pickerfolders.FoldersPickerScreen;
import one.me.sdk.arch.Widget;
import one.me.sdk.uikit.common.button.OneMeButton;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\b¨\u0006\t"}, d2 = {"Lone/me/folders/pickerfolders/FoldersPickerScreen;", "Lone/me/sdk/arch/Widget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", "serverChatId", "(J)V", "folders_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class FoldersPickerScreen extends Widget {
    public static final /* synthetic */ k77[] w0;
    public final n0c X;
    public final n0c Y;
    public final nl0 Z;
    public final sy6 a;
    public final jr b;
    public final t97 c;
    public final mr5 o;

    static {
        khb khbVar = new khb(FoldersPickerScreen.class, "serverChatId", "getServerChatId()J", 0);
        n7c n7cVar = m7c.a;
        w0 = new k77[]{khbVar, wn6.e(n7cVar, FoldersPickerScreen.class, "foldersRecycler", "getFoldersRecycler()Landroidx/recyclerview/widget/RecyclerView;", 0), wn6.f(FoldersPickerScreen.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0, n7cVar), wn6.f(FoldersPickerScreen.class, "createButton", "getCreateButton()Lone/me/sdk/uikit/common/button/OneMeButton;", 0, n7cVar), wn6.f(FoldersPickerScreen.class, "emptyView", "getEmptyView()Lone/me/sdk/uikit/common/emptyview/OneMeEmptyView;", 0, n7cVar)};
    }

    public FoldersPickerScreen(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = sy6.d;
        this.b = new jr(Long.class, 0L, "arg_chat_id");
        final int i = 0;
        this.c = createViewModelLazy(ft5.class, new js5(1, new s16(this) { // from class: ss5
            public final /* synthetic */ FoldersPickerScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                FoldersPickerScreen foldersPickerScreen = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = FoldersPickerScreen.w0;
                        foldersPickerScreen.getClass();
                        k77 k77Var = FoldersPickerScreen.w0[0];
                        return new ft5(((Number) foldersPickerScreen.b.a(foldersPickerScreen)).longValue());
                    default:
                        k77[] k77VarArr2 = FoldersPickerScreen.w0;
                        p4a p4aVar = new p4a(foldersPickerScreen.getContext(), null);
                        p4aVar.setIcon(phc.P);
                        p4aVar.setTitle(new hge(f5a.p));
                        p4aVar.x(p4aVar.getContext().getString(f5a.m), new us5(foldersPickerScreen, 1));
                        return p4aVar;
                }
            }
        }));
        this.o = new mr5(((x4a) as5.a.getAccessor().c(x4a.class)).a(), new f(1, this, FoldersPickerScreen.class, "onFolderClick", "onFolderClick(Lone/me/folders/list/adapter/UserFolderListItem;)V", 0, 24), 7);
        this.X = viewBinding(d5a.m);
        viewBinding(d5a.o);
        this.Y = viewBinding(d5a.d);
        final int i2 = 1;
        this.Z = binding(new s16(this) { // from class: ss5
            public final /* synthetic */ FoldersPickerScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                FoldersPickerScreen foldersPickerScreen = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = FoldersPickerScreen.w0;
                        foldersPickerScreen.getClass();
                        k77 k77Var = FoldersPickerScreen.w0[0];
                        return new ft5(((Number) foldersPickerScreen.b.a(foldersPickerScreen)).longValue());
                    default:
                        k77[] k77VarArr2 = FoldersPickerScreen.w0;
                        p4a p4aVar = new p4a(foldersPickerScreen.getContext(), null);
                        p4aVar.setIcon(phc.P);
                        p4aVar.setTitle(new hge(f5a.p));
                        p4aVar.x(p4aVar.getContext().getString(f5a.m), new us5(foldersPickerScreen, 1));
                        return p4aVar;
                }
            }
        });
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getB() {
        return this.a;
    }

    public final ft5 l0() {
        return (ft5) this.c.getValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        nea neaVar = new nea(getContext(), 6);
        neaVar.setId(d5a.o);
        neaVar.setForm(fea.a);
        neaVar.setTitle(f5a.q);
        final int i = 0;
        neaVar.setLeftActions(new vda(new u16(this) { // from class: ts5
            public final /* synthetic */ FoldersPickerScreen b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
            @Override // defpackage.u16
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invoke(java.lang.Object r6) {
                /*
                    r5 = this;
                    r0 = 1
                    wye r1 = defpackage.wye.a
                    r2 = 0
                    one.me.folders.pickerfolders.FoldersPickerScreen r3 = r5.b
                    int r5 = r2
                    switch(r5) {
                        case 0: goto L6d;
                        case 1: goto L4a;
                        default: goto Lb;
                    }
                Lb:
                    java.lang.Integer r6 = (java.lang.Integer) r6
                    int r5 = r6.intValue()
                    mr5 r6 = r3.o
                    int r4 = r6.j()
                    if (r4 <= r5) goto L43
                    if (r5 < 0) goto L43
                    java.lang.Object r5 = r6.C(r5)
                    pg7 r5 = (defpackage.pg7) r5
                    xye r5 = (defpackage.xye) r5
                    ep5 r6 = r5.a
                    if (r6 == 0) goto L45
                    java.lang.String r6 = r6.a
                    if (r6 != 0) goto L2c
                    goto L45
                L2c:
                    wye r5 = r5.b
                    if (r5 == r1) goto L44
                    ft5 r5 = r3.l0()
                    grd r5 = r5.B0
                    java.lang.Object r5 = r5.getValue()
                    java.util.Set r5 = (java.util.Set) r5
                    boolean r5 = r5.contains(r6)
                    if (r5 == 0) goto L43
                    goto L44
                L43:
                    r0 = r2
                L44:
                    r2 = r0
                L45:
                    java.lang.Boolean r5 = java.lang.Boolean.valueOf(r2)
                    return r5
                L4a:
                    java.lang.Integer r6 = (java.lang.Integer) r6
                    int r5 = r6.intValue()
                    mr5 r6 = r3.o
                    int r3 = r6.j()
                    if (r3 < r5) goto L67
                    if (r5 < 0) goto L67
                    java.lang.Object r5 = r6.C(r5)
                    pg7 r5 = (defpackage.pg7) r5
                    xye r5 = (defpackage.xye) r5
                    wye r5 = r5.b
                    if (r5 == r1) goto L67
                    goto L68
                L67:
                    r0 = r2
                L68:
                    java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)
                    return r5
                L6d:
                    android.view.View r6 = (android.view.View) r6
                    k77[] r5 = one.me.folders.pickerfolders.FoldersPickerScreen.w0
                    ex9 r5 = r3.getOnBackPressedDispatcher()
                    if (r5 == 0) goto L7a
                    r5.d()
                L7a:
                    jue r5 = defpackage.jue.a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.ts5.invoke(java.lang.Object):java.lang.Object");
            }
        }));
        OneMeButton oneMeButton = new OneMeButton(getContext(), null);
        oneMeButton.setId(d5a.d);
        oneMeButton.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 80));
        oneMeButton.setEnabled(false);
        oneMeButton.setAppearance(s0a.o);
        oneMeButton.setSize(v0a.c);
        oneMeButton.setMode(u0a.a);
        oneMeButton.setText(f5a.h);
        a24.Z(oneMeButton, 300L, new us5(this, 0));
        RecyclerView recyclerView = new RecyclerView(getContext(), null);
        recyclerView.setId(d5a.m);
        recyclerView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        recyclerView.setItemAnimator(null);
        recyclerView.setClipChildren(false);
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setAdapter(this.o);
        float f = 6;
        recyclerView.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), recyclerView.getPaddingTop(), a24.X(f * dh4.c().getDisplayMetrics().density), recyclerView.getPaddingBottom());
        final int i2 = 1;
        u16 u16Var = new u16(this) { // from class: ts5
            public final /* synthetic */ FoldersPickerScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.u16
            public final Object invoke(Object v) {
                /*
                    this = this;
                    r0 = 1
                    wye r1 = defpackage.wye.a
                    r2 = 0
                    one.me.folders.pickerfolders.FoldersPickerScreen r3 = r5.b
                    int r5 = r2
                    switch(r5) {
                        case 0: goto L6d;
                        case 1: goto L4a;
                        default: goto Lb;
                    }
                Lb:
                    java.lang.Integer r6 = (java.lang.Integer) r6
                    int r5 = r6.intValue()
                    mr5 r6 = r3.o
                    int r4 = r6.j()
                    if (r4 <= r5) goto L43
                    if (r5 < 0) goto L43
                    java.lang.Object r5 = r6.C(r5)
                    pg7 r5 = (defpackage.pg7) r5
                    xye r5 = (defpackage.xye) r5
                    ep5 r6 = r5.a
                    if (r6 == 0) goto L45
                    java.lang.String r6 = r6.a
                    if (r6 != 0) goto L2c
                    goto L45
                L2c:
                    wye r5 = r5.b
                    if (r5 == r1) goto L44
                    ft5 r5 = r3.l0()
                    grd r5 = r5.B0
                    java.lang.Object r5 = r5.getValue()
                    java.util.Set r5 = (java.util.Set) r5
                    boolean r5 = r5.contains(r6)
                    if (r5 == 0) goto L43
                    goto L44
                L43:
                    r0 = r2
                L44:
                    r2 = r0
                L45:
                    java.lang.Boolean r5 = java.lang.Boolean.valueOf(r2)
                    return r5
                L4a:
                    java.lang.Integer r6 = (java.lang.Integer) r6
                    int r5 = r6.intValue()
                    mr5 r6 = r3.o
                    int r3 = r6.j()
                    if (r3 < r5) goto L67
                    if (r5 < 0) goto L67
                    java.lang.Object r5 = r6.C(r5)
                    pg7 r5 = (defpackage.pg7) r5
                    xye r5 = (defpackage.xye) r5
                    wye r5 = r5.b
                    if (r5 == r1) goto L67
                    goto L68
                L67:
                    r0 = r2
                L68:
                    java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)
                    return r5
                L6d:
                    android.view.View r6 = (android.view.View) r6
                    k77[] r5 = one.me.folders.pickerfolders.FoldersPickerScreen.w0
                    ex9 r5 = r3.getOnBackPressedDispatcher()
                    if (r5 == 0) goto L7a
                    r5.d()
                L7a:
                    jue r5 = defpackage.jue.a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.ts5.invoke(java.lang.Object):java.lang.Object");
            }
        };
        final int i3 = 2;
        recyclerView.j(new tw2(new vs5(recyclerView, 0), new u16(this) { // from class: ts5
            public final /* synthetic */ FoldersPickerScreen b;

            {
                this.b = this;
            }

            @Override // defpackage.u16
            public final Object invoke(Object v) {
                /*
                    this = this;
                    r0 = 1
                    wye r1 = defpackage.wye.a
                    r2 = 0
                    one.me.folders.pickerfolders.FoldersPickerScreen r3 = r5.b
                    int r5 = r2
                    switch(r5) {
                        case 0: goto L6d;
                        case 1: goto L4a;
                        default: goto Lb;
                    }
                Lb:
                    java.lang.Integer r6 = (java.lang.Integer) r6
                    int r5 = r6.intValue()
                    mr5 r6 = r3.o
                    int r4 = r6.j()
                    if (r4 <= r5) goto L43
                    if (r5 < 0) goto L43
                    java.lang.Object r5 = r6.C(r5)
                    pg7 r5 = (defpackage.pg7) r5
                    xye r5 = (defpackage.xye) r5
                    ep5 r6 = r5.a
                    if (r6 == 0) goto L45
                    java.lang.String r6 = r6.a
                    if (r6 != 0) goto L2c
                    goto L45
                L2c:
                    wye r5 = r5.b
                    if (r5 == r1) goto L44
                    ft5 r5 = r3.l0()
                    grd r5 = r5.B0
                    java.lang.Object r5 = r5.getValue()
                    java.util.Set r5 = (java.util.Set) r5
                    boolean r5 = r5.contains(r6)
                    if (r5 == 0) goto L43
                    goto L44
                L43:
                    r0 = r2
                L44:
                    r2 = r0
                L45:
                    java.lang.Boolean r5 = java.lang.Boolean.valueOf(r2)
                    return r5
                L4a:
                    java.lang.Integer r6 = (java.lang.Integer) r6
                    int r5 = r6.intValue()
                    mr5 r6 = r3.o
                    int r3 = r6.j()
                    if (r3 < r5) goto L67
                    if (r5 < 0) goto L67
                    java.lang.Object r5 = r6.C(r5)
                    pg7 r5 = (defpackage.pg7) r5
                    xye r5 = (defpackage.xye) r5
                    wye r5 = r5.b
                    if (r5 == r1) goto L67
                    goto L68
                L67:
                    r0 = r2
                L68:
                    java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)
                    return r5
                L6d:
                    android.view.View r6 = (android.view.View) r6
                    k77[] r5 = one.me.folders.pickerfolders.FoldersPickerScreen.w0
                    ex9 r5 = r3.getOnBackPressedDispatcher()
                    if (r5 == 0) goto L7a
                    r5.d()
                L7a:
                    jue r5 = defpackage.jue.a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.ts5.invoke(java.lang.Object):java.lang.Object");
            }
        }, u16Var, u16Var));
        recyclerView.l(new u24(recyclerView));
        recyclerView.j(new iq(7));
        ConstraintLayout constraintLayout = new ConstraintLayout(getContext());
        constraintLayout.setId(d5a.n);
        re3 re3Var = new re3(0, -2);
        re3Var.i = 0;
        re3Var.e = 0;
        re3Var.h = 0;
        constraintLayout.addView(neaVar, re3Var);
        re3 re3Var2 = new re3(0, 0);
        re3Var2.j = neaVar.getId();
        re3Var2.e = 0;
        re3Var2.h = 0;
        re3Var2.k = oneMeButton.getId();
        constraintLayout.addView(recyclerView, re3Var2);
        re3 re3Var3 = new re3(0, -2);
        re3Var3.e = 0;
        re3Var3.h = 0;
        re3Var3.l = 0;
        float f2 = 12;
        re3Var3.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f2), 0, a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density));
        constraintLayout.addView(oneMeButton, re3Var3);
        urd.B(new z9(3, (Continuation) null, 14), constraintLayout);
        return constraintLayout;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        t0c t0cVar = l0().x0;
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(t0cVar, getViewLifecycleOwner().R(), ob7Var), new xs5(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(l0().C0, getViewLifecycleOwner().R(), ob7Var), new ys5(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(l0().z0, getViewLifecycleOwner().R(), ob7Var), new zs5(null, this), 5), getViewLifecycleScope());
    }

    public FoldersPickerScreen(long j) {
        this(jjd.j(new wia("arg_chat_id", Long.valueOf(j))));
    }
}
