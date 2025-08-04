package one.me.profileedit.screens.adminpermissions;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.a24;
import defpackage.a7b;
import defpackage.afa;
import defpackage.b7b;
import defpackage.bm3;
import defpackage.ck5;
import defpackage.dh4;
import defpackage.ebc;
import defpackage.ex9;
import defpackage.ez3;
import defpackage.f8a;
import defpackage.fea;
import defpackage.gba;
import defpackage.gy9;
import defpackage.gz6;
import defpackage.hge;
import defpackage.i22;
import defpackage.i8a;
import defpackage.ik5;
import defpackage.jjd;
import defpackage.jr;
import defpackage.k6b;
import defpackage.k77;
import defpackage.khb;
import defpackage.km4;
import defpackage.ku7;
import defpackage.lc3;
import defpackage.m7c;
import defpackage.mr5;
import defpackage.n0c;
import defpackage.n7c;
import defpackage.nea;
import defpackage.ob7;
import defpackage.or3;
import defpackage.p36;
import defpackage.phc;
import defpackage.pk;
import defpackage.q36;
import defpackage.q7b;
import defpackage.ql2;
import defpackage.qtc;
import defpackage.r7e;
import defpackage.rb9;
import defpackage.s16;
import defpackage.s7b;
import defpackage.smc;
import defpackage.sy6;
import defpackage.t7b;
import defpackage.t97;
import defpackage.taf;
import defpackage.u6b;
import defpackage.u7b;
import defpackage.ub9;
import defpackage.urd;
import defpackage.v03;
import defpackage.v7b;
import defpackage.w48;
import defpackage.w6b;
import defpackage.w7b;
import defpackage.wda;
import defpackage.wia;
import defpackage.wn6;
import defpackage.wq9;
import defpackage.wx3;
import defpackage.x4a;
import defpackage.xda;
import defpackage.z7b;
import defpackage.zy6;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import one.me.profileedit.screens.adminpermissions.ProfileEditAdminPermissionsWidget;
import one.me.sdk.arch.Widget;
import one.me.sdk.uikit.common.button.OneMeButton;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B!\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0006\u0010\r¨\u0006\u000e"}, d2 = {"Lone/me/profileedit/screens/adminpermissions/ProfileEditAdminPermissionsWidget;", "Lone/me/sdk/arch/Widget;", "Lw6b;", "Llc3;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", ApiProtocol.PARAM_CHAT_ID, "contactId", "Lb7b;", "type", "(JJLb7b;)V", "profile-edit_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class ProfileEditAdminPermissionsWidget extends Widget implements w6b, lc3 {
    public static final /* synthetic */ k77[] B0;
    public gba A0;
    public final r7e X;
    public final t97 Y;
    public final mr5 Z;
    public final sy6 a;
    public final jr b;
    public final jr c;
    public final jr o;
    public final n0c w0;
    public final n0c x0;
    public final ebc y0;
    public final int z0;

    static {
        khb khbVar = new khb(ProfileEditAdminPermissionsWidget.class, ApiProtocol.PARAM_CHAT_ID, "getChatId()J", 0);
        n7c n7cVar = m7c.a;
        B0 = new k77[]{khbVar, wn6.e(n7cVar, ProfileEditAdminPermissionsWidget.class, "contactId", "getContactId()J", 0), wn6.f(ProfileEditAdminPermissionsWidget.class, "type", "getType()Lone/me/profileedit/screens/adminpermissions/ProfileEditAdminPermissionsType;", 0, n7cVar), wn6.f(ProfileEditAdminPermissionsWidget.class, "toolbar", "getToolbar()Lone/me/sdk/uikit/common/toolbar/OneMeToolbar;", 0, n7cVar), wn6.f(ProfileEditAdminPermissionsWidget.class, "recycler", "getRecycler()Landroidx/recyclerview/widget/RecyclerView;", 0, n7cVar)};
    }

    public ProfileEditAdminPermissionsWidget(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = sy6.d;
        Class<Long> cls = Long.class;
        this.b = new jr(cls, "chat_id");
        this.c = new jr(cls, "contact_id");
        this.o = new jr(b7b.class, "permissions_type");
        this.X = new r7e(new k6b(8));
        final int i = 0;
        this.Y = createViewModelLazy(q7b.class, new wq9(14, new s16(this) { // from class: r7b
            public final /* synthetic */ ProfileEditAdminPermissionsWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                ProfileEditAdminPermissionsWidget profileEditAdminPermissionsWidget = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = ProfileEditAdminPermissionsWidget.B0;
                        k77 k77Var = k77VarArr[0];
                        long jLongValue = ((Number) profileEditAdminPermissionsWidget.b.a(profileEditAdminPermissionsWidget)).longValue();
                        k77 k77Var2 = k77VarArr[1];
                        long jLongValue2 = ((Number) profileEditAdminPermissionsWidget.c.a(profileEditAdminPermissionsWidget)).longValue();
                        b7b b7bVarM0 = profileEditAdminPermissionsWidget.m0();
                        boolean zL0 = profileEditAdminPermissionsWidget.l0();
                        z7b z7bVar = z7b.a;
                        return new q7b(jLongValue, jLongValue2, b7bVarM0, zL0, (bv2) ((r7e) z7bVar.c()).getValue(), (ap3) z7bVar.getAccessor().d(ap3.class).getValue(), z7bVar.getAccessor().d(i5b.class), z7bVar.b(), z7bVar.d(), z7bVar.getAccessor().d(jb5.class), z7bVar.getAccessor().d(ia.class));
                    default:
                        k77[] k77VarArr2 = ProfileEditAdminPermissionsWidget.B0;
                        OneMeButton oneMeButton = new OneMeButton(profileEditAdminPermissionsWidget.getContext(), null);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 80);
                        int iX = a24.X(12 * dh4.c().getDisplayMetrics().density);
                        layoutParams.leftMargin = iX;
                        layoutParams.rightMargin = iX;
                        layoutParams.topMargin = iX;
                        layoutParams.bottomMargin = iX;
                        oneMeButton.setLayoutParams(layoutParams);
                        oneMeButton.setSize(v0a.c);
                        oneMeButton.setMode(u0a.a);
                        oneMeButton.setAppearance(s0a.c);
                        oneMeButton.setVisibility(profileEditAdminPermissionsWidget.m0() != b7b.c ? 8 : 0);
                        oneMeButton.setText(profileEditAdminPermissionsWidget.m0() == b7b.o ? i8a.j1 : i8a.L0);
                        a24.Z(oneMeButton, 300L, new eu5(28, profileEditAdminPermissionsWidget));
                        return oneMeButton;
                }
            }
        }));
        this.Z = new mr5(((x4a) z7b.a.getAccessor().c(x4a.class)).a(), this, 11);
        this.w0 = viewBinding(f8a.T);
        this.x0 = viewBinding(f8a.Q);
        final int i2 = 1;
        this.y0 = bm3.C(new s16(this) { // from class: r7b
            public final /* synthetic */ ProfileEditAdminPermissionsWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                ProfileEditAdminPermissionsWidget profileEditAdminPermissionsWidget = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = ProfileEditAdminPermissionsWidget.B0;
                        k77 k77Var = k77VarArr[0];
                        long jLongValue = ((Number) profileEditAdminPermissionsWidget.b.a(profileEditAdminPermissionsWidget)).longValue();
                        k77 k77Var2 = k77VarArr[1];
                        long jLongValue2 = ((Number) profileEditAdminPermissionsWidget.c.a(profileEditAdminPermissionsWidget)).longValue();
                        b7b b7bVarM0 = profileEditAdminPermissionsWidget.m0();
                        boolean zL0 = profileEditAdminPermissionsWidget.l0();
                        z7b z7bVar = z7b.a;
                        return new q7b(jLongValue, jLongValue2, b7bVarM0, zL0, (bv2) ((r7e) z7bVar.c()).getValue(), (ap3) z7bVar.getAccessor().d(ap3.class).getValue(), z7bVar.getAccessor().d(i5b.class), z7bVar.b(), z7bVar.d(), z7bVar.getAccessor().d(jb5.class), z7bVar.getAccessor().d(ia.class));
                    default:
                        k77[] k77VarArr2 = ProfileEditAdminPermissionsWidget.B0;
                        OneMeButton oneMeButton = new OneMeButton(profileEditAdminPermissionsWidget.getContext(), null);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 80);
                        int iX = a24.X(12 * dh4.c().getDisplayMetrics().density);
                        layoutParams.leftMargin = iX;
                        layoutParams.rightMargin = iX;
                        layoutParams.topMargin = iX;
                        layoutParams.bottomMargin = iX;
                        oneMeButton.setLayoutParams(layoutParams);
                        oneMeButton.setSize(v0a.c);
                        oneMeButton.setMode(u0a.a);
                        oneMeButton.setAppearance(s0a.c);
                        oneMeButton.setVisibility(profileEditAdminPermissionsWidget.m0() != b7b.c ? 8 : 0);
                        oneMeButton.setText(profileEditAdminPermissionsWidget.m0() == b7b.o ? i8a.j1 : i8a.L0);
                        a24.Z(oneMeButton, 300L, new eu5(28, profileEditAdminPermissionsWidget));
                        return oneMeButton;
                }
            }
        });
        this.z0 = a24.X(24 * dh4.c().getDisplayMetrics().density);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getB() {
        return this.a;
    }

    @Override // defpackage.lc3
    public final void i(int i, Bundle bundle) {
        q7b q7bVarN0;
        i22 i22VarS;
        if (i == f8a.d0) {
            n0().r();
            return;
        }
        if (i == f8a.c0) {
            q7b q7bVarN02 = n0();
            q7bVarN02.getClass();
            taf.o(q7bVarN02.E0, v03.b);
            return;
        }
        if (i == f8a.H) {
            q7b q7bVarN03 = n0();
            i22 i22VarS2 = q7bVarN03.s();
            if (i22VarS2 != null) {
                ((gy9) ((pk) q7bVarN03.y0.getValue())).h(q7bVarN03.b, i22VarS2.b.a, q7bVarN03.c);
                taf.o(q7bVarN03.F0, new u6b(new hge(i8a.S0), Integer.valueOf(phc.A)));
                taf.o(q7bVarN03.E0, new a7b(q7bVarN03.b));
                return;
            }
            return;
        }
        if (i != f8a.K || (i22VarS = (q7bVarN0 = n0()).s()) == null) {
            return;
        }
        pk pkVar = (pk) q7bVarN0.y0.getValue();
        long j = i22VarS.b.a;
        long j2 = q7bVarN0.c;
        ((gy9) pkVar).J(i22VarS.a, j, Collections.singletonList(Long.valueOf(j2)), false, i22VarS.d(j2));
        taf.o(q7bVarN0.E0, v03.b);
    }

    public final boolean l0() {
        return ((Boolean) this.X.getValue()).booleanValue();
    }

    public final b7b m0() {
        k77 k77Var = B0[2];
        return (b7b) this.o.a(this);
    }

    public final q7b n0() {
        return (q7b) this.Y.getValue();
    }

    public final void o0() {
        ebc ebcVar = this.y0;
        if (ebcVar.a()) {
            OneMeButton oneMeButton = (OneMeButton) ebcVar.getValue();
            if (oneMeButton.getVisibility() == 0) {
                afa.a(oneMeButton, new q36(oneMeButton, this, oneMeButton, 15));
                return;
            }
            RecyclerView recyclerView = (RecyclerView) this.x0.T0(this, B0[4]);
            recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), this.z0);
        }
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        rb9 rb9VarB;
        rb9 rb9VarB2;
        int i = 0;
        Context context = getContext();
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(layoutParams);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        int i2 = 3;
        Continuation continuation = null;
        urd.B(new ql2(i2, continuation, 5), frameLayout);
        RecyclerView recyclerView = new RecyclerView(frameLayout.getContext(), null);
        recyclerView.setId(f8a.Q);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -1);
        float f = 24;
        recyclerView.setPadding(recyclerView.getPaddingLeft(), a24.X(dh4.c().getDisplayMetrics().density * f), recyclerView.getPaddingRight(), this.z0);
        recyclerView.setLayoutParams(layoutParams2);
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setClipToPadding(false);
        recyclerView.setClipChildren(false);
        recyclerView.setAdapter(this.Z);
        recyclerView.setItemAnimator(null);
        recyclerView.setHasFixedSize(true);
        ub9 ub9Var = gz6.a;
        ub9 ub9Var2 = new ub9(3);
        ub9Var2.g(2048);
        ub9Var2.g(4096);
        ub9Var2.g(128);
        recyclerView.j(new qtc(km4.y0.r(recyclerView), new w48(this, 18, ub9Var2), null, 12));
        if (l0()) {
            float f2 = 8;
            rb9VarB = zy6.b(a24.X(dh4.c().getDisplayMetrics().density * f2), 0, 32768, a24.X(dh4.c().getDisplayMetrics().density * f), 4096, a24.X(f2 * dh4.c().getDisplayMetrics().density), a24.X(20 * dh4.c().getDisplayMetrics().density));
        } else {
            float f3 = 6;
            rb9VarB = zy6.b(0, a24.X(dh4.c().getDisplayMetrics().density * f3), 32768, a24.X(dh4.c().getDisplayMetrics().density * f), 4096, a24.X(f3 * dh4.c().getDisplayMetrics().density), a24.X(dh4.c().getDisplayMetrics().density * f));
        }
        if (l0()) {
            float f4 = 8;
            rb9VarB2 = zy6.b(a24.X(dh4.c().getDisplayMetrics().density * f4), 0, 4096, a24.X(20 * dh4.c().getDisplayMetrics().density), 32768, a24.X(f4 * dh4.c().getDisplayMetrics().density), a24.X(12 * dh4.c().getDisplayMetrics().density));
        } else {
            float f5 = 12;
            rb9VarB2 = zy6.b(0, a24.X(6 * dh4.c().getDisplayMetrics().density), 4096, a24.X(30 * dh4.c().getDisplayMetrics().density), 32768, a24.X(dh4.c().getDisplayMetrics().density * f5), a24.X(f5 * dh4.c().getDisplayMetrics().density));
        }
        float f6 = 12;
        recyclerView.j(new ku7(zy6.b(a24.X(dh4.c().getDisplayMetrics().density * f6), a24.X(dh4.c().getDisplayMetrics().density * f), 4096, a24.X(dh4.c().getDisplayMetrics().density * f), 32768, a24.X(f6 * dh4.c().getDisplayMetrics().density), a24.X(f * dh4.c().getDisplayMetrics().density)), rb9VarB, rb9VarB2, i));
        frameLayout.addView(recyclerView);
        nea neaVar = new nea(frameLayout.getContext(), 6);
        neaVar.setId(f8a.T);
        neaVar.setTitle(l0() ? i8a.K0 : i8a.n1);
        neaVar.setForm(fea.a);
        neaVar.setLeftActions(new wda(new s7b(this, 0)));
        if (!l0()) {
            neaVar.setRightActions(new xda(new s7b(this, 1)));
        }
        urd.B(new t7b(i2, continuation, i), neaVar);
        frameLayout.addView(neaVar);
        if (l0()) {
            frameLayout.addView((View) this.y0.getValue());
        }
        return frameLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        this.y0.b = smc.Y;
        super.onDestroyView(view);
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        nea neaVar = (nea) this.w0.T0(this, B0[3]);
        afa.a(neaVar, new p36(neaVar, 17, this));
        o0();
        ex9 ex9VarH = getRouter().h();
        if (ex9VarH != null) {
            ex9VarH.a(this.lifecycleOwner, new or3(this, 8));
        }
        ik5 ik5Var = new ik5(n0().E0, 2);
        ob7 ob7Var = ob7.o;
        ez3.N(new ck5(wx3.e(ik5Var, getViewLifecycleOwner().R(), ob7Var), new u7b(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(new ik5(n0().F0, 2), getViewLifecycleOwner().R(), ob7Var), new v7b(null, this), 5), getViewLifecycleScope());
        ez3.N(new ck5(wx3.e(n0().I0, getViewLifecycleOwner().R(), ob7Var), new w7b(null, this), 5), getViewLifecycleScope());
    }

    public ProfileEditAdminPermissionsWidget(long j, long j2, b7b b7bVar) {
        this(jjd.j(new wia("chat_id", Long.valueOf(j)), new wia("contact_id", Long.valueOf(j2)), new wia("permissions_type", b7bVar)));
    }
}
