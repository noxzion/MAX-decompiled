package one.me.sharedata;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.transition.AutoTransition;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import defpackage.a24;
import defpackage.ap3;
import defpackage.az1;
import defpackage.b0d;
import defpackage.b9;
import defpackage.bba;
import defpackage.bbd;
import defpackage.bf5;
import defpackage.bv2;
import defpackage.bw5;
import defpackage.cba;
import defpackage.cbd;
import defpackage.ck5;
import defpackage.cs;
import defpackage.dbd;
import defpackage.dh4;
import defpackage.e87;
import defpackage.ek8;
import defpackage.ez3;
import defpackage.f03;
import defpackage.f2a;
import defpackage.fea;
import defpackage.flb;
import defpackage.g15;
import defpackage.gbd;
import defpackage.grd;
import defpackage.h2a;
import defpackage.hbd;
import defpackage.hge;
import defpackage.hq0;
import defpackage.hrd;
import defpackage.ijb;
import defpackage.ik5;
import defpackage.j54;
import defpackage.jq8;
import defpackage.k77;
import defpackage.kbd;
import defpackage.khb;
import defpackage.km4;
import defpackage.kt8;
import defpackage.ljc;
import defpackage.lta;
import defpackage.m7c;
import defpackage.m86;
import defpackage.mua;
import defpackage.nea;
import defpackage.nl0;
import defpackage.nya;
import defpackage.p23;
import defpackage.pae;
import defpackage.qw4;
import defpackage.s9;
import defpackage.sgc;
import defpackage.sma;
import defpackage.sp2;
import defpackage.sy6;
import defpackage.t0c;
import defpackage.t68;
import defpackage.t97;
import defpackage.tad;
import defpackage.u68;
import defpackage.up0;
import defpackage.vda;
import defpackage.vfc;
import defpackage.wq9;
import defpackage.yb7;
import defpackage.ydc;
import defpackage.z68;
import defpackage.zad;
import defpackage.zqd;
import java.util.Set;
import kotlin.Metadata;
import one.me.chats.picker.AbstractPickerScreen;
import one.me.chats.picker.chats.PickerChatsTabWidget2;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lone/me/sharedata/ShareDataPickerScreen;", "Lone/me/chats/picker/AbstractPickerScreen;", "Lzad;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "share-picker_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class ShareDataPickerScreen extends AbstractPickerScreen<zad> {
    public static final /* synthetic */ k77[] H0;
    public static final sy6 I0;
    public final AutoTransition A0;
    public final nl0 B0;
    public final t97 C0;
    public az1 D0;
    public sgc E0;
    public final bw5 F0;
    public z68 G0;
    public final sy6 x0;
    public final grd y0;
    public final j54 z0;

    static {
        khb khbVar = new khb(ShareDataPickerScreen.class, "inputView", "getInputView()Lone/me/sdk/uikit/common/chat/MessageInputView;", 0);
        m7c.a.getClass();
        H0 = new k77[]{khbVar};
        I0 = new sy6(4, new up0(4, 3, false));
    }

    public ShareDataPickerScreen(Bundle bundle) {
        super(bundle);
        this.x0 = sy6.c;
        this.y0 = hrd.a(new hge(cba.b));
        tad tadVar = tad.a;
        this.z0 = new j54(tadVar.getAccessor().d(f03.class), tadVar.getAccessor().d(pae.class), tadVar.getAccessor().d(bv2.class), v0(bundle));
        AutoTransition autoTransition = new AutoTransition();
        autoTransition.addTarget(bba.c);
        autoTransition.addTarget(f2a.f0);
        autoTransition.addTarget(bba.a);
        autoTransition.setOrdering(0);
        autoTransition.setDuration(100L);
        this.A0 = autoTransition;
        this.B0 = binding(new bbd(this, 0));
        this.C0 = createViewModelLazy(u68.class, new wq9(29, new vfc(22)));
        this.F0 = new bw5(this, 3);
        hq0 hq0Var = new hq0(this, new bbd(this, 1));
        if (getRouter() != null) {
            getRouter().a(hq0Var);
        } else {
            addLifecycleListener(new s9(this, hq0Var, 12));
        }
    }

    @Override // one.me.chats.picker.AbstractPickerScreen, one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getB() {
        return this.x0;
    }

    @Override // defpackage.rr3
    public final boolean handleBack() {
        sgc sgcVar = this.E0;
        if (sgcVar == null || !sgcVar.n()) {
            return super.handleBack();
        }
        ((zad) u0().c).k.K(1);
        return true;
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final Iterable l0() {
        flb flbVar = new flb(getContext());
        flbVar.setId(bba.c);
        flbVar.setBackgroundColor(km4.y0.r(flbVar).a().d().a.a);
        flbVar.setLayoutParams(new LinearLayout.LayoutParams(-1, a24.X(52 * dh4.c().getDisplayMetrics().density)));
        ez3.N(new ck5(((zad) u0().c).h, new cbd(flbVar, null), 5), getViewLifecycleScope());
        return p23.B(flbVar, w0());
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final lta m0() {
        tad tadVar = tad.a;
        return new b0d(this.z0, new sp2(tadVar.getAccessor().d(bv2.class)), tadVar.getAccessor().d(ap3.class), tadVar.getAccessor().d(f03.class), 11);
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final Widget n0(String str) {
        return new PickerChatsTabWidget2(str, false, null, null, 14, null);
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final nea o0(Context context) {
        String string = getArgs().getString("ru.ok.tamtam.extra.SHARE_TITLE", null);
        if (string == null) {
            string = context.getString(cba.c);
        }
        nea neaVar = new nea(context, 6);
        neaVar.setId(bba.d);
        neaVar.setTransitionName(context.getString(h2a.q));
        neaVar.setTitle(string);
        neaVar.setForm(fea.a);
        neaVar.setLeftActions(new vda(new ljc(5, this)));
        return neaVar;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        super.onDestroyView(view);
        this.D0 = null;
        this.E0 = null;
        z68 z68Var = this.G0;
        if (z68Var != null) {
            z68Var.a();
        }
        this.G0 = null;
    }

    @Override // one.me.chats.picker.AbstractPickerScreen, one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        int i = 2;
        super.onViewCreated(view);
        ViewGroup viewGroup = (ViewGroup) view;
        ek8.g(s0(), I0, null);
        az1 az1Var = new az1(viewGroup.getContext());
        az1Var.setId(bba.b);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        az1Var.setLayoutParams(layoutParams);
        int i2 = e87.a;
        az1Var.setTranslationY(e87.a(az1Var.getContext()));
        ek8.g(az1Var, new sy6(0, new up0(5, 1, false), 1), null);
        this.D0 = az1Var;
        this.E0 = getChildRouter(az1Var);
        viewGroup.addView(az1Var);
        ez3.N(new ck5(u0().Z, new gbd(this, view, null), 5), getViewLifecycleScope());
        ez3.N(new ck5(((zad) u0().c).j, new hbd(this, null), 5), getViewLifecycleScope());
        ViewGroup viewGroupS0 = s0();
        sgc sgcVar = this.E0;
        az1 az1Var2 = this.D0;
        if (sgcVar == null || az1Var2 == null) {
            return;
        }
        bbd bbdVar = new bbd(this, i);
        boolean z = ((sma) tad.a.getAccessor().c(sma.class)).b && Build.VERSION.SDK_INT >= 30;
        yb7 viewLifecycleScope = getViewLifecycleScope();
        kt8 kt8Var = (kt8) ((t0c) ((zad) u0().c).k.c).a.getValue();
        this.G0 = new z68(sgcVar, az1Var2, viewGroupS0, bbdVar, z, viewLifecycleScope, (kt8Var != null ? kt8Var.a : 0) == 2, new nya(this, 17, viewGroupS0));
        new t68((u68) this.C0.getValue(), w0()).a(getViewLifecycleScope());
        ez3.N(new ck5(new ik5((t0c) ((zad) u0().c).k.c, i), new dbd(this, viewGroupS0, null), 5), getViewLifecycleScope());
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final mua p0() throws Throwable {
        b9 b9VarS;
        Intent intent = (Intent) getArgs().getParcelable("ru.ok.tamtam.extra.DATA");
        if (intent != null) {
            tad tadVar = tad.a;
            b9VarS = new ydc((Context) tadVar.getAccessor().c(Context.class), (g15) tadVar.getAccessor().c(g15.class), (bf5) tadVar.getAccessor().c(bf5.class), 14).s(intent);
        } else {
            b9VarS = null;
        }
        b9 b9Var = b9VarS;
        ijb ijbVar = new ijb();
        tad tadVar2 = tad.a;
        return new zad(b9Var, ijbVar, this.z0, tadVar2.getAccessor().d(pae.class), tadVar2.getAccessor().d(kbd.class), tadVar2.getAccessor().d(m86.class));
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final zqd r0() {
        return this.y0;
    }

    @Override // one.me.chats.picker.AbstractPickerScreen
    public final Set v0(Bundle bundle) {
        long[] longArray = bundle.getLongArray("selected_ids");
        Set setH0 = longArray != null ? cs.h0(longArray) : null;
        return setH0 == null ? qw4.a : setH0;
    }

    public final jq8 w0() {
        k77 k77Var = H0[0];
        return (jq8) this.B0.getValue();
    }
}
