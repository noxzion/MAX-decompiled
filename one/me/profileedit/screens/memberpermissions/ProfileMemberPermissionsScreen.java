package one.me.profileedit.screens.memberpermissions;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import defpackage.ck5;
import defpackage.ez3;
import defpackage.fe2;
import defpackage.jdb;
import defpackage.jjd;
import defpackage.kbb;
import defpackage.o;
import defpackage.sy6;
import defpackage.t97;
import defpackage.taf;
import defpackage.tcb;
import defpackage.ucb;
import defpackage.urd;
import defpackage.v03;
import defpackage.wcb;
import defpackage.wia;
import defpackage.wq9;
import defpackage.x4a;
import defpackage.xcb;
import defpackage.z7b;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\t¨\u0006\n"}, d2 = {"Lone/me/profileedit/screens/memberpermissions/ProfileMemberPermissionsScreen;", "Lone/me/sdk/arch/Widget;", "Ltcb;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "", "id", "(J)V", "profile-edit_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes2.dex */
public final class ProfileMemberPermissionsScreen extends Widget implements tcb {
    public static final /* synthetic */ int o = 0;
    public final sy6 a;
    public final t97 b;
    public final ucb c;

    public ProfileMemberPermissionsScreen(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = sy6.d;
        this.b = createViewModelLazy(jdb.class, new wq9(17, new fe2(bundle, 6)));
        this.c = new ucb(((x4a) z7b.a.getAccessor().c(x4a.class)).a(), this);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getB() {
        return this.a;
    }

    @Override // defpackage.rr3
    public final boolean handleBack() {
        jdb jdbVarL0 = l0();
        jdbVarL0.getClass();
        taf.o(jdbVarL0.B0, v03.b);
        return true;
    }

    public final jdb l0() {
        return (jdb) this.b.getValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        wcb wcbVar = new wcb(this, 0);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        urd.B(new o(3, null, 10), linearLayout);
        wcbVar.invoke(linearLayout);
        return linearLayout;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        ez3.N(new ck5(l0().A0, new kbb(2, this.c, ucb.class, "submitList", "submitList(Ljava/util/List;)V", 4, 1), 5), getViewLifecycleScope());
        ez3.N(new ck5(l0().B0, new xcb(2, null), 5), getViewLifecycleScope());
    }

    public ProfileMemberPermissionsScreen(long j) {
        this(jjd.j(new wia("id", Long.valueOf(j))));
    }
}
